package discord4j.discordjson.json.component.type;

import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeDisabledData;
import discord4j.discordjson.json.component.attribute.ICanBeRequiredData;
import discord4j.discordjson.json.component.attribute.ICanHavePlaceholderData;
import discord4j.discordjson.json.component.attribute.ICanHaveRangedValueCountData;
import discord4j.discordjson.json.component.attribute.IHasCustomIdData;
import discord4j.discordjson.json.component.attribute.interaction.IHasValuesInInteractionsData;

public interface SelectComponentDataBase extends ComponentData, IHasCustomIdData, ICanBeDisabledData, ICanHaveRangedValueCountData,
        ICanBeRequiredData, ICanHavePlaceholderData, IHasValuesInInteractionsData {

    interface Builder extends IHasCustomIdData.Builder, ICanBeDisabledData.Builder, ICanHaveRangedValueCountData.Builder,
            ICanBeRequiredData.Builder, ICanHavePlaceholderData.Builder {}
}
