package discord4j.discordjson.json.component.attribute;

import com.fasterxml.jackson.annotation.JsonProperty;
import discord4j.discordjson.possible.Possible;

public interface ICanHaveCustomIdData {

    @JsonProperty("custom_id")
    Possible<String> customId();

    interface Builder {
        Object customId(Possible<String> customId);
    }
}
