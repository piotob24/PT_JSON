import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class StorageManager {
    private static final String FILE_PATH = "profile.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void save(UserProfile p) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), p);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static UserProfile load() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()){
                return new UserProfile("", "", "");
            }
            return mapper.readValue(file, UserProfile.class);
        } catch (IOException e) {
            e.printStackTrace();
            return new UserProfile("", "", "");
        }
    }
}
