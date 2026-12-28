package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

public interface ICanHaveLabelData {

    Possible<String> label();

    interface Builder {
        Object label(Possible<String> label);
    }
}
