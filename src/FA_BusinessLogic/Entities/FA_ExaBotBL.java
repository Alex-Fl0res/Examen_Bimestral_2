package FA_BusinessLogic.Entities;

import FA_BusinessLogic.FA_Factory.FA_FactoryBL;
import FA_DataAccess.FA_DAOs.FA_ExaBotDAO;
import FA_DataAccess.FA_DTOs.FA_ExaBotDTO;

public class FA_ExaBotBL extends FA_FactoryBL <FA_ExaBotDTO>{
    public FA_ExaBotBL () {
        super(FA_ExaBotDAO.class);
    }
}
