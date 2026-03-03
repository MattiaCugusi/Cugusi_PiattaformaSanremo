package it.cugusimattia.sanremoplatform.exceptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import it.cugusimattia.sanremoplatform.dto.ResponseErrorDto;



@RestControllerAdvice
public class GlobalExceptionHandler extends Exception {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ResponseErrorDto<String>> handleResourceNotFound(ResourceNotFoundException ex) {
		ResponseErrorDto<String> responseErrordto = new ResponseErrorDto<String>(ex.getMessage(), HttpStatus.NOT_FOUND);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseErrordto);
	}

	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ResponseErrorDto<String>> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
		
		String message = "Il parametro 'id' deve essere di tipo int";
        ResponseErrorDto<String> responseErrorDto =  new ResponseErrorDto<>(message, HttpStatus.BAD_REQUEST);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseErrorDto);

	}

	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ResponseErrorDto<List<String>>> handleBadRequestException(BadRequestException e) {
		ResponseErrorDto<List<String>> responseErrorDto = new ResponseErrorDto<List<String>>(e.getErrors(), HttpStatus.BAD_REQUEST);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseErrorDto);

		
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, Object>> handleHttpMessageNotReadableException(
			HttpMessageNotReadableException e) {
		Map<String, Object> body = new HashMap<String, Object>();
		body.put("status", HttpStatus.BAD_REQUEST);
		body.put("message", e.getMessage());

		return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}
	
}
