package org.AquaMail.TestUtils;

import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	static ExtentReports extent;

	public static ExtentReports getReporterObeject() {
		
		String path = Paths.get(System.getProperty("user.dir"), "reports", "index.html").toString();
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Aqua Mail Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Xiaomi 22071212AG", "Android 14");
		return extent;
	}
}
