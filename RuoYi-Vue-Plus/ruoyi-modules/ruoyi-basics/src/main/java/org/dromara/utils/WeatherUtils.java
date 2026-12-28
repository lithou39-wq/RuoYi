package org.dromara.utils;

import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import lombok.Data;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 实时天气获取工具类
 */
@Slf4j
public class WeatherUtils {

    /**
     * 天气API配置枚举
     * 域名需要再https://console.qweather.com/setting?lang=zh设置中获取API host
     * KEY需要从项目管理中生成
     */
    @Getter
    public enum WeatherApiConfig {
        HOST("https://mm6apv2e6r.re.qweatherapi.com", "API域名"),
        PATH("/v7/weather/now", "API路径"),
        KEY("6bf6ae31174b415ca6ff778e22e1298c", "API密钥");

        private final String value;
        private final String desc;

        WeatherApiConfig(String value, String desc) {
            this.value = value;
            this.desc = desc;
        }
    }

    /**
     * 获取实时天气
     *
     * @param location 位置信息，例如："117.5081,38.3513"
     * @return 天气响应实体，如果请求失败返回null
     */
    public static WeatherResponse getWeatherNow(String location) {
        String url = WeatherApiConfig.HOST.getValue() + WeatherApiConfig.PATH.getValue()
                + "?location=" + location
                + "&key=" + WeatherApiConfig.KEY.getValue();

        try {
            String result = HttpUtil.get(url);
            return JSONUtil.toBean(result, WeatherResponse.class);
        } catch (Exception e) {
            log.error("获取实时天气数据失败，location: {}", location, e);
            return null;
        }
    }

    /**
     * 天气响应实体
     */
    @Data
    public static class WeatherResponse {
        /**
         * 状态码 请参考状态码
         */
        private String code;

        /**
         * 当前API的最近更新时间
         */
        private String updateTime;

        /**
         * 当前数据的响应式页面，便于嵌入网站或应用
         */
        private String fxLink;

        /**
         * 实时天气数据
         */
        private WeatherNow now;

        /**
         * 参考信息
         */
        private WeatherRefer refer;
    }

    /**
     * 实时天气数据实体
     */
    @Data
    public static class WeatherNow {
        /**
         * 数据观测时间
         */
        private String obsTime;

        /**
         * 温度，默认单位：摄氏度
         */
        private String temp;

        /**
         * 体感温度，默认单位：摄氏度
         */
        private String feelsLike;

        /**
         * 天气状况的图标代码，另请参考天气图标项目
         */
        private String icon;

        /**
         * 天气状况的文字描述，包括阴晴雨雪等天气状态的描述
         */
        private String text;

        /**
         * 风向360角度
         */
        private String wind360;

        /**
         * 风向
         */
        private String windDir;

        /**
         * 风力等级
         */
        private String windScale;

        /**
         * 风速，公里/小时
         */
        private String windSpeed;

        /**
         * 相对湿度，百分比数值
         */
        private String humidity;

        /**
         * 过去1小时降水量，默认单位：毫米
         */
        private String precip;

        /**
         * 大气压强，默认单位：百帕
         */
        private String pressure;

        /**
         * 能见度，默认单位：公里
         */
        private String vis;

        /**
         * 云量，百分比数值。可能为空
         */
        private String cloud;

        /**
         * 露点温度。可能为空
         */
        private String dew;
    }

    /**
     * 参考信息实体
     */
    @Data
    public static class WeatherRefer {
        /**
         * 原始数据来源，或数据源说明，可能为空
         */
        private List<String> sources;

        /**
         * 数据许可或版权声明，可能为空
         */
        private List<String> license;
    }
}
