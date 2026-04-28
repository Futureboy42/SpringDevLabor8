package hu.bme.aut.springdata.springdata_lab.dto;

import java.util.ArrayList;
import java.util.List;

public class ErrorResponseDto {
    private List<String> errors = new ArrayList<>();

    public ErrorResponseDto(List<String> errors) {
        this.errors = errors;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
}
