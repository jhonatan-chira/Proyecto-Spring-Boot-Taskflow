package pe.chira.taskflow.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pe.chira.taskflow.exception.BadRequestException;

import java.util.Map;

@RestControllerAdvice
public class RestExceptionHandling {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(BadRequestException.class)
    ProblemDetail handleBadRequestException(BadRequestException exception){
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

//    Map<String, String> handleBadRequestException(BadRequestException exception){
//        return Map.of("error","Se ha generado un error","detalles",exception.getMessage());
//    }

}
