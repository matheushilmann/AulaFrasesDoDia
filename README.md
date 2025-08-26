# 📱 Frases do Dia - App Android

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org/)
[![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)](https://developer.android.com/studio)
[![MinSdk](https://img.shields.io/badge/MinSdk-24-informational?style=for-the-badge)]()
[![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)]()
[![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)](LICENSE)

Um aplicativo Android simples, desenvolvido em **Java**, que funciona como um **gerador de frases motivacionais**.  
Este projeto foi criado como um exercício prático do curso **Desenvolvimento Android Completo - Kotlin e Java**, com foco em conceitos fundamentais da plataforma.

---

## ✨ Funcionalidades

- **Gerar Frase** ➝ Ao clicar neste botão, uma frase motivacional é selecionada **aleatoriamente** de uma lista pré-definida e exibida no ecrã.
- **Exibir Todas** ➝ Este botão mostra **todas as frases disponíveis**, uma abaixo da outra.

---

## 🛠 Conceitos de Programação Aplicados

Este projeto demonstra o uso de diversos conceitos essenciais no desenvolvimento Android com **Java**:

- **Activity e Ciclo de Vida**  
  Uso da `MainActivity` como ponto de entrada da aplicação e do método `onCreate` para configurar a interface inicial.

- **Layouts XML**  
  Interface construída no arquivo `activity_main.xml`, definindo elementos visuais como `TextView` e `Button`.

- **Manipulação de Views**  
  Uso de `findViewById` para obter referências dos elementos do layout no código Java.

- **Gestão de Eventos de Clique**  
  Métodos (`gerarFrase` e `exibirTodas`) acionados pelo atributo `android:onClick` nos botões definidos no XML.

- **Arrays**  
  As frases motivacionais estão armazenadas em um `array` de `String`, facilitando a gestão e o acesso.

- **Geração de Números Aleatórios**  
  A classe `java.util.Random` é utilizada para selecionar aleatoriamente uma frase da lista.

- **Manipulação de Strings**  
  No método `exibirTodas`, um loop `for` percorre o array e concatena todas as frases em uma única `String` para exibição no `TextView`.

---

## 📌 Observação

Este projeto foi desenvolvido para fins de **aprendizado e prática**, servindo como introdução ao desenvolvimento de aplicativos Android em **Java**.
