package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IndexPage {

    private WebDriver driver;

    public IndexPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public String url = "https://testautomationpractice.blogspot.com/";

    @FindBy(id = "name")
    public WebElement name;
    @FindBy(id = "email")
    public WebElement email;
    @FindBy(id = "phone")
    public WebElement phone;
    @FindBy(id = "textarea")
    public WebElement textarea;
    @FindBy(id = "male")
    public WebElement male;


}
