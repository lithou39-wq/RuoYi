package org.dromara.utils;

import com.deepoove.poi.data.PictureRenderData;
import com.deepoove.poi.data.PictureType;
import com.deepoove.poi.data.Pictures;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.service.DictService;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.vo.TiktTiktGasAnalysisVo;
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;

import cn.hutool.core.date.DateUtil;
import com.deepoove.poi.data.PictureRenderData;
import com.deepoove.poi.data.PictureType;
import com.deepoove.poi.data.Pictures;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.service.DictService;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.vo.TiktTiktGasAnalysisVo;
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.*;

/**
 * 作业票导出工具类
 */
@Slf4j
public class TiktExportUtils {

    /**
     * 将 && 分隔的多张 Base64 签名图片横向拼接为一张图。
     */
    public static PictureRenderData buildMergedSignPicture(String signBase64) {
        if (StringUtils.isBlank(signBase64)) {
            return null;
        }
        final int maxHeight = 60;  // Word 中每张签名最大显示高度(px)
        final int maxWidth = 140; // Word 中每张签名最大显示宽度(px)
        final int gap = 6;   // 多张签名间距(px)
        String[] parts = signBase64.split("\u0026\u0026");
        List<BufferedImage> originals = new ArrayList<>();
        List<int[]> displaySizes = new ArrayList<>();
        for (String part : parts) {
            String b64 = part.trim();
            if (StringUtils.isBlank(b64)) {
                continue;
            }
            try {
                if (b64.contains(",")) {
                    b64 = b64.substring(b64.indexOf(',') + 1);
                }
                byte[] imgBytes = Base64.getDecoder().decode(b64);
                BufferedImage original = javax.imageio.ImageIO.read(new ByteArrayInputStream(imgBytes));
                if (original == null) {
                    continue;
                }
                int dh = maxHeight;
                int dw = (int) Math.round((double) original.getWidth() / original.getHeight() * dh);
                if (dw > maxWidth) {
                    dw = maxWidth;
                    dh = (int) Math.round((double) original.getHeight() / original.getWidth() * dw);
                }
                originals.add(original);
                displaySizes.add(new int[]{dw, dh});
            } catch (Exception e) {
                log.warn("解析签名 Base64 图片失败", e);
            }
        }
        if (originals.isEmpty()) {
            return null;
        }
        int totalW = displaySizes.stream().mapToInt(s -> s[0]).sum() + gap * (originals.size() - 1);
        BufferedImage merged = new BufferedImage(totalW, maxHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D mg = merged.createGraphics();
        mg.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        mg.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        int x = 0;
        for (int i = 0; i < originals.size(); i++) {
            int dw = displaySizes.get(i)[0];
            int dh = displaySizes.get(i)[1];
            int y = (maxHeight - dh) / 2;
            mg.drawImage(originals.get(i), x, y, dw, dh, null);
            x += dw + gap;
        }
        mg.dispose();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            javax.imageio.ImageIO.write(merged, "PNG", baos);
        } catch (Exception e) {
            log.warn("拼接签名图片编码失败", e);
            return null;
        }
        return Pictures.ofBytes(baos.toByteArray(), PictureType.PNG).size(totalW, maxHeight).create();
    }

    /**
     * 构建气体分析数据列表
     */
    public static List<Map<String, Object>> buildAnalysisRows(List<TiktTiktGasAnalysisVo> gasList, DictService dictService) {
        List<Map<String, Object>> analysisRows = new ArrayList<>();
        if (gasList != null) {
            for (TiktTiktGasAnalysisVo gas : gasList) {
                Map<String, Object> row = new HashMap<>();
                row.put("gasName", StringUtils.defaultString(gas.getGasName()));
                row.put("eligibility", StringUtils.defaultString(gas.getEligibility()));
                row.put("sampPosition", StringUtils.defaultString(gas.getSampPosition()));
                row.put("analyticResult", dictService.getDictLabel("tikt_tikt_gas_analysis_analytic_result", String.valueOf(gas.getAnalyticResult())));
                row.put("assayer", StringUtils.defaultString(gas.getAssayer()));
                row.put("sampTime", gas.getSampTime() != null ? DateUtil.format(gas.getSampTime(), "yyyy-MM-dd HH:mm:ss") : "");
                row.put("sign", buildMergedSignPicture(gas.getSign()));
                analysisRows.add(row);
            }
        }
        return analysisRows;
    }

    /**
     * 构建安全措施数据列表
     */
    public static List<Map<String, Object>> buildMeasureRows(List<TiktTiktSafeMeasureVo> measureList) {
        List<Map<String, Object>> measureRows = new ArrayList<>();
        int index = 1;
        for (TiktTiktSafeMeasureVo matched : measureList) {
            Map<String, Object> row = new HashMap<>();
            row.put("index", index);
            row.put("safeMeasureContent", matched != null ? StringUtils.defaultString(matched.getSafeMeasureContent()) : "");
            row.put("isInvolve", (matched != null && Long.valueOf(1L).equals(matched.getIsInvolve())) ? "√" : "×");
            row.put("confirmerSign", buildMergedSignPicture(matched != null ? matched.getConfirmerSign() : null));
            measureRows.add(row);
            index++;
        }
        return measureRows;
    }

    /**
     * 构建审批记录数据列表
     */
    public static List<Map<String, Object>> buildApprovalRows(List<TiktTiktApprovalRecordVo> approvalList) {
        List<Map<String, Object>> approvalRows = new ArrayList<>();
        if (approvalList != null) {
            for (TiktTiktApprovalRecordVo record : approvalList) {
                Map<String, Object> row = new HashMap<>();
                row.put("nodeName", StringUtils.defaultString(record.getNodeName()));
                row.put("reviewSign", buildMergedSignPicture(record.getReviewSign()));
                row.put("reviewSignTime", record.getReviewSignTime() != null ? DateUtil.format(record.getReviewSignTime(), "yyyy-MM-dd HH:mm:ss") : "");
                row.put("opinion", record.getOpinion());
                approvalRows.add(row);
            }
        }
        return approvalRows;
    }

    public static String formatDateTime(Date date) {
        return date != null ? DateUtil.format(date, "yyyy-MM-dd HH:mm:ss") : "";
    }

    /**
     * 从 URL 构建图片渲染数据
     */
    public static PictureRenderData buildPictureFromUrl(String url, int width, int height) {
        if (StringUtils.isBlank(url)) {
            return null;
        }
        return Pictures.ofUrl(url, PictureType.PNG).size(width, height).create();
    }
}
