package day21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By; //Se agregó
import org.openqa.selenium.WebElement; //Se agregó

/*
 ----------------------------------------------------------
 Test Case
 ---------------------------------------------------------
 1) Lanzar Navegador (Chrome)
 2) Abrir URL https:www.facebook.com
 3) Localizar el logo por su clase
 4) Validar que el logo esté visible
 5) Validar el atributo alt
 6) Validar el src
 7) Cerrar Navegador
 
 
 * */
public class FirstTestCase {

	public static void main(String[] args) {
		//1) Lanzar Navegador (Chrome)
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver();
		//2) Abrir URL https:www.facebook.com/
		driver.get("https:www.facebook.com");

		

		//3) Localizar el logo por su clase
		        WebElement logo = driver.findElement(By.cssSelector("img.fb_logo"));

		        //4) Validar que el logo esté visible
		        if (logo.isDisplayed()) {
		            System.out.println("Logo es visible.");
		        }

		        //5) Validar el atributo alt
		        String altText = logo.getAttribute("alt");
		        if ("Facebook".equals(altText)) {
		            System.out.println("El texto Alt es correcto.");
		        } else {
		            System.out.println("El texto Alt es incorrecto: " + altText);
		        }

		        //6) Validar el src
		        String src = logo.getAttribute("src");
		        System.out.println("URL fuente del logo: " + src);

		        //7) Cerrar Navegador
		        //driver.quit();	
		
	}

}

