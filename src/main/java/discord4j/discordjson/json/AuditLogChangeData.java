package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableAuditLogChangeData.class)
@JsonDeserialize(as = ImmutableAuditLogChangeData.class)
public interface AuditLogChangeData {

    static ImmutableAuditLogChangeData.Builder builder() {
        return ImmutableAuditLogChangeData.builder();
    }

    @JsonProperty("new_value")
    Possible<JsonNode> newValue();

    @JsonProperty("old_value")
    Possible<JsonNode> oldValue();

    String key();
}
