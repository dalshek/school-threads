package org.cdp.schoolthreads.grade;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/grades")
public class GradeController {

    private final GradeProcessor processor;
    private final StatusService statusService;

    public GradeController(GradeProcessor processor, StatusService statusService) {
        this.processor = processor;
        this.statusService = statusService;
    }

    @PostMapping("/process/{subject}")
    public ResponseEntity<String> startProcessing(
            @PathVariable String subject,
            @RequestParam(defaultValue = "50") int totalStudents) {

        processor.processGrade(subject, totalStudents);

        return new ResponseEntity<>("Processor of " + subject + "started. Status request in" +
                " /api/notas/estado", HttpStatus.ACCEPTED);
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, String>> getStatus() {
        return ResponseEntity.ok(statusService.getStatusMap());
    }
}
