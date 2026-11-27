package kz.smartlearn.ai;


/** Strategy үлгісі: AI жауабын беретін әртүрлі тәсілдердің ортақ интерфейсі. */
public interface AiProvider {
    String generate(String prompt);
}
