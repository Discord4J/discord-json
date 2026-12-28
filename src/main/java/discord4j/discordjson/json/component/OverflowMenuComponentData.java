package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableOverflowMenuComponentData.class)
@JsonDeserialize(as = ImmutableOverflowMenuComponentData.class)
public interface OverflowMenuComponentData extends ComponentData {

    int COMPONENT_TYPE_ID = 25;

    static OverflowMenuComponentData.Builder builder() {
        return new Builder().type(OverflowMenuComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableOverflowMenuComponentData.Builder
            implements ICanHaveIdData.Builder {}

    List<OverflowMenuGroupData> groups();

}
