package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.ProdutoDAO;
//import br.edu.ifto.web.dao.ProdutoMemoriaRepository;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Recurso: /produtos
 *
 * TODO: implemente GET /produtos.
 */
@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {
    // TODO: implementar o Servlet.
  private ProdutoDAO repository;

    @Override
    public void init() {
        repository = new ProdutoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.setAttribute("produtos", repository.listarTodos());

        request.getRequestDispatcher(
            "/WEB-INF/views/produtos.jsp"
        ).forward(request, response);
    }
}

