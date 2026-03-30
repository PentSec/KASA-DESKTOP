package a30;

import android.content.Context;
import com.google.gson.Gson;
import df0.l;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: DaylightParser.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f94a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Map<String, b>> f95b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f96c;

    /* JADX INFO: compiled from: DaylightParser.java */
    class a extends com.google.gson.reflect.a<Map<String, Map<String, b>>> {
        a() {
        }
    }

    /* JADX INFO: compiled from: DaylightParser.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z3.c("zone_id")
        private String f98a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z3.c("year")
        private Integer f99b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z3.c("dst_saving")
        private int f100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @z3.c("start_time")
        private long f101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @z3.c("end_time")
        private long f102e;

        public long a() {
            return this.f102e;
        }

        public long b() {
            return this.f101d;
        }
    }

    /* JADX INFO: renamed from: a30.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DaylightParser.java */
    private static class C0002c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f103a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    private Map<String, Map<String, b>> b(Context context) throws Throwable {
        try {
            return (Map) new Gson().m(f("daylight_saving.json", context), new a().getType());
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private Map<String, b> c(String str) {
        Map<String, b> map = this.f95b.get(str);
        return map != null ? map : new HashMap();
    }

    public static c d() {
        return C0002c.f103a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t e(String str) throws Exception {
        Map<String, Map<String, b>> mapB;
        Map<String, b> mapC;
        synchronized (this.f96c) {
            if (this.f95b.isEmpty() && (mapB = b(this.f94a)) != null) {
                this.f95b.putAll(mapB);
            }
            mapC = c(str);
        }
        return q.h0(mapC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x006b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:108), block:B:42:0x006b */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    private String f(String str, Context context) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Exception e11;
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader3 = null;
        try {
            try {
                try {
                    str = context.getResources().getAssets().open(str);
                    try {
                        context = new InputStreamReader(str);
                        try {
                            bufferedReader2 = new BufferedReader(context);
                            while (true) {
                                try {
                                    String line = bufferedReader2.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    sb2.append(line);
                                } catch (Exception e12) {
                                    e11 = e12;
                                    e11.printStackTrace();
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (context != 0) {
                                        context.close();
                                    }
                                    if (str != 0) {
                                        str.close();
                                    }
                                }
                            }
                            bufferedReader2.close();
                            context.close();
                            if (str != 0) {
                                str.close();
                            }
                        } catch (Exception e13) {
                            bufferedReader2 = null;
                            e11 = e13;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedReader3 != null) {
                                try {
                                    bufferedReader3.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                    throw th;
                                }
                            }
                            if (context != 0) {
                                context.close();
                            }
                            if (str != 0) {
                                str.close();
                            }
                            throw th;
                        }
                    } catch (Exception e15) {
                        bufferedReader2 = null;
                        e11 = e15;
                        context = 0;
                    } catch (Throwable th3) {
                        th = th3;
                        context = 0;
                    }
                } catch (Exception e16) {
                    context = 0;
                    bufferedReader2 = null;
                    e11 = e16;
                    str = 0;
                } catch (Throwable th4) {
                    th = th4;
                    str = 0;
                    context = 0;
                }
            } catch (IOException e17) {
                e17.printStackTrace();
            }
            return sb2.toString();
        } catch (Throwable th5) {
            th = th5;
            bufferedReader3 = bufferedReader;
        }
    }

    public q<Map<String, b>> g(String str) {
        return q.h0(str).P(new l() { // from class: a30.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f93a.e((String) obj);
            }
        }).R0(jf0.a.c());
    }

    public void h(Context context) {
        this.f94a = context;
    }

    private c() {
        this.f95b = new LinkedHashMap();
        this.f96c = new Object();
    }
}
