package discord4j.discordjson.json.component;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.attribute.ICanBeRequiredData;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.attribute.ICanHaveRangedValueCountData;
import discord4j.discordjson.json.component.attribute.IHasCustomIdData;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableFileUploadComponentData.class)
@JsonDeserialize(as = ImmutableFileUploadComponentData.class)
public interface FileUploadComponentData extends ComponentData, IHasCustomIdData, ICanHaveRangedValueCountData,
        ICanBeRequiredData {

    int COMPONENT_TYPE_ID = 19;

    static FileUploadComponentData.Builder builder() {
        return new Builder().type(FileUploadComponentData.COMPONENT_TYPE_ID);
    }

    class Builder extends ImmutableFileUploadComponentData.Builder
            implements ICanHaveIdData.Builder, IHasCustomIdData.Builder, ICanHaveRangedValueCountData.Builder,
            ICanBeRequiredData.Builder {}

    Possible<List<Id>> values();

    @JsonProperty("file_types")
    Possible<List<String>> fileTypes();

}
