package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableUserModifyRequest.class)
@JsonDeserialize(as = ImmutableUserModifyRequest.class)
public interface UserModifyRequest {

    static ImmutableUserModifyRequest.Builder builder() {
        return ImmutableUserModifyRequest.builder();
    }

    Possible<String> username();
    Possible<String> avatar();
}
