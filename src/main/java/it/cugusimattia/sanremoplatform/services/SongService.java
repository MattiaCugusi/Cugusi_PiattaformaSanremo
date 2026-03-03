package it.cugusimattia.sanremoplatform.services;

import java.util.InputMismatchException;
import java.util.List;

import org.springframework.stereotype.Service;

import it.cugusimattia.sanremoplatform.exceptions.ResourceNotFoundException;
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
	
	public Song getById(Long id) throws ResourceNotFoundException {
		Song song = this.songrepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("Canzone con Id " + id + " non trovata")

		);
		
		return song;
	}
	
	public Song insertSong(Song song) {
		Song songInserted = this.songrepository.save(song);
		return songInserted;
		
	}
	
	public Song updateSong(Long id, Song requestSong) throws ResourceNotFoundException {
		requestSong.setId(id);
		Song songUpdated = this.songrepository.save(requestSong);
		return songUpdated;
	}
	
	public void deleteEventById(Long id) {
		this.songrepository.deleteById(id);
		
	}
	
}
