package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

import java.util.List;

public interface ICanHaveValuesData {

    Possible<List<String>> values();

    interface Builder {
        Object values(Possible<List<String>> values);
    }
}
