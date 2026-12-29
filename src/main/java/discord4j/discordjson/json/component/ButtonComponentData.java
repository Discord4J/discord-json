package discord4j.discordjson.json.component;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeDisabledData;
import discord4j.discordjson.json.component.attribute.ICanHaveCustomIdData;
import discord4j.discordjson.json.component.attribute.ICanHaveEmojiData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.ICanHaveLabelData;
import discord4j.discordjson.json.component.attribute.ICanHaveUrlData;
import discord4j.discordjson.json.component.attribute.IHasStyleData;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableButtonComponentData.class)
@JsonDeserialize(as = ImmutableButtonComponentData.class)
public interface ButtonComponentData extends ComponentData, ICanHaveCustomIdData, ICanBeDisabledData, IHasStyleData,
        ICanHaveLabelData, ICanHaveEmojiData, ICanHaveUrlData {

    int COMPONENT_TYPE_ID = 2;

    static ButtonComponentData.Builder builder() {
        return new Builder().type(ButtonComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableButtonComponentData.Builder
            implements ICanHaveIdData.Builder, ICanHaveCustomIdData.Builder, ICanBeDisabledData.Builder, IHasStyleData.Builder,
            ICanHaveLabelData.Builder, ICanHaveEmojiData.Builder, ICanHaveUrlData.Builder {}

    @JsonProperty("sku_id")
    Possible<Id> skuId();

}
