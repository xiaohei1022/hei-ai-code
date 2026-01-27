package com.zhanyan.heiaicode.core;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.zhanyan.heiaicode.ai.HtmlCodeResult;
import com.zhanyan.heiaicode.ai.MultiFileCodeResult;
import com.zhanyan.heiaicode.constant.AppConstant;
import com.zhanyan.heiaicode.model.enums.CodeGenTypeEnum;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * 文件生成保存
 */
@Deprecated
public class CodeFileSave {
    // 文件保持根路径
    private static final String ROOT_PATH_DIR = AppConstant.CODE_OUTPUT_ROOT_DIR;

    /**
     * 保存html文件
     * @param htmlCodeResult
     * @return
     */
    public static File saveHtmlFile(HtmlCodeResult htmlCodeResult, Long appId) {
        String dirPath = withFilePath(CodeGenTypeEnum.HTML.getValue(), appId);
        writeToFile(dirPath, "index.html", htmlCodeResult.getHtmlCode());
        return new File(dirPath);
    }

    /**
     * 保存多文件
     * @param multiFileCodeResult
     * @return
     */
    public static File saveMultiFile(MultiFileCodeResult multiFileCodeResult, Long appId) {
        String dirPath = withFilePath(CodeGenTypeEnum.MULTI_FILE.getValue(), appId);
        writeToFile(dirPath, "index.html", multiFileCodeResult.getHtmlCode());
        writeToFile(dirPath, "style.css", multiFileCodeResult.getCssCode());
        writeToFile(dirPath, "script.js", multiFileCodeResult.getJsCode());
        return new File(dirPath);
    }

    /**
     * 拼接文件保存路径
     * @param bizType
     * @return
     */
    private static String withFilePath(String bizType, Long appId) {
        String uniqueDirName = StrUtil.format("{}_{}", bizType, appId);
        String dirPath = ROOT_PATH_DIR + File.separator + uniqueDirName;
        FileUtil.mkdir(dirPath);
        return dirPath;
    }

    /**
     * 单个文件写入
     * @param dirPath 路劲
     * @param fileName 文件名称
     * @param content 文件内容
     */
    private static void writeToFile(String dirPath, String fileName, String content) {
        String filePath = dirPath + File.separator + fileName;
        FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
    }
}
