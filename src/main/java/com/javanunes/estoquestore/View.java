package com.javanunes.estoquestore;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author ricardo
 */
public class View {
    
    /**
     * 
     * @param modo leitura, escrita, atualizacao
     * @param ordem ordem 
     * @param patrimonio
     * @param nomeCoisa
     * @param nomeSolicitante
     * @param nomeUsuario
     * @param matricula
     * @param centroCusto
     * @param motivo
     * @param localidade
     * @param andar
     * @param sala
     * @param estado
     * @param obs
     * @param vaiPara
     * @param aprovador
     * @return retorna o codigo html para formar um formulario com dados preenchidos
     */
    private String retornaFormulario(String modo, String ordem, String patrimonio, String nomeCoisa, String nomeSolicitante, String nomeUsuario, String matricula, int centroCusto, String motivo, String localidade, String andar, String sala, String estado, String obs, String vaiPara, String aprovador){
        
        String formulario = String.format("                        <div class=\"card justify-content-center\" style=\"width: 80rem;\">\n" +
"                            <form class=\"row g-3 needs-validation\" novalidate action=\"Controller\" method=\"GET\">\n" +
"                                <input type=\"hidden\" name=\"ordem\" value=\"salvar\">\n" +
"                                <input type=\"hidden\" name=\"autor\" value=\"Ric\">\n" +
"                                <input type=\"hidden\" name=\"modo\" value=\"preencher\">\n" +
"                                <input type=\"hidden\" name=\"id\" value=\"\">\n" +
"                                <input type=\"hidden\" name=\"key\" value=\"94ru9484058043958\"> \n" +
"                                \n" +
"                              <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom01\" class=\"form-label\">Patrimônio</label>\n" +
"                                <input type=\"text\" name=\"patrimonio\" class=\"form-control\" id=\"validationCustom01\" placeholder=\"00000001\"  required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                              </div>\n" +
"                              <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Objeto</label>\n" +
"                                <input type=\"text\" name=\"coisa\" class=\"form-control\" id=\"validationCustom02\" placeholder=\"Notebook Dell 5020\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                              </div>\n" +
"                                \n" +
"                             <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Solicitante</label>\n" +
"                                <input type=\"text\" name=\"solicitante\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"Fulano de Tal\" pattern=\"[A-Za-z ']{4,}\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                             </div>   \n" +
"                                \n" +
"                             <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Nome do usuário</label>\n" +
"                                <input type=\"text\" name=\"usuario\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"Ciclano Junior\" pattern=\"[A-Za-z ']{4,}\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                             </div>      \n" +
"                                \n" +
"                             <div class=\"col-md-4\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Matrícula</label>\n" +
"                                <input type=\"text\" name=\"matricula\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"e9999991\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                             </div>      \n" +
"                                   \n" +
"                             <div class=\"col-md-3\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Centro de custo</label>\n" +
"                                <input type=\"text\" name=\"centro\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"4927\" required>\n" +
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
"                                <input type=\"text\" name=\"estadoequipamento\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"quebrado\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                           </div>     \n" +
"                                    \n" +
"                            <div class=\"col-md-3\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Local</label>\n" +
"                                <input type=\"text\" name=\"Localidade\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"Treze de Maio\" required>\n" +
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
"                            <div class=\"col-md-2\">\n" +
"                                <label for=\"validationCustom02\" class=\"form-label\">Data</label>\n" +
"                                <input type=\"text\" name=\"data\" class=\"form-control\" id=\"validationCustom02\"  placeholder=\"20/12/2024\" required>\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                           </div>         \n" +
"                                \n" +
"                              \n" +
"                              <div class=\"col-md-6\">\n" +
"                                <label for=\"validationCustom03\" class=\"form-label\">Motivo movimentação.</label>\n" +
"                                <input type=\"text\" name=\"motivo\" class=\"form-control\" id=\"validationCustom03\" placeholder=\"Devolucao quebrado\" maxlength=\"90\" required>\n" +
"                                <div class=\"invalid-feedback\">\n" +
"                                  Please provide a valid city.\n" +
"                                </div>\n" +
"                              </div>\n" +
"                              <div class=\"col-md-3\">\n" +
"                                <label for=\"validationCustom04\" class=\"form-label\">Vai para</label>\n" +
"                                <select class=\"form-select\" name=\"vaipara\" id=\"validationCustom04\" required>\n" +
"                                  <option selected value=\"estoque\">Estoque</option>\n" +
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
"                                <input type=\"text\" name=\"obs\" class=\"form-control\" id=\"validationCustom05\" maxlength=\"250\">\n" +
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
"                                <button class=\"btn btn-primary\" type=\"submit\">Salvar</button>\n" +
"                              </div>\n" +
"                            </form>\n" +
"                        </div>\n" +
"                        ");
        
        
        return formulario;
    }
    
    
    
    public String retornaResumoResultadosLinks(String contendo){
         if(contendo.isEmpty())
             return "";
         BancoDAO bd = new BancoDAO();
         Connection conexao = bd.conectaPublica();
         StringBuilder sb = new StringBuilder();
         String nome;
         Integer id = 0;
         try{
             
             // Executa a consulta SQL
             String query = "SELECT * FROM coisas WHERE patrimonio=?";
             PreparedStatement guarda = conexao.prepareStatement(query);
             guarda.setString(1, contendo);
             ResultSet rs = guarda.executeQuery();
             // Itera sobre os resultados e imprime cada nome
             while (rs.next()) {
                    nome = rs.getString("nome_coisa");
                    id = rs.getInt("id");
                    sb.append("<a href='");
                    sb.append("/EstoqueStore/Controller?ordem=abrir&iauth_platformapc=Aa3cgFg1KrP_vRdtSD08lHozXmGDSX94RfP1Fh_FJdVmcQYNAWv89zwcYYwM_CRf9eW9VvIQvD55Ag7Cok5EpobFX6IAYY&produtoid=");
                    sb.append(id);
                    sb.append("'>");
                    sb.append(nome);
                    sb.append("</a><BR>");
             }
             rs.close();
             guarda.close();
             conexao.close();
         }
         catch(Exception e){
             return "Erro: ocorreu um erro ao juntar strings retornadas da consulta por "+ contendo +" pois: "+e;
         }
         return sb.toString();
    }
    
    public String retornarHTMLBusca(String preValor, String nomeBotao){
        return "                  <center>\n" +
"                      <p/>\n" +
"                      <p/>\n" +
"                      <p/>\n" +
"                      <p/>\n" +
"                      <div class=\"card justify-content-center\" style=\"width: 80rem;\">\n" +
"                          <form class=\"row g-3 needs-validation\" novalidate action=\"Controller\" method=\"GET\">\n" +
"                          <input type=\"hidden\" name=\"ordem\" value=\"pesquisar\">\n" +
"                          <input type=\"hidden\" name=\"tela\" value=\"primeira\">\n" +
"                          &nbsp; &nbsp; &nbsp; &nbsp;\n" +
"                          <div class=\"row\">\n" +
"                              <div class=\"col-md-2\">\n" +
"                               <label for=\"validationCustom04\" class=\"form-label\">Buscar por</label>\n" +
"                                <select class=\"form-select\" name=\"procurarpor\" id=\"validationCustom04\" required>\n" +
"                                  <option selected value=\"patrimonio\">Patrimonio</option>\n" +
"                                  <option value=\"nome\">Nome</option>\n" +
"                                </select>\n" +
"                              </div> \n" +
"                               \n" +
"                               <div class=\"col-md\">\n" +
"                                <label for=\"validationCustom01\" class=\"form-label\">Esse objeto</label>\n" +
"                                <input type=\"text\" name=\"coisa\" class=\"form-control\" id=\"validationCustom01\" value=\""+preValor+"\" required> &nbsp; &nbsp;\n" +
"                                <div class=\"valid-feedback\">\n" +
"                                  Looks good!\n" +
"                                </div>\n" +
"                               </div>\n" +
"                                \n" +
"                              <br>\n" +
"                              <center> <button class=\"btn btn-primary\" type=\"submit\" style=\"width: 10%\" >"+nomeBotao+"</button></center>\n" +
"                               &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;\n" +
"                               \n" +
"                             </div>\n" +
"                          </form>\n" +
"                      </div>\n" +
"                  </center>     ";
    }
    
    
    
    
    
    
    
    
}
