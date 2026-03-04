package it.cugusimattia.sanremoplatform.services;

import java.util.List;

import org.springframework.stereotype.Service;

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
	
}
