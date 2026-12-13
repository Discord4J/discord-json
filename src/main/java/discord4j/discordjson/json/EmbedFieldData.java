package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableEmbedFieldData.class)
@JsonDeserialize(as = ImmutableEmbedFieldData.class)
public interface EmbedFieldData {

    static ImmutableEmbedFieldData.Builder builder() {
        return ImmutableEmbedFieldData.builder();
    }

    String name();

    String value();

    Possible<Boolean> inline();
}
