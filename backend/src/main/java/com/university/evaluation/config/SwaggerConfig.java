package com.university.evaluation.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("🎓 大学生综合测评管理系统 API文档")
                        .version("1.0.0")
                        .description("📚 提供大学生综合测评系统的所有API接口\n" +
                                "\n🔑 **认证说明**:\n" +
                                "- 除了登录和注册接口，其他接口都需要 JWT Token\n" +
                                "- 请先调用登录接口获取 Token，然后点击右上角 'Authorize' 按钮输入\n" +
                                "- Token 格式：`Bearer {your-jwt-token}`")
                        .termsOfService("https://swagger.io/terms/")
                        .contact(new Contact()
                                .name("系统管理员")
                                .email("admin@university.edu.cn")
                                .url("https://university.edu.cn"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT"))
                )
                .addSecurityItem(new SecurityRequirement().addList("Bearer Token"))
                .components(new Components()
                        .addSecuritySchemes("Bearer Token", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .name("Authorization")
                                .description("🔐 JWT Token 认证\n\n" +
                                        "请在此处输入从登录接口获取的 JWT Token\n" +
                                        "格式：`Bearer {token}`\n\n" +
                                        "📝 **示例**:\n" +
                                        "`Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiIxMDAwMSJ9...`")
                        )
                );
    }

}