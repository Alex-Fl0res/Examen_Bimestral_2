package FA_BusinessLogic.Entities;

import FA_BusinessLogic.FA_Factory.FA_FactoryBL;
import FA_DataAccess.FA_DAOs.FA_EstadoCivilDAO;
import FA_DataAccess.FA_DTOs.FA_EstadoCivilDTO;

public class FA_EstadoCivilBL extends FA_FactoryBL <FA_EstadoCivilDTO>{
    public FA_EstadoCivilBL () {
        super(FA_EstadoCivilDAO.class);
    }
}

