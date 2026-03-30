package com.tplinkra.common.helpers;

import ch0.c;
import com.tplinkra.common.utils.EnvironmentUtils;
import com.tplinkra.common.utils.Utils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.Enumeration;
import java.util.Properties;

/* JADX INFO: loaded from: classes7.dex */
public class ConfigHelper {
    protected Properties properties;

    public ConfigHelper(String str) throws IOException {
        ClassLoader classLoader = ConfigHelper.class.getClassLoader();
        this.properties = new Properties();
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        try {
            this.properties.load(resourceAsStream);
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (Throwable th2) {
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public Properties getProperties() {
        return this.properties;
    }

    public String getProperty(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        return EnvironmentUtils.a(this.properties.getProperty(str));
    }

    public Enumeration list() {
        return this.properties.propertyNames();
    }

    public String getProperty(String str, String str2) {
        if (Utils.h0(str)) {
            return null;
        }
        return EnvironmentUtils.a(this.properties.getProperty(str, str2));
    }

    public ConfigHelper(File file) throws IOException {
        String strR = c.r(file);
        Properties properties = new Properties();
        this.properties = properties;
        properties.load(new StringReader(strR));
    }
}
