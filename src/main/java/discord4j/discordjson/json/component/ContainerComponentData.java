package discord4j.discordjson.json.component;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeSpoilerData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.IHasChildsComponentData;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableContainerComponentData.class)
@JsonDeserialize(as = ImmutableContainerComponentData.class)
public interface ContainerComponentData extends ComponentData, IHasChildsComponentData, ICanBeSpoilerData {

    int COMPONENT_TYPE_ID = 17;

    static ContainerComponentData.Builder builder() {
        return new Builder().type(ContainerComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableContainerComponentData.Builder
            implements ICanHaveIdData.Builder, IHasChildsComponentData.Builder, ICanBeSpoilerData.Builder {}

    @JsonProperty("accent_color")
    Possible<Optional<Integer>> accentColor();

}
