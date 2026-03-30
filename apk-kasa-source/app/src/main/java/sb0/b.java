package sb0;

import android.content.Context;
import android.os.Environment;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import v6.e;

/* JADX INFO: compiled from: PureFormatStrategy.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements v6.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f88829e = System.getProperty("line.separator");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f88830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SimpleDateFormat f88831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f88832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f88833d;

    /* JADX INFO: renamed from: sb0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PureFormatStrategy.java */
    public static final class C0721b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Date f88834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SimpleDateFormat f88835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f88836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f88837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Context f88838e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        byte[] f88839f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f88840g;

        public b a() {
            if (this.f88834a == null) {
                this.f88834a = new Date();
            }
            if (this.f88835b == null) {
                this.f88835b = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss.SSS", Locale.US);
            }
            if (this.f88836c == null) {
                Context context = this.f88838e;
                String str = (context != null ? context.getApplicationContext().getCacheDir().getAbsolutePath() : Environment.getExternalStorageDirectory().getAbsolutePath()) + File.separatorChar + "logger";
                HandlerThread handlerThread = new HandlerThread("AndroidFileLogger." + str);
                handlerThread.start();
                this.f88836c = new v6.b(new c(handlerThread.getLooper(), str, 512000, this.f88839f, this.f88840g));
            }
            return new b(this);
        }

        public C0721b b(byte[] bArr) {
            this.f88839f = bArr;
            return this;
        }

        public C0721b c(long j11) {
            this.f88840g = j11;
            if (j11 <= 2048000) {
                this.f88840g = 0L;
            } else if (j11 > 409600000) {
                this.f88840g = 409600000L;
            }
            if (j11 < 2048000) {
                this.f88840g = 0L;
            }
            return this;
        }

        public C0721b d(String str) {
            this.f88837d = str;
            return this;
        }

        private C0721b(Context context) {
            this.f88837d = "PRETTY_LOGGER";
            this.f88838e = context;
        }
    }

    private String b(String str) {
        if (ac0.b.d(str) || ac0.b.a(this.f88833d, str)) {
            return this.f88833d;
        }
        return this.f88833d + "-" + str;
    }

    public static C0721b c(Context context) {
        return new C0721b(context);
    }

    @Override // v6.c
    public void a(int i11, String str, @NonNull String str2) {
        String strB = b(str);
        this.f88830a.setTime(System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f88831b.format(this.f88830a));
        sb2.append(SSLClient.COMMA);
        sb2.append(strB);
        String str3 = f88829e;
        if (str2.contains(str3)) {
            str2 = str2.replaceAll(str3, "<br>");
        }
        sb2.append(SSLClient.COMMA);
        sb2.append(str2);
        sb2.append(str3);
        this.f88832c.a(i11, strB, sb2.toString());
    }

    private b(C0721b c0721b) {
        this.f88830a = c0721b.f88834a;
        this.f88831b = c0721b.f88835b;
        this.f88832c = c0721b.f88836c;
        this.f88833d = c0721b.f88837d;
    }
}
