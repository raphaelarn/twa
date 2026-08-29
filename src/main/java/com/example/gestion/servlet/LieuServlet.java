package com.example.gestion.servlet;

import com.example.gestion.model.Lieu;
import com.example.gestion.service.LieuService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/lieux")
public class LieuServlet extends HttpServlet {

    private final LieuService lieuService = new LieuService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("/views/lieux/form.jsp").forward(req, resp);
                    break;
                case "edit":
                    Long editId = Long.valueOf(req.getParameter("id"));
                    req.setAttribute("lieu", lieuService.getLieu(editId));
                    req.getRequestDispatcher("/views/lieux/form.jsp").forward(req, resp);
                    break;
                case "delete":
                    Long deleteId = Long.valueOf(req.getParameter("id"));
                    lieuService.deleteLieu(deleteId);
                    req.getSession().setAttribute("success", "Lieu supprimé avec succès");
                    resp.sendRedirect(req.getContextPath() + "/lieux");
                    break;
                default:
                    req.setAttribute("lieux", lieuService.getAllLieux());
                    req.getRequestDispatcher("/views/lieux/list.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("lieux", lieuService.getAllLieux());
            req.getRequestDispatcher("/views/lieux/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            if ("create".equals(action)) {
                Lieu lieu = new Lieu(req.getParameter("designation"), req.getParameter("province"));
                lieuService.createLieu(lieu);
                req.getSession().setAttribute("success", "Lieu ajouté avec succès");
            } else if ("update".equals(action)) {
                Lieu lieu = new Lieu(req.getParameter("designation"), req.getParameter("province"));
                lieu.setCodelieu(Long.valueOf(req.getParameter("codelieu")));
                lieuService.updateLieu(lieu);
                req.getSession().setAttribute("success", "Lieu modifié avec succès");
            }
            resp.sendRedirect(req.getContextPath() + "/lieux");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/views/lieux/form.jsp").forward(req, resp);
        }
    }
}
