package com.jiujie.equip.security;

import com.jiujie.equip.service.sys.impl.LoginUserService;
import com.jiujie.equip.service.sys.impl.MyPersistentTokenRepositoryService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.rememberme.PersistentTokenBasedRememberMeServices;


@EnableWebSecurity
@Configuration
public class JsonSecurityConfiguration{

    @Resource
    private MyPersistentTokenRepositoryService myPersistentTokenRepositoryService;

    private static final String rememberKey = "jjhn2025";

    @Bean
    @Order(0)
    SecurityFilterChain staticResourcesFilterChain(HttpSecurity http) throws Exception {
        http.securityMatcher("/captcha.jpg", "/*.html", "/*.css", "/*.js", "/favicon.ico", "/webjars/**", "/v3/**")
                .authorizeHttpRequests(e -> e.anyRequest().permitAll());
        http.csrf(AbstractHttpConfigurer::disable);
        http.sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        return http.build();
    }


    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http, LoginUserService loginUserService) throws Exception {


        http.authorizeHttpRequests(e->e.requestMatchers("/login", "/error", "/registration", "/health").permitAll().
                anyRequest().authenticated());
        http.exceptionHandling(exceptions -> exceptions
                .authenticationEntryPoint(new JsonAuthenticationEntryPoint()) // 处理未认证访问
                .accessDeniedHandler(new JsonAccessDeniedHandler())     // 处理权限不足
        );
        http.userDetailsService(loginUserService);

        http.formLogin(e -> e.
                failureHandler(new JsonAuthenticationFailureHandler()).
                successHandler(new JsonRequestAwareAuthenticationSuccessHandler()));
        http.logout(e -> e.logoutSuccessHandler(new JsonLogoutSuccessHandler()).addLogoutHandler(new JsonLogout()));
        http.csrf(AbstractHttpConfigurer::disable);
        http.sessionManagement(e ->e
                .invalidSessionStrategy(new JsonInvalidSessionStrategy())
                .maximumSessions(1)
                .expiredSessionStrategy(new JsonSessionInformationExpiredStrategy()));
        //添加验证码过滤器
        http.addFilterBefore(new CaptchaFilter(), UsernamePasswordAuthenticationFilter.class);

        // remember-me 30天有效期（2592000秒）
        PersistentTokenBasedRememberMeServices rememberMeServices = new PersistentTokenBasedRememberMeServices(rememberKey, loginUserService, myPersistentTokenRepositoryService);
        rememberMeServices.setTokenValiditySeconds(2592000);
        http.rememberMe(e->e
                .key(rememberKey)
                .rememberMeServices(rememberMeServices));

        http.cors(Customizer.withDefaults());


        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
