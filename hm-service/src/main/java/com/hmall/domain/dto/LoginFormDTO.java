package com.hmall.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;

@ApiModel(description = "登录表单实体")
public class LoginFormDTO {
    @ApiModelProperty(value = "用户名", required = true)
    @NotNull(message = "用户名不能为空")
    private String username;
    @NotNull(message = "密码不能为空")
    @ApiModelProperty(value = "用户名", required = true)
    private String password;
    @ApiModelProperty(value = "是否记住我", required = false)
    private Boolean rememberMe = false;

    public LoginFormDTO() {
    }

    public @NotNull(message = "用户名不能为空") String getUsername() {
        return this.username;
    }

    public @NotNull(message = "密码不能为空") String getPassword() {
        return this.password;
    }

    public Boolean getRememberMe() {
        return this.rememberMe;
    }

    public void setUsername(@NotNull(message = "用户名不能为空") String username) {
        this.username = username;
    }

    public void setPassword(@NotNull(message = "密码不能为空") String password) {
        this.password = password;
    }

    public void setRememberMe(Boolean rememberMe) {
        this.rememberMe = rememberMe;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof LoginFormDTO)) return false;
        final LoginFormDTO other = (LoginFormDTO) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$username = this.getUsername();
        final Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final Object this$password = this.getPassword();
        final Object other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) return false;
        final Object this$rememberMe = this.getRememberMe();
        final Object other$rememberMe = other.getRememberMe();
        if (this$rememberMe == null ? other$rememberMe != null : !this$rememberMe.equals(other$rememberMe))
            return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof LoginFormDTO;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final Object $password = this.getPassword();
        result = result * PRIME + ($password == null ? 43 : $password.hashCode());
        final Object $rememberMe = this.getRememberMe();
        result = result * PRIME + ($rememberMe == null ? 43 : $rememberMe.hashCode());
        return result;
    }

    public String toString() {
        return "LoginFormDTO(username=" + this.getUsername() + ", password=" + this.getPassword() + ", rememberMe=" + this.getRememberMe() + ")";
    }
}
