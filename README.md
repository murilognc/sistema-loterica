# Sistema Lotérica - Mega-Sena em Java

Projeto desenvolvido em Java com foco em:

- Orientação a Objetos
- Manipulação de arquivos CSV
- Tratamento de exceções
- Uso de ArrayList
- Interface e encapsulamento
- Algoritmos de ordenação
- Estruturação de sistemas via menu

O sistema simula o funcionamento básico da Mega-Sena.

---

# Estrutura do Projeto

```text
SISTEMA-LOTERICA/
│
├── bin/
│   ├── 
│
├── files/
│   ├── 
│
├── src/
│   ├── App.java
│   ├── Concurso.java
│   ├── GeradorJogos.java
│   ├── GeradorJogosComErros.java
│   ├── IJogo.java
│   ├── Jogo.java
│   ├── JogoInvalidoException.java
│   ├── Ordenador.java
│   └── SistemaMegaSena.java
│
├── .gitignore
└── README.md
````


# Funcionalidades

O sistema possui um menu com as seguintes opções:

```text
1. Cadastrar novo jogo manualmente
2. Listar todos os jogos cadastrados
3. Carregar jogos a partir de um arquivo CSV
4. Gerar novo sorteio (concurso)
5. Conferir jogos e verificar acertos
6. Gerar novo arquivo CSV com jogos premiados
7. Sair do sistema
```

---

# Regras dos Jogos

Cada jogo deve conter:

* Nome do jogador
* 6 números inteiros
* Números entre 1 e 60
* Sem repetição

---

# Validações Implementadas

O sistema valida:

* Quantidade exata de números
* Intervalo permitido (1-60)
* Números repetidos

Caso alguma regra seja violada:

```java
throw new JogoInvalidoException("Mensagem");
```

---

# Interface Utilizada

```java
public interface IJogo {
    boolean validar() throws JogoInvalidoException;
    ArrayList<Integer> getNumerosOrdenados();
}
```

---

# Concurso

Cada concurso possui:

* Código identificador
* 6 números aleatórios
* Método de ordenação

Os números são gerados utilizando:

```java
Random random = new Random();
```

---

# Geração Aleatória

```java
int numero = random.nextInt(60) + 1;
```

## Explicação

```java
random.nextInt(60)
```

gera números entre:

```text
0 e 59
```

Somando:

```java
+1
```

obtemos:

```text
1 até 60
```

---

# Ordenação

O sistema utiliza Bubble Sort para ordenar os números.

```java
public static void bubbleSort(ArrayList<Integer> lista)
```

---

# Arquivo CSV de Entrada

Formato esperado:

```csv
jogador,n1,n2,n3,n4,n5,n6
Joao,1,22,24,30,51,60
Maria,5,10,11,25,33,45
Carlos,7,9,19,28,40,55
```

---

# Arquivo CSV de Saída

Formato gerado:

```csv
jogador,n1,n2,n3,n4,n5,n6,resultado
Joao,1,22,24,30,51,60,quadra
Maria,5,10,11,25,33,45,quina
Carlos,7,9,19,28,40,55,sena
```

---

# Geradores de Arquivos

O projeto possui duas classes auxiliares para geração de massa de testes.

---

## GeradorJogos.java

Responsável por gerar milhões de jogos válidos automaticamente.

Características:

* jogos válidos
* números únicos
* números entre 1 e 60
* nomes aleatórios

Arquivo gerado:

```text
files/jogos.csv
```

---

## GeradorJogosComErros.java

Responsável por gerar arquivos contendo erros propositais para testar validações e tratamento de exceções.

Tipos de erros gerados:

* menos de 6 números
* mais de 6 números
* números repetidos
* números inválidos
* texto no lugar de números
* linhas corrompidas

Arquivo gerado:

```text
files/jogos_com_erros.csv
```

---

# Tratamento de Exceções

O sistema trata:

* InputMismatchException
* FileNotFoundException
* NumberFormatException
* ArrayIndexOutOfBoundsException
* JogoInvalidoException

Exemplo:

```java
try {

} catch (InputMismatchException e) {

}
```

---

# ▶️ Como Executar

## Compilar

```bash
javac -d bin src/*.java
```

---

## Executar o Sistema

```bash
java -cp bin App
```

---

## Executar Gerador de Jogos

```bash
java -cp bin GeradorJogos
```

---

## Executar Gerador com Erros

```bash
java -cp bin GeradorJogosComErros
```

---

# Objetivo Educacional

Projeto desenvolvido para prática de:

* Java Orientado a Objetos
* Arquivos
* Exceções
* Coleções
* Estruturação de projetos
* Menu interativo
* Separação de responsabilidades

---

# Licença

Projeto desenvolvido para fins educacionais.

````
