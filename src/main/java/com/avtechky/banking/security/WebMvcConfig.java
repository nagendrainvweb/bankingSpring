package com.avtechky.banking.security;

import com.avtechky.banking.utils.FileUploadHelper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void configureHandlerExceptionResolvers(List<HandlerExceptionResolver> resolvers) {
        resolvers.add(0, (request, response, handler, ex) -> {
            if (ex instanceof NoHandlerFoundException) {
                try {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                return new ModelAndView();
            }
            return null;
        });
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String homeDir = System.getProperty("user.home");
        String uploadDir = homeDir + File.separator + FileUploadHelper.ROOT_UPLOAD_PATH + File.separator;

        registry.addResourceHandler("/"+FileUploadHelper.ROOT_UPLOAD_PATH+"/**")
                .addResourceLocations("file:" + uploadDir);
    }
}