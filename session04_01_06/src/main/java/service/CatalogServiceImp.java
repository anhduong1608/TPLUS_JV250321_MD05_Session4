package service;

import model.entity.Catalog;
import repo.CatalogImp;

import java.sql.SQLException;
import java.util.List;

public class CatalogServiceImp implements CatalogServiceDao {
    private final CatalogImp catalogImp;

    public CatalogServiceImp() {
        catalogImp = new CatalogImp();
    }

    @Override
    public List<Catalog> getCatalogs() {
        return catalogImp.getCatalogs();
    }

    @Override
    public boolean addCatalog(Catalog catalog) {
        return catalogImp.createCatalog(catalog);
    }

    @Override
    public Catalog getCatalog(int id) {
        return catalogImp.getCatalog(id);
    }

    @Override
    public boolean updateCatalog(Catalog catalog) {
        return catalogImp.updateCatalog(catalog);
    }

    @Override
    public boolean deleteCatalog(int id) {
        return catalogImp.deleteCatalog(id);
    }

    @Override
    public boolean isNotHaveProduct(int catalogId) {
        return catalogImp.isNotHaveProduct(catalogId);
    }

    @Override
    public boolean updateUnactiveCatalog(int catalogId) {
        return catalogImp.updateUnactiveCatalog(catalogId);
    }
}
