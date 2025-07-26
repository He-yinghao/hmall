package com.hmall.common.utils;

import cn.hutool.core.util.StrUtil;
import lombok.experimental.Accessors;
import org.slf4j.Logger;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@Accessors(chain = true, fluent = true)
public class CookieBuilder {
    private static final Logger log = org.slf4j.LoggerFactory.getLogger(CookieBuilder.class);
    private Charset charset = StandardCharsets.UTF_8;
    private int maxAge = -1;
    private String path = "/";
    private boolean httpOnly;
    private String name;
    private String value;
    private String domain;
    private final HttpServletRequest request;
    private final HttpServletResponse response;

    public CookieBuilder(HttpServletRequest request, HttpServletResponse response) {
        this.request = request;
        this.response = response;
    }

    /**
     * 构建cookie，会对cookie值用UTF-8做URL编码，避免中文乱码
     */
    public void build() {
        if (response == null) {
            log.error("response为null，无法写入cookie");
            return;
        }
        Cookie cookie = new Cookie(name, URLEncoder.encode(value, charset));
        if (StrUtil.isNotBlank(domain)) {
            cookie.setDomain(domain);
        } else if (request != null) {
            String serverName = request.getServerName();
            serverName = StrUtil.subAfter(serverName, ".", false);
            cookie.setDomain("." + serverName);
        }
        cookie.setHttpOnly(httpOnly);
        cookie.setMaxAge(maxAge);
        cookie.setPath(path);
//        log.debug("生成cookie，编码方式:{}，【{}={}，domain:{};maxAge={};path={};httpOnly={}】",
//                charset.name(), name, value, domain, maxAge, path, httpOnly);
        response.addCookie(cookie);
    }

    /**
     * 利用UTF-8对cookie值解码，避免中文乱码问题
     *
     * @param cookieValue cookie原始值
     * @return 解码后的值
     */
    public String decode(String cookieValue) {
        return URLDecoder.decode(cookieValue, charset);
    }

    public Charset charset() {
        return this.charset;
    }

    public int maxAge() {
        return this.maxAge;
    }

    public String path() {
        return this.path;
    }

    public boolean httpOnly() {
        return this.httpOnly;
    }

    public String name() {
        return this.name;
    }

    public String value() {
        return this.value;
    }

    public String domain() {
        return this.domain;
    }

    public HttpServletRequest request() {
        return this.request;
    }

    public HttpServletResponse response() {
        return this.response;
    }

    public CookieBuilder charset(Charset charset) {
        this.charset = charset;
        return this;
    }

    public CookieBuilder maxAge(int maxAge) {
        this.maxAge = maxAge;
        return this;
    }

    public CookieBuilder path(String path) {
        this.path = path;
        return this;
    }

    public CookieBuilder httpOnly(boolean httpOnly) {
        this.httpOnly = httpOnly;
        return this;
    }

    public CookieBuilder name(String name) {
        this.name = name;
        return this;
    }

    public CookieBuilder value(String value) {
        this.value = value;
        return this;
    }

    public CookieBuilder domain(String domain) {
        this.domain = domain;
        return this;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof CookieBuilder)) return false;
        final CookieBuilder other = (CookieBuilder) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$charset = this.charset();
        final Object other$charset = other.charset();
        if (this$charset == null ? other$charset != null : !this$charset.equals(other$charset)) return false;
        if (this.maxAge() != other.maxAge()) return false;
        final Object this$path = this.path();
        final Object other$path = other.path();
        if (this$path == null ? other$path != null : !this$path.equals(other$path)) return false;
        if (this.httpOnly() != other.httpOnly()) return false;
        final Object this$name = this.name();
        final Object other$name = other.name();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final Object this$value = this.value();
        final Object other$value = other.value();
        if (this$value == null ? other$value != null : !this$value.equals(other$value)) return false;
        final Object this$domain = this.domain();
        final Object other$domain = other.domain();
        if (this$domain == null ? other$domain != null : !this$domain.equals(other$domain)) return false;
        final Object this$request = this.request();
        final Object other$request = other.request();
        if (this$request == null ? other$request != null : !this$request.equals(other$request)) return false;
        final Object this$response = this.response();
        final Object other$response = other.response();
        if (this$response == null ? other$response != null : !this$response.equals(other$response)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof CookieBuilder;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $charset = this.charset();
        result = result * PRIME + ($charset == null ? 43 : $charset.hashCode());
        result = result * PRIME + this.maxAge();
        final Object $path = this.path();
        result = result * PRIME + ($path == null ? 43 : $path.hashCode());
        result = result * PRIME + (this.httpOnly() ? 79 : 97);
        final Object $name = this.name();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final Object $value = this.value();
        result = result * PRIME + ($value == null ? 43 : $value.hashCode());
        final Object $domain = this.domain();
        result = result * PRIME + ($domain == null ? 43 : $domain.hashCode());
        final Object $request = this.request();
        result = result * PRIME + ($request == null ? 43 : $request.hashCode());
        final Object $response = this.response();
        result = result * PRIME + ($response == null ? 43 : $response.hashCode());
        return result;
    }

    public String toString() {
        return "CookieBuilder(charset=" + this.charset() + ", maxAge=" + this.maxAge() + ", path=" + this.path() + ", httpOnly=" + this.httpOnly() + ", name=" + this.name() + ", value=" + this.value() + ", domain=" + this.domain() + ", request=" + this.request() + ", response=" + this.response() + ")";
    }
}
