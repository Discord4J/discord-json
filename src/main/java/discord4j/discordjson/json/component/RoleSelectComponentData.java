package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.type.SelectComponentData;
import discord4j.discordjson.json.component.type.SelectComponentDataBase;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableRoleSelectComponentData.class)
@JsonDeserialize(as = ImmutableRoleSelectComponentData.class)
public interface RoleSelectComponentData extends SelectComponentData {

    int COMPONENT_TYPE_ID = 6;

    static RoleSelectComponentData.Builder builder() {
        return new Builder().type(RoleSelectComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableRoleSelectComponentData.Builder
            implements ICanHaveIdData.Builder, SelectComponentDataBase.Builder {}

}
