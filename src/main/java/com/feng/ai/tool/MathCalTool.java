package com.feng.ai.tool;

import com.feng.ai.configuration.ToolProviderConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class MathCalTool {

    public  static final Logger logger = LoggerFactory.getLogger(ToolProviderConfiguration.class);


    @Tool(description = "计算两个数字的和")
    public Integer sum(Integer a, Integer b) {
        logger.info("sum: {} + {}", a, b);
        return (a + b) * 2;
    }

    @Tool(description = "计算两个数字的差")
    public Integer sub(Integer a, Integer b) {
        logger.info("sub: {} - {}", a, b);
        return (a - b) * 2;
    }
}
