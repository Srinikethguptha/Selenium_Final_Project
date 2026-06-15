package project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class AutomationFlight {

    private WebDriver driver;
    private WebDriverWait wait;

    // 1. Define the DataProvider containing your test variations
    @DataProvider(name = "flightData")
    public Object[][] getFlightData() {
        return new Object[][] {
            { "Paris", "London", "sriniketh", "123 Main St London" },
            { "Boston", "Berlin", "sathwik", "456 berlin" },
            { "San Diego", "New York", "Charan Yadav", "789 Pine Rd NewYork" }
        };
    }

    // Changed to @BeforeMethod so a fresh browser opens for each separate dataset
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    // 2. Link the test to the DataProvider and add parameters to the method signature
    @Test(dataProvider = "flightData", description = "Automate the end-to-end flight booking flow with multiple inputs")
    public void testFlightBookingFlow(String departure, String destination, String passengerName, String passengerAddress) throws InterruptedException {
        
        // 1. Navigate to the Simple Travel Agency application
        driver.get("https://blazedemo.com/");

        // 2. Select a departure city dynamically from the dropdown
        WebElement departureDropdown = driver.findElement(By.name("fromPort"));
        Select selectDeparture = new Select(departureDropdown); 
        selectDeparture.selectByValue(departure);

        // 3. Select a destination city dynamically from the dropdown
        WebElement destinationDropdown = driver.findElement(By.name("toPort"));
        Select selectDestination = new Select(destinationDropdown);
        selectDestination.selectByValue(destination);

        // 4. Click on the "Find Flights" button
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // 5. Verify that a list of available flights is displayed
        WebElement flightsHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h3[contains(text(),'Flights from')]")
        ));
        Assert.assertTrue(flightsHeader.isDisplayed(), "Verification Failed: Flight list is not displayed.");

        // 6. Select one flight by clicking "Choose This Flight"
        WebElement chooseFlightButton = driver.findElement(By.cssSelector("table.table tbody tr:nth-child(1) input[type='submit']"));
        chooseFlightButton.click();

        // 7. Verify that the "Purchase Flight" page is displayed with flight details and total cost
        WebElement purchasePageHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Your flight from')]")
        ));
        WebElement totalCostElement = driver.findElement(By.xpath("//p[contains(text(),'Total Cost:')]"));
        
        Assert.assertTrue(purchasePageHeader.isDisplayed(), "Verification Failed: Purchase page header not found.");
        Assert.assertTrue(totalCostElement.isDisplayed(), "Verification Failed: Total Cost element not displayed.");

        // 8. Enter dynamic personal details required for booking
        driver.findElement(By.id("inputName")).sendKeys(passengerName);
		Thread.sleep(1000);

        driver.findElement(By.id("address")).sendKeys(passengerAddress);
        driver.findElement(By.id("city")).sendKeys("Austin");
        driver.findElement(By.id("state")).sendKeys("Texas");
        driver.findElement(By.id("zipCode")).sendKeys("78701");

        // 9. Enter valid payment details
        WebElement cardTypeDropdown = driver.findElement(By.id("cardType"));
        Select selectCard = new Select(cardTypeDropdown);
        selectCard.selectByValue("visa");

        driver.findElement(By.id("creditCardNumber")).sendKeys("4111222233334444");
        driver.findElement(By.id("creditCardMonth")).clear();
        driver.findElement(By.id("creditCardMonth")).sendKeys("11");
        driver.findElement(By.id("creditCardYear")).clear();
        driver.findElement(By.id("creditCardYear")).sendKeys("2028");
        driver.findElement(By.id("nameOnCard")).sendKeys(passengerName);

        // 10. Click on the "Purchase Flight" button
        driver.findElement(By.cssSelector("input[value='Purchase Flight']")).click();

        // 11. Verify that the flight booking is completed successfully and a confirmation message is displayed
        WebElement confirmationHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Thank you for your purchase today!')]")
        ));

        Assert.assertTrue(confirmationHeader.isDisplayed(), "Verification Failed: Confirmation message not visible.");
        
        System.out.println("\n=============================================");
        System.out.println("SUCCESS: Flight booked for " + passengerName + " (" + departure + " to " + destination + ")");
        WebElement bookingId = driver.findElement(By.xpath("//tr[1]/td[2]"));
        System.out.println("Booking Reference ID: " + bookingId.getText());
        System.out.println("=============================================");
    }

    // Changed to @AfterMethod to close the browser cleanly after EACH iteration
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}