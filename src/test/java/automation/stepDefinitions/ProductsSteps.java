//------------Nessa pasta ficam os testes feitos COM o cucumber -------------- //


package automation.stepDefinitions;

import automation.pageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class ProductsSteps {

    pageObject cenariosTest = new pageObject();

    @Given("eu estou na home page")
    public void i_am_on_the_petz_homepage() {
        // já acontece no construtor pageObject, nada pra fazer aqui
    }

    @When("eu adiciono o produto {string} no carrinho")
    public void i_add_the_product_to_the_cart(String produto) {
        cenariosTest.cenarioTest_Um(produto);
    }

    @Then("o preço total do produto será {string}")
    public void the_cart_total_should_be(String valorEsperado) {
        Assert.assertEquals(valorEsperado, cenariosTest.verifyBag());
        cenariosTest.fechar();
    }

    @When("eu faço login com email e senha")
    public void i_log_in_with_email_and_password() {
        cenariosTest.cenarioTest_Dois();
    }

    @Then("o login retornará sucesso")
    public void the_login_should_be_successful() {
        cenariosTest.fechar();
    }
}