package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableNewsChannelFollowRequest.class)
@JsonDeserialize(as = ImmutableNewsChannelFollowRequest.class)
public interface NewsChannelFollowRequest {

    static ImmutableNewsChannelFollowRequest.Builder builder() {
        return ImmutableNewsChannelFollowRequest.builder();
    }

    @JsonProperty("webhook_channel_id")
    String webhookChannelId();
}
