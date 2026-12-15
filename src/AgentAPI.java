import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.errors.AnthropicException;
import com.anthropic.models.messages.ContentBlock;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;

public class AgentAPI {

    public Category askAI(String waste) {
        String categories = "";
        for (Category category : Category.values()) {
            categories += category + "\n";
        }

        String question = "Du hjælper med at sortere affald på Norfors' genbrugspladser.\n"
                + "Containerne er:\n" + categories
                + "\nHvilken container skal dette i: " + waste + "?\n"
                + "Svar KUN med containerens navn, præcis som det står ovenfor. "
                + "Er du i tvivl, så svar SPØRG_PERSONALET_PÅ_GENBRUGSPLADSEN.";
        try {
            AnthropicClient client = AnthropicOkHttpClient.builder()
                    .apiKey(System.getenv("ANTHROPIC_API_KEY"))
                    .build();

            MessageCreateParams request = MessageCreateParams.builder()
                    .model("claude-sonnet-5-5")
                    .maxTokens(4000)
                    .addUserMessage(question)
                    .build();

            Message response = client.messages().create(request);

            for (ContentBlock block : response.content()) {
                if (block.isText()) {
                    String answer = block.asText().text().trim();
                    return Category.valueOf(answer);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("AI'en svarede med noget, der ikke er en kategori.");
        } catch (AnthropicException e) {
            System.out.println("Kunne ikke få fat i AI'en: " + e.getMessage());
        }
        return Category.SPØRG_PERSONALET_PÅ_GENBRUGSPLADSEN;
    }
}
