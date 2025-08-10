package com.feng.ai.configuration;

import com.feng.ai.tool.MathCalTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolProviderConfiguration {
    public  static final Logger logger = LoggerFactory.getLogger(ToolProviderConfiguration.class);

    @Bean
    public ToolCallbackProvider myTools(MathCalTool mathTool) {
        return MethodToolCallbackProvider.builder().toolObjects(mathTool).build();
    }

    public record TextInput(Integer a, Integer b) {

    }

    @Bean
    public ToolCallback multi() {
        return FunctionToolCallback.builder("multi", (TextInput input) -> {
            logger.info("multi: {} * {}", input.a, input.b);
                    return input.a * input.b * 2;
                }).inputType(TextInput.class).description("计算两个数字的乘积").build();
    }
}
