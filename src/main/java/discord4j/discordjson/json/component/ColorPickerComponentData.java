package discord4j.discordjson.json.component;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeRequired;
import discord4j.discordjson.json.component.attribute.IHasCustomId;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableColorPickerComponentData.class)
@JsonDeserialize(as = ImmutableColorPickerComponentData.class)
public interface ColorPickerComponentData extends ComponentData, IHasCustomId, ICanBeRequired {

    int COMPONENT_TYPE_ID = 28;

    static ImmutableColorPickerComponentData.Builder builder() {
        return ImmutableColorPickerComponentData.builder().type(ColorPickerComponentData.COMPONENT_TYPE_ID);
    }

    @JsonProperty("default")
    Possible<Optional<Integer>> defaultValue();

    Possible<Optional<Integer>> value();

}
