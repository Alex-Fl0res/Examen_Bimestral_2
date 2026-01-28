package FA_DataAccess.FA_DAOs;

import FA_DataAccess.FA_DTOs.FA_ExaBotDTO;
import FA_DataAccess.FA_Helpers.DataHelperSQLiteDAO;
import FA_Infraestructure.FA_AppException;

public class FA_ExaBotDAO extends DataHelperSQLiteDAO <FA_ExaBotDTO>{
    public FA_ExaBotDAO () throws FA_AppException {
        super(FA_ExaBotDTO.class, "FA_ExaBot", "IdExaBot");
    }
}

