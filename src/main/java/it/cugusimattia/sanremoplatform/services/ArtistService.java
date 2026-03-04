package it.cugusimattia.sanremoplatform.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import it.cugusimattia.sanremoplatform.exceptions.ResourceNotFoundException;
import it.cugusimattia.sanremoplatform.models.Artist;
import it.cugusimattia.sanremoplatform.repositories.ArtistRepository;

@Service
public class ArtistService {
	private ArtistRepository artistrepository;

	public ArtistService(ArtistRepository artistrepository) {
		super();
		this.artistrepository = artistrepository;
	}
	
	public List<Artist> getAll(){
		return artistrepository.findAll();
				
	}
	
	public Artist getById(Long id) throws ResourceNotFoundException {
		Artist artist = artistrepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("Artista con Id " + id + " non trovato")
		);
		
		return artist;
	}
	
	public Artist insertArtist(Artist artist) {
		Artist artistInserted = this.artistrepository.save(artist);
		
		return artistInserted;
	}
	
	public Artist updateArtist(Long id, Artist artist) throws ResourceNotFoundException{
		artist.setId(id);
		Artist artistUpdate = artistrepository.save(artist);
		return artistUpdate;
	}
	
	public void deleteArtistById(Long id) {
		this.artistrepository.deleteById(id);
	}
}
