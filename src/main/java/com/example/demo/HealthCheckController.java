package com.example.demo;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@RestController
class HealthCheckController {

    // Your solution

    private static final String fullFormat = "full";
    private static final String shortFormat = "short";

    @GetMapping(value = "/healthcheck")
    @ResponseBody
    public ResponseEntity<HealthStatus> healthcheck(@RequestParam String format) throws BadRequestException {

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);

        if (format == null || format.isEmpty()) {
            throw new BadRequestException("Required request parameter 'format' is not present");
        }
        ResponseEntity<HealthStatus> response;
        if (format.equals(fullFormat)) {
            response = ResponseEntity.ok().headers(headers).body(new HealthStatus(ZonedDateTime.now(ZoneId.of("UTC")), HealthCheckStatus.OK));
        } else if (format.equals(shortFormat)) {
            response = ResponseEntity.ok().headers(headers).body(new HealthStatus(HealthCheckStatus.OK));
        } else {
            throw new BadRequestException("Required value for request parameter 'format' is not matching. Pls correct !");
        }
        return response;
    }

    @PutMapping(value = "/healthcheck")
    public ResponseEntity healthcheckPut() {
        return new ResponseEntity<>(HttpStatus.METHOD_NOT_ALLOWED);
    }

    @PostMapping(value = "/healthcheck")
    public ResponseEntity healthcheckPost() {
        return new ResponseEntity<>(HttpStatus.METHOD_NOT_ALLOWED);
    }

    @PatchMapping(value = "/healthcheck")
    public ResponseEntity healthcheckPatch() {
        return new ResponseEntity<>(HttpStatus.METHOD_NOT_ALLOWED);
    }

    @DeleteMapping(value = "/healthcheck")
    public ResponseEntity healthcheckDelete() {
        return new ResponseEntity<>(HttpStatus.METHOD_NOT_ALLOWED);
    }
}

class HealthStatus {
    private ZonedDateTime currentTime;
    private HealthCheckStatus status;

    public HealthStatus(ZonedDateTime currentTime, HealthCheckStatus status) {
        this.currentTime = currentTime;
        this.status = status;
    }

    public HealthStatus(HealthCheckStatus status) {
        this.status = status;
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public ZonedDateTime getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(ZonedDateTime currentTime) {
        this.currentTime = currentTime;
    }

    public HealthCheckStatus getStatus() {
        return status;
    }

    public void setStatus(HealthCheckStatus status) {
        this.status = status;
    }
}

enum HealthCheckStatus {
    OK("OK");

    private String desc;

    HealthCheckStatus(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}

