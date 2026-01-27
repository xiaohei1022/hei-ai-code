package com.zhanyan.heiaicode.core.parser;

import com.zhanyan.heiaicode.exception.BusinessException;
import com.zhanyan.heiaicode.exception.ErrorCode;
import com.zhanyan.heiaicode.model.enums.CodeGenTypeEnum;

/**
 * 描述：代码解析器执行器
 *
 * @author zhanyan
 */
public class CodeParserExecutor {

    private static final HtmlCodeParser htmlCodeParser = new HtmlCodeParser();
    private static final MultiFileCodeParser multiFileCodeParser = new MultiFileCodeParser();

    public static Object executeParser(String content, CodeGenTypeEnum codeGenType) {
        return switch (codeGenType) {
            case HTML -> htmlCodeParser.parseCode(content);
            case MULTI_FILE -> multiFileCodeParser.parseCode(content);
            default -> throw new BusinessException(ErrorCode.SYSTEM_ERROR, "不支持的生成类型");
        };
    }
}
