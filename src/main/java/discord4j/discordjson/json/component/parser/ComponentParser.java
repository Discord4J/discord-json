package discord4j.discordjson.json.component.parser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.ObjectCodec;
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
import discord4j.discordjson.json.component.LabelDataComponentData;
import discord4j.discordjson.json.component.MediaGalleryComponentData;
import discord4j.discordjson.json.component.MentionableSelectComponentData;
import discord4j.discordjson.json.component.MenuActionItemComponentData;
import discord4j.discordjson.json.component.OverflowMenuComponentData;
import discord4j.discordjson.json.component.RadioGroupComponentData;
import discord4j.discordjson.json.component.RoleSelectComponentData;
import discord4j.discordjson.json.component.SectionComponentData;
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
        ObjectCodec codec = jsonParser.getCodec();
        JsonNode node = codec.readTree(jsonParser);
        int typeId = node.required("type").intValue();

        switch (typeId) {
            case ActionRowComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, ActionRowComponentData.class);
            case ButtonComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, ButtonComponentData.class);
            case StringSelectComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, StringSelectComponentData.class);
            case TextInputComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, TextInputComponentData.class);
            case UserSelectComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, UserSelectComponentData.class);
            case RoleSelectComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, RoleSelectComponentData.class);
            case MentionableSelectComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, MentionableSelectComponentData.class);
            case ChannelSelectComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, ChannelSelectComponentData.class);
            case SectionComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, SectionComponentData.class);
            case TextDisplayComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, TextDisplayComponentData.class);
            case ThumbnailComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, ThumbnailComponentData.class);
            case MediaGalleryComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, MediaGalleryComponentData.class);
            case FileComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, FileComponentData.class);
            case SeparatorComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, SeparatorComponentData.class);
            case ContainerComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, ContainerComponentData.class);
            case LabelDataComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, LabelDataComponentData.class);
            case FileUploadComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, FileUploadComponentData.class);
            case RadioGroupComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, RadioGroupComponentData.class);
            case CheckboxGroupComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, CheckboxGroupComponentData.class);
            case CheckboxComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, CheckboxComponentData.class);
            case CollapsibleComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, CollapsibleComponentData.class);
            case OverflowMenuComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, OverflowMenuComponentData.class);
            case MenuActionItemComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, MenuActionItemComponentData.class);
            case ColorPickerComponentData.COMPONENT_TYPE_ID:
                return codec.treeToValue(node, ColorPickerComponentData.class);
            default:
                ComponentParser.LOGGER.warning(() -> "Unrecognized component type " + typeId);
                return codec.treeToValue(node, ComponentData.class);
        }
    }

}
