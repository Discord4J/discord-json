package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutablePartialGuildApplicationCommandPermissionsData.class)
@JsonDeserialize(as = ImmutablePartialGuildApplicationCommandPermissionsData.class)
public interface PartialGuildApplicationCommandPermissionsData {

    static ImmutablePartialGuildApplicationCommandPermissionsData.Builder builder() {
        return ImmutablePartialGuildApplicationCommandPermissionsData.builder();
    }

    String id();

    List<ApplicationCommandPermissionsData> permissions();

}
