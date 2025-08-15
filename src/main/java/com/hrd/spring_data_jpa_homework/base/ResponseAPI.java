package com.hrd.spring_data_jpa_homework.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseAPI <T>{
    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T payload;

    private HttpStatus status;

    @Builder.Default
    private LocalDateTime instant = LocalDateTime.now();
}
