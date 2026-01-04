package casillas.alvaro.app.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import casillas.alvaro.app.domain.Hondartzak;

public interface HondartzakRepository extends MongoRepository<Hondartzak, String> {
	
	List<Hondartzak> findByPropertiesLurraldeaterritorio(String name);
	
	List<Hondartzak> findByPropertiesUdalerriamunicipio(String name);

}
