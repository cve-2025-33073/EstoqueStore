package com.javanunes.estoquestore;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.Clock;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author ricardo
 */

public class BancoDAO {
    
    private final String usuario = "root";
    private final String senha = "militaresgays";
    private final String database = "estoque";
    private final String host = "localhost";
    private final int porta = 3306;
    
    
    private String getUsuario() {
        return usuario;
    }

    private String getSenha() {
        return senha;
    }

    private String getDatabase() {
        return database;
    }

    private String getHost() {
        return host;
    }
    
    private int getPorta() {
        return porta;
    }
   
  /**
   * 
   * @return retorna o handler de conexão para o banco em questão
   * nao se esqueça de fechar as conexoes que abre!
   */
   protected Connection conecta(){
       Connection conexao;
       try{
         Class.forName("com.mysql.cj.jdbc.Driver");
         conexao = DriverManager.getConnection("jdbc:mysql://"+getHost()+":"+getPorta()+"/"+getDatabase(), getUsuario(), getSenha());
         return conexao;
       }
       catch(Exception e){
         System.out.println("Erro ao conectar no banco: "+e);
         return null;
       }
   }
   
   public Connection conectaPublica(){
       Connection conexao;
       try{
         Class.forName("com.mysql.cj.jdbc.Driver");
         conexao = DriverManager.getConnection("jdbc:mysql://"+getHost()+":"+getPorta()+"/"+getDatabase(), getUsuario(), getSenha());
         return conexao;
       }
       catch(Exception e){
         System.out.println("Erro ao conectar no banco por classe externa: "+e);
         return null;
       }
   }
   
   
   private int query(String query){
       try{
         Connection conexao = conecta();
         Statement declaracao = conexao.createStatement();
         declaracao.executeUpdate(query);
         declaracao.close();
         conexao.close();
         return 0;
       }
       catch(Exception e){
           System.out.println("Erro ao executar query declarada(Statement) no banco: "+e);
           return 1;
       }
   }
   
   
   private String esqueletoTabelaCoisas(){
        String tabelaCoisas="CREATE TABLE IF NOT EXISTS coisas (\n" +
        "    id INT PRIMARY KEY AUTO_INCREMENT,\n" +
        "    patrimonio VARCHAR(20) UNIQUE,\n" +
        "    nome_coisa VARCHAR(100),\n" +
        "    nome_solicitante VARCHAR(140),\n" +
        "    nome_usuario VARCHAR(140),\n" +
        "    matricula_usuario VARCHAR(10),\n" +
        "    centro_custo INT(6),\n" +
        "    motivo_movimentacao VARCHAR(200),\n" +
        "    localidade VARCHAR(90),\n" +
        "    andar VARCHAR(10),\n" +
        "    sala VARCHAR(20),\n" +
        "    setor VARCHAR(40),\n" +                
        "    estado VARCHAR(50),\n" +
        "    obs VARCHAR(200),\n" +
        "    data_hora VARCHAR(20),\n" +
        "    vai_para VARCHAR(20),\n" +
        "    status INT(4),\n" +
        "    aprovado_por VARCHAR(140),\n" +
        "    mexido_por VARCHAR(140)\n" +                
        ");";
       return  tabelaCoisas; 
   }
    
  private String esqueletoTabelaHistorico(){
       String tabelaHistorico="CREATE TABLE IF NOT EXISTS historico (\n" +
        "    id INT PRIMARY KEY AUTO_INCREMENT,\n" +
        "    id_coisas INT,\n" +
        "    nome VARCHAR(100),\n" +
        "    patrimonio VARCHAR(20),\n" +
        "    ocorrido VARCHAR(400),\n" +
        "    data_hora VARCHAR(20),\n" +
        "    FOREIGN KEY (id_coisas) REFERENCES coisas(id) ON DELETE CASCADE\n" +
        ");";
      return tabelaHistorico;
  }
   
  private String esqueletoTabelaUsuarios(){
       String tabelaUsuarios="CREATE TABLE IF NOT EXISTS usuarios (\n" +
        "    id INT PRIMARY KEY AUTO_INCREMENT,\n" +
        "    identificador VARCHAR(555) UNIQUE,\n" +
        "    senha VARCHAR(100),\n" +
        "    tipo VARCHAR(11),\n" +
        "    data_hora VARCHAR(20)\n" +
        ");";
      return tabelaUsuarios;
  }
  
  public String getData(){
      Date dt = new Date();
      SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
      return sdf.format(dt);
  }

  public String getDataHora(){
      Date dt = new Date();
      SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm");
      return sdf.format(dt);
  }
  
  public void iniciar(){
      try{
          query(esqueletoTabelaCoisas());
          query(esqueletoTabelaHistorico());
          query(esqueletoTabelaUsuarios());
      }
      catch(Exception e){
          System.out.println("Não foi possivel criar as tabelas principais, crie o banco estoque primeiro: "+e);
      }
  }

  public String getPatrimonioSemZeroEsquerda(String patrimonio){
      int quantidadeZerosEsquerda = 0;
      if(patrimonio.matches("^\\d+$")){
           int numero = Integer.parseInt(patrimonio);
           return String.valueOf(numero);
      }
      if( patrimonio.matches("^0*[a-zA-Z]*") ){
           Pattern pattern = Pattern.compile("^0*");
           Matcher matcher = pattern.matcher(patrimonio);
           if (matcher.find()) {
             quantidadeZerosEsquerda = matcher.group(0).length();
             return patrimonio.substring(quantidadeZerosEsquerda);
           } 
      } 
      return patrimonio;
  }
  
  public int salvar(String patrimonio, String nomeCoisa, String nomeSolicitante, String nomeUsuario, String matricula, int centroCusto, String motivo, String localidade, String andar, String sala, String setor ,String estado, String obs, String vaiPara, String aprovador, String mexidoPor){
     if(!patrimonio.isEmpty() && !nomeCoisa.isEmpty()){
         try{
             Connection conexao = conecta();
             int ultimoIdInserido =  0;
             
             patrimonio = getPatrimonioSemZeroEsquerda(patrimonio);
             
             PreparedStatement guarda = conexao.prepareStatement("INSERT INTO coisas(patrimonio, nome_coisa, nome_solicitante, nome_usuario, matricula_usuario, centro_custo, motivo_movimentacao, localidade, andar, sala, setor,  estado, obs, data_hora, vai_para, status, aprovado_por, mexido_por) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",    Statement.RETURN_GENERATED_KEYS );
             guarda.setString(1, patrimonio);
             guarda.setString(2, nomeCoisa);
             guarda.setString(3, nomeSolicitante);
             guarda.setString(4, nomeUsuario);
             guarda.setString(5, matricula);
             guarda.setInt(6, centroCusto);
             guarda.setString(7, motivo);
             guarda.setString(8, localidade);
             guarda.setString(9, andar);
             guarda.setString(10, sala);
             guarda.setString(11, setor);
             guarda.setString(12, estado);
             guarda.setString(13, obs);
             guarda.setString(14, getData());
             guarda.setString(15, vaiPara);
             guarda.setInt(16, 0000);
             guarda.setString(17, aprovador);
             guarda.setString(18, mexidoPor);
             int linhasInserida = guarda.executeUpdate();
             System.out.println("Criado por "+mexidoPor);
                         
             if (linhasInserida > 0) {
                ResultSet resultado = guarda.getGeneratedKeys();
                if (resultado.next()) {
                    ultimoIdInserido = resultado.getInt(1);
                    System.out.println("O ID gerado é: " + ultimoIdInserido);
                }
             }
             
             guarda.close();
             conexao.close();
             return ultimoIdInserido;
         }
         catch(Exception e){
             System.out.println("ERRO DE SALVA: Houve um erro ao salvar o as coisas aprovadas por "+aprovador+" pois "+e);
             return 0;
         }
     }
     return 0;
  }
  
    
    public String getQualquerCoisaEnquanto(String campo, String vale, String campoRequeridoValor){
        if(campo.isEmpty() || campoRequeridoValor.isEmpty())
          return "";
        Connection conexao = conecta();
        String valor="";
        Integer valorInt = 0;
        boolean isNumero = false;
        String query = "SELECT * FROM coisas WHERE "+campo+"=?";
        try{
           PreparedStatement guarda = conexao.prepareStatement(query);
          
           guarda.setString(1, vale);
           
           ResultSet rs = guarda.executeQuery();
           
           System.out.printf("Query que nos chegou -> %s\n", guarda);
           
           if(campoRequeridoValor.equals("id") || campoRequeridoValor.equals("centro_custo") || campoRequeridoValor.equals("status")  ){
               System.out.println("Campo buscado foi un inteiro");
               isNumero = true;
               if (rs.next()){
                  System.out.println("Eu quero o valor de "+campoRequeridoValor);
                  valorInt  = rs.getInt(campoRequeridoValor);                    
               }
           }
           else{
              if (rs.next()){
                  valor  = rs.getString(campoRequeridoValor);                    
              }  
           }
           
           rs.close();
           guarda.close();
           conexao.close();
          
           if(isNumero){
               return String.valueOf(valorInt); 
           }
           return valor;
           
        }
        catch(Exception e){
            System.out.println("Erro ao conseguir valor de qualquer campo enquanto  "+campo+" = "+ vale + " para conhecer "+campoRequeridoValor +" pois -> "+e.getMessage());
            return "Erro ao conseguir valor de qualquer campo enquanto  "+campo+" = "+ vale + " para conhecer "+campoRequeridoValor +" pois -> "+e;
        }
    }    
  
  
    public String getQualquerCoisaEnquantoValeInt(String campo, int vale, String campoRequeridoValor){
        if(campo.isEmpty() || campoRequeridoValor.isEmpty())
          return "";
        Connection conexao = conecta();
        String valor="";
        Integer valorInt = 0;
        boolean isNumero = false;
        String query = "SELECT * FROM coisas WHERE "+campo+"=?";
        try{
           PreparedStatement guarda = conexao.prepareStatement(query);
          
           guarda.setInt(1, vale);
           
           ResultSet rs = guarda.executeQuery();
           
           System.out.printf("iQuery que nos chegou -> %s\n", guarda);

           System.out.println("iCampo buscado foi um inteiro");
           isNumero = true;
           if (rs.next()){
              System.out.println("iEu quero o valor de "+campoRequeridoValor);
              valor = rs.getString(campoRequeridoValor);                    
           }
           
           rs.close();
           guarda.close();
           conexao.close();

           return valor;
           
        }
        catch(Exception e){
            System.out.println("iErro ao conseguir valor de qualquer campo enquanto  "+campo+" = "+ vale + " para conhecer "+campoRequeridoValor +" pois -> "+e.getMessage());
            return "iErro ao conseguir valor de qualquer campo enquanto  "+campo+" = "+ vale + " para conhecer "+campoRequeridoValor +" pois -> "+e;
        }
    }  
  
    public String getQualquerCoisaBancosEnquantoValeInt(String campo, int vale, String campoRequeridoValor, String bancoDados){
        if(campo.isEmpty() || campoRequeridoValor.isEmpty())
          return "";
        Connection conexao = conecta();
        String valor="";
        Integer valorInt = 0;
        boolean isNumero = false;
        String query = "SELECT * FROM "+bancoDados+" WHERE "+campo+"=?";
        try{
           PreparedStatement guarda = conexao.prepareStatement(query);
          
           guarda.setInt(1, vale);
           
           ResultSet rs = guarda.executeQuery();
           
           System.out.printf("iQuery que nos chegou -> %s\n", guarda);

           System.out.println("iCampo buscado foi um inteiro");
           isNumero = true;
           if (rs.next()){
              System.out.println("iEu quero o valor de "+campoRequeridoValor);
              valor = rs.getString(campoRequeridoValor);                    
           }
           
           rs.close();
           guarda.close();
           conexao.close();

           return valor;
           
        }
        catch(Exception e){
            System.out.println("iErro ao conseguir valor de qualquer campo enquanto  "+campo+" = "+ vale + " para conhecer "+campoRequeridoValor +" pois -> "+e.getMessage());
            return "iErro ao conseguir valor de qualquer campo enquanto  "+campo+" = "+ vale + " para conhecer "+campoRequeridoValor +" pois -> "+e;
        }
    }
    
    public Integer getNumeroLinhasTabela(String nomeTabela){
        if(nomeTabela.isEmpty() || nomeTabela == null || nomeTabela.length() > 90 || nomeTabela.contains(" "))
            return 0;
        try{
            Connection conexao = conecta();
            String query = "SELECT COUNT(*) FROM "+nomeTabela;
            Integer linhas = 0;
            PreparedStatement guarda = conexao.prepareStatement(query);
            ResultSet rs = guarda.executeQuery();
            if(rs.next()){
                linhas = rs.getInt(1);
            }
            rs.close();
            guarda.close();
            conexao.close();
            return linhas;
        }
        catch(Exception e){
            System.out.printf("Nao consegui ver quantas entradas tem a tabela %s pois %s\n",nomeTabela,e);
            return 0;
        }
    }
    
    public boolean deleteQualquerCoisaNaTabelaId(String tabela, int id){
        if(tabela.equals("usuarios") && id == 1){
            System.out.println("Não se pode deletar o primeiro deus");
            return false;
        }
        if(tabela.contains(" "))
            return false;
        try{
            Connection conexao = conecta();
            String query="DELETE FROM ? WHERE id=?";
            PreparedStatement guarda = conexao.prepareStatement(query);
            guarda.setString(1, tabela);
            guarda.setInt(1, id);
            guarda.executeQuery();
            return true;
        }
        catch(Exception e){
            System.out.printf("Erro ao tentar deletar usando um id na tabela %s pois %s\n",tabela,e);
            return false;
        }        
    }
    
    
    public String getNomeUsuario(String patrimonio){
        if(patrimonio.isEmpty())
          return "";
        Connection conexao = conecta();
        String valor="";
        String query = "SELECT * FROM coisas WHERE patrimonio=?";
        try{
           PreparedStatement guarda = conexao.prepareStatement(query);
           guarda.setString(1, patrimonio);
           ResultSet rs = guarda.executeQuery();
           if (rs.next()){
               valor = rs.getString("nome_usuario");                    
           }
           rs.close();
           guarda.close();
           conexao.close();
           return valor;
        }
        catch(Exception e){
            return "";
        }
    }
    
    public String getHistoricoPorCoisaId(Integer idCoisa, Connection conexao){
        if(idCoisa == null)
            return "";
        String historicoMaisData="";
        try{
           String query = "SELECT * FROM historico WHERE id_coisas=?";
           PreparedStatement guarda = conexao.prepareStatement(query);
           guarda.setInt(1, idCoisa);
           ResultSet rs = guarda.executeQuery();
           if (rs.next()){
                historicoMaisData = "H:>";
                historicoMaisData += rs.getString("ocorrido");
                historicoMaisData += " em ";
                historicoMaisData += rs.getString("data_hora");
                historicoMaisData += ";\n";
           }
           return historicoMaisData; 
        }
        catch(Exception e){
           System.out.println("Erro ao pegar historico porque "+e);
           return "";
        }
    }
    
    public String getNomeSolicitante(String patrimonio){
        if(patrimonio.isEmpty())
          return "";
        Connection conexao = conecta();
        String valor="";
        String query = "SELECT * FROM coisas WHERE patrimonio=?";
        try{
           PreparedStatement guarda = conexao.prepareStatement(query);
           guarda.setString(1, patrimonio);
           ResultSet rs = guarda.executeQuery();
           if (rs.next()){
               valor = rs.getString("nome_solicitante");                    
           }
           rs.close();
           guarda.close();
           conexao.close();
           return valor;
        }
        catch(Exception e){
            return "";
        }
    }   
    
    public Integer getIdPatrimonio(String patrimonio){
         try{
        System.out.println("procurando patrimonio ids");
        System.out.println("vamos!");
        if(patrimonio.isEmpty()){
            System.out.println("Patrimonio chegou vazio, aí não tem como eu saber nada sobre, nem id");
            return 0;
        }
        System.out.println("declarando integer");
        Integer valor;
       
            System.out.println("se maior que 10 o ret");
            if(getQualquerCoisaEnquanto("patrimonio", patrimonio, "id").length() > 10){
                // então houve mensagem de erro pois numero seria menor que 10 caracteres
                return 0;
            }
            System.out.println("se vazio o ret");
            if(getQualquerCoisaEnquanto("patrimonio", patrimonio, "id").isEmpty())
                return 0;
            
            System.out.println("se não vazio e convertido em int:");
            valor  = Integer.valueOf(getQualquerCoisaEnquanto("patrimonio", patrimonio, "id"));
            return valor;
        }
        catch(Exception e){
           System.out.println("getIdPatrimonio retornou um erro:"+e);
           e.printStackTrace();
           return 0;
        }
    }
    
    public String getHistoricoPorPatrimonio(String patrimonio){
        if(patrimonio.isEmpty() || patrimonio == null || patrimonio.contains(" ") || patrimonio.length()> 11)
            return "nada";
        StringBuilder sb = new StringBuilder();
        
        int idCoisa = 0; 
        idCoisa = getIdPatrimonio(patrimonio);
        
        if(idCoisa < 1)
            return "nada";
        
        try{
            Connection conexao = conecta();
            String query = "SELECT * FROM historico WHERE id_coisas=?";
            PreparedStatement guarda = conexao.prepareStatement(query);
            guarda.setInt(1, idCoisa);
            ResultSet rs = guarda.executeQuery();
            System.out.println("Obtendo historico de "+patrimonio);
            while(rs.next()){
               sb.append("<br>Em ");
               sb.append(rs.getString("data_hora"));
               sb.append(" O objeto ");
               sb.append(rs.getString("ocorrido"));   
               sb.append("<br><br>");   
            }
            rs.close();
            guarda.close();
            conexao.close();
            return sb.toString();
            
        }
        catch(Exception e){
            System.out.println("com.javanunes.estoquestore.BancoDAO.getHistoricoPorPatrimonio(): "+e);
            return "nulo";
        }
    }
    
    
    public int salvarHistorico(int chaveEstrangeiraCoisaId, String patrimonio, String nomeCoisa, String nomeSolicitante, String nomeUsuario, String matricula, int centroCusto, String motivo, String localidade, String andar, String sala, String setor, String estado, String obs, String vaiPara, String aprovador, String fez, String mexidoPor){
     if(!patrimonio.isEmpty() && !nomeCoisa.isEmpty() && chaveEstrangeiraCoisaId > 0 ){
         try{
             Connection conexao = conecta();
             StringBuilder sb = new StringBuilder();
             int ultimoIdInserido =  0;
             
             sb.append("O(a) ");
             sb.append(nomeCoisa);
             sb.append(" solicitado por ");
             sb.append(nomeSolicitante);
             sb.append(" para ");
             sb.append(nomeUsuario);
             sb.append(" que tinha a matricula ");
             sb.append(matricula);
             sb.append(" que era do centro de custo ");
             sb.append(centroCusto);
             sb.append(" solicitou pois houve ");
             sb.append(motivo);
             sb.append(" na ");
             sb.append(" andar ");
             sb.append(andar);
             sb.append(" na sala nome ");
             sb.append(sala);             
             sb.append("");
             sb.append(" do setor de ");
             sb.append(setor);   
             sb.append(" "); 
             sb.append(" , o equipamento estava ");
             sb.append(estado);
             sb.append(" e ia para o ");
             sb.append(vaiPara);
             sb.append(".\n aprovado por ");
             sb.append(aprovador);
             sb.append(" , por isso ele(a) ");
             sb.append(fez);
             sb.append(" e ");
             sb.append(mexidoPor);
             sb.append(" atualizou/inseriu no sistema.");
                     
             PreparedStatement guarda = conexao.prepareStatement("INSERT INTO historico(id_coisas, nome, ocorrido, data_hora) VALUES(?,?,?,?)",  Statement.RETURN_GENERATED_KEYS );
             guarda.setInt(1, chaveEstrangeiraCoisaId);
             guarda.setString(2, nomeCoisa);
             guarda.setString(3, sb.toString());
             guarda.setString(4, getData());
             System.out.println("Tentou atualizar a coisa às "+getData());
             int linhasInserida = guarda.executeUpdate();
                         
             if (linhasInserida > 0) {
                ResultSet resultado = guarda.getGeneratedKeys();
                if (resultado.next()) {
                    ultimoIdInserido = resultado.getInt(1);
                    System.out.println("O ID gerado historico é: " + ultimoIdInserido);
                }
             }
             
             guarda.close();
             conexao.close();
             return ultimoIdInserido;
         }
         catch(Exception e){
             System.out.println("----> Ouve um erro ao salvar o histórico: "+e);
             return 0;
         }
     }
     return 0;
  }
  
  public void setAtualizacaoCampoEquantoId(String nomeCampo, String valorCampo, String naTabela, Integer enquantoId){
     try{
        Connection conexao = conecta();
        String query="UPDATE "+naTabela+" SET "+nomeCampo+"=? WHERE id=?";
        PreparedStatement guarda = conexao.prepareStatement(query);
        guarda.setString(1, valorCampo);
        guarda.setInt(2, enquantoId);
        System.out.printf("TABELA %s , campo %s, valendo === %s , atualizado com resulado %d\n",naTabela, nomeCampo,  valorCampo, guarda.executeUpdate());
        guarda.close();
        conexao.close();
        valorCampo="";
        nomeCampo="";
        naTabela="";
        enquantoId=0;
     }
     catch(Exception e){
        System.out.println("setAtualizacaoCampoEquantoId nao conseguiu atualizar campo pois "+e);
     }
  }  

  
    public void setAtualizacaoCampoIntEquantoId(String nomeCampoInt, int valorCampoInt, String naTabela, int enquantoId){
     try{
        Connection conexao = conecta();
        String query="UPDATE "+naTabela+" SET "+nomeCampoInt+"=? WHERE id=?";
        PreparedStatement guarda = conexao.prepareStatement(query);
        guarda.setInt(1, valorCampoInt);
        guarda.setInt(2, enquantoId);
        System.out.printf("TABELA %s , campo %s, valendo === %d , atualizado com resulado %d\n",naTabela, nomeCampoInt,  valorCampoInt, guarda.executeUpdate());
        guarda.close();
        conexao.close();
        valorCampoInt=0;
        nomeCampoInt="";
        naTabela="";
        enquantoId=0;
     }
     catch(Exception e){
        System.out.println("setAtualizacaoCampoIntEquantoId nao conseguiu atualizar campo pois "+e);
     }
  }  
  
  
  
  public int setAtualizacaoEstoquePorPatrimonio1(String patrimonio, String coisa, String solicitante, String usuario, String matricula, int centroCusto, String motivo, String localidade, String setor, String estado, String obs, String vaiPara, String mexidoPor){
      if(patrimonio.isEmpty() || patrimonio == null)
          return 1;
      if(coisa.length() > 100 || coisa.isEmpty())
          return 2;
      if(solicitante.isEmpty() || solicitante.length() > 140)
          return 3;
      if(usuario.isEmpty() || usuario.length() > 140)
          return 4;
      if(matricula.isEmpty() || matricula.length() > 10)
          return 5;
      
      try{
           setAtualizacaoCampoIntEquantoId("centro_custo", centroCusto, "coisas", getIdPatrimonio(patrimonio));
           
           Connection conexao = conecta();
           String query="UPDATE coisas SET nome_coisa=? , nome_solicitante=? , nome_usuario=? , matricula_usuario=? , centro_custo=?, motivo_movimentacao=? , localidade=? , setor=?, estado=? , obs=? , vai_para=?, mexido_por=? WHERE patrimonio=?";
           PreparedStatement guarda = conexao.prepareStatement(query);
          
           guarda.setString(1, coisa);
           guarda.setString(2, solicitante);
           guarda.setString(3, usuario);
           guarda.setString(4, matricula);
           guarda.setInt(5, centroCusto);
           guarda.setString(6, motivo);
           guarda.setString(7, localidade);
           guarda.setString(8, setor);
           guarda.setString(9, estado);
           guarda.setString(10, obs);
           guarda.setString(11, vaiPara);
           guarda.setString(12, mexidoPor);
           guarda.setString(13, patrimonio);
           int linhasInserida = guarda.executeUpdate();
           guarda.close();
           conexao.close();
           return 0;
      }
      catch(Exception e){
          System.out.println("Erro ao atualizar os dados do estoque pois "+e);
          return 12;
      } 
  }  
  
  
  
   
}
