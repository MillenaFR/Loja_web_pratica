<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR"/>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Carrinho - Loja Web</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/index.jsp">Início</a>
            <a href="${pageContext.request.contextPath}/produtos">Produtos</a>
            <a class="ativo" href="${pageContext.request.contextPath}/carrinho">
                Carrinho (${quantidadeTotal})
            </a>
        </nav>
    </div>
</header>

<main class="container secao">
    <h2>Meu carrinho</h2>

    <c:choose>
        <c:when test="${empty itensCarrinho}">
            <p>Seu carrinho está vazio.</p>
        </c:when>

        <c:otherwise>
            <div class="carrinho-layout">
                <section class="carrinho-produtos">
                    <c:forEach var="item" items="${itensCarrinho}">
                        <article class="item-carrinho">
                            <div class="item-info">
                                <h3><c:out value="${item.produto.nome}"/></h3>
                                <span>
                                    <fmt:formatNumber value="${item.produto.preco}"
                                                      type="currency"
                                                      currencyCode="BRL"/>
                                </span>
                            </div>

                            <div class="quantidade">
                                <span>Quantidade</span>
                                <strong>${item.quantidade}</strong>
                            </div>

                            <div class="subtotal">
                                <span>Subtotal</span>
                                <strong>
                                    <fmt:formatNumber value="${item.subtotal}"
                                                      type="currency"
                                                      currencyCode="BRL"/>
                                </strong>
                            </div>

                            <button class="btn-remover"
                                    type="button"
                                    data-id="${item.produto.id}">
                                Remover
                            </button>
                        </article>
                    </c:forEach>
                </section>

                <aside class="resumo">
                    <h3>Resumo do pedido</h3>
                    <div class="resumo-linha">
                        <span>Itens</span>
                        <strong>${quantidadeTotal}</strong>
                    </div>
                    <div class="resumo-linha total">
                        <span>Total</span>
                        <strong>
                            <fmt:formatNumber value="${valorTotal}"
                                              type="currency"
                                              currencyCode="BRL"/>
                        </strong>
                    </div>

                    <a class="btn btn-secundario btn-bloco"
                       href="${pageContext.request.contextPath}/produtos">
                        Continuar comprando
                    </a>

                    <button id="limparCarrinho"
                            class="btn btn-perigo btn-bloco"
                            type="button">
                        Limpar carrinho
                    </button>
                </aside>
            </div>
        </c:otherwise>
    </c:choose>
</main>

<footer>
    <div class="container">Programação para Web I</div>
</footer>

<script>
const contexto = '${pageContext.request.contextPath}';

document.querySelectorAll('.btn-remover').forEach(function(botao) {
    botao.addEventListener('click', async function() {
        const resposta = await fetch(
            contexto + '/carrinho/itens?id=' + botao.dataset.id,
            { method: 'DELETE' }
        );

        if (resposta.ok) {
            window.location.reload();
        }
    });
});

const limpar = document.getElementById('limparCarrinho');

if (limpar) {
    limpar.addEventListener('click', async function() {
        const resposta = await fetch(
            contexto + '/carrinho',
            { method: 'DELETE' }
        );

        if (resposta.ok) {
            window.location.reload();
        }
    });
}
</script>
</body>
</html>
