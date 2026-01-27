package com.zhanyan.heiaicode.ai;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

/**
 * 多文件代码结果。
 *
 * @author zhanyan
 */
@Description("多文件代码结果")
@Data
public class MultiFileCodeResult {

    /**
     * HTML 代码
     */
    @Description("HTML 代码")
    private String htmlCode;

    /**
     * CSS 样式
     */
    @Description("CSS 样式")
    private String cssCode;

    /**
     * JS 代码
     */
    @Description("JS 代码")
    private String jsCode;

    /**
     * 描述
     */
    @Description("描述")
    private String description;
}
