package com.zhanyan.heiaicode.core.saver;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.zhanyan.heiaicode.constant.AppConstant;
import com.zhanyan.heiaicode.exception.BusinessException;
import com.zhanyan.heiaicode.exception.ErrorCode;
import com.zhanyan.heiaicode.model.enums.CodeGenTypeEnum;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * 抽象代码保存模板类
 *
 * @param <T>
 */
public abstract class CodeFileSaverTemplate<T>{
    // 获取跟路径
    protected static final String ROOT_PATH_DIR = AppConstant.CODE_OUTPUT_ROOT_DIR;

    /**
     * 保存代码
     * @param codeResult
     * @param appId
     * @return
     */
    public final File saverCode(T codeResult, Long appId) {
        // 参数校验
        validateInput(codeResult);
        // 获取写入路径
        String dirPath = withFilePath(appId);
        // 保存代码
        saverFile(codeResult, dirPath);

        return new File(dirPath);
    }

    /**
     * 参数校验
     * @param codeResult
     */
    protected void validateInput(T codeResult) {
        if (codeResult == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "参数为空");
        }
    }

    /**
     * 拼接文件写入路径
     *
     * @param appId 应用ID
     * @return
     */
    protected final String withFilePath(Long appId) {
        String bizType = getCodeType().getValue();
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
    protected final void writeToFile(String dirPath, String fileName, String content) {
        if (StrUtil.isNotBlank(content)) {
            String filePath = dirPath + File.separator + fileName;
            FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
        }
    }

    /**
     * 获取代码类型
     * @return
     */
    protected abstract CodeGenTypeEnum getCodeType();

    /**
     * 保存文件
     * @param codeResult
     * @param dirPath
     */
    protected abstract void saverFile(T codeResult, String dirPath);

}
