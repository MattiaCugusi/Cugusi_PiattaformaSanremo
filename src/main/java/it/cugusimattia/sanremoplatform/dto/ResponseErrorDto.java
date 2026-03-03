package it.cugusimattia.sanremoplatform.dto;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class ResponseErrorDto<T> {

	private T message;
	private HttpStatus status;
	private LocalDateTime errorTime;
	



	public ResponseErrorDto(T message, HttpStatus status) {
		this.message = message;
		this.status = status;
		this.errorTime = LocalDateTime.now();
	}
}
