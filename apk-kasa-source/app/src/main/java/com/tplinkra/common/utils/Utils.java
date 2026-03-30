package com.tplinkra.common.utils;

import com.google.gson.e;
import com.google.gson.j;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.exceptions.AssertionException;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.logging.SDKLogger;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.commons.lang.f;
import org.apache.commons.lang.time.a;

/* JADX INFO: loaded from: classes7.dex */
public class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f72528a = SDKLogger.w(Utils.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f72529b = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f72530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static DateFormat f72531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static DateFormat f72532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f72533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static DocumentBuilderFactory f72534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f72535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static NumberFormat f72536i;

    static {
        char[] charArray = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        f72530c = charArray;
        f72531d = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        f72532e = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        f72533f = charArray.length / 16;
        f72534g = DocumentBuilderFactory.newInstance();
        f72535h = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        f72536i = new DecimalFormat("#0.00");
    }

    public static String A(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        return th2.getClass().getCanonicalName() + ": " + th2.getMessage();
    }

    public static String A0(Object obj) {
        return JsonUtils.p(obj);
    }

    public static <T> T B(j jVar, Class<T> cls) {
        return (T) JsonUtils.b(jVar, cls);
    }

    public static String B0(Object obj) {
        return JsonUtils.s(obj);
    }

    public static <T> T C(String str, Class<T> cls) {
        return (T) JsonUtils.c(str, cls);
    }

    public static String C0(Class<?> cls, Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(SimpleComparison.LESS_THAN_OPERATION);
        sb2.append(cls.getSimpleName());
        sb2.append("> |");
        boolean z11 = true;
        for (Object obj : objArr) {
            if (z11) {
                sb2.append(SSLClient.WHITE_SPACE);
                sb2.append(obj);
                sb2.append(SSLClient.COLON);
            } else {
                sb2.append(SSLClient.WHITE_SPACE);
                sb2.append(obj);
                sb2.append(" |");
            }
            z11 = !z11;
        }
        return sb2.toString();
    }

    public static <T> T D(String str, Type type) {
        return (T) JsonUtils.d(str, type);
    }

    public static <T> List<T> E(e eVar) {
        return JsonUtils.e(eVar);
    }

    private static String F() {
        String upperCase = UUID.randomUUID().toString().toUpperCase();
        StringBuilder sb2 = new StringBuilder(upperCase.length());
        for (int i11 = 0; i11 < upperCase.length(); i11++) {
            char cCharAt = upperCase.charAt(i11);
            if (Character.isDigit(cCharAt)) {
                sb2.append(f72530c[(t0(f72533f) * 16) + (cCharAt - '0')]);
            } else if (e0(cCharAt)) {
                sb2.append(f72530c[(t0(f72533f) * 16) + 10 + (cCharAt - 'A')]);
            }
        }
        return sb2.toString();
    }

    public static String G() {
        return F();
    }

    public static String H(String str) {
        return String.format("%s.%s", str, G());
    }

    public static double I(Double d11, double d12) {
        return d11 == null ? d12 : d11.doubleValue();
    }

    public static int J(Integer num, int i11) {
        return num == null ? i11 : num.intValue();
    }

    public static int K(String str, int i11) {
        return h0(str) ? i11 : Integer.valueOf(str).intValue();
    }

    public static long L(Long l11, long j11) {
        return l11 == null ? j11 : l11.longValue();
    }

    public static String M(String str, String str2) {
        return h0(str) ? str2 : str;
    }

    public static Date N(Date date, Date date2) {
        return date == null ? date2 : date;
    }

    public static boolean O(Boolean bool, boolean z11) {
        return bool == null ? z11 : bool.booleanValue();
    }

    public static boolean P(String str, boolean z11) {
        return h0(str) ? z11 : Boolean.valueOf(str).booleanValue();
    }

    public static String Q(String str) {
        String strV0 = v0(str);
        if (h0(strV0)) {
            return null;
        }
        return w0(c0(strV0));
    }

    public static Boolean R(j jVar, String str) {
        if (jVar != null && jVar.v(str)) {
            return Boolean.valueOf(jVar.s(str).a());
        }
        return null;
    }

    public static Date S(j jVar, String str) {
        if (jVar != null && jVar.v(str)) {
            try {
                return q0(jVar.s(str).j());
            } catch (ParseException e11) {
                f72528a.n(e11.getMessage(), e11);
            }
        }
        return null;
    }

    public static Double T(j jVar, String str) {
        if (jVar != null && jVar.v(str)) {
            return Double.valueOf(jVar.s(str).b());
        }
        return null;
    }

    public static Integer U(j jVar, String str) {
        if (jVar != null && jVar.v(str)) {
            return Integer.valueOf(jVar.s(str).c());
        }
        return null;
    }

    public static Long V(j jVar, String str) {
        if (jVar != null && jVar.v(str)) {
            return Long.valueOf(jVar.s(str).h());
        }
        return null;
    }

    public static String W(j jVar, String str) {
        if (jVar != null && jVar.v(str)) {
            return jVar.s(str).j();
        }
        return null;
    }

    public static String X(String str) {
        if (TextUtils.a(str)) {
            return "";
        }
        String[] strArrSplit = str.split(SSLClient.WHITE_SPACE);
        return (strArrSplit == null || strArrSplit.length <= 0) ? str : strArrSplit[0];
    }

    public static String Y(String str) {
        MessageDigest messageDigestZ;
        if (h0(str) || (messageDigestZ = Z("MD5")) == null) {
            return null;
        }
        return new String(Hex.c(messageDigestZ.digest(str.getBytes())));
    }

    private static MessageDigest Z(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e11) {
            f72528a.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static boolean a(String... strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (!h0(str)) {
                return false;
            }
        }
        return true;
    }

    public static String a0(Map<String, String[]> map, String str) {
        String[] strArr;
        if (map == null || h0(str) || (strArr = map.get(str)) == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    public static boolean b(Long l11, Long l12) {
        return Objects.equals(l11, l12);
    }

    public static String b0(String str) {
        MessageDigest messageDigestZ;
        if (h0(str) || (messageDigestZ = Z("SHA-1")) == null) {
            return null;
        }
        return new String(Hex.c(messageDigestZ.digest(str.getBytes())));
    }

    public static boolean c(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    public static String c0(String str) {
        MessageDigest messageDigestZ;
        if (h0(str) || (messageDigestZ = Z("SHA-256")) == null) {
            return null;
        }
        return new String(Hex.c(messageDigestZ.digest(str.getBytes())));
    }

    public static void d(Boolean bool, Boolean bool2, String str) {
        k(v(bool, bool2), str + ": " + bool + ", " + bool2);
    }

    public static String d0(String str) {
        MessageDigest messageDigestZ;
        if (h0(str) || (messageDigestZ = Z("SHA-512")) == null) {
            return null;
        }
        return new String(Hex.c(messageDigestZ.digest(str.getBytes())));
    }

    public static void e(Integer num, Integer num2, String str) {
        k(w(num, num2), str + ": " + num + ", " + num2);
    }

    public static boolean e0(int i11) {
        return f.h(1.7f) ? Character.isAlphabetic(i11) : Character.isLetter(i11) || Character.getType(i11) == 10;
    }

    public static void f(Long l11, Long l12, String str) {
        k(x(l11, l12), str + ": " + l11 + ", " + l12);
    }

    public static boolean f0(String... strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (h0(str)) {
                return true;
            }
        }
        return false;
    }

    public static void g(Object obj, Object obj2, String str) {
        k(y(obj, obj2), str + ": " + obj + ", " + obj2);
    }

    public static boolean g0(e eVar) {
        return eVar == null || eVar.size() == 0;
    }

    public static Date getCurrentDateWithTruncatedSeconds() {
        return a.d(new Date(), 13);
    }

    public static String getDefaultConfigDir() {
        String property = System.getProperty("sdk.config.dir");
        if (!h0(property)) {
            return property;
        }
        return System.getProperty("user.dir") + "/config";
    }

    public static String getUserDir() {
        return System.getProperty("user.dir");
    }

    public static void h(String str, String str2, String str3) {
        k(z(str, str2), str3 + ": " + str + ", " + str2);
    }

    public static boolean h0(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static void i(Collection<?> collection, Collection<?> collection2, String str) {
        k(y(collection, collection2), str + ": " + collection + ", " + collection2);
    }

    public static boolean i0(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    public static void j(String str, String str2, int i11) {
        if (!h0(str2) && str2.trim().length() > i11) {
            throw new AssertionException(String.format("%s must less than %d characters long", str, Integer.valueOf(i11)));
        }
    }

    public static boolean j0(Map map) {
        return map == null || map.size() == 0;
    }

    public static void k(boolean z11, String str) {
        if (!z11) {
            throw new RuntimeException(str);
        }
    }

    public static boolean k0(String str) {
        return !h0(str);
    }

    public static String l(String str) {
        if (h0(str)) {
            return null;
        }
        Charset charset = xg0.a.f92751f;
        return new String(t(str.getBytes(charset)), charset);
    }

    public static boolean l0(Collection collection) {
        return !i0(collection);
    }

    public static String m(String str) {
        if (h0(str)) {
            return null;
        }
        Charset charset = xg0.a.f92751f;
        return new String(u(str.getBytes(charset)), charset);
    }

    public static boolean m0(Object obj) {
        return obj != null;
    }

    public static boolean n(Integer num, Integer num2, Integer num3) {
        return num.intValue() >= num2.intValue() && num.intValue() <= num3.intValue();
    }

    public static boolean n0(Object obj) {
        return obj == null;
    }

    public static String o(String str) {
        return p(str, ':');
    }

    private static int o0(int i11) {
        return f.h(1.7f) ? ThreadLocalRandom.current().nextInt(i11) : new Random().nextInt(i11);
    }

    public static String p(String str, char c11) {
        if (h0(str)) {
            return null;
        }
        String strX0 = x0(str);
        if (h0(strX0)) {
            return null;
        }
        return strX0.replaceAll("(.{2})", "$1" + c11).substring(0, 17);
    }

    public static j p0(Map<String, String[]> map) {
        j jVar = new j();
        for (Map.Entry<String, String[]> entry : map.entrySet()) {
            String key = entry.getKey();
            String[] value = entry.getValue();
            if (value != null && value.length == 1) {
                jVar.r(key, value[0]);
            } else if (value.length > 1) {
                e eVar = new e();
                for (String str : value) {
                    eVar.q(str);
                }
                jVar.o(key, eVar);
            }
        }
        return jVar;
    }

    public static String q(String str) {
        if (h0(str)) {
            return str;
        }
        String strReplaceAll = str.replace(SSLClient.COLON, "").replace("-", "").replaceAll("(.{2})", "$0:");
        if (strReplaceAll.endsWith(SSLClient.COLON)) {
            strReplaceAll = strReplaceAll.substring(0, strReplaceAll.length() - 1);
        }
        return strReplaceAll.toUpperCase().trim();
    }

    public static Date q0(String str) throws ParseException {
        return f72532e.parse(str);
    }

    public static int r(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i11 = 0;
        while (true) {
            if (i11 >= strArrSplit.length && i11 >= strArrSplit2.length) {
                return 0;
            }
            if (i11 >= strArrSplit.length || i11 >= strArrSplit2.length) {
                if (i11 < strArrSplit.length) {
                    if (Integer.parseInt(strArrSplit[i11]) != 0) {
                        return 1;
                    }
                } else if (i11 < strArrSplit2.length && Integer.parseInt(strArrSplit2[i11]) != 0) {
                    return -1;
                }
            } else {
                if (Integer.parseInt(strArrSplit[i11]) < Integer.parseInt(strArrSplit2[i11])) {
                    return -1;
                }
                if (Integer.parseInt(strArrSplit[i11]) > Integer.parseInt(strArrSplit2[i11])) {
                    return 1;
                }
            }
            i11++;
        }
    }

    public static e r0(String str) {
        return JsonUtils.h(str);
    }

    public static int s(Date date, Date date2) {
        if (date == null) {
            return 1;
        }
        if (date2 == null || date.before(date2)) {
            return -1;
        }
        return date.after(date2) ? 1 : 0;
    }

    public static j s0(String str) {
        return JsonUtils.i(str);
    }

    public static byte[] t(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return yg0.a.n(bArr);
    }

    public static int t0(int i11) {
        return u0(0, i11);
    }

    public static byte[] u(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return yg0.a.o(bArr);
    }

    public static int u0(int i11, int i12) {
        return o0(i12 - i11) + i11;
    }

    public static boolean v(Boolean bool, Boolean bool2) {
        if (bool == null && bool2 == null) {
            return true;
        }
        if (bool == null || bool2 == null) {
            return false;
        }
        return bool.equals(bool2);
    }

    public static String v0(String str) {
        if (h0(str)) {
            return null;
        }
        return str.trim().toLowerCase();
    }

    public static boolean w(Integer num, Integer num2) {
        if (num == null && num2 == null) {
            return true;
        }
        if (num == null || num2 == null) {
            return false;
        }
        return num.equals(num2);
    }

    public static String w0(String str) {
        return h0(str) ? str : str.replaceAll("[:\\-]", "").toUpperCase();
    }

    public static boolean x(Long l11, Long l12) {
        if (l11 == null && l12 == null) {
            return true;
        }
        if (l11 == null || l12 == null) {
            return false;
        }
        return l11.equals(l12);
    }

    public static String x0(String str) {
        if (h0(str)) {
            return null;
        }
        String strY0 = y0(y0(str, SSLClient.COLON), "-");
        if (h0(strY0)) {
            return null;
        }
        return strY0.toUpperCase();
    }

    public static boolean y(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static String y0(String str, String str2) {
        if (h0(str)) {
            return null;
        }
        return str.replaceAll(str2, "");
    }

    public static boolean z(String str, String str2) {
        if (h0(str) && h0(str2)) {
            return true;
        }
        if (h0(str) || h0(str2)) {
            return false;
        }
        return str.equals(str2);
    }

    public static String z0(String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("\\s+", "");
    }
}
