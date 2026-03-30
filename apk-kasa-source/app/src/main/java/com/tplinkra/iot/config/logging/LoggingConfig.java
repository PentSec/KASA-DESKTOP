package com.tplinkra.iot.config.logging;

import com.tplinkra.iot.config.util.ConfigUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class LoggingConfig extends LoggingBase {

    @Element(name = "EnableComplianceAwareLogging", required = false)
    private Boolean enableComplianceAwareLogging;

    @ElementList(entry = "LoggingHandler", inline = true, name = "LoggingHandler", required = false)
    private List<LoggingHandlerConfig> handlerList;

    @Element(name = "Handlers", required = false)
    private String handlers = "java.util.logging.ConsoleHandler";

    @ElementList(entry = "LoggingFormatter", inline = true, name = "LoggingFormatter", required = false)
    private List<LoggingFormatterConfig> loggingFormatterList;

    @ElementList(entry = "LoggerLevel", inline = true, name = "LoggerLevel", required = false)
    private List<LoggerLevelConfig> loggingLevelList;

    @Element(name = "RootLevel", required = true)
    private String rootLevel;

    private String a() {
        return ConfigUtils.a(LoggingBase.f72829b.get(this.rootLevel), this.rootLevel);
    }

    public String b() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("handlers");
        sb2.append(" = ");
        sb2.append(getHandlers());
        String str = LoggingBase.f72828a;
        sb2.append(str);
        sb2.append(".level");
        sb2.append(" = ");
        sb2.append(a());
        sb2.append(str);
        Iterator<LoggerLevelConfig> it = getLoggingLevelList().iterator();
        while (it.hasNext()) {
            sb2.append(it.next().b());
        }
        Iterator<LoggingFormatterConfig> it2 = getLoggingFormatterList().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next().a());
        }
        Iterator<LoggingHandlerConfig> it3 = getHandlerList().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next().c());
        }
        return sb2.toString();
    }

    public InputStream c() {
        return new ByteArrayInputStream(b().getBytes());
    }

    public String getDefaultLogFormat() {
        List<LoggingFormatterConfig> list = this.loggingFormatterList;
        return (list == null || list.size() == 0) ? "[%4$s] %1$tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS.%1$tL (%2$s) %5$s%6$s%n" : this.loggingFormatterList.get(0).getFormat();
    }

    public Boolean getEnableComplianceAwareLogging() {
        return this.enableComplianceAwareLogging;
    }

    public List<LoggingHandlerConfig> getHandlerList() {
        List<LoggingHandlerConfig> list = this.handlerList;
        return list == null ? new ArrayList() : list;
    }

    public String getHandlers() {
        return this.handlers;
    }

    public List<LoggingFormatterConfig> getLoggingFormatterList() {
        List<LoggingFormatterConfig> list = this.loggingFormatterList;
        return list == null ? new ArrayList() : list;
    }

    public List<LoggerLevelConfig> getLoggingLevelList() {
        List<LoggerLevelConfig> list = this.loggingLevelList;
        return list == null ? new ArrayList() : list;
    }

    public String getRootLevel() {
        return this.rootLevel;
    }

    public void setEnableComplianceAwareLogging(Boolean bool) {
        this.enableComplianceAwareLogging = bool;
    }

    public void setHandlerList(List<LoggingHandlerConfig> list) {
        this.handlerList = list;
    }

    public void setHandlers(String str) {
        this.handlers = str;
    }

    public void setLoggingFormatterList(List<LoggingFormatterConfig> list) {
        this.loggingFormatterList = list;
    }

    public void setLoggingLevelList(List<LoggerLevelConfig> list) {
        this.loggingLevelList = list;
    }

    public void setRootLevel(String str) {
        this.rootLevel = str;
    }
}
