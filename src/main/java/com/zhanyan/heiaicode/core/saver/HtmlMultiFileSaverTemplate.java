package com.zhanyan.heiaicode.core.saver;

import com.zhanyan.heiaicode.ai.HtmlCodeResult;
import com.zhanyan.heiaicode.model.enums.CodeGenTypeEnum;

/**
 * HTML 文件保存模板
 */
public class HtmlMultiFileSaverTemplate extends CodeFileSaverTemplate<HtmlCodeResult> {

    @Override
    protected CodeGenTypeEnum getCodeType() {
        return CodeGenTypeEnum.HTML;
    }

    @Override
    protected void saverFile(HtmlCodeResult codeResult, String dirPath) {
        writeToFile(dirPath, "index.html", codeResult.getHtmlCode());
    }
}
