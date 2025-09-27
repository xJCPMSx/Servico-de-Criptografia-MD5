# Aplicação Web - Gerador de Hash MD5

Esta aplicação web permite que o usuário insira uma string e gere um hash MD5 correspondente.

## Estrutura do Projeto

```
WebAppMD5/
├── index.html                    # Página principal com formulário
├── WEB-INF/
│   ├── web.xml                   # Configuração da aplicação web
│   └── classes/
│       └── MD5Servlet.java       # Servlet para processar o formulário
└── README.md                     # Este arquivo
```

## Funcionalidades

- **Formulário HTML**: Interface amigável para inserir o texto a ser criptografado
- **Servlet MD5**: Processa o texto e gera o hash MD5 usando o algoritmo fornecido
- **Página de Resultado**: Exibe o texto original e o hash MD5 gerado
- **Design Responsivo**: Interface moderna e responsiva

## Como Executar

### Pré-requisitos
- Java 8 ou superior
- Servidor de aplicação (Tomcat, Jetty, etc.)
- IDE (Eclipse, IntelliJ, etc.) ou linha de comando

### Passos para Execução

1. **Compilar o Servlet**:
   ```bash
   cd WebAppMD5/WEB-INF/classes
   javac -cp "caminho/para/servlet-api.jar" MD5Servlet.java
   ```

2. **Deploy no Servidor**:
   - Copie a pasta `WebAppMD5` para o diretório `webapps` do Tomcat
   - Ou crie um arquivo WAR e faça o deploy

3. **Acessar a Aplicação**:
   - Abra o navegador e acesse: `http://localhost:8080/WebAppMD5/`

## Como Usar

1. Acesse a página inicial
2. Digite o texto que deseja criptografar no campo de entrada
3. Clique em "Gerar Hash MD5"
4. Visualize o resultado com o hash MD5 gerado
5. Use o botão "Gerar Novo Hash" para fazer uma nova criptografia

## Características Técnicas

- **Método HTTP**: POST
- **Encoding**: UTF-8
- **Algoritmo**: MD5
- **Formato de Saída**: Hexadecimal maiúsculo (32 caracteres)
- **Tratamento de Erros**: Captura e exibe erros de algoritmo

## Código do Algoritmo MD5

O método `gerarMD5` implementa exatamente o código fornecido:

```java
public String gerarMD5(String chave) throws NoSuchAlgorithmException {
    MessageDigest md = MessageDigest.getInstance("MD5");
    md.update(chave.getBytes());
    byte[] digest = md.digest();
    return DatatypeConverter.printHexBinary(digest).toUpperCase();
}
```

## Observações

- O hash MD5 é determinístico: o mesmo texto sempre produz o mesmo hash
- Qualquer alteração no texto original resulta em um hash completamente diferente
- O MD5 é um algoritmo de hash unidirecional (não é possível reverter o hash para o texto original)
