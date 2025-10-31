package GuruBank.utils;


import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Sources;

public class Properties {
    @Sources({"file:src/main/resources/${env}.properties"})
    public interface Environment extends Config {
        String url();
        String api_url();
    }
}
