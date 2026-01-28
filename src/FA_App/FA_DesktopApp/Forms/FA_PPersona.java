package FA_App.FA_DesktopApp.Forms;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import FA_App.FA_DesktopApp.CustomControl.FA_Button;
import FA_App.FA_DesktopApp.CustomControl.FA_Label;
import FA_App.FA_DesktopApp.CustomControl.FA_TextBox;
import FA_BusinessLogic.FA_Factory.FA_FactoryBL;
import FA_DataAccess.FA_DAOs.FA_PersonaDAO;
import FA_DataAccess.FA_DTOs.FA_PersonaDTO;
import FA_Infraestructure.FA_AppMSG;
import FA_Infraestructure.FA_AppStyle;
import FA_Infraestructure.FA_Tools.FA_CMD;


public class FA_PPersona extends JPanel implements ActionListener {
    private transient FA_FactoryBL<FA_PersonaDTO> blFactory = new FA_FactoryBL<>(FA_PersonaDAO.class);
    private transient FA_PersonaDTO personaDTO = new FA_PersonaDTO();
    private Integer regAct  = 0;
    private Integer regMax  = 0;

    public FA_PPersona(){
        try {
            initComponents();
                    
            btnRowIni.addActionListener(this);
            btnRowAnt.addActionListener(this);
            btnRowSig.addActionListener(this);
            btnRowFin.addActionListener(this);

            btnNuevo.addActionListener(     e -> btnNuevoClick      ());
            btnGuardar.addActionListener(   e -> btnGuardarClick    ());
            btnEliminar.addActionListener(  e -> btnEliminarClick   ());
            btnCanFAlar.addActionListener(  e -> btnCanFAlarClick   ());

            loadRowData();
            showRowData();
            showDataTable();
        }   catch (Exception e) {
            FA_AppMSG.show("Error al cargar los datos de estado civil: " + e.getMessage());
        }
    }
    
    private void loadRowData() throws Exception {
        regAct   = blFactory.getMinReg("IdPersona");
        regMax   = blFactory.getMaxReg("IdPersona");
        personaDTO  = blFactory.getBy(regAct);
    }
    private void showRowData() {
        boolean isDTONull = (personaDTO == null || personaDTO.getIdPersona() == null);
        txtIdSexo.setText   ((isDTONull) ? " " : personaDTO.getIdPersona().toString());
        txtNombre.setText   ((isDTONull) ? " " : personaDTO.getNombre());
        txtApellido.setText ((isDTONull) ? " " : personaDTO.getApellido());
        txtTipo.setText     ((isDTONull) ? " " : personaDTO.getIdTipoPersona().toString());
        txtSexo.setText     ((isDTONull) ? " " : personaDTO.getIdSexo().toString());
        txtEtnia.setText    ((isDTONull) ? " " : personaDTO.getIdEtnia().toString());
        txtEstCivil.setText ((isDTONull) ? " " : personaDTO.getIdEstadoCivil().toString());
        txtFAdula.setText   ((isDTONull) ? " " : personaDTO.getCedula());
        lblTotalReg.setText (regAct.toString() + " de " + regMax);
    }
    private void showDataTable() throws Exception {
        String[] header = {"ID", "Nombre", "Apellido", "Tipo", "Sexo", "Etnia", "Estado Civil", "Cédula"};
        Object[][] data = new Object[regMax][8];
        int index = 0;
        for (FA_PersonaDTO  d : blFactory.getAll()) {
            data[index][0] = d.getIdPersona();
            data[index][1] = d.getNombre();
            data[index][2] = d.getApellido();
            data[index][3] = d.getIdTipoPersona();
            data[index][4] = d.getIdSexo();
            data[index][5] = d.getIdEtnia();
            data[index][6] = d.getIdEstadoCivil();
            data[index][7] = d.getCedula();
            index++;
        }

        JTable table = new JTable(data, header);
        table.setShowHorizontalLines(true);
        table.setRowSelectionAllowed(true);
        table.setGridColor(Color.lightGray);
        table.setColumnSelectionAllowed(false);
        table.setFillsViewportHeight(true);

        pnlTabla.removeAll();
        pnlTabla.setLayout(new BorderLayout()); 
        pnlTabla.add(new JScrollPane(table), BorderLayout.CENTER);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                if (row >= 0 && col >= 0) {
                    String strID = table.getModel().getValueAt(row, 0).toString();
                    regAct = Integer.parseInt(strID);
                    try {
                        personaDTO = blFactory.getBy(regAct);
                        showRowData();
                    } catch (Exception ex) { 
                        System.out.println("");
                    }
                    System.out.println("Tabla.Selected: " + strID);
                }
            }
        });
    }

    private void btnNuevoClick() {
        personaDTO = null;
        showRowData();
    }
    private void btnGuardarClick() {
        boolean isDTONull = (personaDTO == null );
        try {
            if (FA_AppMSG.showConfirmYesNo("¿Seguro que desea " + ((isDTONull) ? "AGREGAR ?" : "ACTUALIZAR ?"))) {
                if (isDTONull)
                    personaDTO = new FA_PersonaDTO(txtNombre.getText().trim(), txtApellido.getText().trim(), txtFAdula.getText().trim());
                else
                    personaDTO.setNombre(txtNombre.getText());

                if( !((isDTONull)   ? blFactory.add(personaDTO) 
                                    : blFactory.upd(personaDTO))) 
                    throw new Exception("Error al almaFAnar el registo...");
                
                loadRowData();
                showRowData();
                showDataTable();
            }
        } catch (Exception e) {
            FA_AppMSG.showError( e.getMessage());
        }
    }
    private void btnEliminarClick() {
        try {
            if (FA_AppMSG.showConfirmYesNo("Seguro que desea Eliminar?")) {

                if (!blFactory.del(personaDTO.getIdPersona()))
                    throw new Exception("Error al eliminar...!");
    
                loadRowData();
                showRowData();
                showDataTable();
            }
        } catch (Exception e) {
            FA_AppMSG.showError(e.getMessage());
        }
    }
    private void btnCanFAlarClick() {
        try {
            if(personaDTO == null)
                loadRowData();
            showRowData();
        } catch (Exception ex) { FA_CMD.printlnError(ex.toString());}
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRowIni)
            regAct = 1;
        if (e.getSource() == btnRowAnt && (regAct > 1))
            regAct--;
        if (e.getSource() == btnRowSig && (regAct < regMax))
            regAct++;
        if (e.getSource() == btnRowFin)
            regAct = regMax;
        try {
            personaDTO  = blFactory.getBy(regAct);
            showRowData(); 
        } catch (Exception ex) { FA_CMD.printlnError(ex.toString());}
    }
  

    /************************
    * FormDesing : pat_mic
    ************************/
    int tbAncho = 550, tbAlto = 150;  // tabla de datos
    private FA_Label 
            lblTitulo   = new FA_Label(" TABLA DE PERSONAS"),
            lblIdSexo   = new FA_Label(" Código de Persona: "),
            lblNombre   = new FA_Label(" Nombre: "),
            lblApellido = new FA_Label(" Apellido: "),
            lblFAdula   = new FA_Label(" FAdula: "),
            lblTotalReg = new FA_Label(" 0 de 0 ");
    private FA_TextBox 
            txtIdSexo   = new FA_TextBox(),
            txtNombre   = new FA_TextBox(),
            txtApellido = new FA_TextBox(),
            txtTipo     = new FA_TextBox(),
            txtSexo     = new FA_TextBox(),
            txtEtnia    = new FA_TextBox(),
            txtEstCivil = new FA_TextBox(),
            txtFAdula   = new FA_TextBox();
    private FA_Button 
            btnPageIni  = new FA_Button(" |< "),
            btnPageAnt  = new FA_Button(" << "),
            btnPageSig  = new FA_Button(" >> "),
            btnPageFin  = new FA_Button(" >| "),

            btnRowIni   = new FA_Button(" |< "),
            btnRowAnt   = new FA_Button(" << "),
            btnRowSig   = new FA_Button(" >> "),
            btnRowFin   = new FA_Button(" >| "),

            btnNuevo    = new FA_Button("Nuevo"),
            btnGuardar  = new FA_Button("Guardar"),
            btnCanFAlar = new FA_Button("CanFAlar"),
            btnEliminar = new FA_Button("Eliminar");
    private JPanel 
            pnlTabla    = new JPanel(),
            pnlBtnRow   = new JPanel(new FlowLayout()),
            pnlBtnPage  = new JPanel(new FlowLayout()),
            pnlBtnCRUD  = new JPanel(new FlowLayout());
    
    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        txtIdSexo.setEnabled(false);

        pnlBtnPage.add(btnPageIni);
        pnlBtnPage.add(btnPageAnt);
        pnlBtnPage.add(new FA_Label(" Page:( "));
        //pnlBtnPage.add(lblTotalReg); //cambiar
        pnlBtnPage.add(new FA_Label(" ) "));
        pnlBtnPage.add(btnPageSig);
        pnlBtnPage.add(btnPageFin);

        pnlBtnRow.add(btnRowIni);
        pnlBtnRow.add(btnRowAnt);
        pnlBtnRow.add(lblTotalReg);
        pnlBtnRow.add(btnRowSig);
        pnlBtnRow.add(btnRowFin);

        pnlBtnCRUD.add(btnNuevo);
        pnlBtnCRUD.add(btnGuardar);
        pnlBtnCRUD.add(btnCanFAlar);
        pnlBtnCRUD.add(btnEliminar);
        pnlBtnCRUD.setBorder(FA_AppStyle.createBorderRect());

        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(lblTitulo, gbc);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        add(new JLabel("■ Sección de datos: "), gbc);
        gbc.gridy = 1;
        gbc.gridx = 1;
        add(pnlBtnPage, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 3;
        gbc.ipady = tbAlto;
        gbc.ipadx = tbAncho;
        pnlTabla.add(new JLabel("Loading data..."));
        add(pnlTabla, gbc);

        gbc.ipady = 1;
        gbc.ipadx = 1;

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(2, 0, 0, 0);  // Ajusta el valor superior a 50
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(Box.createRigidArea(new Dimension(0, 0)), gbc);

        gbc.insets = new Insets(10, 0, 0, 0);  

        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        add(new JLabel("■ Sección de registro: "), gbc);
        gbc.gridy = 4;
        gbc.gridx = 1;
        add(pnlBtnRow, gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        add(lblIdSexo, gbc);
        gbc.gridy = 5;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER; // Indica que este componente ocupa toda la fila
        add(txtIdSexo, gbc);

        gbc.gridy = 6;
        gbc.gridx = 0;
        add(lblNombre, gbc);
        gbc.gridy = 6;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER; // Indica que este componente ocupa toda la fila
        add(txtNombre, gbc);

        gbc.gridy = 7;
        gbc.gridx = 0;
        add(lblApellido, gbc);
        gbc.gridy = 7;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER; // Indica que este componente ocupa toda la fila
        add(txtApellido, gbc);

        gbc.gridy = 8;
        gbc.gridx = 0;
        add(lblFAdula, gbc);
        gbc.gridy = 8;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER; // Indica que este componente ocupa toda la fila
        add(txtFAdula, gbc);

        // gbc.gridy = 7;
        // gbc.gridx = 1;
        // gbc.gridwidth = 2;
        // gbc.fill = GridBagConstraints.HORIZONTAL;
        // add(pnlBtnRow, gbc);

        gbc.gridy = 9;
        gbc.gridx = 0;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(30, 0, 0, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(pnlBtnCRUD, gbc);

    }
}
