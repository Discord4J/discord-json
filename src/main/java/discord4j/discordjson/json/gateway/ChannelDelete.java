package discord4j.discordjson.json.gateway;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ChannelData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableChannelDelete.class)
@JsonDeserialize(as = ImmutableChannelDelete.class)
public interface ChannelDelete extends Dispatch {

    static ImmutableChannelDelete.Builder builder() {
        return ImmutableChannelDelete.builder();
    }

    @JsonUnwrapped
    ChannelData channel();
}
