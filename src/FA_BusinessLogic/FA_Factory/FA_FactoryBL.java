//  © 2K26 ❱──💀──❰ pat_mic ? code is life : life is code
package FA_BusinessLogic.FA_Factory;

import java.util.List;

import FA_DataAccess.FA_Interfaces.IDAO;
import FA_Infraestructure.FA_AppException;

public class FA_FactoryBL<T>  {
    private final IDAO<T> oDAO;

    public FA_FactoryBL (Class<? extends IDAO<T>> classDAO) {
        try {
            this.oDAO = classDAO.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            FA_AppException er = new FA_AppException("Error al instanciar classDAO<T>", e, getClass(), "FactoryBL(<T>)");
            throw new RuntimeException(er);
        }
    }

    // Constructor que usa un Supplier para crear la instancia de T
    // public FactoryBL(Supplier<IDAO<T>> supplier) {
    //     this.oDAO = supplier.get(); 
    // }
 
    public List<T> getAll() throws FA_AppException {
         return oDAO.readAll();
    }

    public T getBy(Integer id) throws FA_AppException {
        return oDAO.readBy(id);
    }

    public boolean add(T oT) throws FA_AppException {
        return oDAO.create(oT);
    }

    public boolean upd(T oT) throws FA_AppException {
        return oDAO.update(oT);
    }

    public boolean del(Integer id) throws FA_AppException {
        return oDAO.delete(id);
    }

    public Integer getMaxReg(String cellName) throws FA_AppException{
        return oDAO.getMaxReg(cellName);
    }

    public Integer getMinReg(String cellName) throws FA_AppException{
        return oDAO.getMinReg(cellName);
    }

    public Integer getCountReg() throws Exception{
        return oDAO.getCountReg();
    }
}

