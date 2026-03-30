package com.tplinkra.iot.config.logging;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.config.util.ConfigUtils;
import java.lang.reflect.Field;
import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class LoggingHandlerConfig extends LoggingBase {

    @Element(name = "Append", required = false)
    private Boolean append;

    @Element(name = "Formatter", required = false)
    private String formatter;

    @Element(name = "Name", required = true)
    private String name;

    @Element(name = "Pattern", required = false)
    private String pattern;

    @Element(name = "LogLevel", required = false)
    private String level = "all";

    @Element(name = "Limit", required = false)
    private Integer limit = 10485760;

    @Element(name = "Count", required = false)
    private Integer count = 10;

    private void a(StringBuilder sb2, Field field) {
        if (ConfigUtils.c(field, this) == null) {
            return;
        }
        sb2.append(getName());
        sb2.append(".");
        sb2.append(field.getName());
        sb2.append(" = ");
        sb2.append(String.valueOf(ConfigUtils.c(field, this)));
        sb2.append(LoggingBase.f72828a);
    }

    private String b() {
        return ConfigUtils.a(LoggingBase.f72829b.get(this.level), this.level);
    }

    public String c() {
        StringBuilder sb2 = new StringBuilder();
        for (Field field : getClass().getDeclaredFields()) {
            if (field.getName().equals(FirebaseAnalytics.Param.LEVEL)) {
                sb2.append(getName());
                sb2.append(".");
                sb2.append(field.getName());
                sb2.append(" = ");
                sb2.append(b());
                sb2.append(LoggingBase.f72828a);
            } else if (field.getName().equals("formatter")) {
                sb2.append(getName());
                sb2.append(".");
                sb2.append("formatter");
                sb2.append(" = ");
                sb2.append(getFormatter());
                sb2.append(LoggingBase.f72828a);
            } else {
                a(sb2, field);
            }
        }
        return sb2.toString();
    }

    public Boolean getAppend() {
        return this.append;
    }

    public Integer getCount() {
        return this.count;
    }

    public String getFormatter() {
        String str = this.formatter;
        return str == null ? "java.util.logging.SimpleFormatter" : str;
    }

    public String getLevel() {
        return this.level;
    }

    public Integer getLimit() {
        return this.limit;
    }

    public String getName() {
        return this.name;
    }

    public String getPattern() {
        return this.pattern;
    }

    public void setAppend(Boolean bool) {
        this.append = bool;
    }

    public void setCount(Integer num) {
        this.count = num;
    }

    public void setFormatter(String str) {
        this.formatter = str;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    public void setLimit(Integer num) {
        this.limit = num;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPattern(String str) {
        this.pattern = str;
    }
}
