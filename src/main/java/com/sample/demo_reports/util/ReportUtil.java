package com.sample.demo_reports.util;

import com.sample.demo_reports.vo.ReportTemplate;
import net.sf.jasperreports.engine.*;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.Map;

@Scope("prototype")
public class ReportUtil {
    private final static String PATH = "/templates/jasper/certificados/";
    private final static String REPORTS_PATH = "src/main/resources/reports/";
    private final static ObjectMapper mapper = new ObjectMapper();

    public static void generateReport(final ReportTemplate data) {
        try(final InputStream dir = getPath(data.retrieveTemplateName())) {
            final Map<String, Object> dataAsMap = convertDataToMap(data);
            //final JasperReport report = JasperCompileManager.compileReport(dir);
            final JasperPrint print = JasperFillManager.fillReport(dir, dataAsMap, new JREmptyDataSource());
            JasperExportManager.exportReportToPdfFile(print, destinationPath(data.retrieveKeyField()));

        } catch (JRException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static StreamingResponseBody retrieveReport(String fileName) {
        File absoluteFilePath = new File(String.format("%s%s.pdf", REPORTS_PATH, fileName));
        if (!absoluteFilePath.exists()) {
            throw new HttpClientErrorException(HttpStatusCode.valueOf(404));
        }

        return outputStream -> {
            try (InputStream inputStream = new FileInputStream(absoluteFilePath)) {
                inputStream.transferTo(outputStream);
            }
        };
    }

    private static String destinationPath(String fileName) {
        return REPORTS_PATH.concat(fileName).concat(".pdf");
    }

    private static Map<String, Object> convertDataToMap(Object data) {
        return mapper.convertValue(data, new TypeReference<>() {
        });
    }

    private static InputStream getPath(final String templateName) throws FileNotFoundException {
        return ReportUtil.class.getResourceAsStream(PATH.concat(templateName));
    }
}

