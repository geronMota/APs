Feature: Preencher todos os campos do formulario

  Scenario: Validar cadastro de usuario
    Given que estaja na pagina index
    When preencher os campos do formulario com
      | nome  | Jefferson           |
      | email | jefferson@email.com |
      | phone | 75991513122         |
      | msg   | Testando tabela     |
    Then a validacao ficara <Resultado>
