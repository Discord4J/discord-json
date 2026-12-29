package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeDefaultData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.ICanHaveValueData;
import discord4j.discordjson.json.component.attribute.IHasCustomIdData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableCheckboxComponentData.class)
@JsonDeserialize(as = ImmutableCheckboxComponentData.class)
public interface CheckboxComponentData extends ComponentData, IHasCustomIdData, ICanBeDefaultData, ICanHaveValueData {

    int COMPONENT_TYPE_ID = 23;

    static CheckboxComponentData.Builder builder() {
        return new Builder().type(CheckboxComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableCheckboxComponentData.Builder
            implements ICanHaveIdData.Builder, IHasCustomIdData.Builder, ICanBeDefaultData.Builder, ICanHaveValueData.Builder {}

}
