# 🧩 Sudoku Java - Projeto DIO

Este projeto foi desenvolvido como parte do desafio prático da **Digital Innovation One (DIO)**.  
O objetivo é implementar um jogo de Sudoku no **terminal**, utilizando os conceitos de **Programação Orientada a Objetos (POO)**, **boas práticas de versionamento com Git/GitHub** e **organização de projeto**.

---

## 🚀 Funcionalidades
- Exibição do tabuleiro no terminal
- Validação de jogadas
- Geração de números fixos e editáveis
- Interface simples e interativa
- Possibilidade de expansão para interface gráfica (JavaFX)

---

## 🧠 Tecnologias utilizadas
- **Java 17+**
- **Git & GitHub**
- **Draw.io** – para diagramas
- **VS Code** ou **IntelliJ IDEA** – IDE recomendada

---

## ⚙️ Execução do projeto

1. Clone este repositório:
   ```bash
   git clone https://github.com/seu-usuario/sudoku-dio.git
   cd sudoku-dio
   ```

2. Compile o projeto:
   ```bash
   javac src/Main.java -d bin
   ```

3. Execute o programa:
   ```bash
   java -cp bin Main
   ```

Você também pode rodar com argumentos de tabuleiro:
```bash
java -cp bin Main 0,0;4,false 1,0;7,false 2,0;9,true ...
```

---

## 🧩 Exemplo de Argumentos
Os argumentos indicam a **posição e o valor inicial** das casas do Sudoku.

**Formato:**  
```
linha,coluna;valor,éFixo
```
Exemplo:
```
0,0;4,true
```
➡ Linha 0, Coluna 0 terá o número 4 fixo.

---

## 📊 Diagrama UML
[Link para o diagrama no Draw.io](https://app.diagrams.net)

Arquivo local: `diagrams/sudoku-diagrama.drawio`

---

## 💡 Possíveis melhorias
- Adicionar níveis de dificuldade  
- Interface gráfica (JavaFX ou Swing)  
- Cronômetro e pontuação  
- Salvamento automático de progresso  

---

## 👨‍💻 Autor
**Seu nome aqui**  
📧 seuemail@email.com  
💼 [LinkedIn](https://linkedin.com/in/seuusuario) | [GitHub](https://github.com/seu-usuario)
