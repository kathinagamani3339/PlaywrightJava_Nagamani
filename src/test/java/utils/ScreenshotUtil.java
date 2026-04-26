package utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class ScreenshotUtil {

    public static String takeScreenshot(Page page, String testName) {

        String timestamp = new SimpleDateFormat("yyMMdd_HHmmss").format(new Date());
        String dir = "test-output/screenshot/";

        try {
            Files.createDirectories(Paths.get(dir));
        } catch (Exception e) {
            e.printStackTrace();
        }

        Path path = Paths.get(dir + testName + "_" + timestamp + ".png");

        page.screenshot(new Page.ScreenshotOptions()
                .setPath(path)
                .setFullPage(true));

        return path.toAbsolutePath().toString();
    }
}