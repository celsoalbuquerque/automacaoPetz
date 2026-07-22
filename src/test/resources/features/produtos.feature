#------------Nessa pasta ficam as escritas da automação com o cucumber --------------

Feature: Petz website login e carrinho de compras

  Scenario: Adicionar produto ao carro
    Given eu estou na home page
    When eu adiciono o produto "Escada Baw & Miaw Grafite para Cães e Gatos" no carrinho
    Then o preço total do produto será "R$ 339,99"

  Scenario: Login no website Petz
    Given eu estou na home page
    When eu faço login com email e senha
    Then o login retornará sucesso