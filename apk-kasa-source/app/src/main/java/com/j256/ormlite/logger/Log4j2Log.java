package com.j256.ormlite.logger;

import com.j256.ormlite.logger.Log;
import org.apache.logging.log4j.LogManager;

/* JADX INFO: loaded from: classes2.dex */
public class Log4j2Log implements Log {
    private final org.apache.logging.log4j.Logger logger;

    /* JADX INFO: renamed from: com.j256.ormlite.logger.Log4j2Log$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$j256$ormlite$logger$Log$Level;

        static {
            int[] iArr = new int[Log.Level.values().length];
            $SwitchMap$com$j256$ormlite$logger$Log$Level = iArr;
            try {
                iArr[Log.Level.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$j256$ormlite$logger$Log$Level[Log.Level.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$j256$ormlite$logger$Log$Level[Log.Level.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$j256$ormlite$logger$Log$Level[Log.Level.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$j256$ormlite$logger$Log$Level[Log.Level.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$j256$ormlite$logger$Log$Level[Log.Level.FATAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public Log4j2Log(String str) {
        this.logger = LogManager.getLogger(str);
    }

    @Override // com.j256.ormlite.logger.Log
    public boolean isLevelEnabled(Log.Level level) {
        switch (AnonymousClass1.$SwitchMap$com$j256$ormlite$logger$Log$Level[level.ordinal()]) {
            case 1:
                return this.logger.isTraceEnabled();
            case 2:
                return this.logger.isDebugEnabled();
            case 3:
                return this.logger.isInfoEnabled();
            case 4:
                return this.logger.isWarnEnabled();
            case 5:
                return this.logger.isErrorEnabled();
            case 6:
                return this.logger.isFatalEnabled();
            default:
                return this.logger.isInfoEnabled();
        }
    }

    @Override // com.j256.ormlite.logger.Log
    public void log(Log.Level level, String str) {
        switch (AnonymousClass1.$SwitchMap$com$j256$ormlite$logger$Log$Level[level.ordinal()]) {
            case 1:
                this.logger.trace(str);
                break;
            case 2:
                this.logger.debug(str);
                break;
            case 3:
                this.logger.info(str);
                break;
            case 4:
                this.logger.warn(str);
                break;
            case 5:
                this.logger.error(str);
                break;
            case 6:
                this.logger.fatal(str);
                break;
            default:
                this.logger.info(str);
                break;
        }
    }

    @Override // com.j256.ormlite.logger.Log
    public void log(Log.Level level, String str, Throwable th2) {
        switch (AnonymousClass1.$SwitchMap$com$j256$ormlite$logger$Log$Level[level.ordinal()]) {
            case 1:
                this.logger.trace(str, th2);
                break;
            case 2:
                this.logger.debug(str, th2);
                break;
            case 3:
                this.logger.info(str, th2);
                break;
            case 4:
                this.logger.warn(str, th2);
                break;
            case 5:
                this.logger.error(str, th2);
                break;
            case 6:
                this.logger.fatal(str, th2);
                break;
            default:
                this.logger.info(str, th2);
                break;
        }
    }
}
