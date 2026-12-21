package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.List;
import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableSharedClientThemeData.class)
@JsonDeserialize(as = ImmutableSharedClientThemeData.class)
public interface SharedClientThemeData {

    static ImmutableSharedClientThemeData.Builder builder() {
        return ImmutableSharedClientThemeData.builder();
    }

    List<String> colors();

    @JsonProperty("gradient_angle")
    int gradientAngle();

    @JsonProperty("base_mix")
    int baseMix();

    @JsonProperty("base_theme")
    Possible<Optional<Integer>> baseTheme();
}
