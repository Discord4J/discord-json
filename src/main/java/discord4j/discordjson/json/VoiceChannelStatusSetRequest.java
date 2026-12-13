package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableVoiceChannelStatusSetRequest.class)
@JsonDeserialize(as = ImmutableVoiceChannelStatusSetRequest.class)
public interface VoiceChannelStatusSetRequest {

    static ImmutableVoiceChannelStatusSetRequest.Builder builder() {
        return ImmutableVoiceChannelStatusSetRequest.builder();
    }

    Optional<String> status();

}
