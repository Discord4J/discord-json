package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableThreadMemberData.class)
@JsonDeserialize(as = ImmutableThreadMemberData.class)
public interface ThreadMemberData {

    static ImmutableThreadMemberData.Builder builder() {
        return ImmutableThreadMemberData.builder();
    }

    Possible<Id> id();

    @JsonProperty("user_id")
    Possible<Id> userId();

    @JsonProperty("join_timestamp")
    String joinTimestamp();

    int flags();
}
