package wk0;

import java.util.logging.Level;
import org.slf4j.Logger;
import org.slf4j.Marker;
import pl.brightinventions.slf4android.LogLevel;

/* JADX INFO: compiled from: AndroidLoggerAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
class a implements Logger {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Level f92200b = LogLevel.TRACE.getUtilLogLevel();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Level f92201c = LogLevel.DEBUG.getUtilLogLevel();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Level f92202d = LogLevel.INFO.getUtilLogLevel();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Level f92203e = LogLevel.WARNING.getUtilLogLevel();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Level f92204f = LogLevel.ERROR.getUtilLogLevel();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final java.util.logging.Logger f92205a;

    public a(java.util.logging.Logger logger) {
        this.f92205a = logger;
    }

    private boolean a(Level level) {
        return this.f92205a.isLoggable(level);
    }

    private void b(Level level, String str) {
        this.f92205a.log(level, str);
    }

    private void c(Level level, String str, Object obj) {
        this.f92205a.log(level, str, obj);
    }

    private void d(Level level, String str, Object obj, Object obj2) {
        this.f92205a.log(level, str, new Object[]{obj, obj2});
    }

    private void e(Level level, String str, Object[] objArr) {
        this.f92205a.log(level, str, objArr);
    }

    private void f(Level level, Marker marker, String str) {
        c(level, str, marker);
    }

    private void g(Level level, Marker marker, String str, Object obj) {
        d(level, str, marker, obj);
    }

    private void h(Level level, Marker marker, String str, Object obj, Object obj2) {
        e(level, str, new Object[]{marker, obj, obj2});
    }

    private void i(Level level, Marker marker, String str, Throwable th2) {
        e(level, str, new Object[]{marker, th2});
    }

    @Override // org.slf4j.Logger
    public void debug(String str) {
        b(f92201c, str);
    }

    @Override // org.slf4j.Logger
    public void error(String str) {
        b(f92204f, str);
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.f92205a.getName();
    }

    @Override // org.slf4j.Logger
    public void info(String str) {
        b(f92202d, str);
    }

    @Override // org.slf4j.Logger
    public boolean isDebugEnabled(Marker marker) {
        return isDebugEnabled();
    }

    @Override // org.slf4j.Logger
    public boolean isErrorEnabled(Marker marker) {
        return isErrorEnabled();
    }

    @Override // org.slf4j.Logger
    public boolean isInfoEnabled(Marker marker) {
        return isInfoEnabled();
    }

    @Override // org.slf4j.Logger
    public boolean isTraceEnabled(Marker marker) {
        return isTraceEnabled();
    }

    @Override // org.slf4j.Logger
    public boolean isWarnEnabled(Marker marker) {
        return isWarnEnabled();
    }

    @Override // org.slf4j.Logger
    public void trace(String str) {
        b(f92200b, str);
    }

    @Override // org.slf4j.Logger
    public void warn(String str) {
        b(f92203e, str);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object obj) {
        c(f92201c, str, obj);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object obj) {
        c(f92204f, str, obj);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object obj) {
        c(f92202d, str, obj);
    }

    @Override // org.slf4j.Logger
    public boolean isDebugEnabled() {
        return a(f92201c);
    }

    @Override // org.slf4j.Logger
    public boolean isErrorEnabled() {
        return a(f92204f);
    }

    @Override // org.slf4j.Logger
    public boolean isInfoEnabled() {
        return a(f92202d);
    }

    @Override // org.slf4j.Logger
    public boolean isTraceEnabled() {
        return a(f92200b);
    }

    @Override // org.slf4j.Logger
    public boolean isWarnEnabled() {
        return a(f92203e);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object obj) {
        c(f92200b, str, obj);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object obj) {
        c(f92203e, str, obj);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object obj, Object obj2) {
        d(f92201c, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object obj, Object obj2) {
        d(f92204f, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object obj, Object obj2) {
        d(f92202d, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object obj, Object obj2) {
        d(f92200b, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object... objArr) {
        e(f92203e, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object... objArr) {
        e(f92201c, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object... objArr) {
        e(f92204f, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object... objArr) {
        e(f92202d, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object... objArr) {
        e(f92200b, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object obj, Object obj2) {
        d(f92203e, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Throwable th2) {
        c(f92201c, str, th2);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Throwable th2) {
        c(f92204f, str, th2);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Throwable th2) {
        c(f92202d, str, th2);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Throwable th2) {
        c(f92200b, str, th2);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Throwable th2) {
        c(f92203e, str, th2);
    }

    @Override // org.slf4j.Logger
    public void debug(Marker marker, String str) {
        f(f92201c, marker, str);
    }

    @Override // org.slf4j.Logger
    public void error(Marker marker, String str) {
        f(f92204f, marker, str);
    }

    @Override // org.slf4j.Logger
    public void info(Marker marker, String str) {
        f(f92202d, marker, str);
    }

    @Override // org.slf4j.Logger
    public void trace(Marker marker, String str) {
        f(f92200b, marker, str);
    }

    @Override // org.slf4j.Logger
    public void warn(Marker marker, String str) {
        f(f92203e, marker, str);
    }

    @Override // org.slf4j.Logger
    public void debug(Marker marker, String str, Object obj) {
        g(f92201c, marker, str, obj);
    }

    @Override // org.slf4j.Logger
    public void error(Marker marker, String str, Object obj) {
        g(f92204f, marker, str, obj);
    }

    @Override // org.slf4j.Logger
    public void info(Marker marker, String str, Object obj) {
        g(f92202d, marker, str, obj);
    }

    @Override // org.slf4j.Logger
    public void trace(Marker marker, String str, Object obj) {
        g(f92200b, marker, str, obj);
    }

    @Override // org.slf4j.Logger
    public void warn(Marker marker, String str, Object obj) {
        g(f92203e, marker, str, obj);
    }

    @Override // org.slf4j.Logger
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        h(f92201c, marker, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void error(Marker marker, String str, Object obj, Object obj2) {
        h(f92204f, marker, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void info(Marker marker, String str, Object obj, Object obj2) {
        h(f92202d, marker, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        h(f92200b, marker, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        h(f92203e, marker, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void debug(Marker marker, String str, Object... objArr) {
        g(f92201c, marker, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void error(Marker marker, String str, Object... objArr) {
        g(f92204f, marker, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void info(Marker marker, String str, Object... objArr) {
        g(f92202d, marker, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void trace(Marker marker, String str, Object... objArr) {
        g(f92200b, marker, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void warn(Marker marker, String str, Object... objArr) {
        g(f92203e, marker, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void debug(Marker marker, String str, Throwable th2) {
        i(f92201c, marker, str, th2);
    }

    @Override // org.slf4j.Logger
    public void error(Marker marker, String str, Throwable th2) {
        i(f92204f, marker, str, th2);
    }

    @Override // org.slf4j.Logger
    public void info(Marker marker, String str, Throwable th2) {
        i(f92202d, marker, str, th2);
    }

    @Override // org.slf4j.Logger
    public void trace(Marker marker, String str, Throwable th2) {
        i(f92200b, marker, str, th2);
    }

    @Override // org.slf4j.Logger
    public void warn(Marker marker, String str, Throwable th2) {
        i(f92203e, marker, str, th2);
    }
}
