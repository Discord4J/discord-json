package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.json.UnfurledMediaItemData;

public interface IHasMediaData {

    UnfurledMediaItemData media();

    interface Builder {
        Object media(UnfurledMediaItemData media);
    }
}
