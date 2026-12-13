package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableUserGuildData.class)
@JsonDeserialize(as = ImmutableUserGuildData.class)
public interface UserGuildData extends GuildFields {

    static ImmutableUserGuildData.Builder builder() {
        return ImmutableUserGuildData.builder();
    }
}
