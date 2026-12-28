package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableCollapsibleComponentData.class)
@JsonDeserialize(as = ImmutableCollapsibleComponentData.class)
public interface CollapsibleComponentData extends ComponentData {

    int COMPONENT_TYPE_ID = 24;

    static CollapsibleComponentData.Builder builder() {
        return new Builder().type(CollapsibleComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableCollapsibleComponentData.Builder
            implements ICanHaveIdData.Builder {}

    List<CollapsibleItemData> items();

}
