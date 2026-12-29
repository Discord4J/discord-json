package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanHaveDescriptionData {

    Possible<String> description();

    interface Builder {
        Object description(Possible<String> description);
    }
}
