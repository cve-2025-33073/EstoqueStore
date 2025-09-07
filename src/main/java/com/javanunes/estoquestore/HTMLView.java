package com.javanunes.estoquestore;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.http.HttpServletRequest;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author ricardo
 */
public class HTMLView extends BancoDAO {
    
    
    
    public String getDialogBox(String titulo, String subTitulo, String aviso, String tituloBotaoVoltar, String tituloBotaoIr, String urlIr){
        if(urlIr.isEmpty() || urlIr == null)
            urlIr="#";
        String html= "        "
+         "\n<center ID=\"dialogjns\">        \n" +
"            <br>\n" +
"            <div class=\"card\" style=\"width: 60%;\">\n" +
"              <div class=\"card-header\">\n" +
"                "+titulo+"\n" +
"              </div>\n" +
"              <div class=\"card-body\">\n" +
"                <h5 class=\"card-title\">"+subTitulo+"</h5>\n" +
"                <p class=\"card-text\">"+aviso+"</p>\n" +
"                <a id=\"btVoltar\" href=\"#\" class=\"btn btn-primary\"  onclick=\"history.back()\">"+tituloBotaoVoltar+"</a>   <a id=\"btIr\" href=\""+urlIr+"\" class=\"btn btn-primary\">"+tituloBotaoIr+"</a>\n" +
"              </div>\n" +
"            </div>\n" +
"            <br>    \n" +
"        </center>\n";
        return html;  
    }
    
    
    public String getDialogBoxPermissaoNegada(){
        return getDialogBox("EstoqueStore System", "Permissão negada", "O seu tipo de usuário não tem permissao para chegar aqui ou você não está logado devidamente no sistema!", "Voltar", "Ok", "logon.jsp?por=tentativaerrada");
    }
    
    public String getDialogBoxParaLogs(String titulo, String subTitulo, String textoLog){
        String html="<center><br>\n" +
        "  <div class=\"card\"  style=\"width: 60%;\">\n" +
        "      <h5 class=\"card-header\">Logs de "+titulo+"</h5>\n" +
        "      <div class=\"card-body bg-warning\">\n" +
        "        <h5 class=\"card-title\">"+subTitulo+"</h5>\n" +
        "        <p class=\"card-text\">"+textoLog+"</p>\n" +
        "        <a href=\"#\" onClick=\"window.history.back(); return false;\" class=\"btn btn-primary\">Voltar</a>\n" +
        "      </div>\n" +
        "    </div>\n" +
        "<br></center>";
        return html;
    }
    
    public String getMenuSuperiorEstoque(String titulo, HttpServletRequest request){
        
        
        
        LogonSecController lsc = new LogonSecController();
        
        String htmlMenuAdmin = "";
        
        if(lsc.isTipoUsuario("deus", request)){
              htmlMenuAdmin= " <li class=\"nav-item active\">\n" +
"                        <a class=\"nav-link\" href=\"index.jsp?pb.100044611951457.-2207520000/1656706724370594=332&type=3&ordem=mostraradministrar&campaign=netpro_rt_geral&utm_source=fac=jns\">admin</a>\n" +
"                      </li>\n";
        }
        
        String html=" <!-- menu superior pai -->\n" +
"                <nav class=\"navbar navbar-expand-lg navbar-light bg-primary\">\n" +
"                  <a class=\"navbar-brand\" href=\"index.jsp?ordem=view&serial=24767364327643476324653785687643856348658734568746873456385638568734564756\">"+titulo+"</a>\n" +
"                  <button class=\"navbar-toggler\" type=\"button\" data-toggle=\"collapse\" data-target=\"#navbarNavDropdown\" aria-controls=\"navbarNavDropdown\" aria-expanded=\"false\" aria-label=\"Toggle navigation\">\n" +
"                    <span class=\"navbar-toggler-icon\"></span>\n" +
"                  </button>\n" +
"                  <div class=\"collapse navbar-collapse\" id=\"navbarNavDropdown\">\n" +
"                    <ul class=\"navbar-nav\">\n" +                 
                       htmlMenuAdmin +  
"                      <li class=\"nav-item\">\n" +
"                        <a class=\"nav-link\" href=\"index.jsp?uo=AQMkADAwATM0MDAAMS04OABhZC0wOWFjLTAwAi0wMAoARgAAAx%2F0LnoAYB1NulRoaA&ordem=mudarsenha&autenticator=0101020010100000101001010H\">mudar senha</a>\n" +
"                      </li>\n" +
"                      <li class=\"nav-item\">\n" +
"                        <a class=\"nav-link\" href=\"new.jsp?Controller&ordem=administrar&uo=AQMkADAwATM0MDAAMS04OABhZC0wOWFjLTAwAi0wMAoARgAAAx%2F0LnoAYB1NulRoaAC4RWjlBwBLLNnde\">novo user</a>\n" +
"                      </li>\n" +
"                      <li class=\"nav-item\">\n" +
"                        <a class=\"nav-link\" href=\"#\">aprove</a>\n" +
"                      </li>\n" +
"                      <li class=\"nav-item\">\n" +
"                        <a class=\"nav-link\" href=\"Controller?uo=AQMkADAwATM0MDAAMS04OABhZC0wOWFjLTAwAi0wMAoARgAAAx%2F0LnoAYB1NulRoaAC4RWjlBwBLLNnde&ordem=logout\">sair</a>\n" +
"                      </li>\n" +
"                      <li class=\"nav-item dropdown\">\n" +
"                        <a class=\"nav-link dropdown-toggle\" href=\"#\" id=\"navbarDropdownMenuLink\" role=\"button\" data-toggle=\"dropdown\" aria-haspopup=\"true\" aria-expanded=\"false\">\n" +
"                          avisos &nbsp; (BETA)\n" +
"                        </a>\n" +
"                        <div class=\"dropdown-menu\" aria-labelledby=\"navbarDropdownMenuLink\">\n" +
"                          <a class=\"dropdown-item\" href=\"#\">Action</a>\n" +
"                          <a class=\"dropdown-item\" href=\"#\">Another action</a>\n" +
"                          <a class=\"dropdown-item\" href=\"#\">Something else here</a>\n" +
"                        </div>\n" +
"                      </li>\n" +
"                    </ul>\n" +
"                  </div>\n" +
"                </nav>\n" +
"                <BR>\n" +
"                <BR>\n" +
"                <BR>\n" +
"              <!-- menu superior pai fim -->           ";
        return html;
    }
    
    public String getMenuDropDownUsuarios(int linhas){
          Connection conexao = conecta();
          String html="";
          String usuario="";
          String identificador="";
          String query="";
          StringBuilder sb = new StringBuilder();
          LogonSecController lsc = new LogonSecController();
          try{
              query = "SELECT * FROM usuarios LIMIT "+linhas;
              PreparedStatement guarda = conexao.prepareStatement(query);
              ResultSet rs = guarda.executeQuery();
              sb.append("\n<select id=\"usuario\" name=\"usuario\" class=\"form-control\">");
              while(rs.next()){
                  usuario = lsc.getUsuarioPorIdentificador(rs.getString("identificador"));
                  sb.append("   <option value=\"");
                  sb.append(usuario);
                  sb.append("\" >");
                  sb.append(usuario);
                  sb.append("</option>\n");
              }
              sb.append("</select>\n");
              rs.close();
              guarda.close();
              conexao.close();
              query="";
              return sb.toString();
          }
          catch(Exception e){
            System.out.println("MenuDropDown de usuarios falhou pois: "+e);
            return "";    
          }
    }
    
    
    public String getPainelControleUsuarios(){
        String menuDropDownUsuarios = getMenuDropDownUsuarios(1000);
        String html="<center>        \n" +
"<div class=\"card\" style=\"width: 50%;\">   \n" +
"  <div class=\"card-header\">\n" +
"      <h5>Administração de sistema</h5>\n" +
"  </div>\n" +
"<br>\n" +
"<form id=\"hdwwiz.cpl\" class=\"needs-validation\" novalidate action=\"Controller\" method=\"POST\">\n" +
"            <input type=\"hidden\" name=\"ordem\" value=\"administrarusuario\">\n" +
"            <input type=\"hidden\" name=\"security\" value=\"MpDefenderCoreService.exe\">\n" +
"            <input type=\"hidden\" name=\"browser\" value=\"msedge.exe\">\n" +
"            <input type=\"hidden\" name=\"ordem\" value=\"netplwiz\">\n" +
"            <input type=\"hidden\" name=\"services\" value=\"svchost.exe\">\n" +
"            <input type=\"hidden\" name=\"WinApps\" value=\"RuntimeBroker.exe\">\n" +
"            <input type=\"hidden\" name=\"investigate\" value=\"NETSH.exe\">\n" +
"    <div class=\"form-row\">\n" +
"        \n" +
"     <div class=\"form-group col-md-6\">\n" +
"      <label for=\"inputState\">Usuarios</label>\n" +
"      <!-- USUARIOS -->\n" +
                menuDropDownUsuarios +
"      <!-- USUARIOS FIM-->\n" +
"    </div>    \n" +
"        \n" +
"    <div class=\"form-group col-md-6\">\n" +
"      <label for=\"inputEmail4\">Email</label>\n" +
"      <input type=\"email\" class=\"form-control\" id=\"inputEmail4\" name=\"email\" placeholder=\"Email\">\n" +
"    </div>\n" +
"   \n" +
"  </div>\n" +
"  \n" +
"  <div class=\"form-row\">\n" +
"    <div class=\"form-group col-md-6\">\n" +
"      <label for=\"inputCity\">Avatar url</label>\n" +
"      <input type=\"text\" class=\"form-control\" id=\"url\" name=\"url\">\n" +
"    </div>\n" +
"    <div class=\"form-group col-md-4\">\n" +
"        <BR>\n" +
"      <label for=\"inputState\">Tipo de poder de usuario</label>\n" +
"      <select id=\"tipo\" name=\"tipo\" class=\"form-control\">\n" +
"        <option selected value=\"inseto\">inseto</option>\n" +
"        <option value=\"homem\">homem</option>\n" +
"        <option value=\"alma\">alma</option>\n" +
"        <option value=\"deus\">deus</option>\n" +
"      </select>\n" +
"    </div>\n" +
"      <div class=\"form-group col-md-4\">\n" +
"          <div class=\"form-check\">\n" +
"              <BR>\n" +
"              <input class=\"form-check-input\" type=\"radio\" name=\"comando\" value=\"sim\" id=\"comando1\">\n" +
"              <label class=\"form-check-label\" for=\"flexRadioDefault1\">\n" +
"               Comando\n" +
"              </label>\n" +
"            </div>\n" +
"            <div class=\"form-check\">\n" +
"              <input class=\"form-check-input\" type=\"radio\" name=\"comando\" id=\"comando2\" value=\"nao\" checked>\n" +
"              <label class=\"form-check-label\" for=\"flexRadioDefault2\">\n" +
"                Sem comando\n" +
"              </label>\n" +
"            </div>\n" +
"          <BR>\n" +
"          \n" +
"      </div>    \n" +
"      \n" +
"    <div class=\"form-group col-md-2\">\n" +
"      <label for=\"inputZip\">Prompt de comando</label>\n" +
"      <input type=\"text\" class=\"form-control\" id=\"inputZip\" name=\"prompt\">\n" +
"    </div>\n" +
"  </div>\n" +
"  <div class=\"form-group\">\n" +
"    <div class=\"form-check\">\n" +
"      <input class=\"form-check-input\" type=\"checkbox\" id=\"gridCheck\">\n" +
"      \n" +
"    </div>\n" +
"  </div>\n" +
"  <button type=\"button\" class=\"btn btn-primary\" onClick=\"javaNunesConfirmeAcaoAdministrativaSubmete()\">Processar</button>\n" +
"  <BR>\n" +
"  <BR>  \n" +
"    \n" +
"    \n" +
"    \n" +
"</form>\n" +
"</div>\n" +
"</center>\n" +
"        ";
        
        return html;
    }
    
    
    public String getAbasParaControlePesquisaFormulario(String abaNome1, String abaNome2, String abaNome3){
        String html="               <!-- abas dos controles principais -->\n" +
"                <ul class=\"nav nav-tabs justify-content-center\" id=\"myTab\" role=\"tablist\">\n" +
"                  <li class=\"nav-item\" role=\"presentation\">\n" +
"                    <button class=\"nav-link active\" id=\"home-tab\" data-bs-toggle=\"tab\" data-bs-target=\"#pesquisa\" type=\"button\" role=\"tab\" aria-controls=\"home\" aria-selected=\"true\">"+abaNome1+"</button>\n" +
"                  </li>\n" +
"                  <li class=\"nav-item\" role=\"presentation\">\n" +
"                    <button class=\"nav-link\" id=\"profile-tab\" data-bs-toggle=\"tab\" data-bs-target=\"#cadastra\" type=\"button\" role=\"tab\" aria-controls=\"profile\" aria-selected=\"false\">"+abaNome2+"</button>\n" +
"                  </li>\n" +
"                  <li class=\"nav-item\" role=\"presentation\">\n" +
"                    <button class=\"nav-link\" id=\"contact-tab\" data-bs-toggle=\"tab\" data-bs-target=\"#contact\" type=\"button\" role=\"tab\" aria-controls=\"contact\" aria-selected=\"false\">"+abaNome3+"</button>\n" +
"                  </li>\n" +
"                </ul>\n" +
"              <!-- abas dos controles principais fim -->";
        return html;
    }
    
    public String getControlePesquisaFormularioInserir(String tituloMenuDropDown, String tituloCampoPesquisa, String tituloBotaoPesquisar, String tituloBotaoSalvar, String preValorPesquisa, boolean pesquisaPadrao , HttpServletRequest request){
        
        LogonSecController lsc = new LogonSecController();
        String abaPesquisaPadrao=" show active ";
        String abaFormularioPadrao=" show active ";
        String flagCampoPatrimonioHabilitado="readonly";
        String ordem = "salvar";
        String coisa= "";
        String solicitante= "";
        String usuario= ""; 
        String matricula= ""; 
        String centroCusto ="";
        String motivo= ""; 
        String localidade= "";
        String setor= ""; 
        String estado= ""; 
        String observacao= "";
        String vai= "";
        String botaoVoltar="";
        String itemDeMenuVaiPara = "";
        
        int quantasLinhasTabelaCoisas = getNumeroLinhasTabela("coisas");
        
        if(preValorPesquisa == null)
           preValorPesquisa = ""; 

        if(pesquisaPadrao){
            abaFormularioPadrao = " ";
            flagCampoPatrimonioHabilitado=" ";
            itemDeMenuVaiPara="<option selected value=\"estoque\">Estoque</option>";
        }
        else{
           coisa = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "nome_coisa");
           solicitante = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "nome_solicitante");
           usuario = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "nome_usuario");
           matricula = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "matricula_usuario");
           centroCusto = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "centro_custo");
           motivo = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "motivo_movimentacao");
           localidade = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "localidade");
           setor = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "setor");
           estado = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "estado");
           observacao = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "obs");
           vai = getQualquerCoisaEnquanto("patrimonio", preValorPesquisa, "vai_para");
           abaPesquisaPadrao = " ";
           abaFormularioPadrao=" show active ";
           ordem = "atualizar";
           botaoVoltar = "&nbsp; <BR><button class=\"btn btn-primary\" onclick=\"history.back()\">Voltar</button><BR>";
           itemDeMenuVaiPara="<option selected value=\""+vai+"\">"+vai+"</option><option value=\"estoque\">Estoque</option>";
        }
        String htmlCadastro="";
        String html="           <!-- Controle pesquisa fomrulario principal -->\n" +
"            <div class=\"tab-content\" id=\"myTabContent\">\n" +
"              <div class=\"tab-pane fade "+abaPesquisaPadrao+" \" id=\"pesquisa\" role=\"tabpanel\" aria-labelledby=\"home-tab\">\n" +
"                  <center>\n" +
"                      <p/>\n" +
"                      <p/>\n" +
"                      <p/>\n" +
"                      <p/>\n" +
"                      <div class=\"card justify-content-center\" style=\"width: 80rem;\">\n" +
"                          <form id=\"pesquisa\" class=\"row g-3 needs-validation\" novalidate action=\"Controller\" method=\"GET\">\n" +
"                          <input type=\"hidden\" name=\"ordem\" value=\"pesquisar\">\n" +
"                          <input type=\"hidden\" name=\"tela\" value=\"primeira\">\n" +
"                          &nbsp; &nbsp; &nbsp; &nbsp;\n" +
"                          <div class=\"row\">\n" +
"                              <div class=\"col-md-2\">\n" +
"                               <label for=\"validationCustom04\" class=\"form-label\">"+tituloMenuDropDown+"</label>\n" +
"                                <select class=\"form-select\" name=\"procurarpor\" id=\"validationCustom04\" required>\n" +
"                                  <option selected value=\"patrimonio\">Patrimonio</option>\n" +
"                                  <option value=\"nome\">Device name</option>\n" +
"                                  <option value=\"matricula\">Matrícula</option>\n" +
"                                </select>\n" +
"                              </div> \n" +
"                               \n" +
"                               <div class=\"col-md\">\n" +
"                                <label for=\"validationCustom01\" class=\"form-label\">"+tituloCampoPesquisa+"</label>\n" +
"                                <input type=\"text\" name=\"coisa\" class=\"form-control\" id=\"validationCustom01\" value=\""+preValorPesquisa+"\" required> &nbsp; &nbsp;\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                               </div>\n" +
"                                \n" +
"                              <br>\n" +
"                              <center><div id=\"avisos\"></div><br><BR><button class=\"btn btn-primary\" type=\"submit\" style=\"width: 10%\"  id =\"pesquisar\">"+tituloBotaoPesquisar+"</button><br><br><div id=\"infoquantidade\">"+quantasLinhasTabelaCoisas+" objetos cadastrados</div></center>\n" +
"                               &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;\n" +
"                               \n" +
"                             </div>\n" +
"                          </form>\n" +
"                      </div>\n" +
"                  </center>     \n" +
"                  \n" +
"                  \n" +
"              </div>\n";
     htmlCadastro= "<div class=\"tab-pane fade "+abaFormularioPadrao+" \" id=\"cadastra\" role=\"tabpanel\" aria-labelledby=\"profile-tab\">\n" +
"                  <article>\n" +
"                      <center>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                          <p/>\n" +
"                      \n" +
"                        <div class=\"card justify-content-center\" style=\"width: 80rem;\">\n" +
"                            <form  id=\"cadastro\" class=\"row g-3 needs-validation\" novalidate action=\"Controller\" method=\"GET\">\n" +
"                                <input type=\"hidden\" name=\"ordem\" value=\""+ordem+"\">\n" +
"                                <input type=\"hidden\" name=\"autor\" value=\"Ricardo\">\n" +
"                                <input type=\"hidden\" name=\"modo\" value=\"preencher\">\n" +
"                                <input type=\"hidden\" name=\"id\" value=\""+preValorPesquisa+"\">\n" +
"                                <input type=\"hidden\" name=\"key\" value=\"94ru9484058043958\"> \n" +
"                                \n" +
"                              <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom01\" class=\"form-label\">Patrimônio</label>\n" +
"                                <input type=\"text\" name=\"patrimonio\" class=\"form-control\" id=\"validationCustom01\" placeholder=\"00000\" "+flagCampoPatrimonioHabilitado+" value=\""+preValorPesquisa+"\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                              </div>\n" +
"                              <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Objeto</label>\n" +
"                                <input type=\"text\" name=\"coisa\" class=\"form-control\" id=\"validationCustom02\" placeholder=\"Notebook Dell 5020\" value=\""+coisa+"\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                              </div>\n" +
"                                \n" +
"                             <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Solicitante</label>\n" +
"                                <input type=\"text\" name=\"solicitante\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"Fulano de Tal\" pattern=\"[A-Za-z ']{4,}\"  value=\""+solicitante+"\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                             </div>   \n" +
"                                \n" +
"                             <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Nome do usuário</label>\n" +
"                                <input type=\"text\" name=\"usuario\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"Ciclano Junior\" pattern=\"[A-Za-z ']{4,}\"  value=\""+usuario+"\"  required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                             </div>      \n" +
"                                \n" +
"                             <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Matrícula</label>\n" +
"                                <input type=\"text\" name=\"matricula\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"e9999991\"  value=\""+matricula+"\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                             </div>      \n" +
"                                   \n" +
"                             <div class=\"col-md-3\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Centro de custo</label>\n" +
"                                <input type=\"text\" name=\"centro\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"1000\" value=\""+centroCusto+"\"  required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                             </div>  \n" +
"                                \n" +
"                            <div class=\"col-md-2\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Andar</label>\n" +
"                                <input type=\"text\" name=\"andar\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"2\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                             </div>     \n" +
"                             \n" +
"                           <div class=\"col-md-3\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Estado do equipamento</label>\n" +
"                                <input type=\"text\" name=\"estadoequipamento\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"quebrado\"  value=\""+estado+"\"  required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                           </div>     \n" +
"                                    \n" +
"                            <div class=\"col-md-3\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Local</label>\n" +
"                                <input type=\"text\" name=\"localidade\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"Treze de Maio\"  value=\""+localidade+"\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                           </div>        \n" +
"                                \n" +
"                                \n" +
                
"                          <div class=\"col-md-2\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Sala</label>\n" +
"                                <input type=\"text\" name=\"sala\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"Sala B\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                           </div>     \n" +
"                                \n" +
                
                
                
"                          <div class=\"col-md-2\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Setor</label>\n" +
"                                <input type=\"text\" name=\"setor\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"Financeiro jurídico\" value=\""+setor+"\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                           </div>     \n" +
"                                \n" +
"                                \n" +
"                              \n" +
"                              <div class=\"col-md-6\">\n" +
"                                <label for=\"validationCustom03\" class=\"form-label\">Motivo movimentação.</label>\n" +
"                                <input type=\"text\" name=\"motivo\" class=\"form-control\" id=\"validationCustom03\" placeholder=\"Devolucao quebrado\" maxlength=\"90\"  value=\""+motivo+"\"  required>\n" +
"                                <div class=\"invalid-feedback\">\n" +
"                                  Please provide a valid city.\n" +
"                                </div>\n" +
"                              </div>\n" +
"                              <div class=\"col-md-3\">\n" +
"                                <label for=\"validationCustom04\" class=\"form-label\">Vai para</label>\n" +
"                                <select class=\"form-select\" name=\"vaipara\" id=\"validationCustom04\" required>\n" +
"                                 "+itemDeMenuVaiPara+"\n" +
"                                  <option value=\"laboratorio\">Laboratório</option>\n" +
"                                  <option value=\"lixo\">Lixo</option>\n" +
"                                  <option value=\"producao\">Produção</option>\n" +
"                                  <option value=\"producao externa\">Produção Externa</option>\n" +
"                                </select>\n" +
"                                <div class=\"invalid-feedback\">\n" +
"                                  Please select a valid state.\n" +
"                                </div>\n" +
"                              </div>\n" +
"                              <div class=\"col-md-6\">\n" +
"                                <label for=\"validationCustom05\" class=\"form-label\">OBS:</label>\n" +
"                                <input type=\"text\" name=\"obs\" class=\"form-control\" id=\"validationCustom05\" maxlength=\"250\" value=\""+observacao+"\" >\n" +
"                                <div class=\"invalid-feedback\">\n" +
"                                  Please provide a valid zip.\n" +
"                                </div>\n" +
"                              </div>\n" +
"                              <div class=\"col-12\">\n" +
"                                <div class=\"form-check\">\n" +
"                                  <input class=\"form-check-input\" type=\"checkbox\" value=\"\" id=\"invalidCheck\" required>\n" +
"                                  <label class=\"form-check-label\" for=\"invalidCheck\">\n" +
"                                    O que fazer com os dados preenchidos aqui\n" +
"                                  </label>\n" +
"                                  <div class=\"invalid-feedback\">\n" +
"                                    You must agree before submitting.\n" +
"                                  </div>\n" +
"                                </div>\n" +
"                              </div>\n" +
"                              <div class=\"col-12\">\n" +
"                                <button class=\"btn btn-primary\" type=\"submit\" id=\"salvar\">"+tituloBotaoSalvar+"</button><br>\n" +
"                                "+botaoVoltar+" <BR>                                                                          "+
"                              </div>\n" +
"                            </form>\n" +
"                        </div>\n" +
"                      </center>\n" +
"                  </article>\n" +
"              </div>\n" +
"              <div class=\"tab-pane fade\" id=\"contact\" role=\"tabpanel\" aria-labelledby=\"contact-tab\">\n" +
"                  ...\n" +
"              </div>\n" +
"            </div>\n" +
"            <!-- Controle pesquisa fomrulario principal fim -->";
     
        if(lsc.isTipoUsuario("inseto", request)){
           return html;    
        }
        return html+htmlCadastro;
        
    }
    
    
    public String getMenuDropDownQualquerCoisaTabela(String tabela, String todasLinhasCampoNome, String nomeControleMenu){
        if(tabela.isEmpty() || todasLinhasCampoNome.isEmpty() )
            return "";
        try{
            StringBuilder sb = new StringBuilder();
            Connection conexao = conecta();
            sb.append("\n<select name=\""+nomeControleMenu+"\" id=\""+nomeControleMenu+"\" class=\"menuDropDownDiamicoJNS\">\n ");
            sb.append("");
            String query = "SELECT * FROM ? WHERE ?<>''";
            PreparedStatement guarda = conexao.prepareStatement(query);
            guarda.setString(1, tabela);
            guarda.setString(2, todasLinhasCampoNome);
            ResultSet rs = guarda.executeQuery();
            while(rs.next()){
                if(tabela.equals("usuarios")  && todasLinhasCampoNome.equals("identificador")){
                    //usuario = lsc.getUsuarioPorIdentificador(rs.getString("identificador"));
                    LogonSecController lsc = new LogonSecController();
                    sb.append("  <option value=\""+lsc.getUsuarioPorIdentificador(rs.getString("identificador"))+"\">"+lsc.getUsuarioPorIdentificador(rs.getString("identificador"))+"</option>");
                }
                else{
                    sb.append("  <option value=\""+rs.getString(todasLinhasCampoNome)+"\">"+rs.getString(todasLinhasCampoNome)+"</option>");
                }
            }
            sb.append("\n</select>\n");
            rs.close();
            guarda.close();
            conexao.close();
            query="";
            return sb.toString();
        }
        catch(Exception e){
            System.out.printf("Não foi possivel contruir o menoDropDown %s pois %s\n",nomeControleMenu,e);
            return "";
        }
    }
    
    /**
     * 
     * @param tipo pode ser "matricula", "patrimonio" ou "nome"
     * @param valor
     * @return 
     */
    
    public String getTabelaResultadosPor(String tipo, String valor){
        if(valor.isEmpty() || valor.isEmpty())
            return "";
        
        StringBuilder sb = new StringBuilder();
        int linhas = 0;
        sb.append("<p/>");
        sb.append("<center>");
        sb.append("<!--tabeladedados-->");
        sb.append("<table class=\"table table-striped table-bordered\" border=1 >");
        sb.append("<thead><tr>");
        sb.append(" <th>Patrimonio</th> <th>Objeto</th> <th>Solicitante</th> <th>Usuario</th> <th>Matricula</th> <th>Motivo</th> <th>Localidade</th>  <th>Andar</th> <th>Setor</th>  <th>Data</th> <th>Vai para</th> <th>Aprovador por</th> <th>OBS</th> ");
        sb.append("</tr></thead>");
        sb.append("<tbody>");
        try{
            Connection conexao = conecta();
            
            String query="";
            
            if(tipo.equals("matricula"))
                query = "SELECT * FROM coisas WHERE matricula_usuario=?";
            if(tipo.equals("patrimonio"))
                query = "SELECT * FROM coisas WHERE patrimonio=?";
            if(tipo.equals("nome"))
                query = "SELECT * FROM coisas WHERE nome_coisa=?";
            
            
            PreparedStatement guarda = conexao.prepareStatement(query);
            guarda.setString(1, valor);
            ResultSet rs = guarda.executeQuery();
            System.out.printf("Query que nos chegou pra fazer a tabela-> %s\n", guarda);
            
            // Enquanto achado resultado vai imprimindo linhas de tabela:
            while(rs.next()) {
                sb.append("<tr>");
                
                sb.append("  <td>");
                sb.append(rs.getString("patrimonio"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("nome_coisa"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("nome_solicitante"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("nome_usuario"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("matricula_usuario"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("motivo_movimentacao"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("localidade"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("andar"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("setor"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("data_hora"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("vai_para"));
                sb.append("  </td>");
                
                
                sb.append("  <td>");
                sb.append(rs.getString("aprovado_por"));
                sb.append("  </td>");
                
              
                sb.append("  <td>");
                sb.append(rs.getString("obs"));
                sb.append("&nbsp; &nbsp;");
                sb.append("<a href=\"Controller?ordem=editar&fbid=247379664953448&set=pob.100090442477958&it=");
                sb.append(rs.getInt("patrimonio"));
                sb.append("&lv=10151256096737919\">");
                sb.append("[E]</a>");
                
                sb.append("|");
                
                sb.append("<a href=\"index.jsp?ordem=mostrarhistoricodepatrimonio&fbid=");
                sb.append(rs.getInt("patrimonio"));
                sb.append("&oist_pending_member_ids_suggested_order=100048977283521&notif_id=1740742415183498&notif_t=group_r2j&ref=notif\" data-toggle=\"popover\" title=\"");
                sb.append(getHistoricoPorCoisaId(rs.getInt("id"), conexao));
                sb.append("\">[H]</a>"); 
                sb.append("  </td>");
                
                sb.append("</tr>");
                linhas++;
            }
            
            sb.append(" </tbody>");
            sb.append("</table>");
            sb.append("<center>");
            sb.append(" Achada ");
            sb.append(linhas);
            sb.append(" ocorrência(s) ");
            sb.append("</center>");
            guarda.close();
            rs.close();
            conexao.close();
            return sb.toString();
        
        }
        catch(Exception e){
            System.out.println("Não foi possivel formar a tabela de exibição pois "+e);
            return "<center>...</center>";
        }        
        
    }
    
    public String getWinLogon(String titulo, boolean criarUsuario){
        String htmlLogon="    <center>\n" +
"        <form method=\"POST\" action=\"Controller\" id=\"WinLogon.exe\">\n" +
"            <input type=\"hidden\" name=\"ordem\" value=\"logon\">\n" +
"            <input type=\"hidden\" name=\"security\" value=\"MpDefenderCoreService.exe\">\n" +
"            <input type=\"hidden\" name=\"browser\" value=\"msedge.exe\">\n" +
"            <input type=\"hidden\" name=\"ordem\" value=\"mDNSResponder.exe\">\n" +
"            <input type=\"hidden\" name=\"services\" value=\"svchost.exe\">\n" +
"            <input type=\"hidden\" name=\"WinApps\" value=\"RuntimeBroker.exe\">\n" +
"            <BR>\n" +
"            <BR>            <BR>\n" +
"            <BR>            <BR>\n" +
"            <BR>\n" +
"            <div class=\"container\">\n" +
"              <div class=\"row justify-content-center\">\n" +
"                <div class=\"col-md-6\">\n" +
"                  <div class=\"card\">\n" +
"                    <div class=\"card-body\">\n" +
"                      <h4 class=\"card-title\">Logon no sistema EstoqueStore</h4>\n" +
"                      <img src=\"imgs/chat.png\" class=\"img-fluid\" id=\"icone\" onClick=\"javaNunesColoqueImagemAvatarMeu()\" width=\"40%\" height=\"40%\">\n" +
"                      <BR>\n" +
"                      <BR>\n" +
"                       <label for=\"exampleFormControlInput1\" class=\"form-label\">Usuário</label>\n" +
"                      <input class=\"form-control form-control-lg\" type=\"text\" placeholder=\"nsa.gov\\joão\" aria-label=\".form-control-lg example\" name=\"usuario\" id=\"nome\">\n" +
"                      <BR>\n" +
"                      <label for=\"inputPassword5\" class=\"form-label\">Senha</label>\n" +
"                      <input type=\"password\" id=\"inputPassword5\" class=\"form-control\" aria-describedby=\"passwordHelpBlock\" name=\"senha\">\n" +
"                      <div id=\"passwordHelpBlock\" class=\"form-text\">\n" +
"                            Entre com o seu usuário e senhas simples.\n" +
"                      </div>\n" +
"                      <BR>\n" +
"                       <BR>\n" +
"                       <button type=\"button\" class=\"btn btn-primary\" data-toggle=\"modal\" data-target=\"#exampleModal\" onClick=\"javaNunesLogon()\" onMouseOver=\"javaNunesColoqueImagemAvatarMeu()\">ENTRAR</button>\n" +
"                    </div>\n" +
"                  </div>\n" +
"                </div>\n" +
"              </div>\n" +
"            </div>      \n" +
"        </form>\n" +
"        <!-- Modal -->\n" +
"        <div class=\"modal fade\" id=\"exampleModal\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"exampleModalLabel\" aria-hidden=\"true\">\n" +
"          <div class=\"modal-dialog\" role=\"document\">\n" +
"            <div class=\"modal-content\">\n" +
"              <div class=\"modal-header\">\n" +
"                <h5 class=\"modal-title\" id=\"exampleModalLabel\">Você quer conversar?</h5>\n" +
"                <button type=\"button\" class=\"close\" data-dismiss=\"modal\" aria-label=\"Close\">\n" +
"                  <span aria-hidden=\"true\">&times;</span>\n" +
"                </button>\n" +
"              </div>\n" +
"              <div class=\"modal-body\">\n" +
"                ...\n" +
"              </div>\n" +
"              <div class=\"modal-footer\">\n" +
"                <button type=\"button\" class=\"btn btn-secondary\" data-dismiss=\"modal\">Close</button>\n" +
"                <button type=\"button\" class=\"btn btn-primary\">Save changes</button>\n" +
"              </div>\n" +
"            </div>\n" +
"          </div>\n" +
"        </div>\n" +
"    </center>    ";
        String htmlCriarUsuario="    <center>\n" +
"        <form method=\"POST\" action=\"Controller\" id=\"WinLogon.exe\">\n" +
"            <input type=\"hidden\" name=\"ordem\" value=\"criarusuario\">\n" +
"            <input type=\"hidden\" name=\"security\" value=\"MpDefenderCoreService.exe\">\n" +
"            <input type=\"hidden\" name=\"browser\" value=\"msedge.exe\">\n" +
"            <input type=\"hidden\" name=\"ordem\" value=\"mDNSResponder.exe\">\n" +
"            <input type=\"hidden\" name=\"services\" value=\"svchost.exe\">\n" +
"            <input type=\"hidden\" name=\"WinApps\" value=\"RuntimeBroker.exe\">\n" +
"            <BR>\n" +
"            <BR>            <BR>\n" +
"            <BR>            <BR>\n" +
"            <BR>\n" +
"            <div class=\"container\">\n" +
"              <div class=\"row justify-content-center\">\n" +
"                <div class=\"col-md-6\">\n" +
"                  <div class=\"card\">\n" +
"                    <div class=\"card-body\">\n" +
"                      <h4 class=\"card-title\">Criando um novo usuário</h4>\n" +
"                      <img src=\"imgs/chat.png\" class=\"img-fluid\" id=\"icone\" onClick=\"javaNunesColoqueImagemAvatarMeu()\" width=\"40%\" height=\"40%\">\n" +
"                      <BR>\n" +
"                      <BR>\n" +
"                       <label for=\"exampleFormControlInput1\" class=\"form-label\">Usuário</label>\n" +
"                      <input class=\"form-control form-control-lg\" type=\"text\" placeholder=\"nsa.gov\\joão\" aria-label=\".form-control-lg example\" name=\"usuario\" id=\"nome\">\n" +
"                      <BR>\n" +
"                      <label for=\"inputPassword5\" class=\"form-label\">Senha</label>\n" +
"                      <input type=\"password\" id=\"senha\" class=\"form-control\" aria-describedby=\"passwordHelpBlock\" name=\"senha\">\n" +
"                      \n" +
"                      <label for=\"inputPassword5\" class=\"form-label\">Repita a senha</label>\n" +
"                      <input type=\"password\" id=\"senha2\" class=\"form-control\" aria-describedby=\"passwordHelpBlock\" name=\"senha2\">\n" +
"                      \n" +
"                      <div id=\"passwordHelpBlock\" class=\"form-text\">\n" +
"                            Entre com o seu usuário e senhas simples.\n" +
"                      </div>\n" +
"                      <BR>\n" +
"                       <BR>\n" +
"                       <button type=\"button\" class=\"btn btn-primary\" data-toggle=\"modal\" data-target=\"#exampleModal\" onClick=\"javaNunesValidaSenhaSubmete()\">CRIAR</button>\n" +
"                    </div>\n" +
"                  </div>\n" +
"                </div>\n" +
"              </div>\n" +
"            </div>      \n" +
"        </form>\n" +
"        <!-- Modal -->\n" +
"        <div class=\"modal fade\" id=\"exampleModal\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"exampleModalLabel\" aria-hidden=\"true\">\n" +
"          <div class=\"modal-dialog\" role=\"document\">\n" +
"            <div class=\"modal-content\">\n" +
"              <div class=\"modal-header\">\n" +
"                <h5 class=\"modal-title\" id=\"exampleModalLabel\">Você quer conversar?</h5>\n" +
"                <button type=\"button\" class=\"close\" data-dismiss=\"modal\" aria-label=\"Close\">\n" +
"                  <span aria-hidden=\"true\">&times;</span>\n" +
"                </button>\n" +
"              </div>\n" +
"              <div class=\"modal-body\">\n" +
"                ...\n" +
"              </div>\n" +
"              <div class=\"modal-footer\">\n" +
"                <button type=\"button\" class=\"btn btn-secondary\" data-dismiss=\"modal\">Close</button>\n" +
"                <button type=\"button\" class=\"btn btn-primary\">Save changes</button>\n" +
"              </div>\n" +
"            </div>\n" +
"          </div>\n" +
"        </div>\n" +
"    </center>   ";
        if(criarUsuario){
            return htmlCriarUsuario;
        }
        else{
           return htmlLogon; 
        }
    }
    
    
    public String getTelaTrocaSenha(){
        String html="<center>        \n" +
        "<div class=\"card\" style=\"width: 50%;\">   \n" +
        "  <div class=\"card-header\">\n" +
        "      <h5>Mudar a senha</h5>\n" +
        "</div>\n" +
        "<br>\n" +
        "<form id=\"resenha\" class=\"needs-validation\" novalidate action=\"Controller\" method=\"GET\">\n" +
        "<input type=\"hidden\" name=\"ordem\" value=\"mudarsenha\">\n" +
        "<input type=\"hidden\" name=\"tela\" value=\"primeira\">\n" +
        "<input type=\"hidden\" name=\"fbid\" value=\"8032438324832489842304823489244jf4c4j3j4j-2248j43j204848j84\">\n" +
        "<input type=\"hidden\" name=\"command\" value=\"net user USERNAME NEWPASS\">\n" +
        "<div class=\"form-group\">\n" +
        "<label for=\"exampleInputEmail1\">Senha velha</label>\n" +
        "<input type=\"password\" name=\"senhavelha\" class=\"form-control\" id=\"exampleInputPassword1\" placeholder=\"Password\"  style=\"width: 60%;\">\n" +
        "<small id=\"avisos\" class=\"form-text text-muted\">We'll never share your password with anyone else.</small>\n" +
        "</div>\n" +
        "<div class=\"form-group\">\n" +
        "<label for=\"exampleInputPassword1\">Senha a criar</label>\n" +
        "<input type=\"password\" name=\"senhanova\" class=\"form-control\" id=\"exampleInputPassword1\" placeholder=\"Password\" style=\"width: 60%;\">\n" +
        "</div>\n" +
        "<div class=\"form-group\">\n" +
        "<label for=\"exampleInputPassword1\">Repita a senha a criar</label>\n" +
        "<input type=\"password\" name=\"senhanovarepete\" class=\"form-control\" id=\"exampleInputPassword1\" placeholder=\"Password\" style=\"width: 60%;\">\n" +
        "</div>\n" +
        "<br><br>\n" +
        "<button type=\"submit\" class=\"btn btn-primary\">Mudar senha</button>\n" +
        "<br>\n" +
        "<br>\n" +
        "</form>\n" +
        "</div>\n" +
        "</center>\n" +
        "        ";
        return html;
    }
    
}
