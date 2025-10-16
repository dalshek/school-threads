package org.cdp.schoolthreads.grade;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class StatusService {

    private final Map<String, String> statusMap = new ConcurrentHashMap<>();

    public synchronized void updateStatus(String grade, String status) {
        System.out.println("STATUS LOG -  Grade: " + grade + ", New Status: " + status +
        " (Thread: " + Thread.currentThread().getName() + ")");
        statusMap.put(grade, status);
    }

    public Map<String, String> getStatusMap() {
        return statusMap;
    }
}
