package discord4j.discordjson.json;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.component.attribute.ICanBeSpoilerData;
import discord4j.discordjson.json.component.attribute.ICanHaveNullableDescriptionData;
import discord4j.discordjson.json.component.attribute.IHasMediaData;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableMediaGalleryItemData.class)
@JsonDeserialize(as = ImmutableMediaGalleryItemData.class)
public interface MediaGalleryItemData extends IHasMediaData, ICanHaveNullableDescriptionData, ICanBeSpoilerData {

    static MediaGalleryItemData.Builder builder() {
        return new Builder();
    }

    class Builder extends ImmutableMediaGalleryItemData.Builder
            implements IHasMediaData.Builder, ICanHaveNullableDescriptionData.Builder, ICanBeSpoilerData.Builder {}

}
