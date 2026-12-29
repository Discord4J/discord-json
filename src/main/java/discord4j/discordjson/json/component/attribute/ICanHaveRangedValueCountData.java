package discord4j.discordjson.json.component.attribute;

import com.fasterxml.jackson.annotation.JsonProperty;
import discord4j.discordjson.possible.Possible;

public interface ICanHaveRangedValueCountData {

    @JsonProperty("min_values")
    Possible<Integer> minValues();

    @JsonProperty("max_values")
    Possible<Integer> maxValues();

    interface Builder {
        Object minValues(Possible<Integer> minValues);
        Object maxValues(Possible<Integer> maxValues);
    }
}
