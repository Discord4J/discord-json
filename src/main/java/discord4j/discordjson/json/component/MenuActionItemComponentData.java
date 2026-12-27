package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeDisabled;
import discord4j.discordjson.json.component.attribute.ICanHaveCustomId;
import discord4j.discordjson.json.component.attribute.ICanHaveDescription;
import discord4j.discordjson.json.component.attribute.ICanHaveEmoji;
import discord4j.discordjson.json.component.attribute.ICanHaveUrl;
import discord4j.discordjson.json.component.attribute.IHasLabel;
import discord4j.discordjson.json.component.attribute.IHasStyle;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableMenuActionItemComponentData.class)
@JsonDeserialize(as = ImmutableMenuActionItemComponentData.class)
public interface MenuActionItemComponentData extends ComponentData, ICanHaveCustomId, IHasLabel, IHasStyle, ICanHaveDescription, ICanHaveEmoji, ICanHaveUrl, ICanBeDisabled {

    int COMPONENT_TYPE_ID = 26;

    static ImmutableMenuActionItemComponentData.Builder builder() {
        return ImmutableMenuActionItemComponentData.builder().type(MenuActionItemComponentData.COMPONENT_TYPE_ID);
    }

}
