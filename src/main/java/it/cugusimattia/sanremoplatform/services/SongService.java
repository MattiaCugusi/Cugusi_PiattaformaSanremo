package it.cugusimattia.sanremoplatform.services;

import java.util.List;

import org.springframework.stereotype.Service;

import it.cugusimattia.sanremoplatform.models.Song;
import it.cugusimattia.sanremoplatform.repositories.SongRepository;

@Service
public class SongService {
	private SongRepository songrepository;
	
	public SongService(SongRepository songrepository) {
		super();
		this.songrepository = songrepository;
	}
	
	public List<Song> getAll(){
		return this.songrepository.findAll();
	}
	
	
	
}
