/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.javanunes.estoquestore;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author ricardo
 */
public class LogonSecController extends BancoDAO {
    
    private final String NOME_COOKIE_IDENTIFICADOR_ESPERADO_USUARIO = "_kshilap";
    private final String NOME_COOKIE_LOGIN_USUARIO = "_baront";
    private final String LOGIN_INICIAL_SE_SEM_USUARIO_CADASTRADO = "root";
    private final int TAMANHO_MAXIMO_LETRAS_USUARIO = 50;
    
    
public String getMD5(String senhaDigitada) {
        try {
            // Cria uma instância do MessageDigest com o algoritmo MD5
            MessageDigest md = MessageDigest.getInstance("MD5");

            // Calcula o hash da senha
            byte[] messageDigest = md.digest(senhaDigitada.getBytes());

            // Converte o array de bytes em um número BigInteger
            BigInteger no = new BigInteger(1, messageDigest);

            // Converte o número BigInteger em uma string hexadecimal
            String hashTexto = no.toString(16);

            // Preenche com zeros à esquerda para garantir 32 caracteres
            while (hashTexto.length() < 32) {
                hashTexto = "0" +hashTexto;
            }
            if(hashTexto.length() > 0){
                System.out.printf("Senha criptografada ficou --> %s\n",hashTexto);
                return hashTexto;
            }   
        } 
        catch (Exception e) {
            System.out.println("Erro ao criptografar senha "+e);
            return "";
        }
        return "";
    }
   
   
   public void setCookieDumpUsuario(HttpServletResponse response, String identificador, String senhaMD5){
       Cookie cookie = new Cookie(NOME_COOKIE_IDENTIFICADOR_ESPERADO_USUARIO, "persona="+identificador+senhaMD5);

        // Configurando o cookie para ser acessível por todas as páginas do domínio
        cookie.setPath("/");

        // Adicionando o cookie à resposta
        response.addCookie(cookie);
        System.out.println("Colocado cookie pra merda -> "+identificador + " !\n");
        // Enviando uma resposta ao cliente (opcional)
        response.setContentType("text/html");
   }
   
   public String getCookieDumpUsuario(HttpServletRequest request){
        // Obtém todos os cookies enviados pelo cliente
        Cookie[] cookies = request.getCookies();

        // Verifica se o array de cookies não é nulo e se contém o cookie "Pessoa"
        if (cookies != null) {
            for (Cookie cookie:cookies) {
                if (cookie.getName().equals(NOME_COOKIE_IDENTIFICADOR_ESPERADO_USUARIO)) {
                    // Obtém o valor do cookie
                    String cookieValue = cookie.getValue();

                    // Supondo que o valor do cookie seja no formato "nome=João&idade=30"
                    // Utilize um mecanismo de parsing para extrair o valor de "nome"
                    // Aqui, usaremos uma abordagem simples de split#
                    String[] partes = cookieValue.split("&");
                    for(String parte:partes) {
                        String[] par = parte.split("=");
                        if (par[0].equals("persona")) {
                            String valor = par[1];
                            System.out.println("O identificado cookie usuario é " + valor);
                            return valor;
                        }
                    }
                }
            }
        }
        return "";
    }
   
    
   public void setCookieLogin(HttpServletResponse response, String login){
       Cookie cookie = new Cookie(NOME_COOKIE_LOGIN_USUARIO, "eusou="+login);

        // Configurando o cookie para ser acessível por todas as páginas do domínio
        cookie.setPath("/");

        // Adicionando o cookie à resposta
        response.addCookie(cookie);
        System.out.println("Colocado cookie pra merda -> "+login + " !\n");
        // Enviando uma resposta ao cliente (opcional)
        response.setContentType("text/html");
   }
   
   public String getCookieLogin(HttpServletRequest request){
        // Obtém todos os cookies enviados pelo cliente
        Cookie[] cookies = request.getCookies();

        // Verifica se o array de cookies não é nulo e se contém o cookie "Pessoa"
        if (cookies != null) {
            for (Cookie cookie:cookies) {
                if (cookie.getName().equals(NOME_COOKIE_LOGIN_USUARIO)) {
                    // Obtém o valor do cookie
                    String cookieValue = cookie.getValue();

                    // Supondo que o valor do cookie seja no formato "nome=João&idade=30"
                    // Utilize um mecanismo de parsing para extrair o valor de "nome"
                    // Aqui, usaremos uma abordagem simples de split#
                    String[] partes = cookieValue.split("&");
                    for(String parte:partes) {
                        String[] par = parte.split("=");
                        if (par[0].equals("eusou")) {
                            String valor = par[1];
                            System.out.println("O eusou cookie é " + valor);
                            return valor;
                        }
                    }
                }
            }
        }
        return "";
   }
   
   public String getUsuarioLogado(HttpServletRequest request){
       try{
           if(getCookieLogin(request).isEmpty())
               return "null";
           if(getCookieLogin(request).length()>140)
               return "null";
           
           return getCookieLogin(request);
       }
       catch(Exception e){
           return "null";
       }
   }
   
   public void logout(HttpServletResponse response, HttpServletRequest request){
       try{
          System.out.printf("Até logo %s !!!\n",getCookieLogin(request));
          setCookieLogin(response,"<");
          setCookieDumpUsuario(response,".#.#.#.#.#","<");
          response.sendRedirect("logon.jsp?ordem=logout&aviso=bye");
       }
       catch(Exception e){
           
       }
   }   

   
   public boolean isBancoUsuariosVirgem(){
       try{
           Connection conexao = conecta();
           int id = 0;
           String query = "SELECT * FROM usuarios WHERE  id<>0 LIMIT 2";
           PreparedStatement guarda = conexao.prepareStatement(query);
           ResultSet rs = guarda.executeQuery();
           if(rs.next()){
               System.out.println("O banco tem gente nele!");
               id = rs.getInt("id");
           }
           
           rs.close();
           guarda.close();
           conexao.close();
           if(id > 0){
               System.out.println("BANCO não É VIRGEM!");
               return false;
           }
           else{
               System.out.println("BANCO É VIRGEM!");
               return true;
           }
       }
       catch(Exception e){
           System.out.println("Não foi possivel ver se o BANCO É VIRGEM!");
           return false;
       }
   }   
   
   
    public String getSistemaUsuario(HttpServletRequest request){
       String userAgent = request.getHeader("User-Agent");

        // Processa o User-Agent para extrair informações sobre o sistema operacional
        // Exemplo simples usando expressões regulares para detectar sistemas comuns#
        if (userAgent.contains("Windows")) {
            return "Windows";
        } else if (userAgent.contains("Mac")) {
            return "MacOSX";
        } else if (userAgent.contains("Linux")) {
            return "Linux";
        } else {
            return "OS";
        }
    }
   
    public String getTempo(){
       try{
         SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy-hh:mm:ss");
         Date dt = new Date();
         return sdf.format(dt);
       }
       catch(Exception e){
           return "#####";
       }
    }
    
    public int getNumeroQualquer(){
       Random random = new Random();
       return random.nextInt(900)+1;
    }
    
    public String getIdentificadorUnicoUsuario(String login, String pathFoto,String email ,HttpServletRequest request){
       System.out.println("Criando identificador unico para usuario -> "+ login);
       return login + "#" + pathFoto + "#" + email + "#"+ getSistemaUsuario(request) + "#"+getNumeroQualquer() + "#"+ getTempo() + "#" + request.getRemoteAddr();
    }
    
    public String getUsuarioPorIdentificador(String identificador){
        if(identificador.isEmpty() || identificador == null)
            return "";
        String[] dadosIdentificador = identificador.split("#");
        return dadosIdentificador[0];
    }
    
    public int getIdSeExistirUsuario(String login){
        if(login.isEmpty() || login == null || login.length() > TAMANHO_MAXIMO_LETRAS_USUARIO)
            return 0;
        try{
           Connection conexao = conecta();
           int id = 0;
           String query = "SELECT * FROM usuarios WHERE  identificador LIKE ?";
           PreparedStatement guarda = conexao.prepareStatement(query);
           guarda.setString(1, login+"#%");
           ResultSet rs = guarda.executeQuery();
           if(rs.next()){
               System.out.println("Encontrado id para "+login);
               id = rs.getInt("id");
           }
           rs.close();
           guarda.close();
           conexao.close();
           return id;
               
        }
        catch(Exception e){
           return 0;  
        }
        
    }
    
    public String getIdentificadorCompletoPorLogin(String login){
        if(login.isEmpty() || login == null || login.length() > TAMANHO_MAXIMO_LETRAS_USUARIO)
            return "";
        try{
           Connection conexao = conecta();
           String identificador="";
           String query = "SELECT * FROM usuarios WHERE  identificador LIKE ?";
           PreparedStatement guarda = conexao.prepareStatement(query);
           guarda.setString(1, login+"#%");
           ResultSet rs = guarda.executeQuery();
           if(rs.next()){
               System.out.println("Encontrado identificador para "+login);
               identificador = rs.getString("identificador");
           }
           rs.close();
           guarda.close();
           conexao.close();
           return identificador;
               
        }
        catch(Exception e){
           return "";  
        }
        
    }
   
    public String getSenhaUsuarioPorId(int id){
        if(id < 1 )
            return "";
        
        try{
           Connection conexao = conecta();
           String senha = "";
           String query = "SELECT senha FROM usuarios WHERE  id=?";
           PreparedStatement guarda = conexao.prepareStatement(query);
           guarda.setInt(1, id);
           ResultSet rs = guarda.executeQuery();
           if(rs.next()){
               System.out.println("Encontrado senha para "+id);
               senha = rs.getString("senha");
           }
           rs.close();
           guarda.close();
           conexao.close();
           return senha;
               
        }
        catch(Exception e){
           return "";  
        }
        
    }
    
    
    
    public boolean setNovaSenha(String senhaVelha, String senhaNova, HttpServletRequest request){
        if(senhaVelha.isEmpty() || senhaVelha.length() > 50 || senhaVelha == null)
            return false;
        if(senhaNova.isEmpty() || senhaNova.length() > 50 || senhaNova == null)
            return false;
        
        int idUsuario = 0;
        String senhaSalva="";
        idUsuario = getIdSeExistirUsuario(getCookieLogin(request));
        senhaSalva = getSenhaUsuarioPorId(idUsuario);
        senhaVelha = getMD5(senhaVelha);
        senhaNova = getMD5(senhaNova);
        if(senhaVelha.equals(senhaSalva)){
            System.out.println("Senha digitada que usa é igual a do banco!");
            try{
                setAtualizacaoCampoEquantoId("senha", senhaNova, "usuarios", idUsuario);
                senhaSalva="";
                senhaVelha="";
                senhaNova="";
                return true;
            }
            catch(Exception e){
               System.out.printf("Nao deu pra atualizar a sua senha");
               return false;
            }
        }
        System.out.println("Senha ANTIGA ERRADA!");
        return false;
    }
    
    public boolean setNovoUsuario(String login, String senhaDigitada, String email, HttpServletRequest request){
        
        String tipoUsuario = "homem";
        
        if(login.length() > TAMANHO_MAXIMO_LETRAS_USUARIO || login.isEmpty() || login == null || senhaDigitada.isEmpty() || senhaDigitada == null )
            return false;
        if(login.length() < 3)
            return false;
        if(email.isEmpty() || email == null || email.length() > 50 || email.length() < 5)
            return false;
        if(getIdSeExistirUsuario(login) > 0)
            return false;
        
        System.out.printf("Parindo o %s, tamaho da senha é %d\n",login, senhaDigitada.length());
        
        if(isBancoUsuariosVirgem()){
            tipoUsuario="deus";
        }
        
        senhaDigitada = getMD5(senhaDigitada);
        login = getIdentificadorUnicoUsuario(login, senhaDigitada, email, request);
        try{
           Connection conexao = conecta();
           String query="INSERT INTO usuarios(identificador, senha, tipo, data_hora) VALUES(?, ?, ?, ?)";
           PreparedStatement guarda = conexao.prepareStatement(query);
           guarda.setString(1,login);
           guarda.setString(2,senhaDigitada);
           guarda.setString(3,tipoUsuario);
           guarda.setString(4, getData());
           guarda.executeUpdate();
           System.out.printf("Parido o %s, tamaho da senha é %d\n",login, senhaDigitada.length());
           guarda.close();
           conexao.close();
           return true;
        }
        catch(Exception e){
           System.out.printf("Erro na criação do usuario %s pois %s\n",login,e);
           return false;
        }
   }
    
   public int setTipoUsuario(String tipo, String usuario){
       if(tipo.isEmpty() || usuario.isEmpty() || tipo == null ||usuario == null)
           return 1;
       int usuarioId = 0;
       usuarioId = getIdSeExistirUsuario(usuario);
       if(usuarioId==1)
           return 2;
       if(tipo.equals("deus") || tipo.equals("alma") || tipo.equals("homem") || tipo.equals("inseto") ){
           setAtualizacaoCampoEquantoId("tipo", tipo, "usuarios", usuarioId);
           return 0;
       }
       return 3;
   } 
   
   public boolean isLoginSenhaCorretos(String login, String senhaDigitada){
        try {
            if(login.length() > TAMANHO_MAXIMO_LETRAS_USUARIO || login.isEmpty() || login == null || senhaDigitada.isEmpty() || senhaDigitada == null )
                return false;
            if(login.length() < 3)
                return false;
            Thread.sleep(3000);
            String senhaSalva="";
            iniciar();
            System.out.printf("SENHA NOCRI %s\n",senhaDigitada);
            senhaDigitada = getMD5(senhaDigitada);
            senhaSalva = getSenhaUsuarioPorId(getIdSeExistirUsuario(login));
            
            System.out.printf("SENHA BANCO %s\n",senhaSalva);
            System.out.printf("SENHA DIGIT %s\n",senhaDigitada);
            
            if(senhaDigitada.equals(senhaSalva) && !senhaSalva.isEmpty()){
                System.out.println("@Usuário "+login+" OK!");
                return true;
            }
            System.out.println("@Usuário "+login+" negado!");
            return false;
        } catch (InterruptedException ex) {
            Logger.getLogger(LogonSecController.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
   }
    
   public void setUsuarioAtenticadoMandarCookies(String login, String senhaDigitada,HttpServletResponse response){
       if( isLoginSenhaCorretos(login, senhaDigitada) ){
           String identificador = "";
           identificador = getIdentificadorCompletoPorLogin(login);
           setCookieDumpUsuario(response, identificador, getMD5(senhaDigitada));
           setCookieLogin(response, login);
       } 
   }
    
   public boolean isLogado(HttpServletRequest request){
       String loginConseguido ="";
       String identificadorConseguido="";
       String identificadorReal = "";
       String identificadorRealMaisSenhaMD5="";
       String senhaMD5 = "";
       int idUsuario = 0;
       try{
         identificadorConseguido = getCookieDumpUsuario(request);
         loginConseguido = getCookieLogin(request);
         identificadorReal = getIdentificadorCompletoPorLogin(loginConseguido);
         senhaMD5 = getSenhaUsuarioPorId( getIdSeExistirUsuario(loginConseguido)   );
         identificadorRealMaisSenhaMD5 = identificadorReal + senhaMD5;
         
                  System.out.printf("@:Identificador conseguido: >>%s<<\n",identificadorConseguido);
             System.out.printf("@:Identificador real: >>%s<<\n",identificadorRealMaisSenhaMD5);
         
         if(identificadorConseguido.equals(identificadorRealMaisSenhaMD5) && !identificadorRealMaisSenhaMD5.isEmpty()){
             System.out.printf("usuário %s autorizado aqui!!!\n", loginConseguido );
             System.out.printf("@Identificador conseguido: >>%s<<\n",identificadorConseguido);
             System.out.printf("@Identificador real: >>%s<<\n",identificadorRealMaisSenhaMD5);
             senhaMD5="";
             identificadorRealMaisSenhaMD5="";
             return true;
         }
         else{
             System.out.printf("Alerta: usuário %s é invasor!!!\n", loginConseguido );
             senhaMD5="";
             identificadorRealMaisSenhaMD5="";
             return false;
         }
       }
       catch(Exception e){
           System.out.printf("Não deu pra deixar %s atuar no nosso sistema pois %s\n", loginConseguido,e);
           return false;
       }
   }
   
   public boolean isTipoUsuario(String tipo, HttpServletRequest request){
       if(!tipo.equals("deus") && !tipo.equals("alma") && !tipo.equals("homem") && !tipo.equals("inseto"))
           return false;
       try{
           String usuarioLogado="";
           String tipoSalvo="";
           int idUsuario=0;
           if(isLogado(request)){
              usuarioLogado = getCookieLogin(request);
              idUsuario = getIdSeExistirUsuario(usuarioLogado);
              tipoSalvo=getQualquerCoisaBancosEnquantoValeInt("id", idUsuario, "tipo","usuarios");
              System.out.println("Tipo do usuairo logado é "+tipoSalvo);
              if(tipo.equals(tipoSalvo))
                  return true;
              return false;
           }
       }
       catch(Exception e){
           return false;
       }
       return false;
   }
   
   public boolean deleteUsuario(String usuario){
       int idUser = 0;
       if(usuario.isEmpty() || usuario == null)
           return false;
       if(usuario.length() > 555)
           return false;
       idUser = getIdSeExistirUsuario(usuario);
       if(idUser > 0){
           if(idUser == 1){
              System.out.println("Não se pode deletar o usuário máximo que é um deus");
              return false;
           }
           try{
              return deleteQualquerCoisaNaTabelaId("usuarios", idUser);
           }
           catch(Exception e){
               System.out.printf("Tentativa de matar %s frustada pois %s", usuario, e);
               return false;
           }
       }
       return false;
   }
   
    
}
