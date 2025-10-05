package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.openqa.selenium.json.TypeToken;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.List;
import java.util.Map;

public class ConfigReader {

    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    // Load JSON file as List of Maps
    public static List<Map<String, Object>> loadJsonAsList(String filePath) throws IOException {
        try (Reader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, new TypeToken<List<Map<String, Object>>>() {}.getType());
        } catch (IOException e) {
            throw new IOException("Failed to load JSON file: " + filePath, e);
        }
    }

    // Load JSON file as List of Strings
    public static List<String> loadJsonAsStringList(String filePath) throws IOException {
        try (Reader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, new TypeToken<List<String>>() {}.getType());
        } catch (IOException e) {
            throw new IOException("Failed to load JSON file: " + filePath, e);
        }
    }

    // Load JSON file as Map
    public static Map<String, Object> loadJsonAsMap(String filePath) throws IOException {
        try (Reader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, new TypeToken<Map<String, Object>>() {}.getType());
        } catch (IOException e) {
            throw new IOException("Failed to load JSON file: " + filePath, e);
        }
    }

    // Load JSON file as a specific type
    public static <T> T loadJson(String filePath, Class<T> classType) throws IOException {
        try (Reader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, classType);
        } catch (IOException e) {
            throw new IOException("Failed to load JSON file: " + filePath, e);
        }
    }
}
