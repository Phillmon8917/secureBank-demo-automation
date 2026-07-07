package com.bankdemo.automation.bdd.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.github.phillmon.selenium.modulars.browser.BrowserActions;
import io.github.phillmon.selenium.utils.logging.LoggerUtil;
import io.github.phillmon.selenium.video.VideoRecorder;
import io.github.phillmon.selenium.video.VideoRecordingOptions;
import io.github.phillmon.selenium.video.VideoRetentionPolicy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReportingHooks extends BaseHooks {

    private VideoRecorder recorder;

    /** Resets soft asserts and starts recording the browser before each scenario. */
    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        resetSoftAssert();
        recorder = new VideoRecorder(driver, VideoRecordingOptions.builder()
                .withRetentionPolicy(VideoRetentionPolicy.ON_FAILURE_ONLY)
                .withMaxDimensions(1280, 720)
                .withFrameRate(6)
                .withQuality(50)
                .build());
        recorder.start(scenario.getName());
    }

    /** Attaches a screenshot to every scenario, and a video recording to failed scenarios only. */
    @After(order = 0)
    public void afterScenario(Scenario scenario) {
        byte[] screenshot = new BrowserActions(driver).takeScreenshot("afterScenario");
        scenario.attach(screenshot, "image/png", scenario.getName());

        recorder.stop(!scenario.isFailed()).ifPresent(video -> attachVideo(scenario, video));
        recorder.close();
    }

    /** Reads the recorded video from disk and attaches it to the scenario's report. */
    private void attachVideo(Scenario scenario, Path video) {
        try {
            scenario.attach(Files.readAllBytes(video), "video/avi", scenario.getName() + " - recording");
        } catch (IOException e) {
            LoggerUtil.warning("Could not attach recorded video at " + video + " to the report: " + e.getMessage());
        }
    }
}
