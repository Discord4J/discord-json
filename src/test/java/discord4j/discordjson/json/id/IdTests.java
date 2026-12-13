package discord4j.discordjson.json.id;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import discord4j.discordjson.possible.PossibleFilter;
import discord4j.discordjson.possible.PossibleModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IdTests {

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
    public void testIdDeserialization() {
        String source = "{\"id\":\"1234567890\"}";
        IdObject obj = mapper.readValue(source, IdObject.class);
        assertEquals(1234567890, obj.id().asLong());
    }

    @Test
    public void testIdSerialization() {
        String expected = "{\"id\":\"1234567890\"}";
        IdObject obj = ImmutableIdObject.builder().id(1234567890L).build();
        assertEquals(expected, mapper.writeValueAsString(obj));
    }

    @Test
    public void testIdSerializationEmptyException() {
        assertThrows(NullPointerException.class, () -> ImmutableIdObject.builder().build());
    }

    @Test
    public void testPresentPossibleIdDeserialization() {
        String source = "{\"id\":\"1234567890\"}";
        PossibleIdObject obj = mapper.readValue(source, PossibleIdObject.class);
        assertEquals(1234567890, obj.id().get().asLong());
    }

    @Test
    public void testAbsentPossibleIdDeserialization() {
        String source = "{}";
        PossibleIdObject obj = mapper.readValue(source, PossibleIdObject.class);
        assertTrue(obj.id().isAbsent());
    }

    @Test
    public void testPresentPossibleIdSerialization() {
        String expected = "{\"id\":\"1234567890\"}";
        PossibleIdObject obj = ImmutablePossibleIdObject.builder().id(1234567890L).build();
        assertEquals(expected, mapper.writeValueAsString(obj));
    }

    @Test
    public void testAbsentPresentPossibleIdSerialization() {
        String expected = "{}";
        PossibleIdObject obj = ImmutablePossibleIdObject.builder().build();
        assertEquals(expected, mapper.writeValueAsString(obj));
    }
}
