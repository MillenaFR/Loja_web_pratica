<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR"/>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Produtos - Loja Web</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/index.jsp">Início</a>
            <a class="ativo" href="${pageContext.request.contextPath}/produtos">Produtos</a>
            <a href="${pageContext.request.contextPath}/carrinho">Carrinho</a>
        </nav>
    </div>
</header>

<main class="container secao">
    <h2>Produtos</h2>

    <div class="grade-produtos">
        <c:forEach var="produto" items="${produtos}">
            <article class="produto-card">
                <h3><c:out value="${produto.nome}"/></h3>
                <p class="produto-descricao">
                    <c:out value="${produto.descricao}"/>
                </p>

                <strong class="preco">
                    <fmt:formatNumber value="${produto.preco}"
                                      type="currency"
                                      currencyCode="BRL"/>
                </strong>

                <form action="${pageContext.request.contextPath}/carrinho/itens"
                      method="post">
                    <input type="hidden" name="id" value="${produto.id}">
                    <button class="btn btn-primario btn-bloco" type="submit">
                        Adicionar ao carrinho
                    </button>
                </form>
            </article>
        </c:forEach>
    </div>
</main>

<footer>
    <div class="container">Programação para Web I</div>
</footer>
</body>
</html>
