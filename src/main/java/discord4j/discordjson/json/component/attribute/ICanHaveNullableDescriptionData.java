package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.possible.Possible;

import java.util.Optional;

public interface ICanHaveNullableDescriptionData {

    Possible<Optional<String>> description();

}
