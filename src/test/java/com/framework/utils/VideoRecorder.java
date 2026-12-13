package com.framework.utils;

import org.monte.media.Format;
import org.monte.media.FormatKeys;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;
import java.awt.*;
import java.io.File;
import static org.monte.media.FormatKeys.*;
import static org.monte.media.VideoFormatKeys.*;

public class VideoRecorder extends ScreenRecorder {

    private static ThreadLocal<VideoRecorder> recorder = new ThreadLocal<>();
    private static ThreadLocal<String> videoPathHolder = new ThreadLocal<>();

    public VideoRecorder(GraphicsConfiguration cfg, Rectangle captureArea,
                         Format fileFormat, Format screenFormat,
                         Format mouseFormat, Format audioFormat,
                         File movieFolder) throws Exception {
        super(cfg, captureArea, fileFormat, screenFormat, mouseFormat, audioFormat, movieFolder);
    }

    @Override
    protected File createMovieFile(Format fileFormat) throws java.io.IOException {
        File dir = new File("target/videos");
        if (!dir.exists()) dir.mkdirs();
        File f = super.createMovieFile(fileFormat);
        videoPathHolder.set(f.getAbsolutePath());
        return f;
    }

    public static String getVideoPath() { return videoPathHolder.get(); }

    public static void startRecording(String testName) {
        try {
            File file = new File("target/videos");
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            Rectangle captureSize = new Rectangle(0, 0, screenSize.width, screenSize.height);
            GraphicsConfiguration gc = GraphicsEnvironment.getLocalGraphicsEnvironment()
                    .getDefaultScreenDevice().getDefaultConfiguration();

            VideoRecorder rec = new VideoRecorder(gc, captureSize,
                    new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
                    new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                            CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE, DepthKey, 24,
                            FrameRateKey, Rational.valueOf(15), QualityKey, 1.0f, KeyFrameIntervalKey, 15 * 60),
                    // FIX: Don't pass null mouseFormat - this caused NPE on Java 25
                    new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black", FrameRateKey, Rational.valueOf(30)),
                    null, file);
            rec.start();
            recorder.set(rec);
        } catch (Exception e) {
            System.out.println("Video recording failed to start: " + e.getMessage());
            recorder.set(null);
        }
    }

    public static void stopRecording() {
        try {
            VideoRecorder rec = recorder.get();
            if (rec != null) {
                rec.stop();
            }
        } catch (Exception e) {
            // Monte NPE on Java 25 - ignore, don't fail test
            System.out.println("Video stop failed (ignored): " + e.getMessage());
        } finally {
            recorder.remove();
        }
    }

    // Keep for backward compat - BaseTest uses getVideoPath()
    public static String videoPath = null;
}