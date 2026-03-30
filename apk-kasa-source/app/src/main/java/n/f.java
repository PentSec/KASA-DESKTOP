package n;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.airbnb.lottie.j f83031a = new e();

    public static void a(String str) {
        f83031a.debug(str);
    }

    public static void b(String str, Throwable th2) {
        f83031a.error(str, th2);
    }

    public static void c(String str) {
        f83031a.a(str);
    }

    public static void d(String str, Throwable th2) {
        f83031a.b(str, th2);
    }
}
