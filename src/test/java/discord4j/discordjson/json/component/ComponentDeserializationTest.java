package discord4j.discordjson.json.component;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.StreamReadFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import discord4j.discordjson.json.ComponentData;
import discord4j.discordjson.json.SelectOptionData;
import discord4j.discordjson.possible.PossibleFilter;
import discord4j.discordjson.possible.PossibleModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class ComponentDeserializationTest {

    ObjectMapper mapper;

    @BeforeEach
    public void setUp() {
        this.mapper = new ObjectMapper()
                .registerModule(new PossibleModule())
                .registerModule(new Jdk8Module())
                .configure(StreamReadFeature.INCLUDE_SOURCE_IN_LOCATION.mappedFeature(), true)
                .setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE)
                .setVisibility(PropertyAccessor.GETTER, JsonAutoDetect.Visibility.PUBLIC_ONLY)
                .setDefaultPropertyInclusion(JsonInclude.Value.construct(JsonInclude.Include.CUSTOM,
                        JsonInclude.Include.ALWAYS, PossibleFilter.class, null));
    }

    private <T extends ComponentData> T read(String resource, Class<T> expected) throws IOException {
        final ComponentData data = this.mapper.readValue(getClass().getResourceAsStream(resource), ComponentData.class);
        assertInstanceOf(expected, data);
        return expected.cast(data);
    }

    private void assertRoundTrip(String resource) throws IOException {
        final ComponentData data = this.mapper.readValue(getClass().getResourceAsStream(resource), ComponentData.class);
        assertEquals(this.mapper.readTree(getClass().getResourceAsStream(resource)),
                this.mapper.readTree(this.mapper.writeValueAsString(data)));
    }

    @Test
    public void testActionRowWithButtons() throws IOException {
        final String json = "/component/ActionRow.json";
        final ActionRowComponentData row = read(json, ActionRowComponentData.class);

        assertEquals(3, row.components().size());
        final ButtonComponentData accept = assertInstanceOf(ButtonComponentData.class, row.components().get(0));
        assertEquals("click_yes", accept.customId().get());
        assertEquals("Accept", accept.label().get());
        final ButtonComponentData link = assertInstanceOf(ButtonComponentData.class, row.components().get(1));
        assertEquals("https://watchanimeattheoffice.com/", link.url().get());
        assertTrue(link.customId().isAbsent());
        final ButtonComponentData decline = assertInstanceOf(ButtonComponentData.class, row.components().get(2));
        assertEquals("click_no", decline.customId().get());
        assertRoundTrip(json);
    }

    @Test
    public void testSerializeActionRowWithButtons() throws IOException {
        final ActionRowComponentData row = ActionRowComponentData.builder()
                .addComponents(ButtonComponentData.builder().customId("click_yes").label("Accept").style(1).build())
                .addComponents(ButtonComponentData.builder().label("Learn More").style(5)
                        .url("https://watchanimeattheoffice.com/").build())
                .addComponents(ButtonComponentData.builder().customId("click_no").label("Decline").style(4).build())
                .build();

        assertEquals(this.mapper.readTree(getClass().getResourceAsStream("/component/ActionRow.json")),
                this.mapper.readTree(this.mapper.writeValueAsString(row)));
    }

    @Test
    public void testCollapsible() throws IOException {
        final String json = "/component/Collapsible.json";
        final CollapsibleComponentData data = read(json, CollapsibleComponentData.class);

        final CollapsibleItemData item = data.items().get(0);
        assertEquals("Details", item.label());
        assertEquals("More info", item.description().get());
        assertTrue(item.expanded().get());
        final TextDisplayComponentData text = assertInstanceOf(TextDisplayComponentData.class,
                item.components().get(0));
        assertEquals("hidden text", text.content());
        assertRoundTrip(json);
    }

    @Test
    public void testCollapsibleItemDefaults() throws IOException {
        final CollapsibleItemData item = read("/component/CollapsibleMinimal.json", CollapsibleComponentData.class)
                .items().get(0);

        assertTrue(item.expanded().isAbsent());
        assertTrue(item.description().isAbsent());
    }

    @Test
    public void testMediaGallery() throws IOException {
        final MediaGalleryComponentData data = read("/component/MediaGallery.json", MediaGalleryComponentData.class);

        assertEquals("https://example.com/a.png", data.items().get(0).media().url());
        assertTrue(data.items().get(0).spoiler().get());
    }

    @Test
    public void testColorPickerDefault() throws IOException {
        final String json = "/component/ColorPicker.json";
        final ColorPickerComponentData data = read(json, ColorPickerComponentData.class);

        assertTrue(data.defaultValue().isPresent(), "Default value should be present");
        assertEquals(16711680, data.defaultValue().get().get());
        assertRoundTrip(json);
    }

    @Test
    public void testColorPickerWithoutDefault() throws IOException {
        final ColorPickerComponentData data = read("/component/ColorPickerMinimal.json",
                ColorPickerComponentData.class);

        assertTrue(data.defaultValue().isAbsent());
    }

    @Test
    public void testColorPickerNullDefault() throws IOException {
        final ColorPickerComponentData data = read("/component/ColorPickerNullDefault.json",
                ColorPickerComponentData.class);

        assertTrue(data.defaultValue().isPresent(), "Default value should be present");
        assertFalse(data.defaultValue().get().isPresent(), "Default value should be null");
    }

    @Test
    public void testColorPickerModalResponse() throws IOException {
        final ColorPickerComponentData data = read("/component/ColorPickerModalResponse.json",
                ColorPickerComponentData.class);

        assertTrue(data.defaultValue().isPresent());
        assertEquals(255, data.value().get().get());
    }

    @Test
    public void testCheckboxDefault() throws IOException {
        final String json = "/component/Checkbox.json";
        final CheckboxComponentData data = read(json, CheckboxComponentData.class);

        assertTrue(data.isDefault().get());
        assertRoundTrip(json);
    }

    @Test
    public void testThumbnailSize() throws IOException {
        assertEquals(3, read("/component/Thumbnail.json", ThumbnailComponentData.class).size().get());
        assertTrue(read("/component/ThumbnailMinimal.json", ThumbnailComponentData.class).size().isAbsent());
    }

    @Test
    public void testSelectOptionDefaultUnchanged() throws IOException {
        final SelectOptionData option = this.mapper.readValue(
                getClass().getResourceAsStream("/component/SelectOption.json"), SelectOptionData.class);

        assertTrue(option.isDefault().get());
    }
}
