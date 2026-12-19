package discord4j.discordjson.json.component;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.IHasChildsComponentData;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableSectionV2ComponentData.class)
@JsonDeserialize(as = ImmutableSectionV2ComponentData.class)
public interface SectionV2ComponentData extends ComponentData, IHasChildsComponentData {

    int COMPONENT_TYPE_ID = 29;

    static ImmutableSectionV2ComponentData.Builder builder() {
        return ImmutableSectionV2ComponentData.builder().type(SectionV2ComponentData.COMPONENT_TYPE_ID);
    }

    @JsonProperty("leading_accessory")
    Possible<ComponentData> leadingAccessory();

    @JsonProperty("trailing_accessory")
    Possible<ComponentData> trailingAccessory();

}
