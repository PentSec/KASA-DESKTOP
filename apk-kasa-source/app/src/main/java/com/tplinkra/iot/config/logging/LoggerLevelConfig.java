package com.tplinkra.iot.config.logging;

import com.tplinkra.iot.config.util.ConfigUtils;
import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class LoggerLevelConfig extends LoggingBase {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f72827c = ".level";

    @Element(name = "Level", required = true)
    private String level;

    @Element(name = "LoggerName", required = true)
    private String loggerName;

    private String a() {
        return ConfigUtils.a(LoggingBase.f72829b.get(this.level), this.level);
    }

    public String b() {
        return getLoggerName().concat(f72827c).concat(" = ").concat(a()).concat(LoggingBase.f72828a);
    }

    public String getLevel() {
        return this.level;
    }

    public String getLoggerName() {
        return this.loggerName;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    public void setLoggerName(String str) {
        this.loggerName = str;
    }
}
