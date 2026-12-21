package discord4j.discordjson.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import discord4j.discordjson.Id;
import discord4j.discordjson.possible.Possible;
import org.immutables.value.Value;

import java.util.Map;

@Value.Immutable
@JsonSerialize(as = ImmutableMessageInteractionMetaData.class)
@JsonDeserialize(as = ImmutableMessageInteractionMetaData.class)
public interface MessageInteractionMetaData {

    static ImmutableMessageInteractionMetaData.Builder builder() {
        return ImmutableMessageInteractionMetaData.builder();
    }

    String id();

    int type();

    UserData user();

    @JsonProperty("authorizing_integration_owners")
    Map<Integer, String> authorizingIntegrationOwners();

    @JsonProperty("original_response_message_id")
    Possible<Id> originalResponseMessageId();

    @JsonProperty("target_user")
    Possible<UserData> targetUser();

    @JsonProperty("target_message_id")
    Possible<Id> targetMessageId();

    /**
     * Only for Message/Commannd Component Interaction.
     */
    @JsonProperty("command_type")
    Possible<Integer> commandType();

    /**
     * Only for Message/Commannd Component Interaction.
     */
    Possible<String> name();

    /**
     * Only for Message Component Interaction.
     */
    @JsonProperty("interacted_message_id")
    Possible<Id> interactedMessageId();

    /**
     * Only for Modal Component Interaction.
     */
    @JsonProperty("triggering_interaction_metadata")
    Possible<MessageInteractionMetaData> triggeringInteractionMetadata();
}
