package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.type.SelectComponentData;
import discord4j.discordjson.json.component.type.SelectComponentDataBase;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableMentionableSelectComponentData.class)
@JsonDeserialize(as = ImmutableMentionableSelectComponentData.class)
public interface MentionableSelectComponentData extends SelectComponentData {

    int COMPONENT_TYPE_ID = 7;

    static MentionableSelectComponentData.Builder builder() {
        return new Builder().type(MentionableSelectComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableMentionableSelectComponentData.Builder
            implements ICanHaveIdData.Builder, SelectComponentDataBase.Builder {}

}
