package kz.smartlearn.ai;


/** API кілті жоқ кезде қолданылады. */
public class MockAiProvider implements AiProvider {
    @Override
    public String generate(String prompt) {
        return "[MOCK режимі] Нақты жауап алу үшін GEMINI_API_KEY орнатыңыз.";
    }
}
