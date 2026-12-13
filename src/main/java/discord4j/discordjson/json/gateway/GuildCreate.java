package discord4j.discordjson.json.gateway;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.GuildCreateData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableGuildCreate.class)
@JsonDeserialize(as = ImmutableGuildCreate.class)
public interface GuildCreate extends Dispatch {

    static ImmutableGuildCreate.Builder builder() {
        return ImmutableGuildCreate.builder();
    }

    @JsonUnwrapped
    GuildCreateData guild();
}
