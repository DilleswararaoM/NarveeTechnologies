    package Utils;

    import java.io.IOException;

    import org.openqa.selenium.WebDriver;

    //import Hooks.Hooks;
    import PageObject.PageObjectManager;
    import StepDef.LoginSteps;

    public class TestSetup {

        public WebDriver driver;
        public LoginSteps lg;
        public PageObjectManager pom;

        //Hooks hooks;
        public BaseTest basetest;
        public ConfigFiles config;
        public TestSetup() throws IOException {
            //basetest=new BaseTest(driver);
            //pom=new PageObjectManager(basetest.WebDriverManager());

            //pom=new PageObjectManager(driver);
            config=new ConfigFiles();

        }
    }
