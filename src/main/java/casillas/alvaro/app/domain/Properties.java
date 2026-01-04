package casillas.alvaro.app.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "laginketapuntuarenkodeacodigodelpuntodemuestreo", "laginketapuntuapuntodemuestreo",
		"aekodeacodigoccaa", "eurostatkodeacodigoeurostat", "bainueremuazonadebano", "bgmsckodeacodigomsczb",
		"eustatkodeacodigoeustat", "udalerriamunicipio", "lurraldearenkodeacodigoterritorio", "lurraldeaterritorio",
		"hurrenkeraorden" })

@Data
@NoArgsConstructor
public class Properties {

	@JsonProperty("laginketapuntuarenkodeacodigodelpuntodemuestreo")
	public String laginketapuntuarenkodeacodigodelpuntodemuestreo;
	@JsonProperty("laginketapuntuapuntodemuestreo")
	public String laginketapuntuapuntodemuestreo;
	@JsonProperty("aekodeacodigoccaa")
	public String aekodeacodigoccaa;
	@JsonProperty("eurostatkodeacodigoeurostat")
	public String eurostatkodeacodigoeurostat;
	@JsonProperty("bainueremuazonadebano")
	public String bainueremuazonadebano;
	@JsonProperty("bgmsckodeacodigomsczb")
	public String bgmsckodeacodigomsczb;
	@JsonProperty("eustatkodeacodigoeustat")
	public String eustatkodeacodigoeustat;
	@JsonProperty("udalerriamunicipio")
	public String udalerriamunicipio;
	@JsonProperty("lurraldearenkodeacodigoterritorio")
	public String lurraldearenkodeacodigoterritorio;
	@JsonProperty("lurraldeaterritorio")
	public String lurraldeaterritorio;
	@JsonProperty("hurrenkeraorden")
	public String hurrenkeraorden;

}