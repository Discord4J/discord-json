package discord4j.discordjson.json.component.attribute.interaction;

import discord4j.discordjson.possible.Possible;

import java.util.List;

public interface IHasValuesInInteractionsData {

    Possible<List<String>> values();

}
