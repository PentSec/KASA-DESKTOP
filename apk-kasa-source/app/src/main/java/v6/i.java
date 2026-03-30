package v6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: PrettyFormatStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f91232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f91233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f91234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final e f91235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final String f91236e;

    /* JADX INFO: compiled from: PrettyFormatStrategy.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f91237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f91238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f91239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        e f91240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        String f91241e;

        @NonNull
        public i a() {
            if (this.f91240d == null) {
                this.f91240d = new f();
            }
            return new i(this);
        }

        private b() {
            this.f91237a = 2;
            this.f91238b = 0;
            this.f91239c = true;
            this.f91241e = "PRETTY_LOGGER";
        }
    }

    @Nullable
    private String b(@Nullable String str) {
        if (k.d(str) || k.b(this.f91236e, str)) {
            return this.f91236e;
        }
        return this.f91236e + "-" + str;
    }

    private String c(@NonNull String str) {
        k.a(str);
        return str.substring(str.lastIndexOf(".") + 1);
    }

    private int d(@NonNull StackTraceElement[] stackTraceElementArr) {
        k.a(stackTraceElementArr);
        for (int i11 = 5; i11 < stackTraceElementArr.length; i11++) {
            String className = stackTraceElementArr[i11].getClassName();
            if (!className.equals(h.class.getName()) && !className.equals(g.class.getName())) {
                return i11 - 1;
            }
        }
        return -1;
    }

    private void e(int i11, @Nullable String str) {
        f(i11, str, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
    }

    private void f(int i11, @Nullable String str, @NonNull String str2) {
        k.a(str2);
        this.f91235d.a(i11, str, str2);
    }

    private void g(int i11, @Nullable String str, @NonNull String str2) {
        k.a(str2);
        for (String str3 : str2.split(System.getProperty("line.separator"))) {
            f(i11, str, "│ " + str3);
        }
    }

    private void h(int i11, @Nullable String str) {
        f(i11, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
    }

    private void i(int i11, @Nullable String str, int i12) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (this.f91234c) {
            f(i11, str, "│ Thread: " + Thread.currentThread().getName());
            h(i11, str);
        }
        int iD = d(stackTrace) + this.f91233b;
        if (i12 + iD > stackTrace.length) {
            i12 = (stackTrace.length - iD) - 1;
        }
        String str2 = "";
        while (i12 > 0) {
            int i13 = i12 + iD;
            if (i13 < stackTrace.length) {
                str2 = str2 + "   ";
                f(i11, str, "│ " + str2 + c(stackTrace[i13].getClassName()) + "." + stackTrace[i13].getMethodName() + SSLClient.WHITE_SPACE + " (" + stackTrace[i13].getFileName() + SSLClient.COLON + stackTrace[i13].getLineNumber() + ")");
            }
            i12--;
        }
    }

    private void j(int i11, @Nullable String str) {
        f(i11, str, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
    }

    @NonNull
    public static b k() {
        return new b();
    }

    @Override // v6.c
    public void a(int i11, @Nullable String str, @NonNull String str2) {
        k.a(str2);
        String strB = b(str);
        j(i11, strB);
        i(i11, strB, this.f91232a);
        byte[] bytes = str2.getBytes();
        int length = bytes.length;
        if (length <= 4000) {
            if (this.f91232a > 0) {
                h(i11, strB);
            }
            g(i11, strB, str2);
            e(i11, strB);
            return;
        }
        if (this.f91232a > 0) {
            h(i11, strB);
        }
        for (int i12 = 0; i12 < length; i12 += 4000) {
            g(i11, strB, new String(bytes, i12, Math.min(length - i12, 4000)));
        }
        e(i11, strB);
    }

    private i(@NonNull b bVar) {
        k.a(bVar);
        this.f91232a = bVar.f91237a;
        this.f91233b = bVar.f91238b;
        this.f91234c = bVar.f91239c;
        this.f91235d = bVar.f91240d;
        this.f91236e = bVar.f91241e;
    }
}
