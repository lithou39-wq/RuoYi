package org.dromara.common.tenant.handle;

import cn.hutool.core.collection.ListUtil;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.NullValue;
import net.sf.jsqlparser.expression.StringValue;
import org.dromara.common.core.constant.TenantConstants;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.common.tenant.properties.TenantProperties;

import java.util.List;

/**
 * 自定义租户处理器
 *
 * @author Lion Li
 */
@Slf4j
@AllArgsConstructor
public class PlusTenantLineHandler implements TenantLineHandler {

    private final TenantProperties tenantProperties;

    @Override
    public Expression getTenantId() {
        String tenantId = TenantHelper.getTenantId();
        if (StringUtils.isBlank(tenantId)) {
            log.error("无法获取有效的租户id -> Null");
            return new NullValue();
        }
        // 返回固定租户
        return new StringValue(tenantId);
    }

    @Override
    public boolean ignoreTable(String tableName) {
        String tenantId = TenantHelper.getTenantId();
        // 判断是否有租户
        if (StringUtils.isNotBlank(tenantId)) {
            // 不需要过滤租户的表（无 tenant_id 列的表）
            List<String> excludes = tenantProperties.getExcludes();
            List<String> tables = ListUtil.toList("gen_table", "gen_table_column");
            tables.addAll(excludes);
            // 无 tenant_id 列的表始终忽略
            if (StringUtils.equalsAnyIgnoreCase(tableName, tables.toArray(new String[0]))) {
                return true;
            }
            // 超管租户：配置前缀的业务表忽略租户过滤可看全部租户数据，其余表正常隔离
            if (TenantConstants.DEFAULT_TENANT_ID.equals(tenantId)) {
                List<String> superTenantTables = tenantProperties.getSuperTenantTables();
                return superTenantTables != null && superTenantTables.stream()
                    .anyMatch(prefix -> StringUtils.startsWithIgnoreCase(tableName, prefix));
            }
            return false;
        }
        return true;
    }

}
