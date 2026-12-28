package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.json.UnfurledMediaItemData;

public interface IHasStyleData {

    int style();

    interface Builder {
        Object style(int style);
    }
}
