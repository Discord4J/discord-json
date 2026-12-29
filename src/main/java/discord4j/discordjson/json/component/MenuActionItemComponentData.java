package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeDisabledData;
import discord4j.discordjson.json.component.attribute.ICanHaveCustomIdData;
import discord4j.discordjson.json.component.attribute.ICanHaveDescriptionData;
import discord4j.discordjson.json.component.attribute.ICanHaveEmojiData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.ICanHaveUrlData;
import discord4j.discordjson.json.component.attribute.IHasLabelData;
import discord4j.discordjson.json.component.attribute.IHasStyleData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableMenuActionItemComponentData.class)
@JsonDeserialize(as = ImmutableMenuActionItemComponentData.class)
public interface MenuActionItemComponentData extends ComponentData, ICanHaveCustomIdData, IHasLabelData,
        IHasStyleData, ICanHaveDescriptionData, ICanHaveEmojiData, ICanHaveUrlData, ICanBeDisabledData {

    int COMPONENT_TYPE_ID = 26;

    static MenuActionItemComponentData.Builder builder() {
        return new Builder().type(MenuActionItemComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableMenuActionItemComponentData.Builder
            implements ICanHaveIdData.Builder, ICanHaveCustomIdData.Builder, IHasLabelData.Builder, IHasStyleData.Builder,
            ICanHaveDescriptionData.Builder, ICanHaveEmojiData.Builder, ICanHaveUrlData.Builder,
            ICanBeDisabledData.Builder {}

}
