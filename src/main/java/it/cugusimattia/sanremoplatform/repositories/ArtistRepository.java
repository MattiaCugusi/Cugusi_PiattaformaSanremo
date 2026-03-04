package it.cugusimattia.sanremoplatform.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import it.cugusimattia.sanremoplatform.models.Artist;
import it.cugusimattia.sanremoplatform.models.Song;

public interface ArtistRepository extends JpaRepository<Artist, Long>{

}
