package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableActivityUpdateRequest.class)
@JsonDeserialize(as = ImmutableActivityUpdateRequest.class)
public interface ActivityUpdateRequest extends Activity {

    static ImmutableActivityUpdateRequest.Builder builder() {
        return ImmutableActivityUpdateRequest.builder();
    }

    Optional<String> url();

    Optional<String> state();
}
