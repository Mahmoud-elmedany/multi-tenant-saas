package org.example.multitenantsaas.ExceptionHandler;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
@Setter
@Getter
public class ApiError {

    private boolean success;
    private int status;
    private String message;
    private String path;
    private LocalDateTime timestamp;


}