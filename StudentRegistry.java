import java.util.HashMap;
import java.util.Map;

class StudentRegistry {

    public Map<String, Integer> invertMap(Map<Integer, String> studentIdToName) {
        Map<String, Integer> nameToStudentId = new HashMap<>();
        for (Map.Entry<Integer, String> entry : studentIdToName.entrySet()) {
            nameToStudentId.put(entry.getValue(), entry.getKey());
        }
        return nameToStudentId;
    }
}