package discord4j.discordjson.json.component;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.json.EmojiData;
import discord4j.discordjson.json.component.attribute.ICanBeDefaultData;
import discord4j.discordjson.json.component.attribute.ICanHaveDescriptionData;
import discord4j.discordjson.json.component.attribute.ICanHaveEmojiData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.IHasLabelData;
import discord4j.discordjson.json.component.attribute.IHasValueData;
import discord4j.discordjson.json.component.type.SelectComponentDataBase;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableStringSelectComponentData.class)
@JsonDeserialize(as = ImmutableStringSelectComponentData.class)
public interface StringSelectComponentData extends SelectComponentDataBase {

    int COMPONENT_TYPE_ID = 3;

    static StringSelectComponentData.Builder builder() {
        return new Builder().type(StringSelectComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableStringSelectComponentData.Builder
            implements ICanHaveIdData.Builder, SelectComponentDataBase.Builder {}

    List<StringSelectOptionData> options();

    @Value.Immutable
    @JsonSerialize(as = ImmutableStringSelectOptionData.class)
    @JsonDeserialize(as = ImmutableStringSelectOptionData.class)
    interface StringSelectOptionData extends IHasValueData, IHasLabelData, ICanHaveEmojiData, ICanHaveDescriptionData
            , ICanBeDefaultData {

        static StringSelectOptionData.Builder builder() {
            return new Builder();
        }

        class Builder extends ImmutableStringSelectOptionData.Builder
                implements IHasValueData.Builder, IHasLabelData.Builder, ICanHaveEmojiData.Builder,
                ICanHaveDescriptionData.Builder, ICanBeDefaultData.Builder {}

        Possible<EmojiData> emoji();

    }

}
