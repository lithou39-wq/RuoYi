import java.io.OutputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SyncDangerTest {

    public static void main(String[] args) {
        try {
            String secretKey = "openapi-secret-key-qwer1234qwer";

            Map<String, String> signParams = new HashMap<>();
            String timestamp = String.valueOf(System.currentTimeMillis());
            String nonce = UUID.randomUUID().toString().replaceAll("-", "");
            
            signParams.put("timestamp", timestamp);
            signParams.put("nonce", nonce);
            
            String sign = createSign(signParams, secretKey);
            
            String baseUrl = "http://localhost:8080/openapi/v1/sync/base-info/danger";
            String finalUrl = String.format("%s?timestamp=%s&nonce=%s&sign=%s", 
                    baseUrl, timestamp, nonce, sign);

            String jsonBody = "[\n" +
                    "  {\n" +
                    "    \"externalId\": \"ext_danger_001\",\n" +
                    "    \"hazardName\": \"测试重大危险源\",\n" +
                    "    \"hazardCode\": \"HZ001\",\n" +
                    "    \"levelCode\": 1,\n" +
                    "    \"areaCode\": \"350600\",\n" +
                    "    \"hazardFacility\": 1,\n" +
                    "    \"productionDate\": \"2020-01-01T00:00:00.000Z\",\n" +
                    "    \"validityPeriodStart\": \"2023-01-01T00:00:00.000Z\",\n" +
                    "    \"validityPeriodEnd\": \"2026-01-01T00:00:00.000Z\",\n" +
                    "    \"attachmentPath\": \"/path/to/attachment.pdf\",\n" +
                    "    \"inIndustrialPark\": 1,\n" +
                    "    \"produceAbility\": \"1000吨/年\",\n" +
                    "    \"isHazardCrafts\": 1,\n" +
                    "    \"toxicStatus\": 1,\n" +
                    "    \"autoStatus\": 1,\n" +
                    "    \"parkStatus\": 1,\n" +
                    "    \"populationStatus\": 0,\n" +
                    "    \"gradeMethod\": 0,\n" +
                    "    \"lightningCheckFlag\": 1,\n" +
                    "    \"responsible\": \"张三\",\n" +
                    "    \"responsibleTel\": \"13800138000\",\n" +
                    "    \"responsiblePost\": \"厂长\",\n" +
                    "    \"technical\": \"李四\",\n" +
                    "    \"technicalTel\": \"13900139000\",\n" +
                    "    \"technicalPost\": \"总工\",\n" +
                    "    \"operation\": \"王五\",\n" +
                    "    \"operationTel\": \"13700137000\",\n" +
                    "    \"operationPost\": \"车间主任\",\n" +
                    "    \"geo\": \"POINT(118.0 24.0)\"\n" +
                    "  }\n" +
                    "]";

            URL url = new URL(finalUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Tenant-Id", "350696");
            conn.setDoOutput(true);

            try(OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonBody.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int code = conn.getResponseCode();
            System.out.println("Response Code: " + code);

            BufferedReader br = new BufferedReader(new InputStreamReader(
                    code >= 400 ? conn.getErrorStream() : conn.getInputStream(), "utf-8"));
            StringBuilder response = new StringBuilder();
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }
            System.out.println("Response Body: " + response.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String createSign(Map<String, String> params, String secretKey) {
        String[] keys = params.keySet().toArray(new String[0]);
        Arrays.sort(keys);
        
        StringBuilder sb = new StringBuilder();
        for (String key : keys) {
            String value = params.get(key);
            if (value != null && !value.isEmpty()) {
                sb.append(key).append("=").append(value).append("&");
            }
        }
        sb.append("key=").append(secretKey);
        return md5(sb.toString());
    }
    
    private static String md5(String str) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                String hex = Integer.toHexString(b & 0xFF);
                if (hex.length() == 1) {
                    sb.append("0");
                }
                sb.append(hex);
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("MD5 failed", e);
        }
    }
}
