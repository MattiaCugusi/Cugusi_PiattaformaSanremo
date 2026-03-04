package it.cugusimattia.sanremoplatform.models;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
@Entity @Table(name="artists")
public class Artist {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotEmpty(message = "artist's name required")
	private String name;
	
	@NotEmpty(message = "artist's genre required")
	private String genre;
	
	@NotEmpty(message = "artist's country required")
	private String country;
	
	@NotNull(message = "artist's debut date required")
	private LocalDate debutDate;
	
	@NotNull(message = "artist's active value required")
	private boolean active;
}
