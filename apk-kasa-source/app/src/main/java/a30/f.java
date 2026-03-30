package a30;

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.Gson;
import com.tplinkra.db.android.model.Location;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: TimezoneParser.java */
/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f104a;

    /* JADX INFO: compiled from: TimezoneParser.java */
    class a extends com.google.gson.reflect.a<Map<String, List<b>>> {
        a() {
        }
    }

    /* JADX INFO: compiled from: TimezoneParser.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z3.c(Location.TIMEZONE)
        private String f105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z3.c(AppMeasurementSdk.ConditionalUserProperty.NAME)
        private String f106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f108d;

        public String a() {
            return this.f106b;
        }

        public long b() {
            return this.f107c;
        }

        public String c() {
            return this.f108d;
        }

        public String d() {
            return this.f105a;
        }

        public void e(String str) {
            this.f106b = str;
        }

        public void f(long j11) {
            this.f107c = j11;
        }

        public void g(String str) {
            this.f108d = str;
        }

        public void h(String str) {
            this.f105a = str;
        }
    }

    private static String a(String str) {
        if (str == null) {
            return "UTC-00:00";
        }
        TimeZone timeZone = TimeZone.getTimeZone(str);
        int rawOffset = timeZone.getRawOffset() / 3600000;
        int rawOffset2 = timeZone.getRawOffset() - (3600000 * rawOffset);
        if (rawOffset2 != 0) {
            rawOffset2 = Math.abs(rawOffset2) / 60000;
        }
        int iAbs = Math.abs(rawOffset);
        return timeZone.getRawOffset() > 0 ? String.format(Locale.US, "UTC+%02d:%02d", Integer.valueOf(iAbs), Integer.valueOf(rawOffset2)) : String.format(Locale.US, "UTC-%02d:%02d", Integer.valueOf(iAbs), Integer.valueOf(rawOffset2));
    }

    private static long b(String str) {
        if (str != null) {
            return TimeZone.getTimeZone(str).getRawOffset();
        }
        return 0L;
    }

    public static String c(b bVar) {
        long jB = bVar.b() / 3600000;
        long jB2 = bVar.b() - (3600000 * jB);
        if (jB2 != 0) {
            jB2 = Math.abs(jB2) / 60000;
        }
        long jAbs = Math.abs(jB);
        return bVar.b() > 0 ? String.format(Locale.US, "GMT+%02d:%02d", Long.valueOf(jAbs), Long.valueOf(jB2)) : bVar.b() < 0 ? String.format(Locale.US, "GMT-%02d:%02d", Long.valueOf(jAbs), Long.valueOf(jB2)) : "GMT";
    }

    public static b d() {
        TimeZone timeZone = TimeZone.getDefault();
        long rawOffset = timeZone.getRawOffset();
        String[] strArrSplit = timeZone.getID().split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        String id2 = strArrSplit.length == 2 ? strArrSplit[1] : timeZone.getID();
        b bVar = null;
        b bVar2 = null;
        for (b bVar3 : e()) {
            long jB = bVar3.b();
            if (bVar2 == null && rawOffset == jB) {
                bVar2 = bVar3;
            }
            if (TextUtils.equals(timeZone.getID(), bVar3.d()) || bVar3.a().contains(id2)) {
                bVar = bVar3;
                break;
            }
        }
        b bVar4 = new b();
        bVar4.f(0L);
        bVar4.h("UTC");
        bVar4.g("UTC-00:00");
        bVar4.e("(UTC-00:00) Coordinated Universal Time");
        if (bVar == null) {
            bVar = bVar2;
        }
        return bVar != null ? bVar : bVar4;
    }

    public static List<b> e() throws Throwable {
        String strF = f("timezone.json", f104a);
        Type type = new a().getType();
        Gson gson = new Gson();
        ArrayList<b> arrayList = new ArrayList();
        try {
            arrayList.addAll((Collection) ((Map) gson.m(strF, type)).get("timezones"));
            for (b bVar : arrayList) {
                bVar.f(b(bVar.d()));
                bVar.g(a(bVar.d()));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x006b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:108), block:B:42:0x006b */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private static String f(String str, Context context) throws Throwable {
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

    public static void g(Context context) {
        Trace.beginSection("TimezoneParser.setApplicationContext");
        f104a = context;
        Trace.endSection();
    }
}
