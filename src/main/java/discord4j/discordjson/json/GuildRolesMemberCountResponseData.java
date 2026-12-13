package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonValue;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import java.util.Map;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableGuildRolesMemberCountResponseData.class)
@JsonDeserialize(as = ImmutableGuildRolesMemberCountResponseData.class)
public interface GuildRolesMemberCountResponseData {

    static ImmutableGuildRolesMemberCountResponseData.Builder builder() {
        return ImmutableGuildRolesMemberCountResponseData.builder();
    }

    @JsonValue
    Map<Id, Integer> data();

}
