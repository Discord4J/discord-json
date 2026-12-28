package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanBeExpandedData {

    Possible<Boolean> expanded();

    interface Builder {
        Object expanded(Possible<Boolean> expanded);
    }
}
