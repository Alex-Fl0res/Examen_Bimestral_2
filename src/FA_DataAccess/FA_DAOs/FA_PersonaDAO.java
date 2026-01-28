package FA_DataAccess.FA_DAOs;

import FA_DataAccess.FA_DTOs.FA_PersonaDTO;
import FA_DataAccess.FA_Helpers.DataHelperSQLiteDAO;
import FA_Infraestructure.FA_AppException;

public class FA_PersonaDAO extends DataHelperSQLiteDAO <FA_PersonaDTO>{
    public FA_PersonaDAO () throws FA_AppException {
        super(FA_PersonaDTO.class, "FA_Persona", "IdPersona");
    }
}
