package discord4j.discordjson.json;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.json.component.parser.ComponentParser;
import discord4j.discordjson.possible.Possible;

@JsonDeserialize(using = ComponentParser.class)
public interface ComponentData extends ICanHaveIdData {

    int type();

}
