package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.IHasChildsComponentData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableSectionComponentData.class)
@JsonDeserialize(as = ImmutableSectionComponentData.class)
public interface SectionComponentData extends ComponentData, IHasChildsComponentData {

    int COMPONENT_TYPE_ID = 9;

    static SectionComponentData.Builder builder() {
        return new Builder().type(SectionComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableSectionComponentData.Builder
            implements ICanHaveIdData.Builder, IHasChildsComponentData.Builder {}

    ComponentData accessory();

}
