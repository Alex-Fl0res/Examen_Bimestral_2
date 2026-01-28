package FA_BusinessLogic.Entities;

import FA_BusinessLogic.FA_Factory.FA_FactoryBL;
import FA_DataAccess.FA_DAOs.FA_TipoPersonaDAO;
import FA_DataAccess.FA_DTOs.FA_TipoPersonaDTO;

public class FA_TipoPersonaBL extends FA_FactoryBL <FA_TipoPersonaDTO>{
    public FA_TipoPersonaBL () {
        super(FA_TipoPersonaDAO.class);
    }
}
