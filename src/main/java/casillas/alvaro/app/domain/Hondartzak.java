package casillas.alvaro.app.domain;

import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.AllArgsConstructor;
import lombok.Data;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "_id", "id", "type", "geometry", "properties" })

@Data
@AllArgsConstructor
@Document(collection = "hondartza")
public class Hondartzak {

	@JsonProperty("_id")
	private String _id;
	@JsonProperty("id")
	public Integer id;
	@JsonProperty("type")
	public String type;
	@JsonProperty("geometry")
	public Geometry geometry;
	@JsonProperty("properties")
	public Properties properties;

}