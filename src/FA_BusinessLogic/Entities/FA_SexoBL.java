package FA_BusinessLogic.Entities;

import FA_BusinessLogic.FA_Factory.FA_FactoryBL;
import FA_DataAccess.FA_DAOs.FA_SexoDAO;
import FA_DataAccess.FA_DTOs.FA_SexoDTO;

public class FA_SexoBL extends FA_FactoryBL <FA_SexoDTO>{
    public FA_SexoBL () {
        super(FA_SexoDAO.class);
    }
}
