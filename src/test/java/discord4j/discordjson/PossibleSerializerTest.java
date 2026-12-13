package discord4j.discordjson;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import discord4j.discordjson.json.ImmutableMyJson;
import discord4j.discordjson.json.MyJson;
import discord4j.discordjson.possible.Possible;
import discord4j.discordjson.possible.PossibleFilter;
import discord4j.discordjson.possible.PossibleModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PossibleSerializerTest {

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
        MyJson myJson = ImmutableMyJson.of(Possible.of(Optional.of("isHere")));
        String serialized = mapper.writeValueAsString(myJson);

        final InputStream resourceAsStream = getClass().getResourceAsStream("/singleFieldPresent.json");
        assertNotNull(resourceAsStream, "Resource not found");

        String expected = read(resourceAsStream);

        assertEquals(expected, serialized);
    }

    @Test
    public void testNull() throws IOException {
        MyJson myJson = ImmutableMyJson.of(Possible.of(Optional.empty()));
        String serialized = mapper.writeValueAsString(myJson);

        final InputStream resourceAsStream = getClass().getResourceAsStream("/singleFieldNull.json");
        assertNotNull(resourceAsStream, "Resource not found");

        String expected = read(resourceAsStream);

        assertEquals(expected, serialized);
    }

    @Test
    public void testAbsent() throws IOException {
        MyJson myJson = ImmutableMyJson.of(Possible.absent());
        String serialized = mapper.writeValueAsString(myJson);

        final InputStream resourceAsStream = getClass().getResourceAsStream("/singleFieldAbsent.json");
        assertNotNull(resourceAsStream, "Resource not found");

        String expected = read(resourceAsStream);

        assertEquals(expected, serialized);
    }

    private static String read(InputStream in) {
        try (Stream<String> stream = new BufferedReader(new InputStreamReader(in)).lines()) {
            return stream.collect(Collectors.joining("\n"));
        }
    }
}
