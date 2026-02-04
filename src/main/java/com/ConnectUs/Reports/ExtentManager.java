package com.ConnectUs.Reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getExtentReport() {

        if (extent == null) {
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "OpenCart Automation");
            extent.setSystemInfo("Tester", "QA Automation");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Environment", "Maruti");

        }
        return extent;
    }
}
