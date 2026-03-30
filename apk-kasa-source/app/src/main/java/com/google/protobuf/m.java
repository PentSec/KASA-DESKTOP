package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.a;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DynamicMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends com.google.protobuf.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Descriptors.b f9104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v<Descriptors.FieldDescriptor> f9105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Descriptors.FieldDescriptor[] f9106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b1 f9107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9108e = -1;

    /* JADX INFO: compiled from: DynamicMessage.java */
    class a extends c<m> {
        a() {
        }

        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public m k(k kVar, s sVar) throws InvalidProtocolBufferException {
            b bVarK = m.k(m.this.f9104a);
            try {
                bVarK.w(kVar, sVar);
                return bVarK.b();
            } catch (InvalidProtocolBufferException e11) {
                throw e11.setUnfinishedMessage(bVarK.b());
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(bVarK.b());
            }
        }
    }

    /* JADX INFO: compiled from: DynamicMessage.java */
    public static final class b extends a.AbstractC0172a<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Descriptors.b f9110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private v<Descriptors.FieldDescriptor> f9111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Descriptors.FieldDescriptor[] f9112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b1 f9113d;

        /* synthetic */ b(Descriptors.b bVar, a aVar) {
            this(bVar);
        }

        private void J(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            if (!fieldDescriptor.Q()) {
                L(fieldDescriptor, obj);
                return;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                L(fieldDescriptor, it.next());
            }
        }

        private void K() {
            if (this.f9111b.s()) {
                this.f9111b = this.f9111b.clone();
            }
        }

        private void L(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            w.a(obj);
            if (!(obj instanceof Descriptors.d)) {
                throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
            }
        }

        private void P() {
            for (Descriptors.FieldDescriptor fieldDescriptor : this.f9110a.n()) {
                if (fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    this.f9111b.B(fieldDescriptor, m.h(fieldDescriptor.u()));
                } else {
                    this.f9111b.B(fieldDescriptor, fieldDescriptor.n());
                }
            }
        }

        private void T(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.l() != this.f9110a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            T(fieldDescriptor);
            K();
            this.f9111b.a(fieldDescriptor, obj);
            return this;
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public m build() {
            if (isInitialized()) {
                return b();
            }
            Descriptors.b bVar = this.f9110a;
            v<Descriptors.FieldDescriptor> vVar = this.f9111b;
            Descriptors.FieldDescriptor[] fieldDescriptorArr = this.f9112c;
            throw a.AbstractC0172a.D(new m(bVar, vVar, (Descriptors.FieldDescriptor[]) Arrays.copyOf(fieldDescriptorArr, fieldDescriptorArr.length), this.f9113d));
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public m b() {
            this.f9111b.w();
            Descriptors.b bVar = this.f9110a;
            v<Descriptors.FieldDescriptor> vVar = this.f9111b;
            Descriptors.FieldDescriptor[] fieldDescriptorArr = this.f9112c;
            return new m(bVar, vVar, (Descriptors.FieldDescriptor[]) Arrays.copyOf(fieldDescriptorArr, fieldDescriptorArr.length), this.f9113d);
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b o() {
            b bVar = new b(this.f9110a);
            bVar.f9111b.x(this.f9111b);
            bVar.Q(this.f9113d);
            Descriptors.FieldDescriptor[] fieldDescriptorArr = this.f9112c;
            System.arraycopy(fieldDescriptorArr, 0, bVar.f9112c, 0, fieldDescriptorArr.length);
            return bVar;
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public b x(e0 e0Var) {
            if (!(e0Var instanceof m)) {
                return (b) super.x(e0Var);
            }
            m mVar = (m) e0Var;
            if (mVar.f9104a != this.f9110a) {
                throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            }
            K();
            this.f9111b.x(mVar.f9105b);
            Q(mVar.f9107d);
            int i11 = 0;
            while (true) {
                Descriptors.FieldDescriptor[] fieldDescriptorArr = this.f9112c;
                if (i11 >= fieldDescriptorArr.length) {
                    return this;
                }
                if (fieldDescriptorArr[i11] == null) {
                    fieldDescriptorArr[i11] = mVar.f9106c[i11];
                } else if (mVar.f9106c[i11] != null && this.f9112c[i11] != mVar.f9106c[i11]) {
                    this.f9111b.b(this.f9112c[i11]);
                    this.f9112c[i11] = mVar.f9106c[i11];
                }
                i11++;
            }
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public b Q(b1 b1Var) {
            if (getDescriptorForType().a().q() == Descriptors.FileDescriptor.Syntax.PROTO3 && k.e()) {
                return this;
            }
            this.f9113d = b1.k(this.f9113d).v(b1Var).build();
            return this;
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public b q(Descriptors.FieldDescriptor fieldDescriptor) {
            T(fieldDescriptor);
            if (fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                return new b(fieldDescriptor.u());
            }
            throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            T(fieldDescriptor);
            K();
            if (fieldDescriptor.w() == Descriptors.FieldDescriptor.Type.ENUM) {
                J(fieldDescriptor, obj);
            }
            Descriptors.g gVarK = fieldDescriptor.k();
            if (gVarK != null) {
                int iH = gVarK.h();
                Descriptors.FieldDescriptor fieldDescriptor2 = this.f9112c[iH];
                if (fieldDescriptor2 != null && fieldDescriptor2 != fieldDescriptor) {
                    this.f9111b.b(fieldDescriptor2);
                }
                this.f9112c[iH] = fieldDescriptor;
            } else if (fieldDescriptor.a().q() == Descriptors.FileDescriptor.Syntax.PROTO3 && !fieldDescriptor.Q() && fieldDescriptor.t() != Descriptors.FieldDescriptor.JavaType.MESSAGE && obj.equals(fieldDescriptor.n())) {
                this.f9111b.b(fieldDescriptor);
                return this;
            }
            this.f9111b.B(fieldDescriptor, obj);
            return this;
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public b a0(b1 b1Var) {
            if (getDescriptorForType().a().q() == Descriptors.FileDescriptor.Syntax.PROTO3 && k.e()) {
                return this;
            }
            this.f9113d = b1Var;
            return this;
        }

        @Override // com.google.protobuf.h0
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            return this.f9111b.j();
        }

        @Override // com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return this.f9110a;
        }

        @Override // com.google.protobuf.h0
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            T(fieldDescriptor);
            Object objK = this.f9111b.k(fieldDescriptor);
            return objK == null ? fieldDescriptor.Q() ? Collections.emptyList() : fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? m.h(fieldDescriptor.u()) : fieldDescriptor.n() : objK;
        }

        @Override // com.google.protobuf.h0
        public b1 getUnknownFields() {
            return this.f9113d;
        }

        @Override // com.google.protobuf.h0
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            T(fieldDescriptor);
            return this.f9111b.r(fieldDescriptor);
        }

        @Override // com.google.protobuf.g0
        public boolean isInitialized() {
            return m.j(this.f9110a, this.f9111b);
        }

        private b(Descriptors.b bVar) {
            this.f9110a = bVar;
            this.f9111b = v.z();
            this.f9113d = b1.f();
            this.f9112c = new Descriptors.FieldDescriptor[bVar.c().getOneofDeclCount()];
            if (bVar.r().getMapEntry()) {
                P();
            }
        }
    }

    m(Descriptors.b bVar, v<Descriptors.FieldDescriptor> vVar, Descriptors.FieldDescriptor[] fieldDescriptorArr, b1 b1Var) {
        this.f9104a = bVar;
        this.f9105b = vVar;
        this.f9106c = fieldDescriptorArr;
        this.f9107d = b1Var;
    }

    public static m h(Descriptors.b bVar) {
        return new m(bVar, v.i(), new Descriptors.FieldDescriptor[bVar.c().getOneofDeclCount()], b1.f());
    }

    static boolean j(Descriptors.b bVar, v<Descriptors.FieldDescriptor> vVar) {
        for (Descriptors.FieldDescriptor fieldDescriptor : bVar.n()) {
            if (fieldDescriptor.D() && !vVar.r(fieldDescriptor)) {
                return false;
            }
        }
        return vVar.t();
    }

    public static b k(Descriptors.b bVar) {
        return new b(bVar, null);
    }

    private void o(Descriptors.g gVar) {
        if (gVar.f() != this.f9104a) {
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }
    }

    private void verifyContainingType(Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.l() != this.f9104a) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
    }

    @Override // com.google.protobuf.h0
    public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        return this.f9105b.j();
    }

    @Override // com.google.protobuf.h0
    public Descriptors.b getDescriptorForType() {
        return this.f9104a;
    }

    @Override // com.google.protobuf.h0
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        verifyContainingType(fieldDescriptor);
        Object objK = this.f9105b.k(fieldDescriptor);
        return objK == null ? fieldDescriptor.Q() ? Collections.emptyList() : fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? h(fieldDescriptor.u()) : fieldDescriptor.n() : objK;
    }

    @Override // com.google.protobuf.a
    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.g gVar) {
        o(gVar);
        return this.f9106c[gVar.h()];
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public m0<m> getParserForType() {
        return new a();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int iP;
        int serializedSize;
        int i11 = this.f9108e;
        if (i11 != -1) {
            return i11;
        }
        if (this.f9104a.r().getMessageSetWireFormat()) {
            iP = this.f9105b.l();
            serializedSize = this.f9107d.i();
        } else {
            iP = this.f9105b.p();
            serializedSize = this.f9107d.getSerializedSize();
        }
        int i12 = iP + serializedSize;
        this.f9108e = i12;
        return i12;
    }

    @Override // com.google.protobuf.h0
    public b1 getUnknownFields() {
        return this.f9107d;
    }

    @Override // com.google.protobuf.h0
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        verifyContainingType(fieldDescriptor);
        return this.f9105b.r(fieldDescriptor);
    }

    @Override // com.google.protobuf.a
    public boolean hasOneof(Descriptors.g gVar) {
        o(gVar);
        return this.f9106c[gVar.h()] != null;
    }

    @Override // com.google.protobuf.g0, com.google.protobuf.h0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public m getDefaultInstanceForType() {
        return h(this.f9104a);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.g0
    public boolean isInitialized() {
        return j(this.f9104a, this.f9105b);
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return new b(this.f9104a, null);
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return newBuilderForType().x(this);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.f0
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.f9104a.r().getMessageSetWireFormat()) {
            this.f9105b.G(codedOutputStream);
            this.f9107d.r(codedOutputStream);
        } else {
            this.f9105b.I(codedOutputStream);
            this.f9107d.writeTo(codedOutputStream);
        }
    }
}
