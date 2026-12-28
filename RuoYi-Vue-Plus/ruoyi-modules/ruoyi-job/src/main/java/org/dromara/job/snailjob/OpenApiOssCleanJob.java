package org.dromara.job.snailjob;

import com.aizuda.snailjob.client.job.core.annotation.JobExecutor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.system.service.ISysOssService;
import org.redisson.api.RScoredSortedSet;
import org.springframework.stereotype.Component;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 孤儿文件（僵尸文件）清理任务
 * 定时清理 OpenAPI 上传后超过 24 小时仍未被业务绑定的 OSS 文件
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class OpenApiOssCleanJob {

    private final ISysOssService sysOssService;

    public static final String OPENAPI_TEMP_OSS_KEY = "openapi:temp:oss";

    @JobExecutor(name = "openapiOssCleanJob")
    public void execute() {
        log.info("开始执行 [OpenAPI 孤儿文件清理任务]");

        // 1. 计算 24 小时前的时间戳
        long expireTime = System.currentTimeMillis() - (24 * 60 * 60 * 1000L);

        // 2. 从 Redis ZSet 中获取 score 小于 expireTime 的所有 ossId
        RScoredSortedSet<String> zSet = RedisUtils.getClient().getScoredSortedSet(OPENAPI_TEMP_OSS_KEY);
        
        // 拿到 0 到 expireTime 的所有已超时记录
        Collection<String> expiredOssIds = zSet.valueRange(0, true, expireTime, true);

        if (expiredOssIds == null || expiredOssIds.isEmpty()) {
            log.info("[OpenAPI 孤儿文件清理任务] 没有找到过期的僵尸文件");
            return;
        }

        log.info("[OpenAPI 孤儿文件清理任务] 发现 {} 个过期的僵尸文件，准备执行物理删除", expiredOssIds.size());

        // 3. 将 String 转为 Long 集合
        List<Long> ossIdList = expiredOssIds.stream()
            .map(Long::valueOf)
            .collect(Collectors.toList());

        try {
            // 4. 调用系统接口进行物理删除（同时删除 sys_oss 记录和云端实际文件）
            sysOssService.deleteWithValidByIds(ossIdList, false);
            
            // 5. 删除成功后，从 Redis 中移除这些已被清理的 ossId
            zSet.removeAll(expiredOssIds);
            
            log.info("[OpenAPI 孤儿文件清理任务] 清理完成");
        } catch (Exception e) {
            log.error("[OpenAPI 孤儿文件清理任务] 执行异常: {}", e.getMessage(), e);
        }
    }
}
