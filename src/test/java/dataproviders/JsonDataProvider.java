package dataproviders;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import utils.JsonUtil;

public class JsonDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] getLoginDataFromJson() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File jsonFile = resolveLoginDataFile();
            List<Map<String, String>> data = mapper.readValue(jsonFile, new TypeReference<>() {});

            String envEmail = System.getenv("TEST_EMAIL");
            String envPassword = System.getenv("TEST_PASSWORD");

            Object[][] result = new Object[data.size()][2];
            for (int i = 0; i < data.size(); i++) {
                result[i][0] = envEmail != null && !envEmail.isBlank()
                        ? envEmail
                        : data.get(i).get("email");
                result[i][1] = envPassword != null && !envPassword.isBlank()
                        ? envPassword
                        : data.get(i).get("password");
            }
            return result;
        } catch (Exception e) {
            throw new RuntimeException("Failed to read login data: " + e.getMessage(), e);
        }
    }

    /**
     * Prefer src/test/resources/loginData.local.json (git-ignored) so real local
     * credentials are not committed. Fall back to the tracked sample file.
     */
    private File resolveLoginDataFile() throws IOException {
        Path workingDir = Path.of(System.getProperty("user.dir"));
        Path localCandidate = workingDir.resolve("src/test/resources/loginData.local.json");
        if (Files.exists(localCandidate)) {
            return localCandidate.toFile();
        }

        Path targetLocalCandidate = workingDir.resolve("target/test-classes/loginData.local.json");
        if (Files.exists(targetLocalCandidate)) {
            return targetLocalCandidate.toFile();
        }

        try (InputStream input = getClass().getClassLoader().getResourceAsStream("loginData.json")) {
            if (input == null) {
                throw new IllegalStateException("loginData.json not found in src/test/resources");
            }
            Path tempFile = Files.createTempFile("loginData", ".json");
            Files.copy(input, tempFile, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            tempFile.toFile().deleteOnExit();
            return tempFile.toFile();
        }
    }
}
