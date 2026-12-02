package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.ItemCarrinho;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Recurso: /carrinho
 *
 * TODO:
 * - GET /carrinho
 * - DELETE /carrinho
 */
@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {
    // TODO: implementar o Servlet.
    private static final String ATRIBUTO_CARRINHO = "carrinho";

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<ItemCarrinho> itens = new ArrayList<>();
        HttpSession session = request.getSession(false);

        if (session != null) {
            Object atributo = session.getAttribute(ATRIBUTO_CARRINHO);

            if (atributo instanceof List<?>) {
                @SuppressWarnings("unchecked")
                List<ItemCarrinho> carrinho =
                    (List<ItemCarrinho>) atributo;

                itens = carrinho;
            }
        }

        int quantidadeTotal = 0;
        double valorTotal = 0.0;

        for (ItemCarrinho item : itens) {
            quantidadeTotal += item.getQuantidade();
            valorTotal += item.getSubtotal();
        }

        request.setAttribute("itensCarrinho", itens);
        request.setAttribute("quantidadeTotal", quantidadeTotal);
        request.setAttribute("valorTotal", valorTotal);

        request.getRequestDispatcher(
            "/WEB-INF/views/carrinho.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request,
                            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.removeAttribute(ATRIBUTO_CARRINHO);
        }

        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}

