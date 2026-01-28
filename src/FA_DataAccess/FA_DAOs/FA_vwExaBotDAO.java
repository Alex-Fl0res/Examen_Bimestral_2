package FA_DataAccess.FA_DAOs;

import FA_DataAccess.FA_DTOs.FA_vwExaBotDTO;
import FA_DataAccess.FA_Helpers.DataHelperSQLiteDAO;
import FA_Infraestructure.FA_AppException;

public class FA_vwExaBotDAO extends DataHelperSQLiteDAO <FA_vwExaBotDTO>{
    public FA_vwExaBotDAO () throws FA_AppException {
        super(FA_vwExaBotDTO.class, "FA_vwExaBot", "IdExaBot");
    }
}

