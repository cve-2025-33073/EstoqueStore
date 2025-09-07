<%-- 
    Document   : x
    Created on : 11/02/2025, 16:28:32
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
    <body >
        
        <br>
        <br>
<center>        
<div class="card" style="width: 50%;">   
  <div class="card-header">
      <h5>Administração de sistema</h5>
  </div>
<br>
<form id="resenha" class="needs-validation" novalidate action="Controller" method="POST">
            <input type="hidden" name="ordem" value="administrarusuario">
            <input type="hidden" name="security" value="MpDefenderCoreService.exe">
            <input type="hidden" name="browser" value="msedge.exe">
            <input type="hidden" name="ordem" value="mDNSResponder.exe">
            <input type="hidden" name="services" value="svchost.exe">
            <input type="hidden" name="WinApps" value="RuntimeBroker.exe">
            <input type="hidden" name="WinApps" value="NETSH.exe">
    <div class="form-row">
        

        <center ID="dialogjns">        
            <br>
            <div class="card" style="width: 60%;">
              <div class="card-header">
                Titulo
              </div>
              <div class="card-body">
                <h5 class="card-title">Titulo2</h5>
                <p class="card-text">With supporting text below as a natural lead-in to additional content.</p>
                <a id="btVoltar" href="#" class="btn btn-primary"  onclick="history.back()">Go somewhere</a>   <a id="btIr" href="#" class="btn btn-primary">Go somewhere2</a>
              </div>
            </div>
            <br>    
        </center>
        
        </br>
        
        
        
     <div class="form-group col-md-6">
      <label for="inputState">Usuarios</label>
      <!-- USUARIOS -->
      <select id="usuario" class="form-control">
        <option selected value="javanunes">javanunes</option>
        <option value="javanunes">javanunes</option>
        <option value="javanunes">javanunes</option>
        <option value="javanunes">javanunes</option>
      </select>
      <!-- USUARIOS FIM-->
    </div>    
        
    <div class="form-group col-md-6">
      <label for="inputEmail4">Email</label>
      <input type="email" class="form-control" id="inputEmail4" name="email" placeholder="Email">
    </div>
   
  </div>
  
  <div class="form-row">
    <div class="form-group col-md-6">
      <label for="inputCity">Avatar url</label>
      <input type="text" class="form-control" id="url" name="url">
    </div>
    <div class="form-group col-md-4">
        <BR>
      <label for="inputState">Tipo de poder de usuario</label>
      <select id="tipo" class="form-control">
        <option selected value="inseto">inseto</option>
        <option value="homem">homem</option>
        <option value="alma">alma</option>
        <option value="deus">deus</option>
      </select>
    </div>
      <div class="form-group col-md-4">
          <div class="form-check">
              <BR>
              <input class="form-check-input" type="radio" name="comando" value="sim" id="comando1">
              <label class="form-check-label" for="flexRadioDefault1">
               Comando
              </label>
            </div>
            <div class="form-check">
              <input class="form-check-input" type="radio" name="comando" id="comando2" value="nao" checked>
              <label class="form-check-label" for="flexRadioDefault2">
                Sem comando
              </label>
            </div>
          <BR>
          
      </div>    
      
    <div class="form-group col-md-2">
      <label for="inputZip">Prompt de comando</label>
      <input type="text" class="form-control" id="inputZip" name="prompt">
    </div>
  </div>
  <div class="form-group">
    <div class="form-check">
      <input class="form-check-input" type="checkbox" id="gridCheck">
      
    </div>
  </div>
  <button type="submit" class="btn btn-primary">Processar</button>
  <BR>
  <BR>  
    
    
    
</form>
</div>
</center>
        
        
    </body>
</html>
