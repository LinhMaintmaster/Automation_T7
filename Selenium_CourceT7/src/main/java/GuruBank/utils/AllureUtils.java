package GuruBank.utils;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public class AllureUtils {
    private static final Logger logger = LoggerFactory.getLogger(AllureUtils.class);
    //  attach screenshot in Allure Report
    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] takeScreenshot(WebDriver driver) {
        return safeScreenshot(driver);
    }

    public static byte[] safeScreenshot(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (UnhandledAlertException e) {
            System.out.println(" Alert is open, fallback to Desktop capture");
            return captureDesktop();
        } catch (Exception e) {
            return captureDesktop();
        }
    }

    // Take screenshot by Robot api
    private static byte[] captureDesktop() {
        try {
            Robot robot = new Robot();
            Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
            BufferedImage screenFullImage = robot.createScreenCapture(screenRect);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(screenFullImage, "png", baos);
            return baos.toByteArray();
        } catch (Exception e) {
            logger.error("Failed to capture desktop screenshot", e);
            return new byte[0];
        }
    }

}
