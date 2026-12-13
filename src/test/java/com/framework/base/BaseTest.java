package com.framework.base;

import com.framework.utils.DriverFactory;
import com.framework.utils.VideoRecorder;
import io.qameta.allure.Allure;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import java.io.File;
import java.io.FileInputStream;

public class BaseTest {

    public WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    @BeforeMethod
    public void setUp() throws Exception {
        VideoRecorder.startRecording("test");
        DriverFactory.initDriver();
    }

    @AfterMethod
    public void tearDown(ITestResult result) throws Exception {
        if (result.getStatus() == ITestResult.FAILURE) {
            VideoRecorder.stopRecording();
            String path = VideoRecorder.getVideoPath();
            if (path != null) {
                File video = new File(path);
                if (video.exists()) {
                    Allure.addAttachment("Failure Video - " + result.getName(),
                            "video/avi", new FileInputStream(video), "avi");
                }
            }
        } else {
            VideoRecorder.stopRecording();
            String path = VideoRecorder.getVideoPath();
            if (path != null) {
                File video = new File(path);
                if (video.exists()) video.delete();
            }
        }
        DriverFactory.quitDriver();
    }
}