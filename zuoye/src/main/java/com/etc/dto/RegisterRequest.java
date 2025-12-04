package com.etc.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
// 忽略前端可能传递的其他未知字段（可选，增强兼容性）
@JsonIgnoreProperties(ignoreUnknown = true)
public class RegisterRequest {
    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;

    // 新增：前端传递的确认密码字段
    @NotBlank(message = "确认密码不能为空")
    private String confirmPassword;

    private String realName;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    @Email(message = "邮箱格式不正确")
    private String email;

    @Pattern(regexp = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$",
            message = "身份证号格式不正确")
    private String idCard;

    // 新增：校验密码与确认密码是否一致
    @AssertTrue(message = "两次输入的密码不一致")
    public boolean isPasswordMatching() {
        // 避免空指针（password或confirmPassword为null时返回false）
        return password != null && password.equals(confirmPassword);
    }
}