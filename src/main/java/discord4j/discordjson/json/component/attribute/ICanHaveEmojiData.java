package discord4j.discordjson.json.component.attribute;

import discord4j.discordjson.json.EmojiData;
import discord4j.discordjson.possible.Possible;

public interface ICanHaveEmojiData {

    Possible<EmojiData> emoji();

    interface Builder {
        Object emoji(Possible<EmojiData> emoji);
    }
}
