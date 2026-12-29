package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanHavePlaceholderData {

    Possible<String> placeholder();

    interface Builder {
        Object placeholder(Possible<String> placeholder);
    }
}
