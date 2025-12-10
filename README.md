# SpamDeMensagens

> **Atenção:** Este projeto foi desenvolvido com o propósito de estudo e demonstração de automação de interface gráfica (GUI) usando a API `java.awt.Robot`. O uso indevido para fins maliciosos, como spam real, é de total responsabilidade do usuário.

Este repositório contém um projeto simples em Java, chamado **BotSpanMensagens**, que funciona como um bot de spam de mensagens. Ele utiliza a classe `java.awt.Robot` para simular a interação do usuário, colando um texto pré-definido da área de transferência e pressionando a tecla Enter repetidamente em uma janela ativa.

## Tecnologias Utilizadas

O projeto foi desenvolvido com as seguintes tecnologias:

*   **Java:** Linguagem de programação principal.
*   **Maven:** Ferramenta de automação de construção e gerenciamento de dependências.
*   **Java AWT (Abstract Window Toolkit):** Utilizado para a classe `Robot` para simulação de eventos de teclado.

## Pré-requisitos

Para executar este projeto, você precisará ter instalado:

*   **Java Development Kit (JDK) 17** ou superior (conforme configurado no `pom.xml`).
*   **Apache Maven** para compilar e empacotar o projeto.

## Instalação

Siga os passos abaixo para clonar o repositório e compilar o projeto:

```bash
# 1. Clone o repositório
git clone https://github.com/GilvanPedro/SpamDeMensagens.git

# 2. Navegue até o diretório do projeto
cd SpamDeMensagens/BotSpanMensagens

# 3. Compile o projeto usando Maven
mvn clean install
```

O comando `mvn clean install` irá compilar o código e criar um arquivo JAR executável (provavelmente em `target/BotSpanMensagens-1.0-SNAPSHOT.jar`).

## Como Usar

O programa é executado via linha de comando e requer que o usuário interaja com ele.

1.  **Execute o programa:**
    ```bash
    java -jar target/BotSpanMensagens-1.0-SNAPSHOT.jar
    ```

2.  **Insira o Texto:** O console solicitará: `Coloque o seu texto:`. Digite a mensagem que deseja enviar repetidamente e pressione Enter.

3.  **Foque na Janela de Destino:** O programa exibirá a mensagem: `5 segundos para o spam começar`. **Neste momento, você deve rapidamente clicar e focar na janela ou campo de texto onde deseja que as mensagens sejam enviadas** (ex: um chat, um bloco de notas, etc.).

4.  **O Spam Começa:** Após 5 segundos, o bot começará a:
    *   Colar o texto da área de transferência (simulando `CTRL + V`).
    *   Pressionar Enter (simulando o envio).
    *   Repetir o processo 10 vezes com um intervalo de 500 milissegundos entre cada envio.
    > Se desejar, pode retirar a variável x do loop while e colocar apenas true, para enviar mensagens infinitamente!

## Licença

Este projeto está licenciado sob a Licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.
