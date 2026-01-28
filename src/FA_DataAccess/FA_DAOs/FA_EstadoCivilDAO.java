package FA_DataAccess.FA_DAOs;

import FA_DataAccess.FA_DTOs.FA_EstadoCivilDTO;
import FA_DataAccess.FA_Helpers.DataHelperSQLiteDAO;
import FA_Infraestructure.FA_AppException;

public class FA_EstadoCivilDAO extends DataHelperSQLiteDAO <FA_EstadoCivilDTO>{
    public FA_EstadoCivilDAO () throws FA_AppException {
        super(FA_EstadoCivilDTO.class, "FA_EstadoCivil", "IdEstadoCivil");
    }
}
