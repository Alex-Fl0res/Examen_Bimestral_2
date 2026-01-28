package FA_DataAccess.FA_DAOs;

import FA_DataAccess.FA_DTOs.FA_SexoDTO;
import FA_DataAccess.FA_Helpers.DataHelperSQLiteDAO;
import FA_Infraestructure.FA_AppException;

public class FA_SexoDAO extends DataHelperSQLiteDAO <FA_SexoDTO>{
    public FA_SexoDAO () throws FA_AppException {
        super(FA_SexoDTO.class, "FA_Sexo", "IdSexo");
    }
}

