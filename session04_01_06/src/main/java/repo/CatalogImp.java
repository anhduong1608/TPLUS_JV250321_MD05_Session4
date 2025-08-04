package repo;

import model.entity.Catalog;
import service.CatalogServiceDao;
import util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CatalogImp implements CatalogDao {


    @Override
    public List<Catalog> getCatalogs() {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Catalog> catalogs = new ArrayList<>();
        ResultSet rs = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{CALL catagory_management.find_all_catalog()}");
            rs = stmt.executeQuery();
            while (rs.next()) {
                Catalog catalog = new Catalog();
                catalog.setId(rs.getInt("id"));
                catalog.setName(rs.getString("cate_name"));
                catalog.setDescription(rs.getString("description"));
                catalog.setStatus(rs.getBoolean("status"));
                catalogs.add(catalog);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return catalogs;
    }

    @Override
    public boolean createCatalog(Catalog catalog) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{CALL catagory_management.add_catalog(?,?)}");
            stmt.setString(1, catalog.getName());
            stmt.setString(2, catalog.getDescription());
            int affected = stmt.executeUpdate();
            if (affected > 0) {
                return true;
            } else
                return false;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return false;
    }

    @Override
    public Catalog getCatalog(int id) {
        Connection conn = null;
        CallableStatement stmt = null;
        Catalog catalog = new Catalog();
        ResultSet rs = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{CALL catagory_management.find_by_id(?)}");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                catalog.setId(rs.getInt("id"));
                catalog.setName(rs.getString("cate_name"));
                catalog.setDescription(rs.getString("description"));
                catalog.setStatus(rs.getBoolean("status"));
            }
            return catalog;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return null;
    }

    @Override
    public boolean updateCatalog(Catalog catalog) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{CALL catagory_management.update_catalog(?,?,?,?)}");
            stmt.setInt(1, catalog.getId());
            stmt.setString(2, catalog.getName());
            stmt.setString(3, catalog.getDescription());
            stmt.setBoolean(4, catalog.getStatus());
            int affected = stmt.executeUpdate();
            if (affected > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return false;
    }

    @Override
    public boolean deleteCatalog(int id) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{CALL catagory_management.delete_catalog(?)}");
            stmt.setInt(1, id);
            int affected = stmt.executeUpdate();
            if (affected > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return false;
    }

    @Override
    public boolean isNotHaveProduct(int categoryId) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{CALL catagory_management.is_not_product(?,?)}");
            stmt.setInt(1, categoryId);
            stmt.registerOutParameter(2, java.sql.Types.INTEGER);
            stmt.execute();
            int value = stmt.getInt(2);
            if (value == 0) {
                return true;
            }
            return false;


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return false;
    }

    @Override
    public boolean updateUnactiveCatalog(int idCatalog) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{CALL catagory_management.update_unactive(?)}");
            stmt.setInt(1, idCatalog);
            int affected = stmt.executeUpdate();
            if (affected > 0) {
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return false;
    }

}
