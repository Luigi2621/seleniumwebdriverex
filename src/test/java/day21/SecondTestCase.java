package day21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By; //Se agregó
import org.openqa.selenium.WebElement; //Se agregó

/*

 
 
 * */
public class SecondTestCase {

	public static void main(String[] args) {
		//1) Lanzar Navegador (Chrome)
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver();
		//2) Abrir URL del Docker en local
		driver.get("http://localhost:8080");
		
		
		//CASO 1 VERIFICAR QUE LA Navbar ESTÉ VISIBLE
		
		// 1) Buscar la barra de navegación
		WebElement navbar = driver.findElement(By.cssSelector("nav.navbar"));

		// 2) Validar que esté visible
		if (navbar.isDisplayed()) {
		    System.out.println("Navbar es visible.");
		} else {
		    System.out.println("Navbar NO es visible.");
		}

		//CASO 2 Verificar que el título del navbar sea “Events list”

		// 1) Buscar el título dentro de la navbar
		WebElement title = driver.findElement(By.cssSelector(".navbar-brand"));

		// 2) Validar visibilidad
		if (title.isDisplayed()) {
		    System.out.println("El título de la navbar es visible.");
		} else {
		    System.out.println("El título de la navbar NO es visible.");
		}

		// 3) Validar texto
		String text = title.getText();
		if ("Events list".equals(text)) {
		    System.out.println("El título es correcto: Events list.");
		} else {
		    System.out.println("El título es incorrecto: " + text);	   
		
		}
		
		
		//CASO 3 Verificar que el contenedor principal .container este visible
		
		
		// 1) Buscar el contenedor principal
		WebElement mainContainer = driver.findElement(By.cssSelector("div.container"));

		// 2) Validar visibilidad
		if (mainContainer.isDisplayed()) {
		    System.out.println("El contenedor principal es visible.");
		} else {
		    System.out.println("El contenedor principal NO es visible.");
		}

		        //7) Cerrar Navegador
		        //driver.quit();	
		
	}

}

