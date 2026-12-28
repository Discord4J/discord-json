package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanHaveDescriptionData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.IHasLabelData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableLabelComponentData.class)
@JsonDeserialize(as = ImmutableLabelComponentData.class)
public interface LabelComponentData extends ComponentData, IHasLabelData, ICanHaveDescriptionData {

    int COMPONENT_TYPE_ID = 18;

    static LabelComponentData.Builder builder() {
        return new Builder().type(LabelComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableLabelComponentData.Builder
            implements ICanHaveIdData.Builder, IHasLabelData.Builder, ICanHaveDescriptionData.Builder {}

    ComponentData component();

}
