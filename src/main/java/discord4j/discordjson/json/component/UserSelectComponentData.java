package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.type.SelectComponentData;
import discord4j.discordjson.json.component.type.SelectComponentDataBase;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableUserSelectComponentData.class)
@JsonDeserialize(as = ImmutableUserSelectComponentData.class)
public interface UserSelectComponentData extends SelectComponentData {

    int COMPONENT_TYPE_ID = 5;

    static UserSelectComponentData.Builder builder() {
        return new Builder().type(UserSelectComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableUserSelectComponentData.Builder
            implements ICanHaveIdData.Builder, SelectComponentDataBase.Builder {}

}
