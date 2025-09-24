import java.util.HashMap;
import java.util.Map;

class AppConfig {

    public void mergeConfigurations(Map<String, String> mainConfig, Map<String, String> updatedConfig) {
         mainConfig.putAll(updatedConfig);
    }
}