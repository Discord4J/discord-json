package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanBeSpoilerData {

    Possible<Boolean> spoiler();

    interface Builder {
        Object spoiler(Possible<Boolean> spoiler);
    }
}
