package casillas.alvaro.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import casillas.alvaro.app.domain.Hondartzak;

public interface HondartzakRepository extends MongoRepository<Hondartzak, String> {

}
