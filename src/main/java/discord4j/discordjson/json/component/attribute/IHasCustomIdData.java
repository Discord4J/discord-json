package discord4j.discordjson.json.component.attribute;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface IHasCustomIdData {

    @JsonProperty("custom_id")
    String customId();

    interface Builder {
        Object customId(String customId);
    }
}
