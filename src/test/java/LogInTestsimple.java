import org.openqa.selenium.By;
        import org.openqa.selenium.WebDriver;
        import org.openqa.selenium.WebElement;
        import org.openqa.selenium.chrome.ChromeDriver;
        import org.openqa.selenium.support.ui.ExpectedConditions;
        import org.openqa.selenium.support.ui.WebDriverWait;

        import java.time.Duration;

public class LogInTestsimple {
  public static void main(String[]args){
    System.setProperty("webdriver.chrome.driver","C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
    WebDriver driver1 = new ChromeDriver();
    driver1.get("https://qaloginpage.ccbp.tech/");
    WebElement usernameel = driver1.findElement(By.id("username"));
    usernameel.sendKeys("rahul");
    System.out.println("username entered");
    WebElement passwordel = driver1.findElement(By.id("password"));
    passwordel.sendKeys("rahul@2023");
    System.out.println("password entered");
    WebElement loginel = driver1.findElement(By.className("login-button"));
    loginel.click();
    System.out.println("login button clicked");
    String expectedurl1 = "https://qaloginpage.ccbp.tech/home";
    WebDriverWait wait1 = new WebDriverWait(driver1, Duration.ofSeconds(10));
    wait1.until(ExpectedConditions.urlToBe(expectedurl1));
    String currenturl1 = driver1.getCurrentUrl();
    if(expectedurl1.equals(currenturl1)){
      System.out.println("Logged in successfully");
    }
    driver1.quit();
    WebDriver driver2 = new ChromeDriver();
    driver2.get("https://qaotploginpage.ccbp.tech");
    WebElement emailel = driver2.findElement(By.id("email"));
    emailel.sendKeys("example@gmail.com");
    System.out.println("email address entered");
    WebElement sendotpel = driver2.findElement(By.className("send-otp-btn"));
    sendotpel.click();
    WebDriverWait titlewait = new WebDriverWait(driver2,Duration.ofSeconds(10));
    titlewait.until(ExpectedConditions.titleIs("OTP Verification"));
    String expectedtitle = "OTP Verification";
    String currentpagetitle = driver2.getTitle();
    if(expectedtitle.equals(currentpagetitle)){
      System.out.println("OTP sent successfully");
      System.out.println(currentpagetitle);
    }
    WebElement enterotpel = driver2.findElement(By.id("otp"));
    enterotpel.sendKeys("123456");
    System.out.println("OTP entered");
    WebElement OTPverifyel = driver2.findElement(By.id("verifyOtpBtn"));
    OTPverifyel.click();
    String expectedurl2 = "https://qaotploginpage.ccbp.tech/home";
    WebDriverWait wait2 = new WebDriverWait(driver2, Duration.ofSeconds(10));
    wait2.until(ExpectedConditions.urlToBe(expectedurl2));
    String currrenturl2 = driver2.getCurrentUrl();
    if(expectedurl2.equals(currrenturl2)){
      System.out.println("Logged in successfully");
      System.out.println(driver2.getTitle());
    }
    driver2.quit();

  }
}
