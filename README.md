# 📚 Gerenciador de Hábitos e Sessões de Estudo

Aplicação de terminal, em Java, para organizar matérias, definir metas semanais e registrar o tempo de estudo.

Projeto pessoal, feito para praticar orientação a objetos e construído uma etapa de cada vez. **Em desenvolvimento.**

## Funcionalidades

- [x] Cadastrar matérias com meta semanal, em minutos
- [x] Listar matérias e alterar metas
- [x] Registrar e listar sessões de estudo
- [x] Recusar dados inválidos sem encerrar o programa
- [x] Cronômetro de estudo
- [ ] Relatório de horas por matéria
- [ ] Salvamento em arquivo
- [ ] Acompanhamento de hábitos

> Os dados ainda ficam só na memória e são perdidos ao fechar o programa.

## Como executar

É preciso ter o JDK 17 ou mais recente. Na pasta do projeto:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/app/Main.java
java -cp out app.Main
```

Ou abra a pasta no IntelliJ IDEA e execute a classe `Main`.

## Menu

```text
1 - Cadastrar matéria
2 - Listar matérias
3 - Alterar meta semanal
4 - Registrar estudo
5 - Listar estudos
6 - Estudar com cronômetro
0 - Sair
```

## Estrutura

```text
src/
├── app/
│   ├── Main.java                 # inicia o programa
│   └── MenuTerminal.java         # conversa com o usuário
├── modelo/
│   ├── Materia.java              # nome e meta semanal
│   ├── SessaoEstudo.java         # matéria, início e duração
│   └── NomeVazioException.java   # erro de nome vazio
└── servico/
    ├── Cronometro.java           # mede o tempo de estudo
    └── Planejador.java           # guarda os dados e aplica as regras
```

## Documentação

- [Diagrama de classes (UML)](docs/uml.md)
