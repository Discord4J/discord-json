package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeDefaultData;
import discord4j.discordjson.json.component.attribute.ICanBeRequiredData;
import discord4j.discordjson.json.component.attribute.ICanHaveDescriptionData;
import discord4j.discordjson.json.component.attribute.ICanHaveValueData;
import discord4j.discordjson.json.component.attribute.IHasCustomIdData;
import discord4j.discordjson.json.component.attribute.IHasLabelData;
import discord4j.discordjson.json.component.attribute.IHasValueData;
import discord4j.discordjson.json.component.attribute.interaction.IHasValueInInteractionsData;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableRadioGroupComponentData.class)
@JsonDeserialize(as = ImmutableRadioGroupComponentData.class)
public interface RadioGroupComponentData extends ComponentData, IHasCustomIdData, ICanBeRequiredData, IHasValueInInteractionsData {

    int COMPONENT_TYPE_ID = 21;

    static ImmutableRadioGroupComponentData.Builder builder() {
        return ImmutableRadioGroupComponentData.builder().type(RadioGroupComponentData.COMPONENT_TYPE_ID);
    }

    List<RadioGroupOptionData> options();

    @Value.Immutable
    @JsonSerialize(as = ImmutableRadioGroupOptionData.class)
    @JsonDeserialize(as = ImmutableRadioGroupOptionData.class)
    interface RadioGroupOptionData extends IHasValueData, IHasLabelData, ICanHaveDescriptionData, ICanBeDefaultData {

        static ImmutableRadioGroupOptionData.Builder builder() {
            return ImmutableRadioGroupOptionData.builder();
        }

    }

}
