package com.example.gestion.servlet;

import com.example.gestion.model.Employe;
import com.example.gestion.service.EmployeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/employes")
public class EmployeServlet extends HttpServlet {

    private final EmployeService employeService = new EmployeService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("/views/employes/form.jsp").forward(req, resp);
                    break;
                case "edit":
                    Long editId = Long.valueOf(req.getParameter("id"));
                    req.setAttribute("employe", employeService.getEmploye(editId));
                    req.getRequestDispatcher("/views/employes/form.jsp").forward(req, resp);
                    break;
                case "details":
                    Long detailsId = Long.valueOf(req.getParameter("id"));
                    req.setAttribute("employe", employeService.getEmploye(detailsId));
                    req.getRequestDispatcher("/views/employes/details.jsp").forward(req, resp);
                    break;
                case "delete":
                    Long deleteId = Long.valueOf(req.getParameter("id"));
                    employeService.deleteEmploye(deleteId);
                    req.getSession().setAttribute("success", "Employé supprimé avec succès");
                    resp.sendRedirect(req.getContextPath() + "/employes");
                    break;
                case "search":
                    String search = req.getParameter("search");
                    req.setAttribute("employes", employeService.searchEmployes(search));
                    req.setAttribute("search", search);
                    req.getRequestDispatcher("/views/employes/list.jsp").forward(req, resp);
                    break;
                default:
                    req.setAttribute("employes", employeService.getAllEmployes());
                    req.getRequestDispatcher("/views/employes/list.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("employes", employeService.getAllEmployes());
            req.getRequestDispatcher("/views/employes/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            if ("create".equals(action)) {
                Employe employe = new Employe(
                        req.getParameter("nom"),
                        req.getParameter("prenom"),
                        req.getParameter("poste")
                );
                employeService.createEmploye(employe);
                req.getSession().setAttribute("success", "Employé ajouté avec succès");
            } else if ("update".equals(action)) {
                Employe employe = new Employe(
                        req.getParameter("nom"),
                        req.getParameter("prenom"),
                        req.getParameter("poste")
                );
                employe.setCodeemp(Long.valueOf(req.getParameter("codeemp")));
                employeService.updateEmploye(employe);
                req.getSession().setAttribute("success", "Employé modifié avec succès");
            }
            resp.sendRedirect(req.getContextPath() + "/employes");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/views/employes/form.jsp").forward(req, resp);
        }
    }
}
