package com.sample.demo_reports.controller;

import com.sample.demo_reports.business.ReportService;
import com.sample.demo_reports.vo.CourseCertificate;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

@RestController
@RequestMapping("/reports")
public class ReportController {
    private final ReportService service;

    public ReportController(final ReportService service) {
        this.service = service;
    }

    @PostMapping("generate/course-certificate")
    public void reportGenerator(@RequestBody CourseCertificate cert) {
        service.generateReport(cert);
    }

    @GetMapping(value = "download/{cpf}", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<StreamingResponseBody> downloadReport(@PathVariable String cpf) {
        final StreamingResponseBody response = service.loadReport(cpf);

        return ResponseEntity.ok()
                .header("Content-Disposition",
                        "attachment; filename=certificado.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(response);
    }

}
