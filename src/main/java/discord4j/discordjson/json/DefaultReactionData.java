package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import org.immutables.value.Value;

import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableDefaultReactionData.class)
@JsonDeserialize(as = ImmutableDefaultReactionData.class)
public interface DefaultReactionData {

    static ImmutableDefaultReactionData.Builder builder() {
        return ImmutableDefaultReactionData.builder();
    }

    @JsonProperty("emoji_id")
    Optional<Id> emojiId();

    @JsonProperty("emoji_name")
    Optional<String> emojiName();

}
