# 📱 App de Vendas de Eletrónicos - Tech Shop (CM)

Este projeto foi desenvolvido como parte da disciplina de **Computação Móvel** na **Universidade de Santiago**. O objetivo foi criar uma plataforma funcional para a venda de dispositivos eletrónicos (PCs, Tablets, etc.), aplicando conceitos de design adaptável, gestão de stock limitado e persistência de dados.

## 🎯 Objetivos do Projeto
* **Funcionalidade de Venda:** Permitir ao utilizador navegar por um catálogo e adicionar itens ao carrinho.
* **Gestão de Stock:** Implementação de lógica para produtos com quantidades limitadas.
* **Experiência Personalizada:** Implementação de Modo Claro e Modo Escuro (Dark Mode).
* **Computação Ubíqua:** Criar uma solução que esteja disponível "em qualquer lugar", facilitando o comércio móvel.

---

## 🎨 Design e UI/UX (Conceitos Aplicados)
De acordo com os princípios de **User Interface** e **User Experience** estudados:

* **Paleta de Cores:** * **Azul Tecnológico:** Utilizado para botões de ação e confiança.
    * **Modo Escuro:** Implementado para conforto visual e modernidade.
* **Feedback ao Utilizador:** Uso de `Toast` e diálogos para confirmar ações (ex: "Adicionado ao carrinho").
* **Responsividade:** Uso de `LinearLayout` e `layout_weight` para garantir que a interface se adapte a diferentes ecrãs sem esconder elementos como o menu inferior.



---

## 🛠️ Tecnologias e Estrutura
* **IDE:** Android Studio
* **Linguagem:** Java
* **Layout:** XML (LinearLayout, ScrollView, FrameLayout)
* **Armazenamento Local:** * `SharedPreferences`: Para guardar o estado do carrinho e a preferência de tema.
    * `Arrays de Objetos`: Para gerir o catálogo de produtos e stock.

---

## 📂 Funcionalidades Implementadas
1.  **Tela Inicial:** Listagem de produtos com imagem, preço e botão de compra.
2.  **Sistema de Login:** Verificação de acesso para visualização do carrinho.
3.  **Carrinho Inteligente:** * Se logado: Mostra os itens adicionados.
    * Se deslogado: Solicita login ao utilizador (UI Contextual).
4.  **Troca de Tema:** Botão dinâmico para alternar entre Tema Claro e Escuro.

---

---

## 📘 Referências Académicas
* *CM.aula.android.widgets.pdf* - Implementação de componentes interativos.
* *CM.aula.UI_&_UX.pdf* - Princípios de design e usabilidade.
* *CM.aula.android.layout.pdf* - Estruturação de interfaces.
* *CM.computacao.ubiqua.pdf* - Fundamentação teórica sobre tecnologias móveis.

---
**Desenvolvido por:** [Kleidmilson ALves, Ismael Tavares e Isberto Varela]  
**Instituição:** Universidade de Santiago  
**Ano:** 2026
