package br.edu.ifto.web.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import br.edu.ifto.web.dao.UsuarioDAO;
//import br.edu.ifto.web.dao.UsuarioMemoriaRepository;
import br.edu.ifto.web.model.Usuario;

@WebServlet("/login")
public class UsuarioServlet extends HttpServlet {
     private UsuarioDAO repository; 

    @Override
    public void init() {
        repository = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

       request.getRequestDispatcher(
            "/WEB-INF/views/login.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        Usuario usuario = repository.autenticar(email, senha);

        if (usuario == null) {
            request.setAttribute("erro", "E-mail ou senha inválida.");

            request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp"
            ).forward(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("usuarioLogado", usuario);

        response.sendRedirect(request.getContextPath() + "/");
    }
}
