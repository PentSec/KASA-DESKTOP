package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.WireFormat;
import com.google.protobuf.a;
import com.google.protobuf.d0;
import com.google.protobuf.e0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: MapEntry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c0<K, V> extends com.google.protobuf.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K f8961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V f8962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c<K, V> f8963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f8964d;

    /* JADX INFO: compiled from: MapEntry.java */
    private static final class c<K, V> extends d0.b<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Descriptors.b f8970e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final m0<c0<K, V>> f8971f;

        /* JADX INFO: compiled from: MapEntry.java */
        class a extends com.google.protobuf.c<c0<K, V>> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public c0<K, V> k(k kVar, s sVar) throws InvalidProtocolBufferException {
                return new c0<>(c.this, kVar, sVar);
            }
        }

        public c(Descriptors.b bVar, c0<K, V> c0Var, WireFormat.FieldType fieldType, WireFormat.FieldType fieldType2) {
            super(fieldType, ((c0) c0Var).f8961a, fieldType2, ((c0) c0Var).f8962b);
            this.f8970e = bVar;
            this.f8971f = new a();
        }
    }

    private void f(Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.l() == this.f8963c.f8970e) {
            return;
        }
        throw new RuntimeException("Wrong FieldDescriptor \"" + fieldDescriptor.b() + "\" used in message \"" + this.f8963c.f8970e.b());
    }

    private static <V> boolean j(c cVar, V v11) {
        if (cVar.f9012c.getJavaType() == WireFormat.JavaType.MESSAGE) {
            return ((f0) v11).isInitialized();
        }
        return true;
    }

    public static <K, V> c0<K, V> m(Descriptors.b bVar, WireFormat.FieldType fieldType, K k11, WireFormat.FieldType fieldType2, V v11) {
        return new c0<>(bVar, fieldType, k11, fieldType2, v11);
    }

    @Override // com.google.protobuf.g0, com.google.protobuf.h0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public c0<K, V> getDefaultInstanceForType() {
        c<K, V> cVar = this.f8963c;
        return new c0<>(cVar, cVar.f9011b, cVar.f9013d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.h0
    public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        TreeMap treeMap = new TreeMap();
        for (Descriptors.FieldDescriptor fieldDescriptor : this.f8963c.f8970e.n()) {
            if (hasField(fieldDescriptor)) {
                treeMap.put(fieldDescriptor, getField(fieldDescriptor));
            }
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // com.google.protobuf.h0
    public Descriptors.b getDescriptorForType() {
        return this.f8963c.f8970e;
    }

    @Override // com.google.protobuf.h0
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        f(fieldDescriptor);
        Object objH = fieldDescriptor.getNumber() == 1 ? h() : i();
        return fieldDescriptor.w() == Descriptors.FieldDescriptor.Type.ENUM ? fieldDescriptor.p().h(((Integer) objH).intValue()) : objH;
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public m0<c0<K, V>> getParserForType() {
        return this.f8963c.f8971f;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        if (this.f8964d != -1) {
            return this.f8964d;
        }
        int iA = d0.a(this.f8963c, this.f8961a, this.f8962b);
        this.f8964d = iA;
        return iA;
    }

    @Override // com.google.protobuf.h0
    public b1 getUnknownFields() {
        return b1.f();
    }

    public K h() {
        return this.f8961a;
    }

    @Override // com.google.protobuf.h0
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        f(fieldDescriptor);
        return true;
    }

    public V i() {
        return this.f8962b;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.g0
    public boolean isInitialized() {
        return j(this.f8963c, this.f8962b);
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public b<K, V> newBuilderForType() {
        return new b<>(this.f8963c);
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b<K, V> toBuilder() {
        return new b<>(this.f8963c, this.f8961a, this.f8962b, true, true);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.f0
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        d0.d(codedOutputStream, this.f8963c, this.f8961a, this.f8962b);
    }

    /* JADX INFO: compiled from: MapEntry.java */
    public static class b<K, V> extends a.AbstractC0172a<b<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c<K, V> f8965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private K f8966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private V f8967c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8968d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8969e;

        private void H(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.l() == this.f8965a.f8970e) {
                return;
            }
            throw new RuntimeException("Wrong FieldDescriptor \"" + fieldDescriptor.b() + "\" used in message \"" + this.f8965a.f8970e.b());
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b<K, V> c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public c0<K, V> build() {
            c0<K, V> c0VarB = b();
            if (c0VarB.isInitialized()) {
                return c0VarB;
            }
            throw a.AbstractC0172a.D(c0VarB);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public c0<K, V> b() {
            return new c0<>(this.f8965a, this.f8966b, this.f8967c);
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b<K, V> o() {
            return new b<>(this.f8965a, this.f8966b, this.f8967c, this.f8968d, this.f8969e);
        }

        public K K() {
            return this.f8966b;
        }

        public V L() {
            return this.f8967c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public b<K, V> e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            H(fieldDescriptor);
            if (fieldDescriptor.getNumber() == 1) {
                N(obj);
            } else {
                if (fieldDescriptor.w() == Descriptors.FieldDescriptor.Type.ENUM) {
                    obj = Integer.valueOf(((Descriptors.d) obj).getNumber());
                } else if (fieldDescriptor.w() == Descriptors.FieldDescriptor.Type.MESSAGE && obj != null && !this.f8965a.f9013d.getClass().isInstance(obj)) {
                    obj = ((e0) this.f8965a.f9013d).toBuilder().x((e0) obj).build();
                }
                P(obj);
            }
            return this;
        }

        public b<K, V> N(K k11) {
            this.f8966b = k11;
            this.f8968d = true;
            return this;
        }

        public b<K, V> P(V v11) {
            this.f8967c = v11;
            this.f8969e = true;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.h0
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            TreeMap treeMap = new TreeMap();
            for (Descriptors.FieldDescriptor fieldDescriptor : this.f8965a.f8970e.n()) {
                if (hasField(fieldDescriptor)) {
                    treeMap.put(fieldDescriptor, getField(fieldDescriptor));
                }
            }
            return Collections.unmodifiableMap(treeMap);
        }

        @Override // com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return this.f8965a.f8970e;
        }

        @Override // com.google.protobuf.h0
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            H(fieldDescriptor);
            Object objK = fieldDescriptor.getNumber() == 1 ? K() : L();
            return fieldDescriptor.w() == Descriptors.FieldDescriptor.Type.ENUM ? fieldDescriptor.p().h(((Integer) objK).intValue()) : objK;
        }

        @Override // com.google.protobuf.h0
        public b1 getUnknownFields() {
            return b1.f();
        }

        @Override // com.google.protobuf.h0
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            H(fieldDescriptor);
            return fieldDescriptor.getNumber() == 1 ? this.f8968d : this.f8969e;
        }

        @Override // com.google.protobuf.e0.a
        public e0.a q(Descriptors.FieldDescriptor fieldDescriptor) {
            H(fieldDescriptor);
            if (fieldDescriptor.getNumber() == 2 && fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                return ((e0) this.f8967c).newBuilderForType();
            }
            throw new RuntimeException(SSLClient.DOUBLE_QUOTATION + fieldDescriptor.b() + "\" is not a message value field.");
        }

        private b(c<K, V> cVar) {
            this(cVar, cVar.f9011b, cVar.f9013d, false, false);
        }

        private b(c<K, V> cVar, K k11, V v11, boolean z11, boolean z12) {
            this.f8965a = cVar;
            this.f8966b = k11;
            this.f8967c = v11;
            this.f8968d = z11;
            this.f8969e = z12;
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public b<K, V> a0(b1 b1Var) {
            return this;
        }
    }

    private c0(Descriptors.b bVar, WireFormat.FieldType fieldType, K k11, WireFormat.FieldType fieldType2, V v11) {
        this.f8964d = -1;
        this.f8961a = k11;
        this.f8962b = v11;
        this.f8963c = new c<>(bVar, this, fieldType, fieldType2);
    }

    private c0(c cVar, K k11, V v11) {
        this.f8964d = -1;
        this.f8961a = k11;
        this.f8962b = v11;
        this.f8963c = cVar;
    }

    private c0(c<K, V> cVar, k kVar, s sVar) throws InvalidProtocolBufferException {
        this.f8964d = -1;
        try {
            this.f8963c = cVar;
            Map.Entry entryB = d0.b(kVar, cVar, sVar);
            this.f8961a = (K) entryB.getKey();
            this.f8962b = (V) entryB.getValue();
        } catch (InvalidProtocolBufferException e11) {
            throw e11.setUnfinishedMessage(this);
        } catch (IOException e12) {
            throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
        }
    }
}
