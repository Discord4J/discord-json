package discord4j.discordjson.json.component.parser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.component.ActionRowComponentData;
import discord4j.discordjson.json.component.ButtonComponentData;
import discord4j.discordjson.json.component.ChannelSelectComponentData;
import discord4j.discordjson.json.component.CheckboxComponentData;
import discord4j.discordjson.json.component.CheckboxGroupComponentData;
import discord4j.discordjson.json.component.CollapsibleComponentData;
import discord4j.discordjson.json.component.ColorPickerComponentData;
import discord4j.discordjson.json.component.ContainerComponentData;
import discord4j.discordjson.json.component.FileComponentData;
import discord4j.discordjson.json.component.FileUploadComponentData;
import discord4j.discordjson.json.component.LabelComponentData;
import discord4j.discordjson.json.component.MediaGalleryComponentData;
import discord4j.discordjson.json.component.MentionableSelectComponentData;
import discord4j.discordjson.json.component.MenuActionItemComponentData;
import discord4j.discordjson.json.component.OverflowMenuComponentData;
import discord4j.discordjson.json.component.RadioGroupComponentData;
import discord4j.discordjson.json.component.RoleSelectComponentData;
import discord4j.discordjson.json.component.SectionComponentData;
import discord4j.discordjson.json.component.SectionV2ComponentData;
import discord4j.discordjson.json.component.SeparatorComponentData;
import discord4j.discordjson.json.component.StringSelectComponentData;
import discord4j.discordjson.json.component.TextDisplayComponentData;
import discord4j.discordjson.json.component.TextInputComponentData;
import discord4j.discordjson.json.component.ThumbnailComponentData;
import discord4j.discordjson.json.component.UserSelectComponentData;

import java.io.IOException;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class ComponentParser extends JsonDeserializer<ComponentData> {

    private static final Logger LOGGER = LogManager.getLogManager().getLogger(ComponentParser.class.getName());

    @Override
    public ComponentData deserialize(final JsonParser jsonParser, final DeserializationContext deserializationContext) throws IOException {
        final JsonNode node = jsonParser.getCodec().readTree(jsonParser);
        final int typeId = node.get("type").numberValue().intValue();

        switch (typeId) {
            case ActionRowComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(ActionRowComponentData.class);
            case ButtonComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(ButtonComponentData.class);
            case StringSelectComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(StringSelectComponentData.class);
            case TextInputComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(TextInputComponentData.class);
            case UserSelectComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(UserSelectComponentData.class);
            case RoleSelectComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(RoleSelectComponentData.class);
            case MentionableSelectComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(MentionableSelectComponentData.class);
            case ChannelSelectComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(ChannelSelectComponentData.class);
            case SectionComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(SectionComponentData.class);
            case TextDisplayComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(TextDisplayComponentData.class);
            case ThumbnailComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(ThumbnailComponentData.class);
            case MediaGalleryComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(MediaGalleryComponentData.class);
            case FileComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(FileComponentData.class);
            case SeparatorComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(SeparatorComponentData.class);
            case ContainerComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(ContainerComponentData.class);
            case LabelComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(LabelComponentData.class);
            case FileUploadComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(FileUploadComponentData.class);
            case RadioGroupComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(RadioGroupComponentData.class);
            case CheckboxGroupComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(CheckboxGroupComponentData.class);
            case CheckboxComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(CheckboxComponentData.class);
            case CollapsibleComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(CollapsibleComponentData.class);
            case OverflowMenuComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(OverflowMenuComponentData.class);
            case MenuActionItemComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(MenuActionItemComponentData.class);
            case ColorPickerComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(ColorPickerComponentData.class);
            case SectionV2ComponentData.COMPONENT_TYPE_ID:
                return jsonParser.readValueAs(SectionV2ComponentData.class);
            default:
                ComponentParser.LOGGER.warning(() -> "Unrecognized component type " + typeId);
                return jsonParser.readValueAs(ComponentData.class);
        }
    }

}
