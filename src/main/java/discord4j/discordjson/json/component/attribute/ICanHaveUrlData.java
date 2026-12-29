package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanHaveUrlData {

    Possible<String> url();

    interface Builder {
        Object url(Possible<String> url);
    }
}
