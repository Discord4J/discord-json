package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableOverflowMenuComponentData.class)
@JsonDeserialize(as = ImmutableOverflowMenuComponentData.class)
public interface OverflowMenuComponentData extends ComponentData {

    int COMPONENT_TYPE_ID = 25;

    static ImmutableOverflowMenuComponentData.Builder builder() {
        return ImmutableOverflowMenuComponentData.builder().type(OverflowMenuComponentData.COMPONENT_TYPE_ID);
    }

    List<OverflowMenuGroupData> groups();

}
