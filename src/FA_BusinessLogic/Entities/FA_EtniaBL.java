package FA_BusinessLogic.Entities;

import FA_BusinessLogic.FA_Factory.FA_FactoryBL;
import FA_DataAccess.FA_DAOs.FA_EtniaDAO;
import FA_DataAccess.FA_DTOs.FA_EtniaDTO;

public class FA_EtniaBL extends FA_FactoryBL <FA_EtniaDTO>{
    public FA_EtniaBL () {
        super(FA_EtniaDAO.class);
    }
}