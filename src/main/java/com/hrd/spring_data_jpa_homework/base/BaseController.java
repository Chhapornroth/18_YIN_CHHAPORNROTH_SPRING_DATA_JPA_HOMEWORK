package com.hrd.spring_data_jpa_homework.base;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.time.Instant;

public abstract class BaseController {
    protected <T>ResponseEntity<ResponseAPI<T>> response() {
        return ResponseEntity.ok().build();
    }

    protected ResponseEntity<ResponseAPI<Object>> response(String message, HttpStatus status) {
        return ResponseEntity.ok(ResponseAPI.builder().message(message).status(status).build());
    }

    protected <T> ResponseEntity<ResponseAPI<T>> response(String message, T payload) {
        return ResponseEntity.ok(ResponseAPI.<T>builder().message(message).payload(payload).status(HttpStatus.OK).build());
    }

    protected <T> ResponseEntity<ResponseAPI<T>> response(String message, T payload, HttpStatus status) {
        return ResponseEntity.status(status).body(ResponseAPI.<T>builder().message(message).payload(payload).status(status).build());
    }

    public ResponseEntity<ProblemDetail> problemDetailResponseEntity(Object errors, HttpStatus status){
        ProblemDetail problemDetail = ProblemDetail.forStatus(status);
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("details", errors);
        return new ResponseEntity<>(problemDetail, status);
    }
}
