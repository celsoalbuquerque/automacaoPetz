//------------Nessa pasta ficam os testes feitos SEM o cucumber -------------- //
//------------Pode ser usado pra teste interno de componente ---------------- //

package automation;

import org.junit.jupiter.api.Test;
import org.junit.Assert;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.NoSuchElementException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class productsTest {


    private pageObject cenariosTest;

    @BeforeEach
    public void beforeEach() {
        cenariosTest = new pageObject();
    }

    @AfterEach
    public void afterEach() {
        cenariosTest.fechar();
    }

    @Test
    public void runTest01(){
        cenariosTest.cenarioTest_Um("Escada Baw & Miaw Grafite para Cães e Gatos");
        cenariosTest.esperarTime();
        Assert.assertEquals("R$ 339,99", cenariosTest.verifyBag());
    }

    @Test
    public void runTest02(){
        cenariosTest.cenarioTest_Dois();
    }
}
