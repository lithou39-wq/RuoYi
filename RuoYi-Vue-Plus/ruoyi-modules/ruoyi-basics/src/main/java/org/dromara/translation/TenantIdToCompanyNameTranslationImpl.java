package org.dromara.translation;

import lombok.AllArgsConstructor;
import org.dromara.common.translation.annotation.TranslationType;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.common.translation.core.TranslationInterface;
import org.dromara.service.IBaseCompanyRecordService;
import org.springframework.stereotype.Component;

/**
 * 租户ID转公司名称翻译实现
 *
 * @author xuxiaoshuo
 */
@Component
@AllArgsConstructor
@TranslationType(type = TransConstant.TENANT_ID_TO_COMPANY_NAME)
public class TenantIdToCompanyNameTranslationImpl implements TranslationInterface<String> {

    private final IBaseCompanyRecordService baseCompanyRecordService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String tenantId) {
            return baseCompanyRecordService.getCompanyNameByTenantId(tenantId);
        }
        return null;
    }
}
