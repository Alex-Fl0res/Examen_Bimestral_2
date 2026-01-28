package FA_DataAccess.FA_DAOs;

import FA_DataAccess.FA_DTOs.FA_IABotDTO;
import FA_DataAccess.FA_Helpers.DataHelperSQLiteDAO;
import FA_Infraestructure.FA_AppException;

public class FA_IABotDAO extends DataHelperSQLiteDAO <FA_IABotDTO>{
    public FA_IABotDAO () throws FA_AppException {
        super(FA_IABotDTO.class, "FA_IABot", "IdIABot");
    }
}

    