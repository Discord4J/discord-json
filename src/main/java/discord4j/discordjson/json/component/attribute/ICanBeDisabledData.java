package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanBeDisabledData {

    Possible<Boolean> disabled();

    interface Builder {
        Object disabled(Possible<Boolean> disabled);
    }
}
