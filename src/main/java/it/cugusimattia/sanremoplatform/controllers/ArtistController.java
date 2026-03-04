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
import it.cugusimattia.sanremoplatform.models.Artist;
import it.cugusimattia.sanremoplatform.models.Song;
import it.cugusimattia.sanremoplatform.repositories.ArtistRepository;
import it.cugusimattia.sanremoplatform.services.ArtistService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/artists")

public class ArtistController {
	
	private ArtistService artistService;

	public ArtistController(ArtistService artistService) {
		super();
		this.artistService = artistService;
	}
	
	@GetMapping()
	public ResponseEntity<List<Artist>> all(){
		List<Artist> artists = this.artistService.getAll();
		
		return ResponseEntity.ok(artists);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Artist> getById(@PathVariable Long id) throws ResourceNotFoundException{
		Artist artist = this.artistService.getById(id);
		
		return ResponseEntity.ok(artist);
	}
	
	@PostMapping()
	public ResponseEntity<Artist> store(
			 @Valid @RequestBody Artist requestArtist,
			 BindingResult result
			) throws BadRequestException {
				if(result.hasErrors()) {
					ArrayList<String> errors = new ArrayList<String>();
					result.getAllErrors().forEach( error -> errors.add(error.getDefaultMessage()));
					throw new BadRequestException(errors);
				}
				
				Artist artistInserted = this.artistService.insertArtist(requestArtist);
				
				return new ResponseEntity<>(artistInserted, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Artist> update(
			@PathVariable Long id,
			@Valid @RequestBody Artist artistRequest,
			BindingResult result
		) throws BadRequestException, ResourceNotFoundException {
			if(result.hasErrors()) {
				ArrayList<String> errors = new ArrayList<String>();
				result.getAllErrors().forEach( error -> errors.add(error.getDefaultMessage()));
				throw new BadRequestException(errors);
			}
			
			artistRequest.setId(id);
			this.artistService.getById(id);
			Artist artistUpdated = this.artistService.updateArtist(artistRequest.getId(), artistRequest);
			
			return ResponseEntity.status(HttpStatus.OK).body(artistUpdated);
			
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> destroy(@PathVariable Long id) throws ResourceNotFoundException {
		this.artistService.getById(id);
		this.artistService.deleteArtistById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}
	

}
	
	
	

