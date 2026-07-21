package automation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;


public class pageObject {
    private static final String URL_INICIO = "https://www.petz.com.br/";
    private static final String URL_CARRINHO = "https://www.petz.com.br/checkout/cart";
    private WebDriver browser;
    private WebDriverWait wait;
    private Actions actions;
    private JavascriptExecutor js;


    public pageObject() {

        //System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
        browser = new ChromeDriver();                               //------------ Espera explicíta
        browser.navigate().to(URL_INICIO);                          //------------ Abrir o browser
        browser.manage().window().maximize();                       //------------ Maximizar tela
        wait = new WebDriverWait(browser, Duration.ofSeconds(10));  //------------ Espera explicíta
        actions = new Actions(browser);                             //------------ Ação de Houver
        js = (JavascriptExecutor) browser;
        browser.findElement(By.xpath("//*[@id=\"onetrust-accept-btn-handler\"]")).click();  // Aceitar Cookies

    }

    public void fechar() {
        this.browser.quit();

    }

    public void esperarTime() {                //----------- Espera implícita (Deixei para testes)
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void cenarioTest_Um(){       // ----------Validar adição de produto no carrinho
        System.out.println("-----------------Iniciando Adição de Produto-----------");
        System.out.println("Pesquisando Produto: Escada Baw & Miaw Grafite para Cães e Gatos");
        browser.findElement(By.xpath("//*[@id=\"headerSearch\"]")).sendKeys("Escada Baw & Miaw Grafite para Cães e Gatos");
        browser.findElement(By.xpath("//*[@id=\"headerSearch\"]")).submit();
        browser.findElement(By.xpath("//*[@id=\"produto-href\"]/ptz-card/div/div[1]/ptz-card-button/button")).click();

    }

    public void cenarioTest_Dois(){    // ----------Fazer Login
        System.out.println("-----------------Fazendo Login do Usuário-----------");
        WebElement loginHover = browser.findElement(By.xpath("/html/body/div[1]/div[1]/ptz-header/header/div/div/ptz-header-profile/div/div"));
        actions.moveToElement(loginHover).perform();
        browser.findElement(By.id("loginButton")).click();
        esperarTime();

        System.out.println("1- Preenchendo informações do Login");
        WebElement campoEmail = browser.findElement(By.id("loginEmail"));
        js.executeScript("arguments[0].click();", campoEmail);
        js.executeScript("arguments[0].value = arguments[1];", campoEmail, "testesistema123@gmail.com");

        WebElement campoSenha = browser.findElement(By.id("loginPassword"));
        js.executeScript("arguments[0].click();", campoSenha);
        js.executeScript("arguments[0].value = arguments[1];", campoSenha, "Teste123");

        WebElement submitLogin = browser.findElement(By.xpath("//*[@id=\"loginEntrar\"]/button"));
        js.executeScript("arguments[0].click();", submitLogin);
        System.out.println("1- Informações preenchidas");
        // ------------- Erro no input dos campos(o dev ta escondendo o campo com algum elemento na frente)---------//
    }




    // ------------------------------- Asserts -------------------------------------


    public String verifyBag() {
        System.out.println("Validação carrinho de compras em andamento");

        WebElement elementoValor = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("ptz-header-drawer-bag-footer-subtotal-price")
                )
        );

        String valorCarrinho = elementoValor.getText();
        System.out.println("Validação carrinho de compras concluída. \nValor encontrado: " + valorCarrinho);
        System.out.println("-----------------Produto Incluído---------------------");
        return valorCarrinho;
    }

}