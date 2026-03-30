package org.json;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: JSONObject.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static final Object NULL = new C0663b();
    private Map map;

    public b() {
        this.map = new HashMap();
    }

    public static String doubleToString(double d11) {
        if (Double.isInfinite(d11) || Double.isNaN(d11)) {
            return "null";
        }
        String string = Double.toString(d11);
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(".") ? string.substring(0, string.length() - 1) : string;
    }

    public static String[] getNames(b bVar) {
        int length = bVar.length();
        if (length == 0) {
            return null;
        }
        Iterator itKeys = bVar.keys();
        String[] strArr = new String[length];
        int i11 = 0;
        while (itKeys.hasNext()) {
            strArr[i11] = (String) itKeys.next();
            i11++;
        }
        return strArr;
    }

    public static String numberToString(Number number) throws JSONException {
        if (number == null) {
            throw new JSONException("Null pointer");
        }
        testValidity(number);
        String string = number.toString();
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(".") ? string.substring(0, string.length() - 1) : string;
    }

    private void populateMap(Object obj) {
        Class<?> cls = obj.getClass();
        for (Method method : cls.getClassLoader() != null ? cls.getMethods() : cls.getDeclaredMethods()) {
            try {
                if (Modifier.isPublic(method.getModifiers())) {
                    String name = method.getName();
                    String strSubstring = "";
                    if (name.startsWith("get")) {
                        if (!name.equals("getClass") && !name.equals("getDeclaringClass")) {
                            strSubstring = name.substring(3);
                        }
                    } else if (name.startsWith("is")) {
                        strSubstring = name.substring(2);
                    }
                    if (strSubstring.length() > 0 && Character.isUpperCase(strSubstring.charAt(0)) && method.getParameterTypes().length == 0) {
                        if (strSubstring.length() == 1) {
                            strSubstring = strSubstring.toLowerCase();
                        } else if (!Character.isUpperCase(strSubstring.charAt(1))) {
                            strSubstring = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1);
                        }
                        Object objInvoke = method.invoke(obj, null);
                        if (objInvoke != null) {
                            this.map.put(strSubstring, wrap(objInvoke));
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String quote(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.b.quote(java.lang.String):java.lang.String");
    }

    public static Object stringToValue(String str) {
        if (str.equals("")) {
            return str;
        }
        if (str.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (str.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        if (str.equalsIgnoreCase("null")) {
            return NULL;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '.' && cCharAt != '-' && cCharAt != '+') {
            return str;
        }
        if (cCharAt == '0' && str.length() > 2 && (str.charAt(1) == 'x' || str.charAt(1) == 'X')) {
            try {
                return new Integer(Integer.parseInt(str.substring(2), 16));
            } catch (Exception unused) {
            }
        }
        try {
            if (str.indexOf(46) <= -1 && str.indexOf(101) <= -1 && str.indexOf(69) <= -1) {
                Long l11 = new Long(str);
                return l11.longValue() == ((long) l11.intValue()) ? new Integer(l11.intValue()) : l11;
            }
            return Double.valueOf(str);
        } catch (Exception unused2) {
            return str;
        }
    }

    public static void testValidity(Object obj) throws JSONException {
        if (obj != null) {
            if (obj instanceof Double) {
                Double d11 = (Double) obj;
                if (d11.isInfinite() || d11.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
                return;
            }
            if (obj instanceof Float) {
                Float f11 = (Float) obj;
                if (f11.isInfinite() || f11.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    public static String valueToString(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof c)) {
            return obj instanceof Number ? numberToString((Number) obj) : ((obj instanceof Boolean) || (obj instanceof b) || (obj instanceof org.json.a)) ? obj.toString() : obj instanceof Map ? new b((Map) obj).toString() : obj instanceof Collection ? new org.json.a((Collection) obj).toString() : obj.getClass().isArray() ? new org.json.a(obj).toString() : quote(obj.toString());
        }
        try {
            String jSONString = ((c) obj).toJSONString();
            if (jSONString instanceof String) {
                return jSONString;
            }
            throw new JSONException("Bad value from toJSONString: " + ((Object) jSONString));
        } catch (Exception e11) {
            throw new JSONException(e11);
        }
    }

    public static Object wrap(Object obj) {
        try {
            if (obj == null) {
                return NULL;
            }
            if (!(obj instanceof b) && !(obj instanceof org.json.a) && !NULL.equals(obj) && !(obj instanceof c) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Short) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Boolean) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof String)) {
                if (obj instanceof Collection) {
                    return new org.json.a((Collection) obj);
                }
                if (obj.getClass().isArray()) {
                    return new org.json.a(obj);
                }
                if (obj instanceof Map) {
                    return new b((Map) obj);
                }
                Package r02 = obj.getClass().getPackage();
                String name = r02 != null ? r02.getName() : "";
                if (!name.startsWith("java.") && !name.startsWith("javax.") && obj.getClass().getClassLoader() != null) {
                    return new b(obj);
                }
                return obj.toString();
            }
            return obj;
        } catch (Exception unused) {
            return null;
        }
    }

    public b accumulate(String str, Object obj) throws JSONException {
        testValidity(obj);
        Object objOpt = opt(str);
        if (objOpt == null) {
            if (obj instanceof org.json.a) {
                obj = new org.json.a().r(obj);
            }
            put(str, obj);
        } else if (objOpt instanceof org.json.a) {
            ((org.json.a) objOpt).r(obj);
        } else {
            put(str, new org.json.a().r(objOpt).r(obj));
        }
        return this;
    }

    public b append(String str, Object obj) throws JSONException {
        testValidity(obj);
        Object objOpt = opt(str);
        if (objOpt == null) {
            put(str, new org.json.a().r(obj));
        } else {
            if (!(objOpt instanceof org.json.a)) {
                throw new JSONException("JSONObject[" + str + "] is not a JSONArray.");
            }
            put(str, ((org.json.a) objOpt).r(obj));
        }
        return this;
    }

    public Object get(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        Object objOpt = opt(str);
        if (objOpt != null) {
            return objOpt;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] not found.");
    }

    public boolean getBoolean(String str) throws JSONException {
        Object obj = get(str);
        if (obj.equals(Boolean.FALSE)) {
            return false;
        }
        boolean z11 = obj instanceof String;
        if (z11 && ((String) obj).equalsIgnoreCase("false")) {
            return false;
        }
        if (obj.equals(Boolean.TRUE)) {
            return true;
        }
        if (z11 && ((String) obj).equalsIgnoreCase("true")) {
            return true;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] is not a Boolean.");
    }

    public double getDouble(String str) throws JSONException {
        Object obj = get(str);
        try {
            return obj instanceof Number ? ((Number) obj).doubleValue() : Double.parseDouble((String) obj);
        } catch (Exception unused) {
            throw new JSONException("JSONObject[" + quote(str) + "] is not a number.");
        }
    }

    public int getInt(String str) throws JSONException {
        Object obj = get(str);
        try {
            return obj instanceof Number ? ((Number) obj).intValue() : Integer.parseInt((String) obj);
        } catch (Exception unused) {
            throw new JSONException("JSONObject[" + quote(str) + "] is not an int.");
        }
    }

    public org.json.a getJSONArray(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof org.json.a) {
            return (org.json.a) obj;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] is not a JSONArray.");
    }

    public b getJSONObject(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof b) {
            return (b) obj;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] is not a JSONObject.");
    }

    public long getLong(String str) throws JSONException {
        Object obj = get(str);
        try {
            return obj instanceof Number ? ((Number) obj).longValue() : Long.parseLong((String) obj);
        } catch (Exception unused) {
            throw new JSONException("JSONObject[" + quote(str) + "] is not a long.");
        }
    }

    public String getString(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] not a string.");
    }

    public boolean has(String str) {
        return this.map.containsKey(str);
    }

    public b increment(String str) throws JSONException {
        Object objOpt = opt(str);
        if (objOpt == null) {
            put(str, 1);
        } else if (objOpt instanceof Integer) {
            put(str, ((Integer) objOpt).intValue() + 1);
        } else if (objOpt instanceof Long) {
            put(str, ((Long) objOpt).longValue() + 1);
        } else if (objOpt instanceof Double) {
            put(str, ((Double) objOpt).doubleValue() + 1.0d);
        } else {
            if (!(objOpt instanceof Float)) {
                throw new JSONException("Unable to increment [" + quote(str) + "].");
            }
            put(str, ((Float) objOpt).floatValue() + 1.0f);
        }
        return this;
    }

    public boolean isNull(String str) {
        return NULL.equals(opt(str));
    }

    public Iterator keys() {
        return this.map.keySet().iterator();
    }

    public int length() {
        return this.map.size();
    }

    public org.json.a names() {
        org.json.a aVar = new org.json.a();
        Iterator itKeys = keys();
        while (itKeys.hasNext()) {
            aVar.r(itKeys.next());
        }
        if (aVar.g() == 0) {
            return null;
        }
        return aVar;
    }

    public Object opt(String str) {
        if (str == null) {
            return null;
        }
        return this.map.get(str);
    }

    public boolean optBoolean(String str) {
        return optBoolean(str, false);
    }

    public double optDouble(String str) {
        return optDouble(str, Double.NaN);
    }

    public int optInt(String str) {
        return optInt(str, 0);
    }

    public org.json.a optJSONArray(String str) {
        Object objOpt = opt(str);
        if (objOpt instanceof org.json.a) {
            return (org.json.a) objOpt;
        }
        return null;
    }

    public b optJSONObject(String str) {
        Object objOpt = opt(str);
        if (objOpt instanceof b) {
            return (b) objOpt;
        }
        return null;
    }

    public long optLong(String str) {
        return optLong(str, 0L);
    }

    public String optString(String str) {
        return optString(str, "");
    }

    public b put(String str, boolean z11) throws JSONException {
        put(str, z11 ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    public b putOnce(String str, Object obj) throws JSONException {
        if (str != null && obj != null) {
            if (opt(str) != null) {
                throw new JSONException("Duplicate key \"" + str + SSLClient.DOUBLE_QUOTATION);
            }
            put(str, obj);
        }
        return this;
    }

    public b putOpt(String str, Object obj) throws JSONException {
        if (str != null && obj != null) {
            put(str, obj);
        }
        return this;
    }

    public Object remove(String str) {
        return this.map.remove(str);
    }

    public org.json.a toJSONArray(org.json.a aVar) throws JSONException {
        if (aVar == null || aVar.g() == 0) {
            return null;
        }
        org.json.a aVar2 = new org.json.a();
        for (int i11 = 0; i11 < aVar.g(); i11++) {
            aVar2.r(opt(aVar.e(i11)));
        }
        return aVar2;
    }

    public String toString() {
        try {
            Iterator itKeys = keys();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (itKeys.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(StringUtil.COMMA);
                }
                Object next = itKeys.next();
                stringBuffer.append(quote(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(valueToString(this.map.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public Writer write(Writer writer) throws JSONException {
        try {
            Iterator itKeys = keys();
            writer.write(123);
            boolean z11 = false;
            while (itKeys.hasNext()) {
                if (z11) {
                    writer.write(44);
                }
                Object next = itKeys.next();
                writer.write(quote(next.toString()));
                writer.write(58);
                Object obj = this.map.get(next);
                if (obj instanceof b) {
                    ((b) obj).write(writer);
                } else if (obj instanceof org.json.a) {
                    ((org.json.a) obj).u(writer);
                } else {
                    writer.write(valueToString(obj));
                }
                z11 = true;
            }
            writer.write(BR.listener);
            return writer;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public boolean optBoolean(String str, boolean z11) {
        try {
            return getBoolean(str);
        } catch (Exception unused) {
            return z11;
        }
    }

    public double optDouble(String str, double d11) {
        try {
            return getDouble(str);
        } catch (Exception unused) {
            return d11;
        }
    }

    public int optInt(String str, int i11) {
        try {
            return getInt(str);
        } catch (Exception unused) {
            return i11;
        }
    }

    public long optLong(String str, long j11) {
        try {
            return getLong(str);
        } catch (Exception unused) {
            return j11;
        }
    }

    public String optString(String str, String str2) {
        Object objOpt = opt(str);
        return NULL.equals(objOpt) ? str2 : objOpt.toString();
    }

    public b put(String str, Collection collection) throws JSONException {
        put(str, new org.json.a(collection));
        return this;
    }

    public b(b bVar, String[] strArr) {
        this();
        for (String str : strArr) {
            try {
                putOnce(str, bVar.opt(str));
            } catch (Exception unused) {
            }
        }
    }

    public b put(String str, double d11) throws JSONException {
        put(str, new Double(d11));
        return this;
    }

    public b put(String str, int i11) throws JSONException {
        put(str, new Integer(i11));
        return this;
    }

    public b put(String str, long j11) throws JSONException {
        put(str, new Long(j11));
        return this;
    }

    public b(d dVar) throws JSONException {
        this();
        if (dVar.f() != '{') {
            throw dVar.i("A JSONObject text must begin with '{'");
        }
        while (true) {
            char cF = dVar.f();
            if (cF == 0) {
                throw dVar.i("A JSONObject text must end with '}'");
            }
            if (cF == '}') {
                return;
            }
            dVar.a();
            String string = dVar.h().toString();
            char cF2 = dVar.f();
            if (cF2 == '=') {
                if (dVar.d() != '>') {
                    dVar.a();
                }
            } else if (cF2 != ':') {
                throw dVar.i("Expected a ':' after a key");
            }
            putOnce(string, dVar.h());
            char cF3 = dVar.f();
            if (cF3 != ',' && cF3 != ';') {
                if (cF3 != '}') {
                    throw dVar.i("Expected a ',' or '}'");
                }
                return;
            } else if (dVar.f() == '}') {
                return;
            } else {
                dVar.a();
            }
        }
    }

    public static String[] getNames(Object obj) {
        Field[] fields;
        int length;
        if (obj == null || (length = (fields = obj.getClass().getFields()).length) == 0) {
            return null;
        }
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            strArr[i11] = fields[i11].getName();
        }
        return strArr;
    }

    public b put(String str, Map map) throws JSONException {
        put(str, new b(map));
        return this;
    }

    public b put(String str, Object obj) throws JSONException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        if (obj != null) {
            testValidity(obj);
            this.map.put(str, obj);
        } else {
            remove(str);
        }
        return this;
    }

    public String toString(int i11) throws JSONException {
        return toString(i11, 0);
    }

    String toString(int i11, int i12) throws JSONException {
        int i13;
        int length = length();
        if (length == 0) {
            return "{}";
        }
        Iterator itKeys = keys();
        int i14 = i12 + i11;
        StringBuffer stringBuffer = new StringBuffer("{");
        if (length == 1) {
            Object next = itKeys.next();
            stringBuffer.append(quote(next.toString()));
            stringBuffer.append(": ");
            stringBuffer.append(valueToString(this.map.get(next), i11, i12));
        } else {
            while (true) {
                i13 = 0;
                if (!itKeys.hasNext()) {
                    break;
                }
                Object next2 = itKeys.next();
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(",\n");
                } else {
                    stringBuffer.append('\n');
                }
                while (i13 < i14) {
                    stringBuffer.append(' ');
                    i13++;
                }
                stringBuffer.append(quote(next2.toString()));
                stringBuffer.append(": ");
                stringBuffer.append(valueToString(this.map.get(next2), i11, i14));
            }
            if (stringBuffer.length() > 1) {
                stringBuffer.append('\n');
                while (i13 < i12) {
                    stringBuffer.append(' ');
                    i13++;
                }
            }
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    static String valueToString(Object obj, int i11, int i12) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        try {
            if (obj instanceof c) {
                String jSONString = ((c) obj).toJSONString();
                if (jSONString instanceof String) {
                    return jSONString;
                }
            }
        } catch (Exception unused) {
        }
        if (obj instanceof Number) {
            return numberToString((Number) obj);
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (obj instanceof b) {
            return ((b) obj).toString(i11, i12);
        }
        if (obj instanceof org.json.a) {
            return ((org.json.a) obj).t(i11, i12);
        }
        if (obj instanceof Map) {
            return new b((Map) obj).toString(i11, i12);
        }
        if (obj instanceof Collection) {
            return new org.json.a((Collection) obj).t(i11, i12);
        }
        if (obj.getClass().isArray()) {
            return new org.json.a(obj).t(i11, i12);
        }
        return quote(obj.toString());
    }

    public b(Map map) {
        this.map = new HashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    this.map.put(entry.getKey(), wrap(value));
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.json.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JSONObject.java */
    private static final class C0663b {
        private C0663b() {
        }

        public boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public String toString() {
            return "null";
        }

        protected final Object clone() {
            return this;
        }
    }

    public b(Object obj) {
        this();
        populateMap(obj);
    }

    public b(Object obj, String[] strArr) {
        this();
        Class<?> cls = obj.getClass();
        for (String str : strArr) {
            try {
                putOpt(str, cls.getField(str).get(obj));
            } catch (Exception unused) {
            }
        }
    }

    public b(String str) throws JSONException {
        this(new d(str));
    }

    public b(String str, Locale locale) throws JSONException {
        this();
        ResourceBundle bundle = ResourceBundle.getBundle(str, locale, Thread.currentThread().getContextClassLoader());
        Enumeration<String> keys = bundle.getKeys();
        while (keys.hasMoreElements()) {
            String strNextElement = keys.nextElement();
            if (strNextElement instanceof String) {
                String str2 = strNextElement;
                String[] strArrSplit = str2.split("\\.");
                int length = strArrSplit.length - 1;
                b bVar = this;
                for (int i11 = 0; i11 < length; i11++) {
                    String str3 = strArrSplit[i11];
                    b bVarOptJSONObject = bVar.optJSONObject(str3);
                    if (bVarOptJSONObject == null) {
                        bVarOptJSONObject = new b();
                        bVar.put(str3, bVarOptJSONObject);
                    }
                    bVar = bVarOptJSONObject;
                }
                bVar.put(strArrSplit[length], bundle.getString(str2));
            }
        }
    }
}
