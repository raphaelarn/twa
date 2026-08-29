package com.example.gestion.servlet;

import com.example.gestion.service.AffecterService;
import com.example.gestion.service.EmployeService;
import com.example.gestion.service.LieuService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/affectations")
public class AffecterServlet extends HttpServlet {

    private final AffecterService affecterService = new AffecterService();
    private final EmployeService employeService = new EmployeService();
    private final LieuService lieuService = new LieuService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.setAttribute("employes", employeService.getAllEmployes());
                    req.setAttribute("lieux", lieuService.getAllLieux());
                    req.getRequestDispatcher("/views/affectations/form.jsp").forward(req, resp);
                    break;
                case "delete":
                    affecterService.deleteAffectation(
                            Long.valueOf(req.getParameter("codeemp")),
                            Long.valueOf(req.getParameter("codelieu")),
                            LocalDate.parse(req.getParameter("date"))
                    );
                    req.getSession().setAttribute("success", "Affectation supprimée avec succès");
                    resp.sendRedirect(req.getContextPath() + "/affectations");
                    break;
                default:
                    req.setAttribute("affectations", affecterService.getAllAffectations());
                    req.getRequestDispatcher("/views/affectations/list.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("affectations", affecterService.getAllAffectations());
            req.getRequestDispatcher("/views/affectations/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            Long codeemp = Long.valueOf(req.getParameter("codeemp"));
            Long codelieu = Long.valueOf(req.getParameter("codelieu"));
            LocalDate date = LocalDate.parse(req.getParameter("date"));

            affecterService.createAffectation(codeemp, codelieu, date);
            req.getSession().setAttribute("success", "Affectation créée avec succès");
            resp.sendRedirect(req.getContextPath() + "/affectations");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("employes", employeService.getAllEmployes());
            req.setAttribute("lieux", lieuService.getAllLieux());
            req.getRequestDispatcher("/views/affectations/form.jsp").forward(req, resp);
        }
    }
}
