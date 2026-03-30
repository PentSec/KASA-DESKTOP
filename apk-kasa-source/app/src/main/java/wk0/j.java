package wk0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Handler;
import java.util.logging.LogManager;
import java.util.logging.Logger;
import pl.brightinventions.slf4android.LogLevel;

/* JADX INFO: compiled from: LoggerConfiguration.java */
/* JADX INFO: loaded from: classes8.dex */
public class j implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f92212d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static j f92213e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<l> f92214a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<pl.brightinventions.slf4android.a> f92215b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f92216c = new e(this);

    private static void b() {
        c();
        j();
        f92213e.i(LogLevel.TRACE);
    }

    private static void c() {
        j jVar = new j();
        f92213e = jVar;
        jVar.e("%newline", new c(System.getProperty("line.separator") != null ? System.getProperty("line.separator") : "\n"));
        f92213e.e("%message", new o());
        f92213e.e("%thread", new q());
        f92213e.e("%name", new k());
        f92213e.e("%level", new f());
        f92213e.e("%date", new d());
    }

    static synchronized void d() {
        if (!f92212d) {
            f92212d = true;
            b();
        }
    }

    private static Logger f(String str) {
        Logger logger = LogManager.getLogManager().getLogger(str);
        Iterator it = Arrays.asList(logger.getHandlers()).iterator();
        while (it.hasNext()) {
            logger.removeHandler((Handler) it.next());
        }
        return logger;
    }

    private static Logger g() {
        return f("");
    }

    private static void j() {
        g().addHandler(new i(f92213e.f92216c.a("%message")));
    }

    @Override // wk0.m
    public Iterable<l> a() {
        return this.f92214a;
    }

    public void e(String str, n nVar) {
        this.f92214a.add(0, new l(str, nVar));
    }

    public j h(String str, LogLevel logLevel) {
        LogManager.getLogManager().getLogger(str).setLevel(logLevel.getUtilLogLevel());
        return this;
    }

    public j i(LogLevel logLevel) {
        return h("", logLevel);
    }
}
