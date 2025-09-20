package com.jiujie.equip.controller.sys;

import com.google.code.kaptcha.Producer;
import com.jiujie.equip.security.CaptchaFilter;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * @date 2024/6/28
 */

@Controller
public class CaptchaController {

    @Resource
    private Producer captcha;

    @GetMapping("/captcha.jpg")
    public void getCaptcha(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 设置内容类型
        response.setContentType("image/jpeg");
        // 创建验证码文本
        String capText = captcha.createText();

        // 将验证码文本设置到session
        request.getSession().setAttribute(CaptchaFilter.SECURITY_FORM_CAPTCHA_KEY, capText);

        // 创建验证码图片
        BufferedImage bi = captcha.createImage(capText);
        // 获取响应输出流
        ServletOutputStream out = response.getOutputStream();
        // 将图片验证码数据写到响应输出流
        ImageIO.write(bi, "jpg", out);

        // 推送并关闭响应输出流
        try {
            out.flush();
        } finally {
            out.close();
        }
    }

}
