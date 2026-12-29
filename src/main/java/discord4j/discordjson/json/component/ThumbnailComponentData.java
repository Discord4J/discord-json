package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeSpoilerData;
import discord4j.discordjson.json.component.attribute.ICanHaveDescriptionData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.IHasMediaData;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableThumbnailComponentData.class)
@JsonDeserialize(as = ImmutableThumbnailComponentData.class)
public interface ThumbnailComponentData extends ComponentData, ICanHaveDescriptionData, ICanBeSpoilerData,
        IHasMediaData {

    int COMPONENT_TYPE_ID = 11;

    static ThumbnailComponentData.Builder builder() {
        return new Builder().type(ThumbnailComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableThumbnailComponentData.Builder
            implements ICanHaveIdData.Builder, ICanHaveDescriptionData.Builder, ICanBeSpoilerData.Builder,
            IHasMediaData.Builder {}

    Possible<Integer> size();

}
