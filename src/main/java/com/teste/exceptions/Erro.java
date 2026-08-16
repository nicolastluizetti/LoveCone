package com.teste.exceptions;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Erro {

    private Integer status;
    private String type;
    private String title;
    private String detail;
    private String instance;
    private OffsetDateTime timestamp;
    private List<FieldViolation> violations;

    public static Erro of(Integer status, String title, String detail, String instance) {
        Erro error = new Erro();
        error.setStatus(status);
        error.setTitle(title);
        error.setDetail(detail);
        error.setInstance(instance);
        error.setTimestamp(OffsetDateTime.now());
        return error;
    }

    public static Erro of(Integer status, String title, String detail, String instance, List<FieldViolation> violations) {
        Erro error = of(status, title, detail, instance);
        error.setViolations(violations);
        return error;
    }

    @Getter
    @Setter
    public static class FieldViolation {
        private String name;
        private String userMessage;

        public FieldViolation(String name, String userMessage) {
            this.name = name;
            this.userMessage = userMessage;
        }
    }
}
