package org.dromara.openapi.demo;

import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * OpenAPI 接口签名生成及对接 Demo (适用于后端 JSON 接收)
 *
 * 针对 JSON 请求，业务参数放在 Body 中，不参与签名计算。
 * 只有 timestamp 和 nonce 参与签名计算，并拼接在 URL 后面。
 * 示例:
 * POST /openapi/xxx/add?timestamp=1716688888888&nonce=a1b2c3&sign=xxxxxx
 * Content-Type: application/json
 *
 * {
 *     "username": "admin"
 * }
 */
public class OpenApiSignDemo {

    public static void main(String[] args) {
        // 1. 服务端分配的 API 秘钥 (secretKey)
        String secretKey = "openapi-secret-key-qwer1234qwer";

        // 2. 准备系统级参数 (注意：针对 JSON 请求，只有这两个参数参与签名)
        Map<String, String> signParams = new HashMap<>();
        // timestamp 为当前时间的时间戳（毫秒级别）
        String timestamp = String.valueOf(System.currentTimeMillis());
        // nonce 为随机字符串，防止重放攻击（每次请求必须保证唯一）
        String nonce = UUID.randomUUID().toString().replaceAll("-", "");
        
        signParams.put("timestamp", timestamp);
        signParams.put("nonce", nonce);
        
        // 3. 生成签名
        String sign = createSign(signParams, secretKey);
        
        // 4. 组装请求 URL
        String baseUrl = "http://your-server-ip:8080/openapi/xxx/add";
        String finalUrl = String.format("%s?timestamp=%s&nonce=%s&sign=%s", 
                baseUrl, timestamp, nonce, sign);

        // 5. 组装业务 JSON 数据 (不参与签名)
        String jsonBody = "{\"username\": \"admin\", \"deptId\": 100}";

        System.out.println("---- 对接方请按以下格式发起 HTTP 请求 ----");
        System.out.println("请求方式: POST");
        System.out.println("请求头  : Content-Type: application/json");
        System.out.println("请求URL : " + finalUrl);
        System.out.println("请求Body: " + jsonBody);
    }

    /**
     * 生成接口签名
     * 针对 JSON 请求，只需传入 timestamp 和 nonce
     */
    public static String createSign(Map<String, String> params, String secretKey) {
        // 1. 获取所有参数名，并按字典序(ASCII码)升序排序
        String[] keys = params.keySet().toArray(new String[0]);
        Arrays.sort(keys);
        
        // 2. 将排序后的参数拼接成 k1=v1&k2=v2... 格式
        StringBuilder sb = new StringBuilder();
        for (String key : keys) {
            String value = params.get(key);
            if (value != null && !value.isEmpty()) {
                sb.append(key).append("=").append(value).append("&");
            }
        }
        
        // 3. 末尾追加 key=secretKey
        sb.append("key=").append(secretKey);
        
        String signStr = sb.toString();
        // 验证用：如果正常，此处打印的应该是 nonce=xxx&timestamp=xxx&key=openapi-secret-key-qwer1234qwer
        // System.out.println("参与签名的原始字符串: " + signStr);
        
        // 4. 计算 MD5 并返回小写
        return md5(signStr);
    }
    
    /**
     * 计算 MD5 摘要 (小写)
     */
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
            throw new RuntimeException("MD5计算失败", e);
        }
    }
}
