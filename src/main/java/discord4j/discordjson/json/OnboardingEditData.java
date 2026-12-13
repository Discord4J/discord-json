package discord4j.discordjson.json;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonSerialize(as = ImmutableOnboardingEditData.class)
@JsonDeserialize(as = ImmutableOnboardingEditData.class)
public interface OnboardingEditData extends BaseOnboardingData {

    static ImmutableOnboardingEditData.Builder builder() {
        return ImmutableOnboardingEditData.builder();
    }

    List<OnboardingEditPromptData> prompts();

}
