# Programacao Orientada a Objetos

Materiais organizados da disciplina de Programacao Orientada a Objetos.

## Organizacao

| Pasta | Conteudo |
| --- | --- |
| `aulas/` | Slides, enunciados e documentos usados em aula. |
| `materiais/` | PDFs, materiais complementares e arquivos de apoio. |
| `exemplos-java/` | Projetos e exemplos Java extraidos do workspace Eclipse, mantendo apenas os arquivos-fonte. |

## Topicos

- Fundamentos de Java
- Estruturas sequenciais, condicionais e de repeticao
- Classes, objetos, atributos e metodos
- Construtores e encapsulamento
- Arrays e listas
- Heranca, polimorfismo e interfaces
- Tratamento de excecoes
- Exemplo com Swing

## Exemplos Java

Os exemplos em `exemplos-java/` foram preservados por projeto, mantendo a estrutura `src/`.
Para compilar um exemplo manualmente, entre na pasta do projeto e use `javac` com o
caminho do arquivo desejado.

Exemplo:

```bash
cd exemplos-java/heranca
javac src/heranca/*.java
java -cp src heranca.Jogo
```

## Observacoes

Foram removidos arquivos gerados pelo Eclipse e pela compilacao Java, como `bin/`,
`.class`, `.metadata/`, `.settings/`, `.classpath` e `.project`.
