package com.sample.demo_reports.business;

import com.sample.demo_reports.vo.CourseCertificate;
import com.sample.demo_reports.util.ReportUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

@Service
public class ReportService {
    public void generateReport(final CourseCertificate cert) {
        ReportUtil.generateReport(cert);
    }

    public StreamingResponseBody loadReport(final String fileName) {
        return ReportUtil.retrieveReport(fileName);
    }
}
