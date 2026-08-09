package com.academic.authenticityvalidator.dto;

public class HealthResponseDto {
    private String status;
    private String message;

    public HealthResponseDto() {}

    public HealthResponseDto(String status, String message) {
        this.status = status;
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public static HealthResponseDtoBuilder builder() {
        return new HealthResponseDtoBuilder();
    }

    public static class HealthResponseDtoBuilder {
        private String status;
        private String message;

        public HealthResponseDtoBuilder status(String status) {
            this.status = status;
            return this;
        }

        public HealthResponseDtoBuilder message(String message) {
            this.message = message;
            return this;
        }

        public HealthResponseDto build() {
            return new HealthResponseDto(status, message);
        }
    }
}
