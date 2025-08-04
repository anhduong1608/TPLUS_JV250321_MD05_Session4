package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.entity.Catalog;
import service.CatalogServiceImp;

import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = "/CatalogController")
public class CatalogController extends HttpServlet {
    private final CatalogServiceImp catalogServiceImp;

    public CatalogController() {
        catalogServiceImp = new CatalogServiceImp();

    }

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws jakarta.servlet.ServletException, IOException {

        String action = req.getParameter("action");
        if (action.equals("display")) {
            displayCatalogs(req, resp);
        } else if (action.equals("homeUpdate")) {
            int id = Integer.parseInt(req.getParameter("id"));
            Catalog catalog = catalogServiceImp.getCatalog(id);
            req.setAttribute("catalog", catalog);
            req.getRequestDispatcher("view/update.jsp").forward(req, resp);

        } else if (action.equals("deleteCatalog")) {
            int id = Integer.parseInt(req.getParameter("id"));
            if (catalogServiceImp.isNotHaveProduct(id)) {
                catalogServiceImp.deleteCatalog(id);
                displayCatalogs(req, resp);
            } else {
                boolean update = catalogServiceImp.updateUnactiveCatalog(id);
                if (update) {
                    displayCatalogs(req, resp);
                } else {
                    req.getRequestDispatcher("view/error.jsp").forward(req, resp);
                }
            }
        }
    }

    @Override
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws jakarta.servlet.ServletException, IOException {
        String action = req.getParameter("action");
        if (action.equals("addCatalog")) {
            Catalog catalog = new Catalog();
            catalog.setName(req.getParameter("name"));
            catalog.setDescription(req.getParameter("description"));
            boolean isAdd = catalogServiceImp.addCatalog(catalog);
            if (isAdd) {
                displayCatalogs(req, resp);
            } else {
                req.getRequestDispatcher("view/error.jsp").forward(req, resp);
            }

        } else if (action.equals("update")) {
            Catalog catalog = new Catalog();
            catalog.setId(Integer.parseInt(req.getParameter("id")));
            catalog.setName(req.getParameter("name"));
            catalog.setDescription(req.getParameter("description"));
            catalog.setStatus(Boolean.valueOf(req.getParameter("status")));
            boolean result = catalogServiceImp.updateCatalog(catalog);
            if (result) {
                displayCatalogs(req, resp);
            } else {
                req.getRequestDispatcher("view/error.jsp").forward(req, resp);
            }
        }
    }

    public void displayCatalogs(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Catalog> catalogs = catalogServiceImp.getCatalogs();
        request.setAttribute("catalogs", catalogs);
        request.getRequestDispatcher("view/all.jsp").forward(request, response);
    }

}
