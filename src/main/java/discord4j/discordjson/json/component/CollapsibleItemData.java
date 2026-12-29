package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.component.attribute.ICanBeExpandedData;
import discord4j.discordjson.json.component.attribute.ICanHaveDescriptionData;
import discord4j.discordjson.json.component.attribute.IHasChildsComponentData;
import discord4j.discordjson.json.component.attribute.IHasLabelData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableCollapsibleItemData.class)
@JsonDeserialize(as = ImmutableCollapsibleItemData.class)
public interface CollapsibleItemData extends IHasLabelData, ICanHaveDescriptionData, IHasChildsComponentData,
        ICanBeExpandedData {

    static CollapsibleItemData.Builder builder() {
        return new Builder();
    }

    class Builder extends ImmutableCollapsibleItemData.Builder
            implements IHasLabelData.Builder, ICanHaveDescriptionData.Builder, IHasChildsComponentData.Builder,
            ICanBeExpandedData.Builder {}

}
