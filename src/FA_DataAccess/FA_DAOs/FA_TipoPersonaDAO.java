package FA_DataAccess.FA_DAOs;

import FA_DataAccess.FA_DTOs.FA_TipoPersonaDTO;
import FA_DataAccess.FA_Helpers.DataHelperSQLiteDAO;
import FA_Infraestructure.FA_AppException;

public class FA_TipoPersonaDAO extends DataHelperSQLiteDAO <FA_TipoPersonaDTO>{
    public FA_TipoPersonaDAO () throws FA_AppException {
        super(FA_TipoPersonaDTO.class, "FA_TipoPersona", "IdTipoPersona");
    }
}

