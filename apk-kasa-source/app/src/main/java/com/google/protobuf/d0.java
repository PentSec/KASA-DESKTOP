package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.f0;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class d0<K, V> {

    /* JADX INFO: compiled from: MapEntryLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9009a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f9009a = iArr;
            try {
                iArr[WireFormat.FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9009a[WireFormat.FieldType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9009a[WireFormat.FieldType.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: MapEntryLite.java */
    static class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f9010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f9011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f9012c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f9013d;

        public b(WireFormat.FieldType fieldType, K k11, WireFormat.FieldType fieldType2, V v11) {
            this.f9010a = fieldType;
            this.f9011b = k11;
            this.f9012c = fieldType2;
            this.f9013d = v11;
        }
    }

    static <K, V> int a(b<K, V> bVar, K k11, V v11) {
        return v.f(bVar.f9010a, 1, k11) + v.f(bVar.f9012c, 2, v11);
    }

    static <K, V> Map.Entry<K, V> b(k kVar, b<K, V> bVar, s sVar) throws IOException {
        Object objC = bVar.f9011b;
        Object objC2 = bVar.f9013d;
        while (true) {
            int I = kVar.I();
            if (I == 0) {
                break;
            }
            if (I == WireFormat.c(1, bVar.f9010a.getWireType())) {
                objC = c(kVar, sVar, bVar.f9010a, objC);
            } else if (I == WireFormat.c(2, bVar.f9012c.getWireType())) {
                objC2 = c(kVar, sVar, bVar.f9012c, objC2);
            } else if (!kVar.N(I)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objC, objC2);
    }

    static <T> T c(k kVar, s sVar, WireFormat.FieldType fieldType, T t11) throws IOException {
        int i11 = a.f9009a[fieldType.ordinal()];
        if (i11 == 1) {
            f0.a builder = ((f0) t11).toBuilder();
            kVar.z(builder, sVar);
            return (T) builder.b();
        }
        if (i11 == 2) {
            return (T) Integer.valueOf(kVar.r());
        }
        if (i11 != 3) {
            return (T) v.A(kVar, fieldType, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    static <K, V> void d(CodedOutputStream codedOutputStream, b<K, V> bVar, K k11, V v11) throws IOException {
        v.D(codedOutputStream, bVar.f9010a, 1, k11);
        v.D(codedOutputStream, bVar.f9012c, 2, v11);
    }
}
