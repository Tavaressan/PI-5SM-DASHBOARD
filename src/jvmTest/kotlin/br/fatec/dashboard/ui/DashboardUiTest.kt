package br.fatec.dashboard.ui

import io.github.bonigarcia.wdm.WebDriverManager
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class DashboardUiTest {
    private lateinit var driver: WebDriver
    private val baseUrl = "http://localhost:8080"

    @BeforeEach
    fun setUp() {
        // Use WebDriverManager to download the appropriate ChromeDriver
        WebDriverManager.chromedriver().setup()
        val options = ChromeOptions()
        // Run in headless mode for CI environments, can be removed for local debugging
        options.addArguments("--headless", "--disable-gpu", "--window-size=1920,1080")
        driver = ChromeDriver(options)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10))
    }

    @AfterEach
    fun tearDown() {
        driver.quit()
    }

    @Test
    fun `dashboard loads and shows main elements`() {
        driver.get(baseUrl)
        val wait = WebDriverWait(driver, Duration.ofSeconds(15))

        // Verify page title contains "Dashboard" (adjust if actual title differs)
        wait.until(ExpectedConditions.titleContains("Dashboard"))

        // Example element checks – modify selectors to match the actual UI
        // Navigation bar
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("nav")))
        // Main content container (example id)
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("main-content")))
        // Footer
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("footer")))
    }
}
