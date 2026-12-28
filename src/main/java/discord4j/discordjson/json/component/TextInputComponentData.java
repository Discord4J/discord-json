package discord4j.discordjson.json.component;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeRequiredData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.ICanHavePlaceholderData;
import discord4j.discordjson.json.component.attribute.ICanHaveValueData;
import discord4j.discordjson.json.component.attribute.IHasCustomIdData;
import discord4j.discordjson.json.component.attribute.IHasStyleData;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableTextInputComponentData.class)
@JsonDeserialize(as = ImmutableTextInputComponentData.class)
public interface TextInputComponentData extends ComponentData, IHasCustomIdData, ICanHaveValueData, ICanBeRequiredData,
        ICanHavePlaceholderData, IHasStyleData {

    int COMPONENT_TYPE_ID = 4;

    static TextInputComponentData.Builder builder() {
        return new Builder().type(TextInputComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableTextInputComponentData.Builder
            implements ICanHaveIdData.Builder, IHasCustomIdData.Builder, ICanHaveValueData.Builder,
            ICanBeRequiredData.Builder, ICanHavePlaceholderData.Builder, IHasStyleData.Builder {}

    @JsonProperty("min_length")
    Possible<Integer> minLength();

    @JsonProperty("max_length")
    Possible<Integer> maxLength();

}
