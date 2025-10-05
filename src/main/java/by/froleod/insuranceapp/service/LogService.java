package by.froleod.insuranceapp.service;

import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

@Service
public class LogService {
    public ByteArrayInputStream exportLogsToCSV() {
        // Заглушка для GrayLog (реально использовать REST API GrayLog)
        String csv = "timestamp,level,message\n" +
                "2025-10-05T12:00:00,INFO,Application started\n";
        return new ByteArrayInputStream(csv.getBytes(StandardCharsets.UTF_8));
    }
}

