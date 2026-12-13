package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutablePruneData.class)
@JsonDeserialize(as = ImmutablePruneData.class)
public interface PruneData {

    static ImmutablePruneData.Builder builder() {
        return ImmutablePruneData.builder();
    }

    Optional<Integer> pruned();
}
