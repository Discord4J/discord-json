package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.UnfurledMediaItemData;
import discord4j.discordjson.json.component.attribute.ICanBeSpoilerData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableFileComponentData.class)
@JsonDeserialize(as = ImmutableFileComponentData.class)
public interface FileComponentData extends ComponentData, ICanBeSpoilerData {

    int COMPONENT_TYPE_ID = 13;

    static FileComponentData.Builder builder() {
        return new Builder().type(FileComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableFileComponentData.Builder
            implements ICanHaveIdData.Builder, ICanBeSpoilerData.Builder {}

    UnfurledMediaItemData file();

    Possible<String> name();

    Possible<Integer> size();

}
