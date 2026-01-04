package casillas.alvaro.app.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "_id", "id", "type", "geometry", "properties" })

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "hondartza")
public class Hondartzak {

	@Id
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