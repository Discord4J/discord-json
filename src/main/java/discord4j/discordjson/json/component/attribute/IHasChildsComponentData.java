package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.json.ComponentData;

import java.util.List;

public interface IHasChildsComponentData {

    List<ComponentData> components();

    interface Builder {
        Object components(Iterable<? extends ComponentData> components);
    }
}
