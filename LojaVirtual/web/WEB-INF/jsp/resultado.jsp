<%-- 
    Document   : resultado
    Created on : 20 de abr. de 2026, 16:20:39
    Author     : RAMAI
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Resultado</title>
</head>
<body>

<h2>Resultado da Busca</h2>

<%
    Object produto = request.getAttribute("produto");
    if (produto != null) {
%>
    ID: ${produto.id} <br>
    Nome: ${produto.nome} <br>
    Descrição: ${produto.descricao} <br>
    Preço: ${produto.preco} <br>
<%
    } else {
%>
    <p>${mensagem}</p>
<%
    }
%>

<br>
<a href="index.htm">Voltar</a>

</body>
</html>
