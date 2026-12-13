package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableUnavailableGuildCreateData.class)
@JsonDeserialize(as = ImmutableUnavailableGuildCreateData.class)
public interface UnavailableGuildCreateData {

    static ImmutableUnavailableGuildCreateData.Builder builder() {
        return ImmutableUnavailableGuildCreateData.builder();
    }

    Id id();

    boolean unavailable();
}
