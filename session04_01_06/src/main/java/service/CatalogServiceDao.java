package service;

import model.entity.Catalog;

import java.sql.SQLException;
import java.util.List;

public interface CatalogServiceDao {
    List<Catalog> getCatalogs();
    boolean addCatalog(Catalog catalog) ;
    Catalog getCatalog(int id) ;
    boolean updateCatalog(Catalog catalog) ;
    boolean deleteCatalog(int id) ;
    boolean isNotHaveProduct(int catalogId) ;
    boolean updateUnactiveCatalog(int catalogId) ;
}
