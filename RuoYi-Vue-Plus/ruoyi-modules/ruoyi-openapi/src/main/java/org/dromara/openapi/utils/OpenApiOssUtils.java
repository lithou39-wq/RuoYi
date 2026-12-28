package org.dromara.openapi.utils;

import org.apache.commons.lang3.StringUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.redisson.api.RScoredSortedSet;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * OpenAPI 附件文件处理工具类
 */
public class OpenApiOssUtils {

    private static final String TEMP_OSS_KEY = "openapi:temp:oss";

    /**
     * 处理 OpenAPI 附件的替换、删除与僵尸文件标记
     *
     * @param newAttachmentPath 新传过来的附件ID字符串（逗号分隔），如果是更新且没有附件可传空
     * @param oldAttachmentPath 库里原有的附件ID字符串（逗号分隔），如果是新增可传空
     * @param isDeleted         当前记录是否被标记为删除 (例如 delFlag == "1")
     * @param obsoleteOssIds    用于收集产生的老旧僵尸文件的列表，外部提供 List 收集后统一删除
     */
    public static void processAttachment(String newAttachmentPath, String oldAttachmentPath, boolean isDeleted, List<Long> obsoleteOssIds) {
        // 【清理僵尸文件标记】
        if (StringUtils.isNotBlank(newAttachmentPath)) {
            RScoredSortedSet<String> zSet = RedisUtils.getClient().getScoredSortedSet(TEMP_OSS_KEY);
            List<String> newIds = Arrays.asList(newAttachmentPath.split(","));
            zSet.removeAll(newIds);
        }

        // 【老文件替换/删除拦截】
        if (StringUtils.isNotBlank(oldAttachmentPath)) {
            Set<String> oldIds = Arrays.stream(oldAttachmentPath.split(","))
                                       .collect(Collectors.toSet());

            if (isDeleted) {
                // 记录被删除，老文件全作废
                oldIds.forEach(id -> obsoleteOssIds.add(Long.valueOf(id)));
            } else if (StringUtils.isNotBlank(newAttachmentPath)) {
                // 记录被更新，且传了新的附件，找出老文件里被剔除的部分
                Set<String> newIds = Arrays.stream(newAttachmentPath.split(","))
                                           .collect(Collectors.toSet());
                for (String oldId : oldIds) {
                    if (!newIds.contains(oldId)) {
                        obsoleteOssIds.add(Long.valueOf(oldId));
                    }
                }
            } else {
                // 记录被更新，但没传任何附件，说明老文件全部被清空
                oldIds.forEach(id -> obsoleteOssIds.add(Long.valueOf(id)));
            }
        }
    }
}
