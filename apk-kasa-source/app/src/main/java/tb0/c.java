package tb0;

import android.content.Context;
import android.os.HandlerThread;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.Constants;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.db.android.model.Device;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TinyDiskFormatStrategy.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements v6.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f90042g = System.getProperty("line.separator");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<String, Pair<Boolean, String>> f90043h = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f90044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Date f90045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SimpleDateFormat f90046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v6.e f90047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f90048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f90049f;

    /* JADX INFO: compiled from: TinyDiskFormatStrategy.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Date f90050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SimpleDateFormat f90051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v6.e f90052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f90053d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Context f90054e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f90055f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Map<String, Pair<Boolean, String>> f90056g;

        public c a() {
            if (this.f90050a == null) {
                this.f90050a = new Date();
            }
            if (this.f90051b == null) {
                this.f90051b = new SimpleDateFormat("yyyy-MM-dd HH:mm:sss", Locale.US);
            }
            if (this.f90052c == null) {
                HandlerThread handlerThread = new HandlerThread("AndroidTinyFileLogger");
                handlerThread.start();
                this.f90052c = new v6.b(new h(this.f90054e, handlerThread.getLooper()));
            }
            return new c(this, this.f90056g);
        }

        public b b(Map<String, Pair<Boolean, String>> map) {
            this.f90056g.clear();
            this.f90056g.putAll(map);
            return this;
        }

        public b c(boolean z11) {
            this.f90055f = z11;
            return this;
        }

        public b d(v6.e eVar) {
            this.f90052c = eVar;
            return this;
        }

        private b(Context context) {
            this.f90053d = "Tiny";
            this.f90055f = true;
            this.f90056g = new HashMap();
            this.f90054e = context;
        }
    }

    public c(b bVar, Map<String, Pair<Boolean, String>> map) {
        this.f90045b = bVar.f90050a;
        this.f90046c = bVar.f90051b;
        this.f90047d = bVar.f90052c;
        this.f90048e = bVar.f90053d;
        this.f90049f = bVar.f90055f;
        Map<String, Pair<Boolean, String>> map2 = f90043h;
        Boolean bool = Boolean.FALSE;
        map2.put("password", new Pair<>(bool, "******"));
        Boolean bool2 = Boolean.TRUE;
        map2.put("phone", new Pair<>(bool2, null));
        map2.put("local_phone_number", new Pair<>(bool2, null));
        map2.put(Constants.MessagePayloadKeys.FROM, new Pair<>(bool2, null));
        map2.put("to", new Pair<>(bool2, null));
        map2.put("email", new Pair<>(bool2, null));
        map2.put("ssid", new Pair<>(bool2, null));
        map2.put(Device.USERNAME, new Pair<>(bool2, null));
        map2.put("cloudUserName", new Pair<>(bool2, null));
        map2.put("cloudPassword", new Pair<>(bool, "******"));
        map2.put("token", new Pair<>(bool2, null));
        map2.put("Authorization", new Pair<>(bool2, null));
        map2.put("grayFieldValue", new Pair<>(bool2, null));
        map2.putAll(map);
        this.f90044a = Pattern.compile(tb0.b.a("|", new CharSequence[]{String.format("\"(%s)\"+(: {0,1})+\"([^\"]*)\"", tb0.a.a("|", map2.keySet())), tb0.b.a("+", new CharSequence[]{String.format("(%s)", tb0.a.a("|", map2.keySet())), "(=|: {0,1})+([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)"})}));
    }

    private String b(@NonNull String str) {
        Matcher matcher = this.f90044a.matcher(str);
        while (matcher.find()) {
            str = matcher.group(1) != null ? c(matcher.group(0), matcher.group(1), matcher.group(3), str) : c(matcher.group(0), matcher.group(4), matcher.group(6), str);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String c(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            java.util.Map<java.lang.String, android.util.Pair<java.lang.Boolean, java.lang.String>> r0 = tb0.c.f90043h
            boolean r1 = r0.containsKey(r4)
            if (r1 == 0) goto L55
            java.lang.Object r1 = r0.get(r4)
            if (r1 == 0) goto L55
            java.lang.Object r1 = r0.get(r4)
            android.util.Pair r1 = (android.util.Pair) r1
            java.util.Objects.requireNonNull(r1)
            java.lang.Object r1 = r1.first
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            java.lang.Object r4 = r0.get(r4)
            android.util.Pair r4 = (android.util.Pair) r4
            java.util.Objects.requireNonNull(r4)
            java.lang.Object r4 = r4.second
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3f
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 != 0) goto L50
            java.lang.String r4 = ac0.a.h(r5)
            java.lang.String r4 = r3.replace(r5, r4)
            goto L51
        L3f:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L50
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L50
            java.lang.String r4 = r3.replace(r5, r4)
            goto L51
        L50:
            r4 = r3
        L51:
            java.lang.String r6 = r6.replace(r3, r4)
        L55:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tb0.c.c(java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public static b d(Context context) {
        return new b(context);
    }

    @Override // v6.c
    public void a(int i11, String str, @NonNull String str2) {
        if (!this.f90049f || (str != null && str.equals(this.f90048e))) {
            this.f90045b.setTime(System.currentTimeMillis());
            this.f90047d.a(i11, str, this.f90046c.format(this.f90045b) + SSLClient.COMMA + str + SSLClient.COMMA + b(str2) + f90042g);
        }
    }
}
