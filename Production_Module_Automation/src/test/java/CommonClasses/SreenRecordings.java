package CommonClasses;

import static org.monte.media.FormatKeys.EncodingKey;
import static org.monte.media.FormatKeys.FrameRateKey;
import static org.monte.media.FormatKeys.KeyFrameIntervalKey;
import static org.monte.media.FormatKeys.MIME_AVI;
import static org.monte.media.FormatKeys.MediaTypeKey;
import static org.monte.media.FormatKeys.MimeTypeKey;
import static org.monte.media.VideoFormatKeys.CompressorNameKey;
import static org.monte.media.VideoFormatKeys.DepthKey;
import static org.monte.media.VideoFormatKeys.ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE;
import static org.monte.media.VideoFormatKeys.QualityKey;

import java.awt.Dimension;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.monte.media.Format;
import org.monte.media.FormatKeys.MediaType;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SreenRecordings {

	private static final String ScreenRecordingPath = System.getProperty("user.dir")+"\\Production_Module_Files\\Screen_Recordings\\";

	
	private static ScreenRecorder screenRecorder;



	// Start screen recording with custom file name
	 public static void startRecording(String fileName) throws Exception {
		File file = new File(ScreenRecordingPath);
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		Rectangle captureSize = new Rectangle(0, 0, screenSize.width, screenSize.height);

		GraphicsConfiguration gc = GraphicsEnvironment.getLocalGraphicsEnvironment()
				.getDefaultScreenDevice().getDefaultConfiguration();

		String timestamp = new SimpleDateFormat(" yyyy MM dd_HH.mm").format(new Date());
		String finalFileName = fileName + "-" + timestamp;

		screenRecorder = new ScreenRecorder(gc, captureSize,
				new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
				new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
						CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
						DepthKey, 24, FrameRateKey, Rational.valueOf(15),
						QualityKey, 1.0f, KeyFrameIntervalKey, 15 * 60),
				null, null, file) {

			@Override
			protected File createMovieFile(Format fileFormat) throws IOException {
				if (!movieFolder.exists()) {
					movieFolder.mkdirs();
				}
				return new File(movieFolder,
						finalFileName + "." + org.monte.media.Registry.getInstance().getExtension(fileFormat));
			}
		};

		screenRecorder.start();
		System.out.println("Recording started: " + finalFileName);
	}

	// Stop screen recording
	 @AfterSuite
	public static void stopRecording() throws Exception {
		if (screenRecorder != null) {
			screenRecorder.stop();
			System.out.println("Recording stopped.");
		}
	}

	 @Test
	public static void Admin_Sanction_Application_And_ApprovalSuit() throws Exception {
		String FileName = "Admin_Sanction_Application_And_Approval ";
		
		startRecording(FileName);
	}
	
	 @Test
	public static void Admin_Sanction_Application_And_ESS_Side_ApprovalSuit() throws Exception {
		String FileName = "Admin_Sanction_Application_And_ESS_Side_Approval ";
		
		startRecording(FileName);
	}
	
	 @Test
	public static void ESS_Sanction_Application_Admin_Side_ApprovalSuit() throws Exception {
		String FileName = "ESS_Sanction_Application_Admin_Side_Approval ";
		
		startRecording(FileName);
	}
	
	 @Test
	public static void ESS_Sanction_Application_And_ApprovalSuite() throws Exception {
		String FileName = "ESS_Sanction_Application_And_Approval ";
		
		startRecording(FileName);
	}
	
	
	
	
	
	
	
}
