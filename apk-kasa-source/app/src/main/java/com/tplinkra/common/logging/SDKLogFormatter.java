package com.tplinkra.common.logging;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.config.Configuration;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import java.util.logging.LogRecord;
import java.util.logging.SimpleFormatter;

/* JADX INFO: loaded from: classes7.dex */
public class SDKLogFormatter extends SimpleFormatter {
    private String a() {
        String defaultLogFormat = Configuration.getConfig() != null ? Configuration.getConfig().getLogging().getDefaultLogFormat() : null;
        return defaultLogFormat == null ? "[%4$s] %1$tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS.%1$tL (%2$s) %5$s%6$s%n" : defaultLogFormat;
    }

    @Override // java.util.logging.SimpleFormatter, java.util.logging.Formatter
    public synchronized String format(LogRecord logRecord) {
        String loggerName;
        if (!(logRecord instanceof SDKLogRecord)) {
            return super.format(logRecord);
        }
        Date date = new Date(logRecord.getMillis());
        if (logRecord.getSourceClassName() != null) {
            loggerName = logRecord.getSourceClassName();
            if (logRecord.getSourceMethodName() != null) {
                loggerName = loggerName + SSLClient.WHITE_SPACE + logRecord.getSourceMethodName();
            }
        } else {
            loggerName = logRecord.getLoggerName();
        }
        String message = logRecord.getMessage() != null ? formatMessage(logRecord) : null;
        SDKLogRecord sDKLogRecord = (SDKLogRecord) logRecord;
        if (sDKLogRecord.getRequestId() != null && message != null) {
            message = "[" + sDKLogRecord.getRequestId() + "] " + message;
        }
        String string = "";
        if (logRecord.getThrown() != null) {
            Throwable thrown = logRecord.getThrown();
            if (message != null) {
                message = String.format("%s%s", message, System.lineSeparator());
            } else if (thrown instanceof IOTRuntimeException) {
                IOTRuntimeException iOTRuntimeException = (IOTRuntimeException) thrown;
                message = String.format("%d %s%s", iOTRuntimeException.getErrorCode(), iOTRuntimeException.getMessage(), System.lineSeparator());
            } else {
                message = String.format("%s: %s%s", thrown.getClass().getSimpleName(), thrown.getMessage(), System.lineSeparator());
            }
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.println();
            logRecord.getThrown().printStackTrace(printWriter);
            printWriter.close();
            StringBuilder sb2 = new StringBuilder();
            for (String str : stringWriter.toString().split(System.lineSeparator())) {
                if (str != null && str.trim().length() != 0) {
                    if (sDKLogRecord.getRequestId() != null) {
                        str = "[" + sDKLogRecord.getRequestId() + "] " + str;
                    }
                    String str2 = String.format(a(), date, loggerName, logRecord.getLoggerName(), logRecord.getLevel().getName(), str, "");
                    if (!str2.equals(message)) {
                        sb2.append(str2);
                    }
                }
            }
            string = sb2.toString();
        }
        return String.format(a(), date, loggerName, logRecord.getLoggerName(), logRecord.getLevel().getName(), message, string);
    }
}
