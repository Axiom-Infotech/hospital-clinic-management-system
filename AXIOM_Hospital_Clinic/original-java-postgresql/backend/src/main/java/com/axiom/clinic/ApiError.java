package com.axiom.clinic;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.dao.DataIntegrityViolationException;
import jakarta.persistence.OptimisticLockException;
import java.util.*;
@RestControllerAdvice
public class ApiError {
 public static class Problem extends RuntimeException {public final int status;public Problem(int status,String message){super(message);this.status=status;}}
 public static Problem bad(String message){return new Problem(400,message);} public static Problem forbidden(){return new Problem(403,"You do not have permission to access this record.");}
 @ExceptionHandler(Problem.class) ResponseEntity<?> problem(Problem e){return ResponseEntity.status(e.status).body(Map.of("message",e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> validation(MethodArgumentNotValidException e){return ResponseEntity.badRequest().body(Map.of("message",e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Invalid input")));}
 @ExceptionHandler({DataIntegrityViolationException.class,OptimisticLockException.class,org.springframework.orm.ObjectOptimisticLockingFailureException.class}) ResponseEntity<?> conflict(Exception e){return ResponseEntity.status(409).body(Map.of("message","This record conflicts with an existing record or was updated. Refresh and try again."));}
 @ExceptionHandler({IllegalArgumentException.class,org.springframework.http.converter.HttpMessageNotReadableException.class}) ResponseEntity<?> invalid(Exception e){return ResponseEntity.badRequest().body(Map.of("message","Invalid request. Check the values and date/time format."));}
 @ExceptionHandler(Exception.class) ResponseEntity<?> unexpected(Exception e){org.slf4j.LoggerFactory.getLogger(ApiError.class).error("Request failed",e);return ResponseEntity.status(500).body(Map.of("message","The request could not be completed. Please retry."));}
}
