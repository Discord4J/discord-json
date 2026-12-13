package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonSerialize(as = ImmutableWebhookPartialGuildData.class)
@JsonDeserialize(as = ImmutableWebhookPartialGuildData.class)
public interface WebhookPartialGuildData {

    static ImmutableWebhookPartialGuildData.Builder builder() {
        return ImmutableWebhookPartialGuildData.builder();
    }

    String id();

    String name();

}
