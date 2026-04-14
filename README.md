# Teste prático Projedata


## Requisitos

* JDK 8 ou superior (para suporte a `java.time.*` e `java.util.stream.*`).

## Instalação e execução via terminal

Como o projeto utiliza a estrutura de pacotes (package `projedata.*`), a compilação e execução devem ser feitas a partir do diretório raiz do código-fonte (`src`).

1. Navegue até o diretório `src` do projeto:
```bash
cd src
```

2. Compile os arquivos. O compilador gerará os arquivos `.class` nas mesmas pastas:
```bash
javac projedata/domain/*.java projedata/service/*.java projedata/application/*.java
```

3. Execute a classe principal referenciando seu Nome Totalmente Qualificado (FQN):
```bash
java projedata.application.Main
```

## Execução via IDE (IntelliJ IDEA)

1. Abra a pasta raiz do projeto (`projedata`) na IDE.
2. Certifique-se de que a pasta `src` está identificada como a raiz dos fontes. (Se não estiver azul, clique com o botão direito em `src` > **Mark Directory as** > **Sources Root**).
3. Abra o arquivo `src/projedata/application/Main.java`.
4. Clique no botão "Run".

