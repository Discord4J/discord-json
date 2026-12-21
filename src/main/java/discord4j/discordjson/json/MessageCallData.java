package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.List;
import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableMessageCallData.class)
@JsonDeserialize(as = ImmutableMessageCallData.class)
public interface MessageCallData {

    static ImmutableMessageCallData.Builder builder() {
        return ImmutableMessageCallData.builder();
    }

    List<Id> participants();

    @JsonProperty("ended_timestamp")
    Possible<Optional<String>> endedTimestamp();
}
