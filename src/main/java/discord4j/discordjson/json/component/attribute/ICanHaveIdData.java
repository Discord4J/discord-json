package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanHaveIdData {

    Possible<Integer> id();

    interface Builder {
        Object id(Possible<Integer> id);
    }
}
