package discord4j.discordjson;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import discord4j.discordjson.json.EmbedData;
import discord4j.discordjson.json.Foo;
import discord4j.discordjson.json.ImmutableFoo;
import discord4j.discordjson.json.MyJson;
import discord4j.discordjson.possible.Possible;
import discord4j.discordjson.possible.PossibleFilter;
import discord4j.discordjson.possible.PossibleModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class PossibleDeserializerTest {

    ObjectMapper mapper;

    @BeforeEach
    public void setUp() {
        mapper = JsonMapper.builder()
                .addModule(new PossibleModule())
                .changeDefaultVisibility(vc -> vc
                        .withVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE)
                        .withVisibility(PropertyAccessor.GETTER, JsonAutoDetect.Visibility.PUBLIC_ONLY))
                .changeDefaultPropertyInclusion(incl -> JsonInclude.Value.construct(JsonInclude.Include.CUSTOM,
                        JsonInclude.Include.ALWAYS, PossibleFilter.class, null))
                .build();
    }

    @Test
    public void testPresent() throws IOException {
        MyJson json = mapper.readValue(getClass().getResourceAsStream("/singleFieldPresent.json"), MyJson.class);

        assertEquals(Possible.of(Optional.of("isHere")), json.myField());
    }

    @Test
    public void testNull() throws IOException {
        MyJson json = mapper.readValue(getClass().getResourceAsStream("/singleFieldNull.json"), MyJson.class);

        assertEquals(Possible.of(Optional.empty()), json.myField());
    }

    @Test
    public void testAbsent() throws IOException {
        MyJson json = mapper.readValue(getClass().getResourceAsStream("/singleFieldAbsent.json"), MyJson.class);

        assertEquals(Possible.absent(), json.myField());
    }

    @Test
    public void testPossibleOptionalEncoding() {
        Foo foo = ImmutableFoo.builder()
                .addList("element")
                .optionalOrNull("present")
                .possible("possible")
                .build();
        assertFalse(foo.list().isAbsent());
        assertEquals(1, foo.list().get().size());
        assertFalse(foo.optional().isAbsent());
        assertFalse(foo.possible().isAbsent());
    }

    @Test
    public void testReadNullAsPossibleAbsent() throws IOException {
        // Set up an alternate ObjectMapper that can deserialize
        // `"field": null` to a Possible<T> type by mapping it to a Possible.absent()
        // can work around Discord temporary issues or wrong library field types
        ObjectMapper mapper = JsonMapper.builder()
                .addModule(new PossibleModule().configureReadNullAsAbsent(true))
                .changeDefaultVisibility(vc -> vc
                        .withVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE)
                        .withVisibility(PropertyAccessor.GETTER, JsonAutoDetect.Visibility.PUBLIC_ONLY))
                .changeDefaultPropertyInclusion(incl -> JsonInclude.Value.construct(JsonInclude.Include.CUSTOM,
                        JsonInclude.Include.ALWAYS, PossibleFilter.class, null))
                .build();
        EmbedData data = mapper.readValue(getClass().getResourceAsStream("/rest/EmbedData.NullAuthorUrl.json"), EmbedData.class);
        assertTrue(data.author().get().url().isAbsent());
    }
}
