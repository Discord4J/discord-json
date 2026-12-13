package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutablePermissionsEditRequest.class)
@JsonDeserialize(as = ImmutablePermissionsEditRequest.class)
public interface PermissionsEditRequest {

    static ImmutablePermissionsEditRequest.Builder builder() {
        return ImmutablePermissionsEditRequest.builder();
    }

    long allow();

    long deny();

    int type();
}
