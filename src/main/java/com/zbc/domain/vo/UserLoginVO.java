package com.zbc.domain.vo;

import com.zbc.annotation.Unique;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class UserLoginVO {
    @NotEmpty
    @Length(min = 5, max = 20, message = "{register.userlogin.username}")
    @Unique(message = "用户已存在~~~")
    private String username;

    @NotEmpty
    @Length(min = 8, max = 20, message = "{register.userlogin.password}")
    private String password;

    @Email(message = "{register.userlogin.email}")
    private String email;

    @Length(min = 11, max = 11, message = "{register.userlogin.phone}")
    private String phone;

}
