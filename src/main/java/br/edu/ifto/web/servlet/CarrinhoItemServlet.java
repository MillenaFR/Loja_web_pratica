package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.ProdutoDAO; 

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
//import br.edu.ifto.web.dao.ProdutoMemoriaRepository;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Produto;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Recurso: /carrinho/itens
 *
 * TODO:
 * - POST /carrinho/itens
 * - DELETE /carrinho/itens?id={id}
 */
@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    // TODO: implementar o Servlet.
  private static final String ATRIBUTO_CARRINHO = "carrinho";
    private ProdutoDAO repository;

    @Override
    public void init() {
        repository = new ProdutoDAO();
    }

    @SuppressWarnings("unchecked")
    private List<ItemCarrinho> obterOuCriarCarrinho(HttpSession session) {
        List<ItemCarrinho> carrinho =
            (List<ItemCarrinho>) session.getAttribute(ATRIBUTO_CARRINHO);

        if (carrinho == null) {
            carrinho = new ArrayList<>();
            session.setAttribute(ATRIBUTO_CARRINHO, carrinho);
        }

        return carrinho;

    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

       HttpSession sessao = request.getSession(false);

        if (sessao == null || sessao.getAttribute("usuarioLogado") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String idParametro = request.getParameter("id");
        int id;

        try {
            id = Integer.parseInt(idParametro);
        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Informe um id de produto válido."
            );
            return;
        }

        Produto produto = repository.buscarPorId(id);

        if (produto == null) {
            response.sendError(
                HttpServletResponse.SC_NOT_FOUND,
                "Produto não encontrado."
            );
            return;
        }

        List<ItemCarrinho> carrinho =
            obterOuCriarCarrinho(request.getSession());

        for (ItemCarrinho item : carrinho) {
            if (item.getProduto().getId() == id) {
                item.incrementarQuantidade();
                response.sendRedirect(
                    request.getContextPath() + "/carrinho"
                );
                return;
            }
        }

        carrinho.add(new ItemCarrinho(produto, 1));

        response.sendRedirect(
            request.getContextPath() + "/carrinho"
        );
    }

    @Override
    protected void doDelete(HttpServletRequest request,
                            HttpServletResponse response)
            throws IOException {

        String idParametro = request.getParameter("id");

        if (idParametro == null) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Informe o id do produto."
            );
            return;
        }

        int id;

        try {
            id = Integer.parseInt(idParametro);
        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Id inválido."
            );
            return;
        }

        HttpSession session = request.getSession(false);

        if (session != null) {
            Object atributo = session.getAttribute(ATRIBUTO_CARRINHO);

            if (atributo instanceof List<?>) {
                @SuppressWarnings("unchecked")
                List<ItemCarrinho> carrinho =
                    (List<ItemCarrinho>) atributo;

                carrinho.removeIf(
                    item -> item.getProduto().getId() == id
                );
            }
        }

        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}

