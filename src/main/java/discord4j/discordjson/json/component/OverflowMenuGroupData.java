package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.component.attribute.ICanHaveLabel;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableOverflowMenuGroupData.class)
@JsonDeserialize(as = ImmutableOverflowMenuGroupData.class)
public interface OverflowMenuGroupData extends ICanHaveLabel {

    static ImmutableOverflowMenuGroupData.Builder builder() {
        return ImmutableOverflowMenuGroupData.builder();
    }

    List<MenuActionItemComponentData> components();

}
