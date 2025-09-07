<%-- 
    Document   : index
    Created on : 26/01/2025, 16:28:32
    Author     : ricardo
--%>


<%@page import="com.javanunes.estoquestore.BancoDAO"%>
<%@page import="com.javanunes.estoquestore.HTMLView"%>
<%@page import="com.javanunes.estoquestore.LogonSecController"%>

<%@ page pageEncoding="UTF-8" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" %>



<%
 HTMLView hv = new  HTMLView();
 LogonSecController lsc = new LogonSecController();
%>  
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Logon no estoque</title>
        <meta name="author" content="Java Nunes Rosenberg" />	
        <meta name="description" content="Estoque" />		
        <meta name="keywords" content="papo,bate,chat,conversa,texto" />	
        <meta name="viewport" content="width=device-width, initial-scale=1" />
        <meta property="og:url" content="https://www.javanunes.com/Chat/" />
        <link rel="icon" href="imgs/chat.png" type="image/png">
        <link href="" rel="stylesheet">
        <link href="bootstrap/css/bootstrap.css" rel="stylesheet">
        <link href="bootstrap/css/javanunes_jeitinho.css" rel="stylesheet">
        <script src="bootstrap/js/bootstrap.js"></script>
        <script src="bootstrap/js/javanunes.js"></script>        
    </head>
    <body class="darkRun" >
        <%
            if(lsc.isLogado(request)){
               if(lsc.isTipoUsuario("deus", request)){ 
                 out.println(hv.getWinLogon("Logon", true));
               }
               else{
                 out.println(hv.getWinLogon("Logon", false)); 
                 out.println("<br><br><center>Só o super usuario pode criar um usuario</center>");
               }
            }
            if(lsc.isBancoUsuariosVirgem()){ 
               out.println(hv.getWinLogon("Logon", true));
            }
            
            
            else{
               out.println(hv.getWinLogon("Logon", false)); 
            }
        %>
    </body>
</html>
