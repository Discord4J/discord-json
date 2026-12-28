package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.component.attribute.ICanHaveLabelData;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableOverflowMenuGroupData.class)
@JsonDeserialize(as = ImmutableOverflowMenuGroupData.class)
public interface OverflowMenuGroupData extends ICanHaveLabelData {

    static ImmutableOverflowMenuGroupData.Builder builder() {
        return ImmutableOverflowMenuGroupData.builder();
    }

    List<MenuActionItemComponentData> components();

}
