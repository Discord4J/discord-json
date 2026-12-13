package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutablePartialChannelCreateRequest.class)
@JsonDeserialize(as = ImmutablePartialChannelCreateRequest.class)
public interface PartialChannelCreateRequest {

    static ImmutablePartialChannelCreateRequest.Builder builder() {
        return ImmutablePartialChannelCreateRequest.builder();
    }

    String name();
    int type();
}
