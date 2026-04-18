package com.re.session9_btth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

import java.util.Locale;

@Configuration
public class I18NConfiguration implements WebMvcConfigurer {

       @Bean
        public ResourceBundleMessageSource messageSource() {
               ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
               messageSource.setBasename("language");
               messageSource.setDefaultEncoding("UTF-8");
               messageSource.setFallbackToSystemLocale(true);

               return messageSource;
       }

       @Bean
       public LocaleResolver localeResolver() {
             CookieLocaleResolver localeResolver = new CookieLocaleResolver();
             localeResolver.setDefaultLocale(new Locale("vi"));
             return localeResolver;
       }

       @Bean
       public LocaleChangeInterceptor localeChangeInterceptor() {
              LocaleChangeInterceptor localeChangeInterceptor = new LocaleChangeInterceptor();
              localeChangeInterceptor.setParamName("lang");
              return localeChangeInterceptor;
       }

       @Override
       public void addInterceptors(InterceptorRegistry registry) {
              registry.addInterceptor(localeChangeInterceptor());
       }
}
