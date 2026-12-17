# Diagrama de classes

Retrata o código atual. Relatório, salvamento em arquivo e hábitos entram aqui quando forem implementados.

```mermaid
classDiagram
    direction TB

    namespace app {
        class Main {
            +main(String[] args)$ void
        }
        class MenuTerminal {
            -Planejador planejador
            -Cronometro cronometro
            -Scanner sc
            +iniciar() void
            -cadastrar() void
            -alterarMeta() void
            -registrarEstudos() void
            -estudarComCronometro() void
        }
    }

    namespace servico {
        class Planejador {
            -List~Materia~ materias
            -List~SessaoEstudo~ sessoes
            +cadastrarMateria(String nome, int metaSemanal) void
            +listarMaterias() void
            +alterarMeta(String nome, int novaMeta) void
            +buscarMateria(String nome) Materia
            +registrarSessao(String nomeMateria, LocalDateTime inicio, int duracaoMinutos) void
            +listarSessoes() void
            +somarMinutos(String nomeMateria) int
        }
        class Cronometro {
            -LocalDateTime inicio
            +iniciar() void
            +calcularMinutos() int
            +getInicio() LocalDateTime
        }
    }

    namespace modelo {
        class Materia {
            -String nome
            -int metaSemanal
            +Materia(String nome, int metaSemanal)
            -validarMeta(int meta) void
            +getNome() String
            +getMetaSemanal() int
            +setMetaSemanal(int meta) void
        }
        class SessaoEstudo {
            -LocalDateTime inicio
            -Materia materiaSessao
            -int duracaoMinutos
            +SessaoEstudo(LocalDateTime inicio, Materia materiaSessao, int duracaoMinutos)
            -validaMateria(Materia materia) void
            -validarInicio(LocalDateTime inicio) void
            -validarDuracao(int duracaoMinutos) void
            +getInicio() LocalDateTime
            +getDuracaoMinutos() int
            +getMateriaSessao() Materia
        }
        class NomeVazioException {
            +NomeVazioException(String mensagem)
        }
    }

    class IllegalArgumentException {
        <<Java>>
    }

    Main ..> MenuTerminal : cria
    MenuTerminal *-- "1" Planejador
    MenuTerminal *-- "1" Cronometro
    Planejador *-- "0..*" Materia
    Planejador *-- "0..*" SessaoEstudo
    SessaoEstudo --> "1" Materia
    Materia ..> NomeVazioException : lança
    NomeVazioException --|> IllegalArgumentException
```

## Como ler

| Símbolo | Significado |
|---|---|
| `+` / `-` | público / privado |
| Losango cheio | composição: a classe cria e guarda a outra |
| Seta contínua | associação: a classe guarda uma referência à outra |
| Seta tracejada | dependência: a classe só usa a outra |
| Triângulo vazio | herança: "é um tipo de" |
| `1` / `0..*` | quantidade: exatamente um / zero ou mais |
