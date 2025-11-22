🎮 Jogo da Velha com IA (Powered by Gemini)

Um projeto moderno de Jogo da Velha desenvolvido com Java Spring Boot, que integra inteligência artificial generativa (Google Gemini 2.5 Flash) para dar dicas estratégicas aos jogadores em tempo real. O sistema também possui um ranking persistente em banco de dados.

✨ Funcionalidades

🤖 Dicas de IA: O jogador pode pedir ajuda ao Google Gemini, que analisa o tabuleiro e sugere a melhor jogada.

🏆 Ranking Global: Registro de vitórias, derrotas e empates salvo em banco de dados MySQL.

🎨 Interface Moderna: Frontend feito com Thymeleaf com tema Dark/Neon responsivo.

⚔️ Multiplayer Local: Suporte para dois jogadores (X e O) na mesma tela.

🚀 Tecnologias Utilizadas

Backend: Java 17, Spring Boot (Web, Data JPA).

Frontend: Thymeleaf, HTML5, CSS3.

Banco de Dados: MySQL.

Integração IA: API Google Generative Language (REST).

Ferramentas: Maven, IntelliJ IDEA.

⚙️ Configuração e Instalação

Como este projeto utiliza serviços externos e banco de dados, você precisará configurar suas credenciais localmente.

1. Pré-requisitos

Java JDK 17+ instalado.

MySQL Server rodando.

Uma API Key do Google Gemini (obtenha gratuitamente no Google AI Studio).

2. Configuração do Banco de Dados

Acesse seu MySQL (Workbench ou Terminal) e crie o banco de dados:

CREATE DATABASE Jogo_Velha;


A tabela Jogadores será criada automaticamente pelo Hibernate ao rodar o projeto.

3. Configurando as Credenciais

O arquivo de configuração está "limpo" por segurança. Siga os passos:

Abra o arquivo src/main/resources/application.properties.

Localize as linhas comentadas e insira suas credenciais:

# --- CONEXÃO BANCO DE DADOS ---
spring.datasource.username=root
spring.datasource.password=SUA_SENHA_MYSQL_AQUI

# --- INTELIGÊNCIA ARTIFICIAL ---
# Cole sua chave que começa com AIza...
gemini.api.key=SUA_API_KEY_DO_GEMINI_AQUI


⚠️ Importante: Nunca suba este arquivo com suas senhas reais para o GitHub.

▶️ Como Rodar

Você pode rodar diretamente pela sua IDE (IntelliJ/Eclipse) executando a classe JogoApplication.java ou pelo terminal:

mvn spring-boot:run


Após iniciar, o projeto estará rodando na porta 8081 (para evitar conflitos com a 8080):

🔗 Acesse: http://localhost:8081/jogo
