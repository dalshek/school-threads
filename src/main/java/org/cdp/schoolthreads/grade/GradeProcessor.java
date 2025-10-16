package org.cdp.schoolthreads.grade;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class GradeProcessor {

    private final GradeRepository gradeRepository;
    private final StatusService statusService;
    private final Random random  = new Random();

    public GradeProcessor(GradeRepository gradeRepository, StatusService statusService) {
        this.gradeRepository = gradeRepository;
        this.statusService = statusService;
    }

    /**
     *
     *
     */
    @Async("threadPoolTaskExecutor")
    public void processGrade(String subject, int totalStudents) {
        String threadName = Thread.currentThread().getName();
        statusService.updateStatus(subject, "Started by " + threadName);

        try {
            System.out.println("--> THREAD " + threadName + " processing subject: " + subject);
            Thread.sleep(random.nextInt(3000) + 2000);

            for(int i = 1; i <= totalStudents; i++) {
                GradeEntity grade = new GradeEntity();
                grade.setSubject(subject);
                grade.setStudentName("Student " + i);
                grade.setScore(random.nextDouble() * 10);
                grade.setExecutedThread(threadName);
                gradeRepository.save(grade);
            }
        } catch (InterruptedException e) {
            statusService.updateStatus(subject, "ERROR: Interrupted task");
            Thread.currentThread().interrupt();
        }
    }
}
