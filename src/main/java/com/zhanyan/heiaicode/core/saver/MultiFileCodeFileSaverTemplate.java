package com.zhanyan.heiaicode.core.saver;

import com.zhanyan.heiaicode.ai.MultiFileCodeResult;
import com.zhanyan.heiaicode.model.enums.CodeGenTypeEnum;

/**
 * 多文件代码保存模板类
 *
 * @param <T>
 */
public class MultiFileCodeFileSaverTemplate extends CodeFileSaverTemplate<MultiFileCodeResult> {

    @Override
    protected CodeGenTypeEnum getCodeType() {
        return CodeGenTypeEnum.MULTI_FILE;
    }

    @Override
    protected void saverFile(MultiFileCodeResult codeResult, String dirPath) {
        writeToFile(dirPath, "index.html", codeResult.getHtmlCode());
        writeToFile(dirPath, "style.css", codeResult.getCssCode());
        writeToFile(dirPath, "script.js", codeResult.getJsCode());
    }
}
