package discord4j.discordjson.json.component;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeRequiredData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.IHasCustomIdData;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableColorPickerComponentData.class)
@JsonDeserialize(as = ImmutableColorPickerComponentData.class)
public interface ColorPickerComponentData extends ComponentData, IHasCustomIdData, ICanBeRequiredData {

    int COMPONENT_TYPE_ID = 28;

    static ColorPickerComponentData.Builder builder() {
        return new Builder().type(ColorPickerComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableColorPickerComponentData.Builder
            implements ICanHaveIdData.Builder, IHasCustomIdData.Builder, ICanBeRequiredData.Builder {}

    @JsonProperty("default")
    Possible<Integer> defaultValue();

    Possible<Optional<Integer>> value();

}
