// Alle imports herunder kommer fra Anthropics Java-SDK (dependency "anthropic-java" i pom.xml)
import com.anthropic.client.AnthropicClient;              // "Klienten": objektet, der sender forespørgsler til Claude
import com.anthropic.client.okhttp.AnthropicOkHttpClient; // Den konkrete klient. Går på internettet via HTTP-biblioteket OkHttp
import com.anthropic.errors.AnthropicException;           // Fælles exception for alle fejl fra SDK'et
import com.anthropic.models.messages.ContentBlock;        // Én del ("blok") af Claudes svar, fx tekst eller tænkning
import com.anthropic.models.messages.Message;             // Hele svaret fra Claude
import com.anthropic.models.messages.MessageCreateParams; // Selve forespørgslen: model, maks. længde og spørgsmål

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
            AnthropicClient client = AnthropicOkHttpClient.builder() // Begynder at bygge klienten, der taler med Anthropics servere
                    .apiKey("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")                 // API-nøglen (starter med "sk-ant-"). Viser Anthropic, hvis konto der betaler, please ikke del guys, bliver ruineret lol
                    .build();                                        // Færdiggør klienten med indstillingerne ovenfor

            MessageCreateParams request = MessageCreateParams.builder() // Begynder at bygge forespørgslen (builder-mønsteret)
                    .model("claude-sonnet-5-5")                         // Hvilken Claude-model der skal svare
                    .maxTokens(4000)                                    // Loft over svarets længde i tokens (små ordstykker), inkl. tænkning
                    .addUserMessage(question)                           // Spørgsmålet, sendt som en besked fra "brugeren"
                    .build();                                           // Færdiggør forespørgslen, så den kan sendes

            Message response = client.messages().create(request); // Sender forespørgslen over internettet og venter på svaret

            for (ContentBlock block : response.content()) {    // Svaret er en liste af blokke. Claude kan tænke først, og det bliver sin egen blok
                if (block.isText()) {                           // Springer blokke over, der ikke er tekst (fx tænkning)
                    String answer = block.asText().text().trim(); // Henter teksten ud af blokken og fjerner mellemrum og linjeskift
                    return Category.valueOf(answer);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("AI'en svarede med noget, der ikke er en kategori.");
        } catch (AnthropicException e) { // Fejl fra SDK'et: forkert nøgle, ingen kredit tilbage, intet internet, Claude overbelastet osv.
            System.out.println("Kunne ikke få fat i AI'en: " + e.getMessage());
        }
        return Category.SPØRG_PERSONALET_PÅ_GENBRUGSPLADSEN;
    }
}
