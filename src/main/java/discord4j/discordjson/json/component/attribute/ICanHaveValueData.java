package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanHaveValueData {

    Possible<String> value();

    interface Builder {
        Object value(Possible<String> value);
    }
}
