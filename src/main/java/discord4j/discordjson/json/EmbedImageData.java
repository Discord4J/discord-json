package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.Optional;

@Value.Immutable
@JsonSerialize(as = ImmutableEmbedImageData.class)
@JsonDeserialize(as = ImmutableEmbedImageData.class)
public interface EmbedImageData {

    static ImmutableEmbedImageData.Builder builder() {
        return ImmutableEmbedImageData.builder();
    }

    Possible<String> url();

    @JsonProperty("proxy_url")
    Possible<String> proxyUrl();

    Possible<Integer> height();

    Possible<Integer> width();

    @JsonProperty("content_type")
    Possible<String> contentType();

    @JsonProperty("placeholder_version")
    Possible<Integer> placeholderVersion();

    Possible<Optional<String>> description();

    Possible<Integer> flags();
}
