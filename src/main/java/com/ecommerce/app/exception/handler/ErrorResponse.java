package com.ecommerce.app.exception.handler;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private Map<String, String> fieldErrors;

    public ErrorResponse() {}

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private LocalDateTime timestamp; private int status;
        private String error; private String message;
        private Map<String, String> fieldErrors;

        public Builder timestamp(LocalDateTime v) { this.timestamp = v; return this; }
        public Builder status(int v) { this.status = v; return this; }
        public Builder error(String v) { this.error = v; return this; }
        public Builder message(String v) { this.message = v; return this; }
        public Builder fieldErrors(Map<String, String> v) { this.fieldErrors = v; return this; }
        public ErrorResponse build() {
            ErrorResponse r = new ErrorResponse();
            r.timestamp = timestamp; r.status = status; r.error = error;
            r.message = message; r.fieldErrors = fieldErrors; return r;
        }
    }

    public LocalDateTime getTimestamp() { return timestamp; } public void setTimestamp(LocalDateTime v) { this.timestamp = v; }
    public int getStatus() { return status; } public void setStatus(int v) { this.status = v; }
    public String getError() { return error; } public void setError(String v) { this.error = v; }
    public String getMessage() { return message; } public void setMessage(String v) { this.message = v; }
    public Map<String, String> getFieldErrors() { return fieldErrors; } public void setFieldErrors(Map<String, String> v) { this.fieldErrors = v; }
}
