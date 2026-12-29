package discord4j.discordjson.json.component.attribute;

import com.fasterxml.jackson.annotation.JsonProperty;
import discord4j.discordjson.possible.Possible;

public interface ICanBeDefaultData {

    @JsonProperty("default")
    Possible<Boolean> isDefault();

    interface Builder {
        Object isDefault(Possible<Boolean> isDefault);
    }
}
