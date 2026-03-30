package com.tplinkra.common.logging;

import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.logging.Filter;
import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes7.dex */
public class SDKStreamHandler extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f72431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OutputStream f72432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f72433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Writer f72434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Writer f72435e;

    public SDKStreamHandler() {
        a();
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000b, B:10:0x000f, B:16:0x0033, B:18:0x0037, B:22:0x0053, B:23:0x0057, B:25:0x005b, B:29:0x0077, B:28:0x0074, B:21:0x0050, B:15:0x0030), top: B:36:0x0003, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void b() throws java.lang.SecurityException {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 3
            r1 = 0
            boolean r2 = r4.f72433c     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r2 != 0) goto L33
            java.io.Writer r2 = r4.f72434d     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r2 == 0) goto L33
            java.io.Writer r2 = r4.f72435e     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r2 == 0) goto L33
            java.io.Writer r2 = r4.f72434d     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.util.logging.Formatter r3 = r4.getFormatter()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.String r3 = r3.getHead(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r2.write(r3)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.io.Writer r2 = r4.f72435e     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.util.logging.Formatter r3 = r4.getFormatter()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.String r3 = r3.getHead(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r2.write(r3)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r2 = 1
            r4.f72433c = r2     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            goto L33
        L2d:
            r0 = move-exception
            goto L7d
        L2f:
            r2 = move-exception
            r4.reportError(r1, r2, r0)     // Catch: java.lang.Throwable -> L2d
        L33:
            java.io.Writer r2 = r4.f72434d     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L57
            java.io.Writer r2 = r4.f72434d     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L4f
            java.util.logging.Formatter r3 = r4.getFormatter()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L4f
            java.lang.String r3 = r3.getTail(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L4f
            r2.write(r3)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L4f
            java.io.Writer r2 = r4.f72434d     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L4f
            r2.flush()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L4f
            java.io.Writer r2 = r4.f72434d     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L4f
            r2.close()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L4f
            goto L53
        L4f:
            r2 = move-exception
            r4.reportError(r1, r2, r0)     // Catch: java.lang.Throwable -> L2d
        L53:
            r4.f72434d = r1     // Catch: java.lang.Throwable -> L2d
            r4.f72431a = r1     // Catch: java.lang.Throwable -> L2d
        L57:
            java.io.Writer r2 = r4.f72435e     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L7b
            java.io.Writer r2 = r4.f72435e     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L73
            java.util.logging.Formatter r3 = r4.getFormatter()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L73
            java.lang.String r3 = r3.getTail(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L73
            r2.write(r3)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L73
            java.io.Writer r2 = r4.f72435e     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L73
            r2.flush()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L73
            java.io.Writer r2 = r4.f72435e     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L73
            r2.close()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L73
            goto L77
        L73:
            r2 = move-exception
            r4.reportError(r1, r2, r0)     // Catch: java.lang.Throwable -> L2d
        L77:
            r4.f72435e = r1     // Catch: java.lang.Throwable -> L2d
            r4.f72432b = r1     // Catch: java.lang.Throwable -> L2d
        L7b:
            monitor-exit(r4)
            return
        L7d:
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.common.logging.SDKStreamHandler.b():void");
    }

    protected void a() {
        String name = getClass().getName();
        setLevel(e(name + ".level", Level.INFO));
        setFilter(c(name + ".filter", null));
        setFormatter(d(name + ".formatter", new SDKLogFormatter()));
        try {
            try {
                setEncoding(g(name + ".encoding", null));
            } catch (Exception unused) {
                setEncoding(null);
            }
        } catch (Exception unused2) {
        }
    }

    Filter c(String str, Filter filter) {
        String strF = f(str);
        if (strF != null) {
            try {
                return (Filter) ClassLoader.getSystemClassLoader().loadClass(strF).newInstance();
            } catch (Exception unused) {
            }
        }
        return filter;
    }

    @Override // java.util.logging.Handler
    public synchronized void close() throws SecurityException {
        b();
    }

    Formatter d(String str, Formatter formatter) {
        String strF = f(str);
        if (strF != null) {
            try {
                return (Formatter) ClassLoader.getSystemClassLoader().loadClass(strF).newInstance();
            } catch (Exception unused) {
            }
        }
        return formatter;
    }

    Level e(String str, Level level) {
        Level level2;
        String strF = f(str);
        return (strF == null || (level2 = Level.parse(strF.trim())) == null) ? level : level2;
    }

    public String f(String str) {
        return LogManager.getLogManager().getProperty(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0015 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.logging.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void flush() {
        /*
            r3 = this;
            monitor-enter(r3)
            java.io.Writer r0 = r3.f72434d     // Catch: java.lang.Throwable -> L21
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L11
            java.io.Writer r0 = r3.f72434d     // Catch: java.lang.Exception -> Ld java.lang.Throwable -> L21
            r0.flush()     // Catch: java.lang.Exception -> Ld java.lang.Throwable -> L21
            goto L11
        Ld:
            r0 = move-exception
            r3.reportError(r2, r0, r1)     // Catch: java.lang.Throwable -> L21
        L11:
            java.io.Writer r0 = r3.f72435e     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L1f
            java.io.Writer r0 = r3.f72435e     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L21
            r0.flush()     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L21
            goto L1f
        L1b:
            r0 = move-exception
            r3.reportError(r2, r0, r1)     // Catch: java.lang.Throwable -> L21
        L1f:
            monitor-exit(r3)
            return
        L21:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.common.logging.SDKStreamHandler.flush():void");
    }

    String g(String str, String str2) {
        String strF = f(str);
        return strF == null ? str2 : strF.trim();
    }

    protected void h() {
        b();
        j();
        i();
    }

    protected synchronized void i() throws SecurityException {
        this.f72432b = System.err;
        this.f72433c = false;
        String encoding = getEncoding();
        if (encoding == null) {
            this.f72435e = new OutputStreamWriter(this.f72432b);
        } else {
            try {
                this.f72435e = new OutputStreamWriter(this.f72432b, encoding);
            } catch (UnsupportedEncodingException e11) {
                throw new Error("Unexpected exception " + e11);
            }
        }
    }

    @Override // java.util.logging.Handler
    public boolean isLoggable(LogRecord logRecord) {
        if (this.f72434d == null || this.f72435e == null || logRecord == null) {
            return false;
        }
        return super.isLoggable(logRecord);
    }

    protected synchronized void j() throws SecurityException {
        this.f72431a = System.out;
        this.f72433c = false;
        String encoding = getEncoding();
        if (encoding == null) {
            this.f72434d = new OutputStreamWriter(this.f72431a);
        } else {
            try {
                this.f72434d = new OutputStreamWriter(this.f72431a, encoding);
            } catch (UnsupportedEncodingException e11) {
                throw new Error("Unexpected exception " + e11);
            }
        }
    }

    @Override // java.util.logging.Handler
    public synchronized void publish(LogRecord logRecord) {
        if (isLoggable(logRecord)) {
            try {
                String str = getFormatter().format(logRecord);
                try {
                    if (!this.f72433c) {
                        this.f72434d.write(getFormatter().getHead(this));
                        this.f72435e.write(getFormatter().getHead(this));
                        this.f72433c = true;
                    }
                    if (logRecord.getLevel().intValue() > Level.INFO.intValue()) {
                        this.f72435e.write(str);
                    } else {
                        this.f72434d.write(str);
                    }
                } catch (Exception e11) {
                    reportError(null, e11, 1);
                }
            } catch (Exception e12) {
                reportError(null, e12, 5);
            }
        }
    }

    @Override // java.util.logging.Handler
    public synchronized void setEncoding(String str) throws SecurityException, UnsupportedEncodingException {
        super.setEncoding(str);
        if (this.f72431a == null && this.f72432b == null) {
            return;
        }
        flush();
        if (str == null) {
            this.f72434d = new OutputStreamWriter(this.f72431a);
            this.f72435e = new OutputStreamWriter(this.f72432b);
        } else {
            this.f72434d = new OutputStreamWriter(this.f72431a, str);
            this.f72435e = new OutputStreamWriter(this.f72432b, str);
        }
    }
}
