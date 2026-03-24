package sg.edu.choppee.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import sg.edu.choppee.exception.NotFoundException;
import sg.edu.choppee.exception.OutOfStockException;

@ControllerAdvice
public class GlobalControllerAdvice {
	
	// EXCEPTION HANDLING
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<String> handleObjectNotFound(
		NotFoundException e) {
		return ResponseEntity
			.status(HttpStatus.NOT_FOUND)
			.body(e.getMessage());
	}
	
	@ExceptionHandler(OutOfStockException.class)
	public ResponseEntity<String> handleObjectNotFound(
		OutOfStockException e) {
		return ResponseEntity
			.status(HttpStatus.NO_CONTENT)
			.body(e.getMessage());
	}

}
