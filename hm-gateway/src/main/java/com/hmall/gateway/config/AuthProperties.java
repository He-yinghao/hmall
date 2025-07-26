package com.hmall.gateway.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Data
@Component
@ConfigurationProperties(prefix = "hm.auth")
public class AuthProperties {
    private List<String> includePaths;
    private List<String> excludePaths;

    public AuthProperties() {
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof AuthProperties)) return false;
        final AuthProperties other = (AuthProperties) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$includePaths = this.getIncludePaths();
        final Object other$includePaths = other.getIncludePaths();
        if (!Objects.equals(this$includePaths, other$includePaths))
            return false;
        final Object this$excludePaths = this.getExcludePaths();
        final Object other$excludePaths = other.getExcludePaths();
        return Objects.equals(this$excludePaths, other$excludePaths);
    }

    protected boolean canEqual(final Object other) {
        return other instanceof AuthProperties;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $includePaths = this.getIncludePaths();
        result = result * PRIME + ($includePaths == null ? 43 : $includePaths.hashCode());
        final Object $excludePaths = this.getExcludePaths();
        result = result * PRIME + ($excludePaths == null ? 43 : $excludePaths.hashCode());
        return result;
    }

    public String toString() {
        return "AuthProperties(includePaths=" + this.getIncludePaths() + ", excludePaths=" + this.getExcludePaths() + ")";
    }
}
