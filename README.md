Como rodar em seu computador!!!

Guia de Instalação e Execução
Este projeto utiliza JavaFX com gerenciamento manual de bibliotecas. Para executar em sua máquina, siga os passos:

Passo 1: Pré-requisitos Certifique-se de ter instalado:

JDK 21

JavaFX SDK 21 (Baixe a versão SDK e descompacte em uma pasta de fácil acesso).
IMPORTANTE!!! 
Ajuste o caminho nos arquivos launch.json e settings.json para onde você descompactou a pasta do JAvaFX!!!
Mais explicações sobre isso a baixo!

VS Code com as extensões Java instaladas.

Passo 2: Clonar e Abrir

Baixe ou clone este repositório.

Abra a pasta do projeto no VS Code.

Passo 3: Configurar o Caminho do JavaFX (Importante!) Como o caminho para a biblioteca JavaFX muda de computador para computador, você precisa apontar onde ela está na sua máquina:

No VS Code, abra o arquivo .vscode/launch.json.

Localize a linha dentro de "vmArgs" que aponta para o javafx-sdk.

Altere o caminho para onde VOCÊ descompactou o JavaFX SDK no seu computador.

Exemplo: De: "C:/Users/Daniel/Downloads/javafx-sdk-21/lib" Para: "C:/SeuUsuario/Caminho/Para/javafx-sdk-21/lib"

Passo 4: Executar

Abra o arquivo LojaApp.java.

Pressione F5 ou vá na aba "Run and Debug" e clique no Play.

Link do Github: https://github.com/DanielNoGIT/JavaFinal
