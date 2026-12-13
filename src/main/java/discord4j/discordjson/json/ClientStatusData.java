package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableClientStatusData.class)
@JsonDeserialize(as = ImmutableClientStatusData.class)
public interface ClientStatusData {

    static ImmutableClientStatusData.Builder builder() {
        return ImmutableClientStatusData.builder();
    }

    Possible<String> desktop();

    Possible<String> mobile();

    Possible<String> web();
}
