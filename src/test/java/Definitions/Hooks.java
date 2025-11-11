package Definitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Hooks {
    public static WebDriver driver;

    @Before
    public static void setUp(){
    //configuracion normal
       // WebDriverManager.chromedriver().setup();
      //  driver = new ChromeDriver();
     //   driver.manage().window().maximize();

        // Configura chromedriver
        WebDriverManager.chromedriver().setup();

        // Leer propiedad del sistema: -Dheadless=true  (por defecto true)
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));

        // Opciones recomendadas
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            // Modo headless moderno (Chrome 109+)
            options.addArguments("--headless=new");
            // tamaño de ventana para que los elementos aparezcan igual que en UI
            options.addArguments("--window-size=1920,1080");
        } else {
            // Si NO es headless, puedes quitar estas opciones o dejarlas
            options.addArguments("--start-maximized");
        }

        // Opciones útiles en local y CI
        options.addArguments("--disable-gpu");                 // evita problemas de render (Windows)
        options.addArguments("--no-sandbox");                  // necesario en algunos contenedores/CI
        options.addArguments("--disable-dev-shm-usage");       // evita errores en contenedores con /dev/shm pequeño
        options.addArguments("--remote-allow-origins=*");      // evita errores en algunas versiones de ChromeDriver
        // options.setImplicitWaitTimeout(Duration.ofSeconds(10)); // si quieres setear timeouts globales (Selenium 4+)

        // Crear driver con las opciones
        driver = new ChromeDriver(options);

        // En headless maximize() no tiene efecto; usamos window-size arriba.
        if (!headless) {
            driver.manage().window().maximize();
        }
    }

    @After
    public static void tearDown(Scenario scenario){
        if (scenario.isFailed()){
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed");
        }
        driver.manage().deleteAllCookies();
        driver.close();
        driver.quit();

    }

}
