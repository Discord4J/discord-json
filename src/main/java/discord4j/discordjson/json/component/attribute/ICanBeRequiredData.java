package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanBeRequiredData {

    Possible<Boolean> required();

    interface Builder {
        Object required(Possible<Boolean> required);
    }
}
