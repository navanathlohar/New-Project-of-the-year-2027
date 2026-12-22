
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class HRJobApplicationAutomation {

    private static final String SUBJECT =
        "Application for QA Engineer | Immediate Joiner | " +
        "4.2 Years of Experience | Manual & Automation Testing";

    private static final String RESUME_PATH =
        "D:\\Documents09_12_25\\Private\\HR";

    private static final String MESSAGE =
        "Dear HR Team,\n\n" +
        "I hope you are doing well.\n\n" +
        "I came across an opening for a QA position in your organization " +
        "and would like to express my interest in the opportunity. " +
        "I have 4.2 years of experience in Manual and Automation Testing, " +
        "with hands-on experience in Selenium WebDriver with Java, " +
        "TestNG, POM Framework, API Testing, Postman, SQL, and Agile methodology.\n\n" +
        "I am actively looking for a job change and am available to join immediately.\n\n" +
        "Please find my updated resume attached for your reference. " +
        "I would appreciate it if you could consider my profile for any suitable QA opportunities.\n\n" +
        "Looking forward to hearing from you.\n\n" +
        "Details:-\n" +
        "QA Automation Test Engineer\n" +
        "Mobile: 8805467147\n" +
        "Email: loharnavanath96@gmail.com";

    private static final List<String> HR_EMAILS = Arrays.asList(
    		"navanathtlohar@gmail.com"
       /* "mayuri.pawar@innovaesi.com",
        "lavi.verma@brickredsys.in",
        "abhilashsn@testvagrant.com",
        "anamika@hyresnap.com",
        "lekha.priya@codersbrain.com",
        "akshay.d@nishtechnologies.com",
        "garima.singh@trikatechnologies.com",
        "aniket.sharma@trbitix.com",
        "roopa.choudhary@teknikoz.com",
        "swetha.u@onasglobal.com",
        "soniya@betaitsolution.com",
        "ranjith.m@kiya.ai",
        "himanshu@devkraft.co.in",
        "vishal@allyted.com",
        "safa@tezra.in",
        "abhishek@dvgts.com",
        "d.baral@andersenlab.com",
        "rupa.chary@cginfinity.com",
        "jelin@prophecytechs.com",
        "swati@sourcebae.com",
        "rishishukla@northcorpsoftware.com",
        "lasya@cloudrek.ai",
        "poornima.sp@andortech.com",
        "lavanya.chowdhary@inkbusiness.com",
        "careers@signitysolutions.com",
        "abhinav.dang@grazitti.com",
        "aksha.e@synstacktech.com",
        "pavithra.ramesh@novintix.com",
        "bhuvana.b@dikshatech.com",
        "parvatha@pan-asia.in",
        "taiseen.syed@trism.co",
        "roshni@astersol.com",
        "ritika.gupta@mwidm.com",
        "Nitika.Kalra@helixbeat.com",
        "Kanika.gupta@calibreqa.in",
        "raviteja@sanathanaars.com",
        "hrd5@venpastaffing.com",
        "shruti.vasava@deltassi.com",
        "sakshi.choudhry@team.proofhub.com",
        "rohini@aven-sys.com",
        "archanaa.srivastav@vitimcloud.com"*/
    );

    public static void main(String[] args) throws Exception {

        // Validate resume before starting
        if (!Files.exists(Path.of(RESUME_PATH))) {
            throw new RuntimeException("Resume not found: " + RESUME_PATH);
        }

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        try {
            driver.manage().window().maximize();

            // Open Gmail
            driver.get("https://mail.google.com/");

            System.out.println("Please log in to your Gmail account.");
            System.out.println("After login, the automation will start.");

            // Wait until Gmail inbox is loaded
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='main']")
            ));

            // Allow a little time after login
            Thread.sleep(3000);

            int successCount = 0;

            for (String email : HR_EMAILS) {

                System.out.println("Preparing email for: " + email);

                try {
                    // Click Compose
                    WebElement compose = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[@role='button' and @gh='cm']")
                        )
                    );
                    compose.click();

                    // Enter recipient
                    WebElement toField = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                            By.name("to")
                        )
                    );

                    toField.sendKeys(email);
                    toField.sendKeys(Keys.ENTER);

                    // Enter subject
                    WebElement subjectField = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                            By.name("subjectbox")
                        )
                    );
                    subjectField.sendKeys(SUBJECT);

                    // Enter email content
                    WebElement messageBody = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[@aria-label='Message Body']")
                        )
                    );
                    messageBody.sendKeys(MESSAGE);

                    // Attach resume
                    WebElement attachment = wait.until(
                        ExpectedConditions.presenceOfElementLocated(
                            By.cssSelector("input[type='file']")
                        )
                    );
                    attachment.sendKeys(RESUME_PATH);

                    // Wait for attachment processing
                    Thread.sleep(3000);

                    // Click Send
                    WebElement sendButton = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath(
                                "//div[@role='button' and @aria-label='Send']"
                            )
                        )
                    );
                    sendButton.click();

                    // Confirm Gmail reports successful sending
                    wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                            "//*[contains(text(),'Message sent')]"
                        )
                    ));

                    successCount++;

                    System.out.println(
                        "SUCCESS: Email sent to " + email
                    );

                    // Wait between individual emails
                    Thread.sleep(20000);

                } catch (Exception e) {

                    System.err.println(
                        "FAILED/UNCONFIRMED for: " + email
                    );
                    System.err.println(e.getMessage());

                    // Stop rather than risk sending incorrectly
                    break;
                }
            }

            System.out.println("\n========== EXECUTION SUMMARY ==========");
            System.out.println("Total recipients: " + HR_EMAILS.size());
            System.out.println("Confirmed sent: " + successCount);
            System.out.println(
                "Not confirmed: " + (HR_EMAILS.size() - successCount)
            );
            System.out.println("=======================================");

        } finally {
            // Keep browser open for checking sent emails.
            System.out.println("Automation completed. Close Chrome manually.");
        }
    }
}
