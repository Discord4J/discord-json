package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableEmbedAudioData.class)
@JsonDeserialize(as = ImmutableEmbedAudioData.class)
public interface EmbedAudioData {

    static ImmutableEmbedAudioData.Builder builder() {
        return ImmutableEmbedAudioData.builder();
    }

    Possible<String> url();

    @JsonProperty("proxy_url")
    Possible<String> proxyUrl();

    @JsonProperty("content_type")
    Possible<String> contentType();

    Possible<String> description();
}
