/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import com.javanunes.estoquestore.BancoDAO;
import com.javanunes.estoquestore.HTMLView;
import com.javanunes.estoquestore.LogonSecController;
import com.javanunes.estoquestore.View;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author ricardo
 */
@WebServlet(urlPatterns = {"/Controller"})
public class Controller extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            
            BancoDAO db = new BancoDAO();
            LogonSecController lsc = new LogonSecController();
            View v = new View();
            HTMLView hv = new HTMLView();
            
            String usuarioLogado = "";
            String procurarPor = "";
            String ordem = request.getParameter("ordem");
            String patrimonio  = request.getParameter("patrimonio");
            procurarPor = request.getParameter("procurarpor");
            String coisa  = request.getParameter("coisa");
            String solicitante  = request.getParameter("solicitante");
            String usuario  = request.getParameter("usuario");
            String tipo  = request.getParameter("tipo");
            String prompt  = request.getParameter("prompt");
            String comando  = request.getParameter("comando");
            String senha  = request.getParameter("senha");
            String senhaVelha  = request.getParameter("senhavelha");
            String senhaNova  = request.getParameter("senhanova");
            String senhaNovaRepete  = request.getParameter("senhanovarepete");
            String matricula  = request.getParameter("matricula");
            int centroCusto = 0;
            
            try{
                centroCusto  = Integer.valueOf(request.getParameter("centro"));
            }
            catch(Exception e){
                System.out.println("Houve problema em obter o campo centro de custo pois "+e);
                centroCusto = 0000;
            }
            
            String andar  = request.getParameter("andar");
            String sala  = request.getParameter("sala");
            String setor = request.getParameter("setor");
            String estadoEquipamento  = request.getParameter("estadoequipamento");
            String obs = request.getParameter("obs");
            String vaiPara = request.getParameter("vaipara");
            String data  = request.getParameter("data");
            String motivo  = request.getParameter("motivo");
            String localidade  = request.getParameter("localidade");
            String it = request.getParameter("it");
            String aprovador = "";
            
            
            int id = 0;
            
            usuarioLogado = lsc.getUsuarioLogado(request);
            
            
            System.out.println("========================================CHEGOU NO CONSOLE=======================================>"+ordem);
            
            
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Sistema de estoque </title>");            
            out.println("</head>");
            out.println("<body>");
             // " Pra fazer " +ordem + " o(a) "+coisa+" pedido para "+ usuario "</h2>"
            out.println("<h3>C:\\Windows\\System32> rundll32.exe /requestname " + request.getContextPath() +  " /setorder "+ ordem + " /useraccount "+usuario + " /think " + coisa + "</h3>\n");
            
            
            out.println("</body>");
            out.println("</html>");
           
            
            
            switch (ordem) {
                  case "logon":
                      if(lsc.isLoginSenhaCorretos(usuario, senha)){
                         String identificador =""; 
                         lsc.setCookieLogin(response, usuario);
                         identificador = lsc.getIdentificadorCompletoPorLogin(usuario);
                         senha = lsc.getMD5(senha);
                         lsc.setCookieDumpUsuario(response, identificador, senha);
                         response.sendRedirect("index.jsp");
                      }
                      else{
                          response.sendRedirect("logon.jsp"); 
                      }
                      break;
                  case "logout":
                      lsc.logout(response, request);
                      break;
                  case "mudarsenha":
                      if(lsc.isLogado(request)){
                            if(senhaNova.equals(senhaNovaRepete)){
                                if(lsc.setNovaSenha(senhaVelha, senhaNova, request)){
                                   response.sendRedirect("logon.jsp"); 
                                }
                                else{
                                   response.sendRedirect("index.jsp?uo=AQMkADAwATM0MDAAMS04OABhZC0wOWFjLTAwAi0wMAoARgAAAx%2F0LnoAYB1NulRoaA&ordem=mudarsenha&autenticator=0101020010100000101001010H"); 
                                }
                            }
                            else{
                               response.sendRedirect("index.jsp?uo=AQMkADAwATM0MDAAMS04OABhZC0wOWFjLTAwAi0wMAoARgAAAx%2F0LnoAYB1NulRoaA&ordem=mudarsenha&autenticator=0101020010100000101001010H"); 
                            }
                      }
                      else{
                         out.println(hv.getDialogBoxPermissaoNegada()); 
                      }
                      break;
                  case "administrarusuario":    
                      if(lsc.isLogado(request)){
                        if(lsc.isTipoUsuario("deus", request)){
                            lsc.setTipoUsuario(tipo, usuario);
                            response.sendRedirect("index.jsp"); 
                        }
                        else{
                           out.println(hv.getDialogBoxPermissaoNegada()); 
                        }
                      }
                      else{
                        out.println(hv.getDialogBoxPermissaoNegada());
                      }
                      break;
                  case "criarusuario":
                      if(lsc.isLogado(request)){
                          if(lsc.isTipoUsuario("deus", request)){
                           lsc.setNovoUsuario(usuario, senha, "jo@gloo.com", request);
                           response.sendRedirect("index.jsp?pb.100044611951457.-2207520000/1656706724370594=332&type=3&ordem=mostraradministrar&campaign=netpro_rt_geral&utm_source=fac=jns");
                          }
                      }
                      if(lsc.isBancoUsuariosVirgem()){
                          lsc.setNovoUsuario(usuario, senha, "jo@gloo.com", request);
                          response.sendRedirect("logon.jsp"); 
                      }
                      break;
                  case "iniciar":  
                      db.iniciar();
                      response.sendRedirect("index.jsp");
                      break;
                  case "sair":
                      System.out.println("Fevereiro");
                      break;
                  case "pesquisar":
                          if(lsc.isLogado(request)){
                               if(procurarPor.equals("matricula")){
                                 response.sendRedirect("index.jsp?ordem=listarprodutomatricula&fbid="+coisa);
                               } 
                               if(procurarPor.equals("patrimonio")){
                                 response.sendRedirect("index.jsp?ordem=listarprodutopatrimonio&fbid="+coisa);
                               }
                               if(procurarPor.equals("nome")){
                                 response.sendRedirect("index.jsp?ordem=listarprodutonome&fbid="+coisa);
                               }
                          }
                          else{
                             out.println(hv.getDialogBoxPermissaoNegada());
                          }
                       break;             
                  case "salvar": 
                       if(lsc.isLogado(request)){ 
                             out.println("<BR>Salvando<BR>");
                             db.iniciar();
                             if(lsc.getIdPatrimonio(patrimonio)>0){
                                 System.out.println("O item com o patrimonio "+patrimonio+ " já existe e não será cadastrado novamente!");
                                 response.sendRedirect("index.jsp?ordem=avise&id=100065627108330&comment_id=Y29tbWVudDoyMTYxMDgxNzUzOTQzMzc5XzQ4NzM5NzIxOTI2NTQzMDg%3D&pending_posts=O patrimonio que voce esta tentando cadastrar ja existe, nao posso cadastralo de novo&cdProcessoMaster=0G000AV6N0000&cdForo=16&baseIndice=INDDS&nmAlias=PG5JM&tpOrigem=2");
                                 break;
                             }
                             aprovador = lsc.getCookieLogin(request);
                             if(lsc.isTipoUsuario("deus", request) || lsc.isTipoUsuario("alma", request) ){
                               id = db.salvar(patrimonio, coisa, solicitante, usuario, matricula, centroCusto, motivo, localidade, andar, sala, setor ,estadoEquipamento, obs, vaiPara, aprovador, usuarioLogado);
                               db.salvarHistorico(id, patrimonio, coisa, solicitante, usuario, matricula, centroCusto, motivo, localidade, andar, sala, setor, estadoEquipamento, obs, vaiPara, aprovador, "salvou no sistema", usuarioLogado);
                               response.sendRedirect("index.jsp");
                             }
                             else{
                               out.println(hv.getDialogBoxPermissaoNegada());
                             }
                       }
                       else{
                         out.println(hv.getDialogBoxPermissaoNegada());
                       }
                      break;
                  case "editar":
                       if(lsc.isLogado(request)){ 
                         response.sendRedirect("index.jsp?ordem=formularioatualizar&fbid="+it+"&hoisted_section_header_type=384384738428437274&pending_posts=shjsdhf4345784395439539857");
                       }
                       else{
                         out.println(hv.getDialogBoxPermissaoNegada());  
                       }
                      break;
                  case "atualizar":
                       if(lsc.isLogado(request)){ 
                         if(lsc.isTipoUsuario("deus", request) || lsc.isTipoUsuario("alma", request) || lsc.isTipoUsuario("homem", request)  ){  
                           db.setAtualizacaoEstoquePorPatrimonio1(patrimonio, coisa, solicitante, usuario, matricula, centroCusto, motivo, localidade, setor ,estadoEquipamento, obs, vaiPara, usuarioLogado);
                           id = lsc.getIdPatrimonio(patrimonio);
                           db.salvarHistorico(id, patrimonio, coisa, solicitante, usuario, matricula, centroCusto, motivo, localidade, andar, sala, setor, estadoEquipamento, obs, vaiPara, aprovador,"entrou no cadastro e atualizou", usuarioLogado);
                           response.sendRedirect("index.jsp");
                         }
                         else{
                           out.println(hv.getDialogBoxPermissaoNegada());    
                         }
                       }
                       else{
                         out.println(hv.getDialogBoxPermissaoNegada());   
                       }
                       break;
                  case "autenticar":  
                      System.out.println("Abril");
                      
                  case "netplwiz":
                       if(lsc.isLogado(request)){ 
                           if(lsc.isTipoUsuario("deus", request)){
                              if(prompt.isEmpty() || prompt == null){
                                  lsc.setTipoUsuario(tipo, usuario);
                              }
                              if( prompt.equals("delete") ){
                                 lsc.deleteUsuario(usuario);
                              }
                              response.sendRedirect("index.jsp?pb.100044611951457.-2207520000/1656706724370594=332&type=3&ordem=mostraradministrar&campaign=netpro_rt_geral&utm_source=fac=jns");
                           }
                           else{
                              out.println(hv.getDialogBoxPermissaoNegada());   
                           }
                       }
                       else{
                          out.println(hv.getDialogBoxPermissaoNegada());   
                       }
                       break;
                  default: 
                      System.out.println("Requisição GENERÁRICA, JOGANDO PRA index.jps");
                      response.sendRedirect("index.jsp");
                      break;
            }
            
            usuario = "";
            senha = "";
            
            
            
            
            
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
