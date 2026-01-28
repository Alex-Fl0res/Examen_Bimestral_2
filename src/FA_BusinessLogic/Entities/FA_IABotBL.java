package FA_BusinessLogic.Entities;

import FA_BusinessLogic.FA_Factory.FA_FactoryBL;
import FA_DataAccess.FA_DAOs.FA_IABotDAO;
import FA_DataAccess.FA_DTOs.FA_IABotDTO;

public class FA_IABotBL extends FA_FactoryBL <FA_IABotDTO>{
    public FA_IABotBL () {
        super(FA_IABotDAO.class);
    }
}
