package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.IHasChildsComponentData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableActionRowComponentData.class)
@JsonDeserialize(as = ImmutableActionRowComponentData.class)
public interface ActionRowComponentData extends ComponentData, IHasChildsComponentData {

    int COMPONENT_TYPE_ID = 1;

    static ActionRowComponentData.Builder builder() {
        return new Builder().type(ActionRowComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableActionRowComponentData.Builder
            implements ICanHaveIdData.Builder, IHasChildsComponentData.Builder {}

}
