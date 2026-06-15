package project;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BlazedemoBookingAutomation {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://blazedemo.com/");
            driver.manage().window().maximize();

           
            WebElement departureDropdown = driver.findElement(By.name("fromPort"));
             Select selectDeparture = new Select(departureDropdown);
            selectDeparture.selectByValue("Paris");
            Thread.sleep(1000);
            System.out.println("Departure City is paris");

           
            WebElement destinationDropdown = driver.findElement(By.name("toPort"));
            Select selectDestination = new Select(destinationDropdown);
            selectDestination.selectByValue("London"); 
            Thread.sleep(1000);
            System.out.println("Destination city is London");

           
            driver.findElement(By.cssSelector("input[type='submit']")).click();
            System.out.println("Submit button clicked");

           
            WebElement flightsHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h3[contains(text(),'Flights from')]")
            ));
            Thread.sleep(1000);
            if (flightsHeader.isDisplayed()) {
                System.out.println("Available flights list is successfully displayed.");
                System.out.println("Flight selected successfully");

            }

            WebElement chooseFlightButton = driver.findElement(By.cssSelector("table.table tbody tr:nth-child(1) input[type='submit']"));
            chooseFlightButton.click();
            Thread.sleep(1000);

            WebElement purchasePageHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h2[contains(text(),'Your flight from')]")
            ));
            WebElement totalCostElement = driver.findElement(By.xpath("//p[contains(text(),'Total Cost:')]"));
            
            if (purchasePageHeader.isDisplayed() && totalCostElement.isDisplayed()) {
                System.out.println("Purchase Flight page with total cost is verified. " + totalCostElement.getText());
            }

            driver.findElement(By.id("inputName")).sendKeys("Sriniketh Guptha");
            Thread.sleep(1000);
            driver.findElement(By.id("address")).sendKeys("22-52");
            Thread.sleep(1000);
            driver.findElement(By.id("city")).sendKeys("Austin");
            Thread.sleep(1000);
            driver.findElement(By.id("state")).sendKeys("Texas");
            Thread.sleep(1000);
            driver.findElement(By.id("zipCode")).sendKeys("78701");
            Thread.sleep(1000);
            System.out.println("Basic details filled");

            WebElement cardTypeDropdown = driver.findElement(By.id("cardType"));
            Select selectCard = new Select(cardTypeDropdown);
            selectCard.selectByValue("visa");
            Thread.sleep(1000);

            driver.findElement(By.id("creditCardNumber")).sendKeys("2285 4785 9654");
            Thread.sleep(1000);
            driver.findElement(By.id("creditCardMonth")).clear();
            driver.findElement(By.id("creditCardMonth")).sendKeys("11");
            Thread.sleep(1000);
            driver.findElement(By.id("creditCardYear")).clear();
            driver.findElement(By.id("creditCardYear")).sendKeys("2028");
            Thread.sleep(1000);
            driver.findElement(By.id("nameOnCard")).sendKeys("Sriniketh Guptha");
            Thread.sleep(1000);
            System.out.println("Credit card details entered successfully");

            driver.findElement(By.cssSelector("input[value='Purchase Flight']")).click();
            Thread.sleep(1000);

            WebElement confirmationHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h1[contains(text(),'Thank you for your purchase today!')]")
            ));

            if (confirmationHeader.isDisplayed()) {
                
                System.out.println("SUCCESS: Flight booking completed successfully!");
                System.out.println("Confirmation Message: " + confirmationHeader.getText());
                Thread.sleep(1000);
                
                WebElement bookingId = driver.findElement(By.xpath("//tr[1]/td[2]"));
                System.out.println("Booking Reference ID: " + bookingId.getText());
                
            } else {
                System.out.println("FAILURE: Flight booking confirmation not found.");
            }

        } catch (Exception e) {
            System.err.println("An error occurred during the execution: " + e.getMessage());
            e.printStackTrace();
            
        } finally {
        	
            driver.quit();
        }
    }
}
