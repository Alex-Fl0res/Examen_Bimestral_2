package FA_BusinessLogic.Entities;

import FA_BusinessLogic.FA_Factory.FA_FactoryBL;
import FA_DataAccess.FA_DAOs.FA_PersonaDAO;
import FA_DataAccess.FA_DTOs.FA_PersonaDTO;

public class FA_PersonaBL extends FA_FactoryBL <FA_PersonaDTO>{
    public FA_PersonaBL () {
        super(FA_PersonaDAO.class);
    }
}
