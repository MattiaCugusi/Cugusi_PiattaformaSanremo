package it.cugusimattia.sanremoplatform.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.cugusimattia.sanremoplatform.exceptions.ResourceNotFoundException;
import it.cugusimattia.sanremoplatform.models.Artist;
import it.cugusimattia.sanremoplatform.models.Song;
import it.cugusimattia.sanremoplatform.repositories.ArtistRepository;
import it.cugusimattia.sanremoplatform.services.ArtistService;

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
	
	
	
}
