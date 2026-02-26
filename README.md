# HtmlAnalyzer

Programa em Java que acessa uma URL e imprime o **texto encontrado na maior profundidade de aninhamento** de tags HTML.

Saídas possíveis:
- imprime o texto mais profundo
- `malformed HTML` (HTML malformado)
- `URL connection error` (erro de conexão/URL)

## Arquivos
- `HtmlAnalyzer.java`: faz a conexão, lê o conteúdo e controla a saída.
- `Parser.java`: faz o parse linha a linha usando uma pilha de tags.

## Como compilar
Requer Java 17+.

```bash
javac HtmlAnalyzer.java

```

Como executar
-------------

```
java HtmlAnalyzer https://exemplo.com

```

Como funciona 
----------------------

-   Lê o HTML linha por linha.

-   Quando encontra `<tag>`, empilha a tag.

-   Quando encontra `</tag>`, verifica se fecha a última tag aberta e desempilha.

-   Quando encontra texto, guarda o texto se a profundidade atual for a maior até então.

-   Se houver fechamento errado ou sobrar tag aberta no final, retorna `malformed HTML`.

Observações
-----------

-   O conteúdo é lido em UTF-8.