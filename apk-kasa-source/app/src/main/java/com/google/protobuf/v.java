package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.f0;
import com.google.protobuf.v.b;
import com.google.protobuf.w;
import com.google.protobuf.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes2.dex */
final class v<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final v f9162d = new v(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9165c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0<FieldDescriptorType, Object> f9163a = s0.o(16);

    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9167b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f9167b = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9167b[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9167b[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9167b[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9167b[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9167b[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9167b[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9167b[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9167b[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9167b[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9167b[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9167b[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9167b[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9167b[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9167b[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9167b[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9167b[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f9167b[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f9166a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f9166a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f9166a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f9166a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f9166a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f9166a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f9166a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f9166a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f9166a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        boolean Q();

        boolean Z();

        f0.a e(f0.a aVar, f0 f0Var);

        int getNumber();

        WireFormat.FieldType o();

        WireFormat.JavaType y();
    }

    private v() {
    }

    public static Object A(k kVar, WireFormat.FieldType fieldType, boolean z11) throws IOException {
        return z11 ? WireFormat.d(kVar, fieldType, WireFormat.Utf8Validation.STRICT) : WireFormat.d(kVar, fieldType, WireFormat.Utf8Validation.LOOSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void C(com.google.protobuf.WireFormat.FieldType r2, java.lang.Object r3) {
        /*
            com.google.protobuf.w.a(r3)
            int[] r0 = com.google.protobuf.v.a.f9166a
            com.google.protobuf.WireFormat$JavaType r2 = r2.getJavaType()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L42;
                case 2: goto L3f;
                case 3: goto L3c;
                case 4: goto L39;
                case 5: goto L36;
                case 6: goto L33;
                case 7: goto L27;
                case 8: goto L1e;
                case 9: goto L15;
                default: goto L14;
            }
        L14:
            goto L44
        L15:
            boolean r2 = r3 instanceof com.google.protobuf.f0
            if (r2 != 0) goto L31
            boolean r2 = r3 instanceof com.google.protobuf.x
            if (r2 == 0) goto L30
            goto L31
        L1e:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L31
            boolean r2 = r3 instanceof com.google.protobuf.w.a
            if (r2 == 0) goto L30
            goto L31
        L27:
            boolean r2 = r3 instanceof com.google.protobuf.ByteString
            if (r2 != 0) goto L31
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L30
            goto L31
        L30:
            r0 = r1
        L31:
            r1 = r0
            goto L44
        L33:
            boolean r1 = r3 instanceof java.lang.String
            goto L44
        L36:
            boolean r1 = r3 instanceof java.lang.Boolean
            goto L44
        L39:
            boolean r1 = r3 instanceof java.lang.Double
            goto L44
        L3c:
            boolean r1 = r3 instanceof java.lang.Float
            goto L44
        L3f:
            boolean r1 = r3 instanceof java.lang.Long
            goto L44
        L42:
            boolean r1 = r3 instanceof java.lang.Integer
        L44:
            if (r1 == 0) goto L47
            return
        L47:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.v.C(com.google.protobuf.WireFormat$FieldType, java.lang.Object):void");
    }

    static void D(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i11, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.u0(i11, (f0) obj);
        } else {
            codedOutputStream.L0(i11, q(fieldType, false));
            E(codedOutputStream, fieldType, obj);
        }
    }

    static void E(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (a.f9167b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.l0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.t0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.z0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.P0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.x0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.r0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.p0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.f0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.v0((f0) obj);
                break;
            case 10:
                codedOutputStream.B0((f0) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.K0((String) obj);
                } else {
                    codedOutputStream.j0((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.g0((byte[]) obj);
                } else {
                    codedOutputStream.j0((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.N0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.F0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.G0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.H0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.I0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof w.a)) {
                    codedOutputStream.n0(((Integer) obj).intValue());
                } else {
                    codedOutputStream.n0(((w.a) obj).getNumber());
                }
                break;
        }
    }

    public static void F(b<?> bVar, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        WireFormat.FieldType fieldTypeO = bVar.o();
        int number = bVar.getNumber();
        if (!bVar.Q()) {
            if (obj instanceof x) {
                D(codedOutputStream, fieldTypeO, number, ((x) obj).g());
                return;
            } else {
                D(codedOutputStream, fieldTypeO, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!bVar.Z()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                D(codedOutputStream, fieldTypeO, number, it.next());
            }
            return;
        }
        codedOutputStream.L0(number, 2);
        Iterator it2 = list.iterator();
        int iG = 0;
        while (it2.hasNext()) {
            iG += g(fieldTypeO, it2.next());
        }
        codedOutputStream.E0(iG);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            E(codedOutputStream, fieldTypeO, it3.next());
        }
    }

    private void H(Map.Entry<FieldDescriptorType, Object> entry, CodedOutputStream codedOutputStream) throws IOException {
        FieldDescriptorType key = entry.getKey();
        if (key.y() != WireFormat.JavaType.MESSAGE || key.Q() || key.Z()) {
            F(key, entry.getValue(), codedOutputStream);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof x) {
            value = ((x) value).g();
        }
        codedOutputStream.C0(entry.getKey().getNumber(), (f0) value);
    }

    private void d(Map<FieldDescriptorType, Object> map, Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof x) {
            map.put(key, ((x) value).g());
        } else {
            map.put(key, value);
        }
    }

    private Object e(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int f(WireFormat.FieldType fieldType, int i11, Object obj) {
        int iP = CodedOutputStream.P(i11);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iP *= 2;
        }
        return iP + g(fieldType, obj);
    }

    static int g(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f9167b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.k(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.s(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.T(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.w(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.q(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.o(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.f(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.u((f0) obj);
            case 10:
                return obj instanceof x ? CodedOutputStream.B((x) obj) : CodedOutputStream.F((f0) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.i((ByteString) obj) : CodedOutputStream.O((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.i((ByteString) obj) : CodedOutputStream.g((byte[]) obj);
            case 13:
                return CodedOutputStream.R(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.J(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.K(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.L(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.M(((Long) obj).longValue());
            case 18:
                return obj instanceof w.a ? CodedOutputStream.m(((w.a) obj).getNumber()) : CodedOutputStream.m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int h(b<?> bVar, Object obj) {
        WireFormat.FieldType fieldTypeO = bVar.o();
        int number = bVar.getNumber();
        if (!bVar.Q()) {
            return f(fieldTypeO, number, obj);
        }
        int iF = 0;
        if (bVar.Z()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iF += g(fieldTypeO, it.next());
            }
            return CodedOutputStream.P(number) + iF + CodedOutputStream.I(iF);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iF += f(fieldTypeO, number, it2.next());
        }
        return iF;
    }

    public static <T extends b<T>> v<T> i() {
        return f9162d;
    }

    private int m(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        return (key.y() != WireFormat.JavaType.MESSAGE || key.Q() || key.Z()) ? h(key, value) : value instanceof x ? CodedOutputStream.z(entry.getKey().getNumber(), (x) value) : CodedOutputStream.D(entry.getKey().getNumber(), (f0) value);
    }

    static int q(WireFormat.FieldType fieldType, boolean z11) {
        if (z11) {
            return 2;
        }
        return fieldType.getWireType();
    }

    private boolean u(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.y() == WireFormat.JavaType.MESSAGE) {
            if (key.Q()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((f0) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof f0)) {
                    if (value instanceof x) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((f0) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void y(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof x) {
            value = ((x) value).g();
        }
        if (key.Q()) {
            Object objK = k(key);
            if (objK == null) {
                objK = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objK).add(e(it.next()));
            }
            this.f9163a.put(key, objK);
            return;
        }
        if (key.y() != WireFormat.JavaType.MESSAGE) {
            this.f9163a.put(key, e(value));
            return;
        }
        Object objK2 = k(key);
        if (objK2 == null) {
            this.f9163a.put(key, e(value));
        } else {
            this.f9163a.put(key, key.e(((f0) objK2).toBuilder(), (f0) value).build());
        }
    }

    public static <T extends b<T>> v<T> z() {
        return new v<>();
    }

    public void B(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.Q()) {
            C(fielddescriptortype.o(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C(fielddescriptortype.o(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof x) {
            this.f9165c = true;
        }
        this.f9163a.put(fielddescriptortype, obj);
    }

    public void G(CodedOutputStream codedOutputStream) throws IOException {
        for (int i11 = 0; i11 < this.f9163a.i(); i11++) {
            H(this.f9163a.h(i11), codedOutputStream);
        }
        Iterator it = this.f9163a.k().iterator();
        while (it.hasNext()) {
            H((Map.Entry) it.next(), codedOutputStream);
        }
    }

    public void I(CodedOutputStream codedOutputStream) throws IOException {
        for (int i11 = 0; i11 < this.f9163a.i(); i11++) {
            Map.Entry<K, Object> entryH = this.f9163a.h(i11);
            F((b) entryH.getKey(), entryH.getValue(), codedOutputStream);
        }
        Iterator it = this.f9163a.k().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            F((b) entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    public void a(FieldDescriptorType fielddescriptortype, Object obj) {
        List arrayList;
        if (!fielddescriptortype.Q()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        C(fielddescriptortype.o(), obj);
        Object objK = k(fielddescriptortype);
        if (objK == null) {
            arrayList = new ArrayList();
            this.f9163a.put(fielddescriptortype, arrayList);
        } else {
            arrayList = (List) objK;
        }
        arrayList.add(obj);
    }

    public void b(FieldDescriptorType fielddescriptortype) {
        this.f9163a.remove(fielddescriptortype);
        if (this.f9163a.isEmpty()) {
            this.f9165c = false;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<FieldDescriptorType> clone() {
        v<FieldDescriptorType> vVarZ = z();
        for (int i11 = 0; i11 < this.f9163a.i(); i11++) {
            Map.Entry<K, Object> entryH = this.f9163a.h(i11);
            vVarZ.B((b) entryH.getKey(), entryH.getValue());
        }
        Iterator it = this.f9163a.k().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            vVarZ.B((b) entry.getKey(), entry.getValue());
        }
        vVarZ.f9165c = this.f9165c;
        return vVarZ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            return this.f9163a.equals(((v) obj).f9163a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9163a.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<FieldDescriptorType, Object> j() {
        if (!this.f9165c) {
            return this.f9163a.m() ? this.f9163a : Collections.unmodifiableMap(this.f9163a);
        }
        s0 s0VarO = s0.o(16);
        for (int i11 = 0; i11 < this.f9163a.i(); i11++) {
            d(s0VarO, this.f9163a.h(i11));
        }
        Iterator it = this.f9163a.k().iterator();
        while (it.hasNext()) {
            d(s0VarO, (Map.Entry) it.next());
        }
        if (this.f9163a.m()) {
            s0VarO.n();
        }
        return s0VarO;
    }

    public Object k(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f9163a.get(fielddescriptortype);
        return obj instanceof x ? ((x) obj).g() : obj;
    }

    public int l() {
        int iM = 0;
        for (int i11 = 0; i11 < this.f9163a.i(); i11++) {
            iM += m(this.f9163a.h(i11));
        }
        Iterator it = this.f9163a.k().iterator();
        while (it.hasNext()) {
            iM += m((Map.Entry) it.next());
        }
        return iM;
    }

    public Object n(FieldDescriptorType fielddescriptortype, int i11) {
        if (!fielddescriptortype.Q()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objK = k(fielddescriptortype);
        if (objK != null) {
            return ((List) objK).get(i11);
        }
        throw new IndexOutOfBoundsException();
    }

    public int o(FieldDescriptorType fielddescriptortype) {
        if (!fielddescriptortype.Q()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objK = k(fielddescriptortype);
        if (objK == null) {
            return 0;
        }
        return ((List) objK).size();
    }

    public int p() {
        int iH = 0;
        for (int i11 = 0; i11 < this.f9163a.i(); i11++) {
            Map.Entry<K, Object> entryH = this.f9163a.h(i11);
            iH += h((b) entryH.getKey(), entryH.getValue());
        }
        Iterator it = this.f9163a.k().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iH += h((b) entry.getKey(), entry.getValue());
        }
        return iH;
    }

    public boolean r(FieldDescriptorType fielddescriptortype) {
        if (fielddescriptortype.Q()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f9163a.get(fielddescriptortype) != null;
    }

    public boolean s() {
        return this.f9164b;
    }

    public boolean t() {
        for (int i11 = 0; i11 < this.f9163a.i(); i11++) {
            if (!u(this.f9163a.h(i11))) {
                return false;
            }
        }
        Iterator it = this.f9163a.k().iterator();
        while (it.hasNext()) {
            if (!u((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<FieldDescriptorType, Object>> v() {
        return this.f9165c ? new x.c(this.f9163a.entrySet().iterator()) : this.f9163a.entrySet().iterator();
    }

    public void w() {
        if (this.f9164b) {
            return;
        }
        this.f9163a.n();
        this.f9164b = true;
    }

    public void x(v<FieldDescriptorType> vVar) {
        for (int i11 = 0; i11 < vVar.f9163a.i(); i11++) {
            y(vVar.f9163a.h(i11));
        }
        Iterator it = vVar.f9163a.k().iterator();
        while (it.hasNext()) {
            y((Map.Entry) it.next());
        }
    }

    private v(boolean z11) {
        w();
    }
}
