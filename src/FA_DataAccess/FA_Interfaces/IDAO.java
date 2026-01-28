package FA_DataAccess.FA_Interfaces;
import FA_Infraestructure.FA_AppException;
import java.util.List;


public interface IDAO<T> {
    List<T> readAll()            throws FA_AppException;
    T       readBy (Integer id)  throws FA_AppException;
    boolean create (T entity)    throws FA_AppException;
    boolean update (T entity)    throws FA_AppException;
    boolean delete (Integer id)  throws FA_AppException;
    Integer getCountReg()        throws FA_AppException;
    Integer getMinReg(String tableColName) throws FA_AppException;
    Integer getMaxReg(String tableColName) throws FA_AppException;
}
