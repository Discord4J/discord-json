package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutablePartialGuildData.class)
@JsonDeserialize(as = ImmutablePartialGuildData.class)
public interface PartialGuildData extends GuildFields, GuildVerificationLevelField, GuildNsfwLevelField {

    static ImmutablePartialGuildData.Builder builder() {
        return ImmutablePartialGuildData.builder();
    }
}
