# Flyweight Pattern - Java

Este projeto demonstra o uso do **padrão de projeto Flyweight** em Java, aplicado a um sistema de loja que gerencia produtos e categorias.

## 📌 Estrutura


  ***DIAGRAMA DE CLASSES***

  <img width="1987" height="1179" alt="597875577-9eb10c1b-13c5-4649-953d-541180105220" src="https://github.com/user-attachments/assets/44865199-187d-4b7f-a3ef-4fe3d29f220c" />


- **Classe**
  - `Categoria` → representa a categoria de um produto, com nome e descrição.

- **Flyweight Factory**
  - `CategoriaFactory` → garante que categorias iguais sejam compartilhadas, evitando duplicação desnecessária.

- **Classe**
  - `Produto` → representa um produto associado a uma categoria.

- **Classe**
  - `Loja` → mantém uma lista de produtos e utiliza a `CategoriaFactory` para obter categorias.

- **Classe de execução**
  - `Main` → instancia produtos, adiciona-os à loja e demonstra o uso do flyweight.

## 🚀 Como executar

1. Abra o projeto no **IntelliJ IDEA**.
2. Certifique-se de que os arquivos estão em `src/flyweight`.
3. Execute a classe `Main`.

## 💻 Saída esperada

Produto: Notebook | Categoria: Eletrônicos - Produtos de tecnologia
Produto: Smartphone | Categoria: Eletrônicos - Produtos de tecnologia
Produto: Camisa | Categoria: Vestuário - Roupas e acessórios
Produto: Calça | Categoria: Vestuário - Roupas e acessórios

Total de categorias criadas: 2


## 🎯 Objetivo

O padrão **Flyweight** permite compartilhar objetos comuns para reduzir o uso de memória e aumentar a eficiência.  
Neste exemplo, a `CategoriaFactory` garante que categorias iguais sejam reutilizadas entre diferentes produtos, evitando a criação redundante de instâncias.
