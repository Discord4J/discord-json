package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableActivityPartyData.class)
@JsonDeserialize(as = ImmutableActivityPartyData.class)
public interface ActivityPartyData {

    static ImmutableActivityPartyData.Builder builder() {
        return ImmutableActivityPartyData.builder();
    }

    Possible<String> id();

    Possible<List<Long>> size();
}
