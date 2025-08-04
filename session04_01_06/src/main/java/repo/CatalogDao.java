package repo;

import model.entity.Catalog;

import java.sql.SQLException;
import java.util.List;

public interface CatalogDao {
    List<Catalog> getCatalogs();
    boolean createCatalog(Catalog catalog);
    Catalog getCatalog(int id);
    boolean updateCatalog(Catalog catalog);
    boolean deleteCatalog(int id);
    boolean isNotHaveProduct(int id);
    boolean updateUnactiveCatalog(int idCatalog);
}
