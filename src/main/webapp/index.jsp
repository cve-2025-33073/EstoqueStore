<%-- 
    Document   : index
    Created on : 06/02/2025, 19:33:15
    Author     : ricardo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.javanunes.estoquestore.HTMLView"%>
<%@page import="com.javanunes.estoquestore.LogonSecController"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Start Page</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="" rel="stylesheet">
        <link href="bootstrap/css/bootstrap.css" rel="stylesheet">
        <script src="bootstrap/js/javanunes.js"></script>
        <script src="bootstrap/js/bootstrap.js"></script>
     
    </head>
    <body>
        
        <%
             
            String ordem = "x";          
            String parametro1 = "";
            String parametro2 = "";
            String parametro3 = "";
            String buffer = "";
            
            ordem = request.getParameter("ordem");          
            parametro1 = request.getParameter("fbid");
            parametro2 = request.getParameter("hoisted_section_header_type");
            parametro3 = request.getParameter("pending_posts");
             
            HTMLView html = new HTMLView();
            LogonSecController lsc = new LogonSecController();
            
           if(ordem == null){
               ordem = "nenhuma";
           }
           
           if(lsc.isLogado(request)){
        %>    
        
        <header>
            <%
              out.println(html.getMenuSuperiorEstoque("Home",request));
            %>    
            
            
            
                
                
    
         
            
              
         
          </header>
        
        <main>
            
            <%
              if(ordem.equals("mudarsenha")){
                  out.println(html.getTelaTrocaSenha());
              }
              if(ordem.equals("formularioatualizar")){
                  out.println(html.getAbasParaControlePesquisaFormulario("Pesquisa", "Cadastra", "Limpo") );
                  out.println(html.getControlePesquisaFormularioInserir("Procurar por", "Termo", "Pesquisar...", "Atualizar", parametro1, false, request));
              }
              else if(!ordem.equals("mudarsenha") && !ordem.equals("mostraradministrar")){
                  out.println(html.getAbasParaControlePesquisaFormulario("Pesquisa", "Cadastra", "Limpo") );
                  out.println(html.getControlePesquisaFormularioInserir("Procurar por", "Termo", "Pesquisar", "Salvar", parametro1, true, request));
              }
              if(ordem.equals("listarprodutomatricula")){
                System.out.println("index.jsp tentando exibir tabela:");
                out.println(html.getTabelaResultadosPor("matricula",parametro1));
              }
              if(ordem.equals("listarprodutopatrimonio")){
                System.out.println("index.jsp tentando exibir tabela:");
                out.println(html.getTabelaResultadosPor("patrimonio",parametro1));
              } 
              
              if(ordem.equals("mostrarhistoricodepatrimonio")){
                System.out.println("index.jsp tentando exibir historico:");
                buffer = html.getHistoricoPorPatrimonio(parametro1);
                out.println(html.getDialogBoxParaLogs("patrimonio "+parametro1, "ocorrencias registradas ", buffer));
              }  
              
              if(ordem.equals("listarprodutonome")){
                System.out.println("index.jsp tentando exibir tabela:");
                out.println(html.getTabelaResultadosPor("nome",parametro1));
              }            
              if(ordem.equals("mostraradministrar")){
                System.out.println("Administrar uusuarios:");
                if(lsc.isTipoUsuario("deus", request)){
                  out.println(html.getPainelControleUsuarios());
                }  
              }            
                
            %>    
            
            
            
           
            
        </main>
         
        <!--MenuSuperiorfim -->
      
        <%

          if(ordem.equals("avise")){
          %>
          <script>
              javaNunesAvisos("<%=parametro3%>");
          </script>
              
          <%    
          }

         
        %>    
        
        
        
        <footer>
            
        </footer>
        <%
            }
            else{
              response.sendRedirect("logon.jsp");
            }
        %>    
    </body>
</html>
