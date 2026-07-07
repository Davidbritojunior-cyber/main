package Bancointer;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Autbancointer {

	// instancia o meu drive
	RemoteWebDriver driver;
	
	@Before
	public void setUp() throws Exception {
	    System.setProperty("webdriver.chrome.driver", "./Driver/chromedriver.exe");
	    driver = new ChromeDriver();   

	    driver.manage().window().maximize();
	    driver.get("https://gointer.app/");
	}

	@After
	public void tearDown() throws Exception {
		// comando para fechar o navegador
		
	}

	@Test
	public void test() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("body > div > header > div.header__options--desktop > div.header__options__buttons--desktop > button > p")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("nome")).sendKeys("David Junior");
		String texto = driver.findElement(By.cssSelector("body > div.modal > div.open-account-modal > div > h2")).getText();
		// metodo de validação de texto
		assertEquals("Abra agora sua Conta Digital",texto);
		System.out.println(" valor da variavel texto:"+ texto );
		driver.findElement(By.id("celular")).sendKeys("77991408033");
		driver.findElement(By.id("email")).sendKeys("davidjuniorbrito188@gmail.com");
		driver.findElement(By.id("cpf")).sendKeys("038.039.855-95");
		driver.findElement(By.id("dataNascimento")).sendKeys("02/05/1993");
		driver.findElement(By.cssSelector("body > div.modal > div.open-account-modal > div > form > div.accept-terms > label")).click();
		driver.findElement(By.cssSelector("body > div.modal > div.open-account-modal > div > form > button > p")).click();
		
}
}