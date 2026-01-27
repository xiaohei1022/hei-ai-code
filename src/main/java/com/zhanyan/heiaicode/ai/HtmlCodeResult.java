package com.zhanyan.heiaicode.ai;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

@Description("HTML代码")
@Data
public class HtmlCodeResult {

    /**
     * HTML代码
     */
    @Description("HTML代码")
    private String htmlCode;

    /**
     * HTML代码描述
     */
    @Description("HTML代码描述")
    private String description;
}
