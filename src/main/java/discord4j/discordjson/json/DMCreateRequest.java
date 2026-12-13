package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableDMCreateRequest.class)
@JsonDeserialize(as = ImmutableDMCreateRequest.class)
public interface DMCreateRequest {

    static ImmutableDMCreateRequest.Builder builder() {
        return ImmutableDMCreateRequest.builder();
    }

    @JsonProperty("recipient_id")
    String recipientId();
}
