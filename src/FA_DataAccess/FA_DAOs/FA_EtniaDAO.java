package FA_DataAccess.FA_DAOs;

import FA_DataAccess.FA_DTOs.FA_EtniaDTO;
import FA_DataAccess.FA_Helpers.DataHelperSQLiteDAO;
import FA_Infraestructure.FA_AppException;

public class FA_EtniaDAO extends DataHelperSQLiteDAO <FA_EtniaDTO>{
    public FA_EtniaDAO () throws FA_AppException {
        super(FA_EtniaDTO.class, "FA_Etnia", "IdEtnia");
    }
}

