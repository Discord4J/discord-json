package discord4j.discordjson.json.gateway;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(converter = HeartbeatConverter.class)
@JsonDeserialize(as = ImmutableHeartbeat.class)
public interface Heartbeat extends PayloadData {

    static ImmutableHeartbeat.Builder builder() {
        return ImmutableHeartbeat.builder();
    }

    int seq();
}
