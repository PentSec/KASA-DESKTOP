package com.mchange.v2.c3p0.impl;

import java.util.Enumeration;
import java.util.Properties;

/* JADX INFO: loaded from: classes3.dex */
public class AuthMaskingProperties extends Properties {
    public AuthMaskingProperties() {
    }

    public static AuthMaskingProperties fromAnyProperties(Properties properties) {
        AuthMaskingProperties authMaskingProperties = new AuthMaskingProperties();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String str = (String) enumerationPropertyNames.nextElement();
            authMaskingProperties.setProperty(str, properties.getProperty(str));
        }
        return authMaskingProperties;
    }

    private String normalToString() {
        return super.toString();
    }

    @Override // java.util.Hashtable
    public String toString() {
        boolean z11 = get("user") != null;
        boolean z12 = get("password") != null;
        if (!z11 && !z12) {
            return normalToString();
        }
        AuthMaskingProperties authMaskingProperties = (AuthMaskingProperties) clone();
        if (z11) {
            authMaskingProperties.put("user", "******");
        }
        if (z12) {
            authMaskingProperties.put("password", "******");
        }
        return authMaskingProperties.normalToString();
    }

    public AuthMaskingProperties(Properties properties) {
        super(properties);
    }
}
