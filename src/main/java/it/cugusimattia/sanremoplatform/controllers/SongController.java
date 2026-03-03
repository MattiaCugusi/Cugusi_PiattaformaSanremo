package it.cugusimattia.sanremoplatform.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.cugusimattia.sanremoplatform.exceptions.BadRequestException;
import it.cugusimattia.sanremoplatform.exceptions.ResourceNotFoundException;
import it.cugusimattia.sanremoplatform.models.Song;
import it.cugusimattia.sanremoplatform.services.SongService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/songs")
public class SongController {
	
	private SongService songService;
	
	public SongController(SongService songService) {
		this.songService = songService;
	}
	
	@GetMapping()
	public ResponseEntity<List<Song>> all() {
		List<Song> events = this.songService.getAll();
		
		return ResponseEntity.ok(events);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Song> getById(@PathVariable Long id) throws ResourceNotFoundException {
		Song song = this.songService.getById(id);
		return ResponseEntity.ok(song);
	}
	
	
	@PostMapping()
	public ResponseEntity<Song> store(
		@Valid @RequestBody Song requestSong,
		BindingResult result
	) throws BadRequestException {
		if(result.hasErrors()) {
			ArrayList<String> errors = new ArrayList<String>();
			result.getAllErrors().forEach( error -> errors.add(error.getDefaultMessage()));
			throw new BadRequestException(errors);
		}
		Song songInserted = this.songService.insertSong(requestSong);
		return new ResponseEntity<>(songInserted, HttpStatus.CREATED);
	}
	
	
	/*
	 
	@PutMapping("api/events/{id}")
	public ResponseEntity<Event> update(@PathVariable Long id,
		@Valid @RequestBody Event eventRequest,
		BindingResult result
	) throws BadRequestException, ResourceNotFoundException {
		if(result.hasErrors()) {
			ArrayList<String> errors = new ArrayList<String>();
			result.getAllErrors().forEach( error -> errors.add(error.getDefaultMessage()));
			throw new BadRequestException(errors);
		}
		this.eventService.getById(id);
		Event eventUpdated = this.eventService.updateEvent(id,eventRequest);
		return ResponseEntity.status(HttpStatus.OK).body(eventUpdated);
	}
	
	@DeleteMapping("api/events/{id}")
	public ResponseEntity<?> destroy(@PathVariable Long id) throws ResourceNotFoundException {
		this.eventService.getById(id);
		this.eventService.deleteEventById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}
	
	*/
	

}
