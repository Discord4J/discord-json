package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import discord4j.discordjson.possible.Possible;
import java.util.Optional;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableSoundboardSoundCreateRequest.class)
@JsonDeserialize(as = ImmutableSoundboardSoundCreateRequest.class)
public interface SoundboardSoundCreateRequest {

    static ImmutableSoundboardSoundCreateRequest.Builder builder() {
        return ImmutableSoundboardSoundCreateRequest.builder();
    }

    String name();

    String sound();

    Possible<Optional<Double>> volume();

    @JsonProperty("emoji_id")
    Possible<Optional<Id>> emojiId();

    @JsonProperty("emoji_name")
    Possible<Optional<String>> emojiName();

}
