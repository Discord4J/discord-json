package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableGuildUpdateData.class)
@JsonDeserialize(as = ImmutableGuildUpdateData.class)
public interface GuildUpdateData extends GuildUpdateFields, GuildRolesEmojisStickersFields {

    static ImmutableGuildUpdateData.Builder builder() {
        return ImmutableGuildUpdateData.builder();
    }
}
