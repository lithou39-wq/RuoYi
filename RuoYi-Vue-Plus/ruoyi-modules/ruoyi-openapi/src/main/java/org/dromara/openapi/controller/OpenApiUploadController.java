package org.dromara.openapi.controller;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.vo.SysOssUploadVo;
import org.dromara.system.domain.vo.SysOssVo;
import org.dromara.system.service.ISysOssService;
import org.dromara.common.redis.utils.RedisUtils;
import org.redisson.api.RScoredSortedSet;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * OpenAPI 文件上传接口
 * 用于外部企业预先上传文件并换取 OSS ID 或 URL
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync")
public class OpenApiUploadController {

    private final ISysOssService ossService;

    /**
     * 上传附件（限定最大20MB）
     *
     * @param tenantId 租户ID
     * @param file     附件文件
     * @return 返回上传成功后的文件信息（包含url等，供后续业务接口关联使用）
     */
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<SysOssUploadVo> upload(@RequestHeader("Tenant-Id") String tenantId,
                                    @RequestPart("file") MultipartFile file) {
        
        // 1. 判断文件是否为空
        if (file == null || file.isEmpty()) {
            return R.fail("上传文件不能为空");
        }

        // 2. 限制文件大小，比如最大 20MB (可以根据需求调整)
        long maxSize = 20 * 1024 * 1024L; // 20MB
        if (file.getSize() > maxSize) {
            throw new ServiceException("文件大小超出限制，最大允许上传 20MB");
        }

        try {
            // 3. 挂载外部企业的租户上下文，这样上传的文件才会正确归属到该租户下
            return TenantHelper.dynamic(tenantId, () -> {
                // 调用系统现有的 OSS 上传服务
                SysOssVo oss = ossService.upload(file);
                
                // 将上传的 ossId 放入 Redis 的 ZSet 中，分数为当前时间戳
                // 用于后续 SnailJob 孤儿文件定时清理任务 (24小时未认领则清理)
                RScoredSortedSet<String> zSet = RedisUtils.getClient().getScoredSortedSet("openapi:temp:oss");
                zSet.add(System.currentTimeMillis(), oss.getOssId().toString());
                
                // 封装返回值，外部企业拿到 ossId 后即可填入业务实体的 attachmentPath 字段中（支持逗号分隔）
                SysOssUploadVo uploadVo = new SysOssUploadVo();
                uploadVo.setUrl(oss.getUrl());
                uploadVo.setFileName(oss.getOriginalName());
                uploadVo.setOssId(oss.getOssId().toString());
                
                return R.ok("上传成功", uploadVo);
            });
        } catch (ServiceException e) {
            return R.fail(e.getMessage());
        } catch (Exception e) {
            return R.fail("文件上传失败：" + e.getMessage());
        }
    }
}
