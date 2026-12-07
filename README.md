# Sistema de Controle de Reservas de Hotel

Sistema de console em Java para cadastrar, listar, buscar e ordenar reservas de hotel, acessado por um menu principal com `switch-case`.

## Estrutura

| Arquivo | Responsabilidade |
|---------|------------------|
| [src/Reserva.java](src/Reserva.java) | Classe de domínio: atributos privados, construtor completo, construtor sobrecarregado, getters/setters, `calcularValorTotal()`, `toString()` e as regras de negócio |
| [src/SistemaReservas.java](src/SistemaReservas.java) | Menu, vetor fixo de reservas com contador de quantidade e um método auxiliar para cada operação |

## Funcionalidades

1. **Nova reserva**: lê o nome do hóspede, o tipo de quarto (Standard, Luxo ou Presidencial), os dias de estadia e o valor da diária. Antes de gravar, mostra a reserva e pede confirmação.
2. **Listar reservas**: exibe cada reserva com `toString()` (hóspede, quarto, dias, diária e valor total).
3. **Buscar por nome**: procura por parte do nome, sem diferenciar maiúsculas de minúsculas.
4. **Ordenar por dias**: reorganiza o vetor do maior para o menor número de dias (Bubble Sort).
5. **Sair**.

## Regras de negócio

- Capacidade de 10 reservas (vetor fixo). Com o vetor cheio, o cadastro é recusado.
- O número de dias deve ser no mínimo 1 e o valor da diária, maior que zero. O menu pede o valor de novo, e a classe `Reserva` também recusa valores inválidos, inclusive pelos setters.
- **Extra (construtor sobrecarregado):** `new Reserva(nome, tipoQuarto)` cria a reserva com 1 dia e a diária de tabela do quarto (Standard R$ 250, Luxo R$ 480, Presidencial R$ 1.200). No cadastro, basta responder `s` para usar a estadia padrão.

## Como executar

Requer JDK 8 ou superior. A partir da raiz do repositório:

```bash
javac -d out src/*.java
java -cp out SistemaReservas
```
