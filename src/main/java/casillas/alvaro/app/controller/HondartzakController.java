package casillas.alvaro.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import casillas.alvaro.app.domain.Hondartzak;
import casillas.alvaro.app.repository.HondartzakRepository;

@RestController
@RequestMapping("api/hondartzak")
public class HondartzakController {

	@Autowired
	HondartzakRepository hondartzakRepository;

	// Endpoint principal

	@GetMapping({ "/", "" })
	public ResponseEntity<List<Hondartzak>> index() {
		try {
			List<Hondartzak> hondartzak = hondartzakRepository.findAll();
			return new ResponseEntity<List<Hondartzak>>(hondartzak, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<Hondartzak>>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// Endpoint que muestra las playas de la provincia que se pase por parámetro

	@GetMapping("/lurraldea")
	public ResponseEntity<List<Hondartzak>> show(@RequestParam String nombre) {
		try {
			List<Hondartzak> hondartzak = hondartzakRepository.findByPropertiesLurraldeaterritorio(nombre);
			return new ResponseEntity<List<Hondartzak>>(hondartzak, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<Hondartzak>>(HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}
	
	// Endpoint que muestra playas de Getaria (se puede cambiar el municipio solo cambiando aquí el nombre)
	
	@GetMapping("/udalerria")
	public ResponseEntity<List<Hondartzak>> getaria() {
		try {
			List<Hondartzak> hondartzak = hondartzakRepository.findByPropertiesUdalerriamunicipio("Getaria");
			return new ResponseEntity<List<Hondartzak>>(hondartzak, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<Hondartzak>>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	

}
