package com.zhanyan.heiaicode.core.saver;

import com.zhanyan.heiaicode.ai.HtmlCodeResult;
import com.zhanyan.heiaicode.ai.MultiFileCodeResult;
import com.zhanyan.heiaicode.exception.BusinessException;
import com.zhanyan.heiaicode.exception.ErrorCode;
import com.zhanyan.heiaicode.model.enums.CodeGenTypeEnum;

import java.io.File;

/**
 * 代码保存执行器
 */
public class CodeFileSaverExecutor {

    private static final HtmlMultiFileSaverTemplate htmlMultiFileSaverTemplate = new HtmlMultiFileSaverTemplate();
    private static final MultiFileCodeFileSaverTemplate multiFileCodeFileSaverTemplate = new MultiFileCodeFileSaverTemplate();

    public static File executeParser(Object content, CodeGenTypeEnum codeGenType, Long appId) {
        return switch (codeGenType) {
            case HTML -> htmlMultiFileSaverTemplate.saverCode((HtmlCodeResult) content, appId);
            case MULTI_FILE -> multiFileCodeFileSaverTemplate.saverCode((MultiFileCodeResult) content, appId);
            default -> throw new BusinessException(ErrorCode.SYSTEM_ERROR, "不支持的生成类型");
        };
    }
}
