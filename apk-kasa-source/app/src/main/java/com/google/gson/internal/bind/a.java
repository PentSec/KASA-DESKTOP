package com.google.gson.internal.bind;

import com.google.gson.e;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.j;
import com.google.gson.l;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonTreeReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends JsonReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Reader f8291e = new C0166a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f8292f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f8293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f8295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f8296d;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonTreeReader.java */
    class C0166a extends Reader {
        C0166a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i11, int i12) throws IOException {
            throw new AssertionError();
        }
    }

    public a(h hVar) {
        super(f8291e);
        this.f8293a = new Object[32];
        this.f8294b = 0;
        this.f8295c = new String[32];
        this.f8296d = new int[32];
        e(hVar);
    }

    private void a(JsonToken jsonToken) throws IOException {
        if (peek() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + peek() + locationString());
    }

    private Object b() {
        return this.f8293a[this.f8294b - 1];
    }

    private Object c() {
        Object[] objArr = this.f8293a;
        int i11 = this.f8294b - 1;
        this.f8294b = i11;
        Object obj = objArr[i11];
        objArr[i11] = null;
        return obj;
    }

    private void e(Object obj) {
        int i11 = this.f8294b;
        Object[] objArr = this.f8293a;
        if (i11 == objArr.length) {
            int i12 = i11 * 2;
            this.f8293a = Arrays.copyOf(objArr, i12);
            this.f8296d = Arrays.copyOf(this.f8296d, i12);
            this.f8295c = (String[]) Arrays.copyOf(this.f8295c, i12);
        }
        Object[] objArr2 = this.f8293a;
        int i13 = this.f8294b;
        this.f8294b = i13 + 1;
        objArr2[i13] = obj;
    }

    private String locationString() {
        return " at path " + getPath();
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginArray() throws IOException {
        a(JsonToken.BEGIN_ARRAY);
        e(((e) b()).iterator());
        this.f8296d[this.f8294b - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginObject() throws IOException {
        a(JsonToken.BEGIN_OBJECT);
        e(((j) b()).entrySet().iterator());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f8293a = new Object[]{f8292f};
        this.f8294b = 1;
    }

    public void d() throws IOException {
        a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) b()).next();
        e(entry.getValue());
        e(new l((String) entry.getKey()));
    }

    @Override // com.google.gson.stream.JsonReader
    public void endArray() throws IOException {
        a(JsonToken.END_ARRAY);
        c();
        c();
        int i11 = this.f8294b;
        if (i11 > 0) {
            int[] iArr = this.f8296d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public void endObject() throws IOException {
        a(JsonToken.END_OBJECT);
        c();
        c();
        int i11 = this.f8294b;
        if (i11 > 0) {
            int[] iArr = this.f8296d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String getPath() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i11 = 0;
        while (i11 < this.f8294b) {
            Object[] objArr = this.f8293a;
            Object obj = objArr[i11];
            if (obj instanceof e) {
                i11++;
                if (objArr[i11] instanceof Iterator) {
                    sb2.append('[');
                    sb2.append(this.f8296d[i11]);
                    sb2.append(']');
                }
            } else if (obj instanceof j) {
                i11++;
                if (objArr[i11] instanceof Iterator) {
                    sb2.append('.');
                    String str = this.f8295c[i11];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
            }
            i11++;
        }
        return sb2.toString();
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean hasNext() throws IOException {
        JsonToken jsonTokenPeek = peek();
        return (jsonTokenPeek == JsonToken.END_OBJECT || jsonTokenPeek == JsonToken.END_ARRAY) ? false : true;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean nextBoolean() throws IOException {
        a(JsonToken.BOOLEAN);
        boolean zA = ((l) c()).a();
        int i11 = this.f8294b;
        if (i11 > 0) {
            int[] iArr = this.f8296d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return zA;
    }

    @Override // com.google.gson.stream.JsonReader
    public double nextDouble() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        double dB = ((l) b()).b();
        if (!isLenient() && (Double.isNaN(dB) || Double.isInfinite(dB))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dB);
        }
        c();
        int i11 = this.f8294b;
        if (i11 > 0) {
            int[] iArr = this.f8296d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return dB;
    }

    @Override // com.google.gson.stream.JsonReader
    public int nextInt() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        int iC = ((l) b()).c();
        c();
        int i11 = this.f8294b;
        if (i11 > 0) {
            int[] iArr = this.f8296d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return iC;
    }

    @Override // com.google.gson.stream.JsonReader
    public long nextLong() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        long jH = ((l) b()).h();
        c();
        int i11 = this.f8294b;
        if (i11 > 0) {
            int[] iArr = this.f8296d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return jH;
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextName() throws IOException {
        a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) b()).next();
        String str = (String) entry.getKey();
        this.f8295c[this.f8294b - 1] = str;
        e(entry.getValue());
        return str;
    }

    @Override // com.google.gson.stream.JsonReader
    public void nextNull() throws IOException {
        a(JsonToken.NULL);
        c();
        int i11 = this.f8294b;
        if (i11 > 0) {
            int[] iArr = this.f8296d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextString() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenPeek == jsonToken || jsonTokenPeek == JsonToken.NUMBER) {
            String strJ = ((l) c()).j();
            int i11 = this.f8294b;
            if (i11 > 0) {
                int[] iArr = this.f8296d;
                int i12 = i11 - 1;
                iArr[i12] = iArr[i12] + 1;
            }
            return strJ;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
    }

    @Override // com.google.gson.stream.JsonReader
    public JsonToken peek() throws IOException {
        if (this.f8294b == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objB = b();
        if (objB instanceof Iterator) {
            boolean z11 = this.f8293a[this.f8294b - 2] instanceof j;
            Iterator it = (Iterator) objB;
            if (!it.hasNext()) {
                return z11 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z11) {
                return JsonToken.NAME;
            }
            e(it.next());
            return peek();
        }
        if (objB instanceof j) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objB instanceof e) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (!(objB instanceof l)) {
            if (objB instanceof i) {
                return JsonToken.NULL;
            }
            if (objB == f8292f) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        l lVar = (l) objB;
        if (lVar.s()) {
            return JsonToken.STRING;
        }
        if (lVar.p()) {
            return JsonToken.BOOLEAN;
        }
        if (lVar.r()) {
            return JsonToken.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // com.google.gson.stream.JsonReader
    public void skipValue() throws IOException {
        if (peek() == JsonToken.NAME) {
            nextName();
            this.f8295c[this.f8294b - 2] = "null";
        } else {
            c();
            int i11 = this.f8294b;
            if (i11 > 0) {
                this.f8295c[i11 - 1] = "null";
            }
        }
        int i12 = this.f8294b;
        if (i12 > 0) {
            int[] iArr = this.f8296d;
            int i13 = i12 - 1;
            iArr[i13] = iArr[i13] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return a.class.getSimpleName();
    }
}
