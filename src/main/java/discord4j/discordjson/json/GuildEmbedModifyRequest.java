package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.Optional;

/**
 * @deprecated Use {@link GuildWidgetModifyRequest} instead.
 */
@Value.Immutable
@JsonSerialize(as = ImmutableGuildEmbedModifyRequest.class)
@JsonDeserialize(as = ImmutableGuildEmbedModifyRequest.class)
@Deprecated
public interface GuildEmbedModifyRequest {

    static ImmutableGuildEmbedModifyRequest.Builder builder() {
        return ImmutableGuildEmbedModifyRequest.builder();
    }

    Possible<Boolean> enabled();
    @JsonProperty("channel_id")
    Possible<Optional<String>> channelId();
}
