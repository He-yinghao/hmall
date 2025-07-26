package com.hmall.gateway.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.Resource;

import java.time.Duration;
import java.util.Objects;

@Data
@ConfigurationProperties(prefix = "hm.jwt")
public class JwtProperties {
    private Resource location;
    private String password;
    private String alias;
    private Duration tokenTTL = Duration.ofMinutes(10);

    public JwtProperties() {
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof JwtProperties)) return false;
        final JwtProperties other = (JwtProperties) o;
        if (!other.canEqual(this)) return false;
        final Object this$location = this.getLocation();
        final Object other$location = other.getLocation();
        if (!Objects.equals(this$location, other$location)) return false;
        final Object this$password = this.getPassword();
        final Object other$password = other.getPassword();
        if (!Objects.equals(this$password, other$password)) return false;
        final Object this$alias = this.getAlias();
        final Object other$alias = other.getAlias();
        if (!Objects.equals(this$alias, other$alias)) return false;
        final Object this$tokenTTL = this.getTokenTTL();
        final Object other$tokenTTL = other.getTokenTTL();
        return Objects.equals(this$tokenTTL, other$tokenTTL);
    }

    protected boolean canEqual(final Object other) {
        return other instanceof JwtProperties;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $location = this.getLocation();
        result = result * PRIME + ($location == null ? 43 : $location.hashCode());
        final Object $password = this.getPassword();
        result = result * PRIME + ($password == null ? 43 : $password.hashCode());
        final Object $alias = this.getAlias();
        result = result * PRIME + ($alias == null ? 43 : $alias.hashCode());
        final Object $tokenTTL = this.getTokenTTL();
        result = result * PRIME + ($tokenTTL == null ? 43 : $tokenTTL.hashCode());
        return result;
    }

    public String toString() {
        return "JwtProperties(location=" + this.getLocation() + ", password=" + this.getPassword() + ", alias=" + this.getAlias() + ", tokenTTL=" + this.getTokenTTL() + ")";
    }
}
