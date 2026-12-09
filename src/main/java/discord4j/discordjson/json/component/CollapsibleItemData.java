package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.component.attribute.ICanBeExpanded;
import discord4j.discordjson.json.component.attribute.ICanHaveDescription;
import discord4j.discordjson.json.component.attribute.IHasChildsComponentData;
import discord4j.discordjson.json.component.attribute.IHasLabel;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableCollapsibleItemData.class)
@JsonDeserialize(as = ImmutableCollapsibleItemData.class)
public interface CollapsibleItemData extends IHasLabel, ICanHaveDescription, ICanBeExpanded, IHasChildsComponentData {

    static ImmutableCollapsibleItemData.Builder builder() {
        return ImmutableCollapsibleItemData.builder();
    }

}
