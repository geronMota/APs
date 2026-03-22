package stepDefinitions;

import actions.IndexAction;
import factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.IndexPage;

import java.util.Map;

public class IndexStep {

    private WebDriver driver;
    IndexAction indexAction;
    IndexPage indexPage;

    @Given("que estaja na pagina index")
    public void que_estaja_na_pagina_index() {
        driver = DriverFactory.getDriver();
        indexAction = new IndexAction(driver);
        indexPage = new IndexPage(driver);
        driver.get(indexPage.url);

    }
    @When("preencher os campos do formulario com")
    public void preencher_os_campos_do_formulario_com(DataTable tabela) {
        Map<String , String> map = tabela.asMap(String.class, String.class);
        indexAction.preencherFormulario(map);
        /*
        indexAction.preenchernome(map.get("nome"));
        indexAction.preencheremail(map.get("email"));
        indexAction.preencherphone(map.get("phone"));
        indexAction.preenchermsg(map.get("msg"));

         */
    }

    @Then("a validacao ficara <Resultado>")
    public void a_validacao_ficara_resultado() {

    }



}
