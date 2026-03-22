package actions;

import org.openqa.selenium.WebDriver;
import pages.IndexPage;

import java.util.Map;

public class IndexAction {

    private WebDriver driver;
    IndexPage indexPage;


    public IndexAction(WebDriver driver) {
        this.driver = driver;
        indexPage = new IndexPage(driver);
    }

    public void preenchernome(String nome) {
        indexPage.name.sendKeys(nome);
    }
    public void preencheremail(String email) {
        indexPage.email.sendKeys(email);
    }
    public void preencherphone(String phone) {
        indexPage.phone.sendKeys(phone);
    }
    public void preenchermsg( String msg) {
        indexPage.textarea.sendKeys(msg);
    }
    public void preencherFormulario( Map<String, String> dados) {
        preenchernome(  dados.get("nome")   );
        preencheremail( dados.get("email")  );
        preencherphone( dados.get("phone")  );
        preenchermsg(   dados.get("msg")    );
    }

}
