package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableEmojiModifyRequest.class)
@JsonDeserialize(as = ImmutableEmojiModifyRequest.class)
public interface EmojiModifyRequest {

    static ImmutableEmojiModifyRequest.Builder builder() {
        return ImmutableEmojiModifyRequest.builder();
    }

    Possible<String> name();

}
