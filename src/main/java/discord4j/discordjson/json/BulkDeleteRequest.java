package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableBulkDeleteRequest.class)
@JsonDeserialize(as = ImmutableBulkDeleteRequest.class)
public interface BulkDeleteRequest {

    static ImmutableBulkDeleteRequest.Builder builder() {
        return ImmutableBulkDeleteRequest.builder();
    }

    List<String> messages();
}
