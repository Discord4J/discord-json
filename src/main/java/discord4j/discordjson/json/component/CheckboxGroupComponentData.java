package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeDefaultData;
import discord4j.discordjson.json.component.attribute.ICanBeRequiredData;
import discord4j.discordjson.json.component.attribute.ICanHaveDescriptionData;
import discord4j.discordjson.json.component.attribute.ICanHaveRangedValueCountData;
import discord4j.discordjson.json.component.attribute.IHasCustomIdData;
import discord4j.discordjson.json.component.attribute.IHasLabelData;
import discord4j.discordjson.json.component.attribute.IHasValueData;
import discord4j.discordjson.json.component.attribute.interaction.IHasValuesInInteractionsData;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableCheckboxGroupComponentData.class)
@JsonDeserialize(as = ImmutableCheckboxGroupComponentData.class)
public interface CheckboxGroupComponentData extends ComponentData, IHasCustomIdData, ICanBeRequiredData, ICanHaveRangedValueCountData, IHasValuesInInteractionsData {

    int COMPONENT_TYPE_ID = 22;

    static ImmutableCheckboxGroupComponentData.Builder builder() {
        return ImmutableCheckboxGroupComponentData.builder().type(CheckboxGroupComponentData.COMPONENT_TYPE_ID);
    }

    List<CheckboxGroupOptionData> options();

    @Value.Immutable
    @JsonSerialize(as = ImmutableCheckboxGroupOptionData.class)
    @JsonDeserialize(as = ImmutableCheckboxGroupOptionData.class)
    interface CheckboxGroupOptionData extends IHasValueData, IHasLabelData, ICanHaveDescriptionData, ICanBeDefaultData {

        static ImmutableCheckboxGroupOptionData.Builder builder() {
            return ImmutableCheckboxGroupOptionData.builder();
        }

    }

}
