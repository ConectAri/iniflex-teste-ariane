# 📋 Teste Prático - Iniflex- Ariane

> Projeto Java desenvolvido como parte do processo seletivo.
> Nível: **Junior** | Linguagem: **Java 17** | Build: **Maven**

---


## 🧠 Conceitos utilizados

| Conceito | Onde é usado |
|---|---|
| Orientação a Objetos (POO) | Classes Pessoa e Funcionario |
| Herança (`extends`) | Funcionario estende Pessoa |
| `LocalDate` | Datas de nascimento |
| `BigDecimal` | Valores monetários (salários) |
| `ArrayList` / `List` | Coleção de funcionários |
| `Map` / `HashMap` | Agrupamento por função |
| Stream API | Filtros, ordenação, agrupamento |
| `DateTimeFormatter` | Formatação de datas |
| `NumberFormat` | Formatação de valores em pt-BR |
| `Period` | Cálculo de idade |

---

## 📌 Requisitos do Teste

### 1. Classe `Pessoa`
- Atributos: `nome` (String) e `dataNascimento` (LocalDate)

### 2. Classe `Funcionario` (estende `Pessoa`)
- Atributos adicionais: `salario` (BigDecimal) e `funcao` (String)

### 3. Classe `Principal` — executa as seguintes ações:

| # | Requisito | Status |
|---|---|---|
| 3.1 | Inserir todos os funcionários na ordem da tabela | ✅ |
| 3.2 | Remover o funcionário "João" da lista | ✅ |
| 3.3 | Imprimir todos os funcionários formatados (data dd/MM/yyyy, salário com ponto e vírgula) | ✅ |
| 3.4 | Aplicar aumento de 10% no salário de todos | ✅ |
| 3.5 | Agrupar funcionários por função em um `Map<String, List<Funcionario>>` | ✅ |
| 3.6 | Imprimir funcionários agrupados por função | ✅ |
| 3.7 | Imprimir funcionários que fazem aniversário nos meses 10 e 12 | ✅ |
| 3.8 | Imprimir o funcionário com maior idade (nome e idade) | ✅ |
| 3.9 | Imprimir a lista em ordem alfabética | ✅ |
| 3.10 | Imprimir o total dos salários | ✅ |
| 3.11 | Imprimir quantos salários mínimos cada funcionário ganha (SM = R$ 1.212,00) | ✅ |

---

## 📊 Tabela de Funcionários (dados iniciais)

| Nome | Data Nascimento | Salário | Função |
|---|---|---|---|
| Maria | 18/10/2000 | 2.009,44 | Operador |
| João | 12/05/1990 | 2.284,38 | Operador |
| Caio | 02/05/1961 | 9.836,14 | Coordenador |
| Miguel | 14/10/1988 | 19.119,88 | Diretor |
| Alice | 05/01/1995 | 2.234,68 | Recepcionista |
| Heitor | 19/11/1999 | 1.582,72 | Operador |
| Arthur | 31/03/1993 | 4.071,84 | Contador |
| Laura | 08/07/1994 | 3.017,45 | Gerente |
| Heloísa | 24/05/2003 | 1.606,85 | Eletricista |
| Helena | 02/09/1996 | 2.799,93 | Gerente |

---

## ▶️ Como executar o projeto

### Pré-requisitos
- [Java JDK 17+](https://adoptium.net/)
- [Maven 3.6+](https://maven.apache.org/download.cgi) *(ou usar o Maven embutido do IntelliJ)*
- [IntelliJ IDEA](https://www.jetbrains.com/idea/download/) *(Community Edition é gratuita)*

---

## 🧪 Como testar — Saída esperada no console

Ao executar, o programa imprimirá no console cada seção numerada.  
Exemplo de saída esperada:

```
=================================================================
3.1 – Funcionários inseridos na lista
=================================================================
Total de funcionários inseridos: 10

=================================================================
3.2 – Removendo o funcionário 'João'
=================================================================
Funcionário 'João' removido com sucesso!
Total após remoção: 9

=================================================================
3.3 – Lista de todos os funcionários
=================================================================
Nome: Maria      | Nascimento: 18/10/2000 | Salário: R$ 2.009,44 | Função: Operador
Nome: Caio       | Nascimento: 02/05/1961 | Salário: R$ 9.836,14 | Função: Coordenador
Nome: Miguel     | Nascimento: 14/10/1988 | Salário: R$ 19.119,88 | Função: Diretor
Nome: Alice      | Nascimento: 05/01/1995 | Salário: R$ 2.234,68 | Função: Recepcionista
Nome: Heitor     | Nascimento: 19/11/1999 | Salário: R$ 1.582,72 | Função: Operador
Nome: Arthur     | Nascimento: 31/03/1993 | Salário: R$ 4.071,84 | Função: Contador
Nome: Laura      | Nascimento: 08/07/1994 | Salário: R$ 3.017,45 | Função: Gerente
Nome: Heloísa    | Nascimento: 24/05/2003 | Salário: R$ 1.606,85 | Função: Eletricista
Nome: Helena     | Nascimento: 02/09/1996 | Salário: R$ 2.799,93 | Função: Gerente

=================================================================
3.4 – Aumento de 10% no salário
=================================================================
Nome: Maria      | Novo Salário: R$ 2.210,38
Nome: Caio       | Novo Salário: R$ 10.819,75
Nome: Miguel     | Novo Salário: R$ 21.031,87
Nome: Alice      | Novo Salário: R$ 2.458,15
Nome: Heitor     | Novo Salário: R$ 1.740,99
Nome: Arthur     | Novo Salário: R$ 4.479,02
Nome: Laura      | Novo Salário: R$ 3.319,20
Nome: Heloísa    | Novo Salário: R$ 1.767,54
Nome: Helena     | Novo Salário: R$ 3.079,92

=================================================================
3.5 e 3.6 – Funcionários agrupados por função
=================================================================

>>Função: Operador
   Maria      | 18/10/2000 | R$ 2.210,38
   Heitor     | 19/11/1999 | R$ 1.740,99

>>Função: Eletricista
   Heloísa    | 24/05/2003 | R$ 1.767,54

>>Função: Recepcionista
   Alice      | 05/01/1995 | R$ 2.458,15

>>Função: Diretor
   Miguel     | 14/10/1988 | R$ 21.031,87

>>Função: Gerente
   Laura      | 08/07/1994 | R$ 3.319,20
   Helena     | 02/09/1996 | R$ 3.079,92

>>Função: Coordenador
   Caio       | 02/05/1961 | R$ 10.819,75

>>Função: Contador
   Arthur     | 31/03/1993 | R$ 4.479,02

=================================================================
3.7 – Aniversariantes em Outubro (10) e Dezembro (12)
=================================================================
Nome: Maria      | Nascimento: 18/10/2000
Nome: Miguel     | Nascimento: 14/10/1988

=================================================================
3.8 – Funcionário com maior idade
=================================================================
Nome: Caio | Idade: 64 anos

=================================================================
3.9 – Funcionários em ordem alfabética
=================================================================
Nome: Alice      | Nascimento: 05/01/1995 | Salário: R$ 2.458,15 | Função: Recepcionista
Nome: Arthur     | Nascimento: 31/03/1993 | Salário: R$ 4.479,02 | Função: Contador
Nome: Caio       | Nascimento: 02/05/1961 | Salário: R$ 10.819,75 | Função: Coordenador
Nome: Heitor     | Nascimento: 19/11/1999 | Salário: R$ 1.740,99 | Função: Operador
Nome: Helena     | Nascimento: 02/09/1996 | Salário: R$ 3.079,92 | Função: Gerente
Nome: Heloísa    | Nascimento: 24/05/2003 | Salário: R$ 1.767,54 | Função: Eletricista
Nome: Laura      | Nascimento: 08/07/1994 | Salário: R$ 3.319,20 | Função: Gerente
Nome: Maria      | Nascimento: 18/10/2000 | Salário: R$ 2.210,38 | Função: Operador
Nome: Miguel     | Nascimento: 14/10/1988 | Salário: R$ 21.031,87 | Função: Diretor

=================================================================
3.10 – Total dos salários
=================================================================
Total salários: R$ 50.906,82

=================================================================
3.11 – Quantidade de salários mínimos por funcionário
       (Salário mínimo = R$ 1.212,00)
=================================================================
Nome: Maria      | Salários mínimos: 1,82
Nome: Caio       | Salários mínimos: 8,93
Nome: Miguel     | Salários mínimos: 17,35
Nome: Alice      | Salários mínimos: 2,03
Nome: Heitor     | Salários mínimos: 1,44
Nome: Arthur     | Salários mínimos: 3,70
Nome: Laura      | Salários mínimos: 2,74
Nome: Heloísa    | Salários mínimos: 1,46
Nome: Helena     | Salários mínimos: 2,54

=================================================================
Fim da execução!
=================================================================

```
---
