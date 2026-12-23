/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2026 manticorecao@gmail.com
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */


package com.example.embabel.config;

import com.embabel.agent.openai.OpenAiCompatibleModelFactory;
import com.embabel.agent.spi.LlmService;
import com.embabel.common.ai.model.PricingModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 本地LLM适配
 *
 * @author caobin
 * @version 1.0
 * @date 2026.12.23
 */
@Configuration
public class LocalModelConfig {

    @Bean(destroyMethod = "close")
    OpenAiCompatibleModelFactory localOpenAiModelFactory(
        @Value("${embabel.agent.platform.models.openai.base-url}") String baseUrl,
        @Value("${embabel.agent.platform.models.openai.api-key}") String apiKey) {
        return new OpenAiCompatibleModelFactory(baseUrl, apiKey);
    }

    @Bean
    LlmService<?> gptOss20bDerestricted(
        @Qualifier("localOpenAiModelFactory") OpenAiCompatibleModelFactory factory) {
        return factory.openAiCompatibleLlm(
            "gpt-oss-20b-Derestricted",          // 必须与 olmx /v1/models 返回的 model id 完全一致
            PricingModel.getALL_YOU_CAN_EAT(),   // 本地模型，不计算费用
            "openai",                            // provider，保持一致即可
            null
        );
    }
}
