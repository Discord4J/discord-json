package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeDefaultData;
import discord4j.discordjson.json.component.attribute.ICanBeRequiredData;
import discord4j.discordjson.json.component.attribute.ICanHaveDescriptionData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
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
public interface CheckboxGroupComponentData extends ComponentData, IHasCustomIdData, ICanBeRequiredData,
        ICanHaveRangedValueCountData, IHasValuesInInteractionsData {

    int COMPONENT_TYPE_ID = 22;

    static CheckboxGroupComponentData.Builder builder() {
        return new Builder().type(CheckboxGroupComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableCheckboxGroupComponentData.Builder
            implements ICanHaveIdData.Builder, IHasCustomIdData.Builder, ICanBeRequiredData.Builder, ICanHaveRangedValueCountData.Builder {}

    List<CheckboxGroupOptionData> options();

    @Value.Immutable
    @JsonSerialize(as = ImmutableCheckboxGroupOptionData.class)
    @JsonDeserialize(as = ImmutableCheckboxGroupOptionData.class)
    interface CheckboxGroupOptionData extends IHasValueData, IHasLabelData, ICanHaveDescriptionData, ICanBeDefaultData {

        static CheckboxGroupOptionData.Builder builder() {
            return new Builder();
        }

        class Builder extends ImmutableCheckboxGroupOptionData.Builder
                implements IHasValueData.Builder, IHasLabelData.Builder, ICanHaveDescriptionData.Builder,
                ICanBeDefaultData.Builder {}

    }

}
