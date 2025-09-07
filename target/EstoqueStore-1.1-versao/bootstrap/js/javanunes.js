/*
 * JavaNunes Rosenberg 
 * itanhaem@live.com
 * https://www.instagram.com/javanunes/
 * 08/02/2025
 * Todas as pessoas são cornas e só pensam em seus próprios interesses biológicos
 * quando você não causa interesse biológico em ninguém, amizades, amores e oportunidades diminuem!
 * endereço: Carlos Berrine - Brooklin - SP
 */


function javaNunesRolaPaginaPraBaixo(){
    window.scrollTo({
      top: document.body.scrollHeight,
      left: 0,
      behavior: 'smooth'
    });
}

function javaNunesDeduraSaidaSite(){
      window.addEventListener('unload', function() {
          // Envia a requisição POST
          var xhr = new XMLHttpRequest();
          xhr.open('POST', '/ChatSex/Seguranca?ordem=sair&todosall=827777772827282827282782728278278');
          xhr.send();
       });
}

function javaNunesRecebeDadosServidorJogaEm(lugarId){
    const xhttp = new XMLHttpRequest();
    javaNunesRolaPaginaPraBaixo();
    console.log("Servidor, tem conteudo pro chat ai?");
    xhttp.onreadystatechange = function() {
      if (this.readyState == 4 && this.status == 200) {
         // Atualiza o conteúdo da página com a resposta do servidor
         document.getElementById(lugarId).innerHTML = this.responseText;
      }
      else{
         console.log("ERRO1: ao obter PAPO resposta SERVER, erro "+this.readyState+ " recebido -> " +  this.responseText); 
      }
    };
    xhttp.open("GET", "cospe.jsp?ordem=conteudodasala", true); // Arquivo PHP que retorna os dados
    xhttp.send();
}

function javaNunesRecebeListaConvidadosJogaEm(lugarId){
    const xhttp = new XMLHttpRequest();
    xhttp.onreadystatechange = function() {
      if (this.readyState == 4 && this.status == 200) {
          // Atualiza o conteúdo da página com a resposta do servidor
          document.getElementById(lugarId).innerHTML = this.responseText;
      }
    };
    xhttp.open("GET", "cospe.jsp?ordem=listadeconvidados", true); // Arquivo PHP que retorna os dados
    xhttp.send();
}

function javaNunesLogon(){
    const nome = document.getElementById('nome');
    const form = document.getElementById('WinLogon.exe');

    if (nome.value == "" || nome.value.trim === "") {
       alert("Apelido vazio!");
       nome.focus();
    } 
    else {
      form.submit();
    }
}

function javaNunesLogout(){
    if(confirm("Quer sair?")){
        alert("Até logo!");
        window.top.location.href = "index.jsp";
    }
}

function javaNunesColoqueImagemAvatarMeu(){
    var image = document.getElementById("icone");
    const campoURL = document.getElementById("url");

    console.log("tentando mudar imagem");
    //image.src="https://www.javanunes.com/wp-content/uploads/2023/08/broderagemnikejordanverde.jpg";
    imagemPadrao="imgs/chat.png"
    if(campoURL.value == ""){
     image.src=imagemPadrao; 
    }
    else{
     image.src = campoURL.value; 
    }
}

function javaNunesValidaSenhaSubmete(){
    
  const senha1 = document.getElementById("senha").value;
  const senha2 = document.getElementById("senha2").value;
  const divPassword = document.getElementById("passwordHelpBlock");
  const form = document.getElementById('WinLogon.exe');
  let nome = document.getElementById("nome").value;

  if (senha1 !== senha2) {
     divPassword.textContent = "As senhas estao diferentes!";
     divPassword.style.color = "red";
     return 1;
  }
  
  if(nome === ""){
     divPassword.textContent = "Seu usuario vazio ou errado";
     divPassword.style.color = "red";
     return 2;
  }

  if(nome.includes(" ")){
     divPassword.textContent = "Nao quero usuarios com espacos";
     divPassword.style.color = "red";
     return 3;
  }
  
  if(confirm("Deseja continuar e criar um usuario")){
      form.submit();
  }
 
}



function javaNunesConfirmeAcaoAdministrativaSubmete(){
    const form = document.getElementById('hdwwiz.cpl');
    if(confirm("Ei! Isso pode comprometer o sistema. Você quer realmente fazer isso?")){
        if(confirm("Vai querer mesmo?")){
            form.submit(); 
        }
    }
}

function javaNunesAvisos(aviso){
    alert(aviso);
    const avisos = document.getElementById("avisos");
    avisos.textContent = aviso;
    avisos.style.color = "red";
}


function javaNunesChamaFuncaoCarregaConvidadosConteudo(){
    javaNunesRecebeListaConvidadosJogaEm("conteudo");
}

function javaNunesChamaFuncaoCarregaBatePapoConteudo(){
    javaNunesRecebeDadosServidorJogaEm("conteudo");
}

