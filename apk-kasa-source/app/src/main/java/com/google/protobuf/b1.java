package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.f0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: UnknownFieldSet.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b1 f8947b = new b1(Collections.emptyMap(), Collections.emptyMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f8948c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, c> f8949a;

    /* JADX INFO: compiled from: UnknownFieldSet.java */
    public static final class b implements f0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<Integer, c> f8950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c.a f8952c;

        private b() {
        }

        private void A() {
            this.f8950a = Collections.emptyMap();
            this.f8951b = 0;
            this.f8952c = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b j() {
            b bVar = new b();
            bVar.A();
            return bVar;
        }

        private c.a k(int i11) {
            c.a aVar = this.f8952c;
            if (aVar != null) {
                int i12 = this.f8951b;
                if (i11 == i12) {
                    return aVar;
                }
                e(i12, aVar.g());
            }
            if (i11 == 0) {
                return null;
            }
            c cVar = this.f8950a.get(Integer.valueOf(i11));
            this.f8951b = i11;
            c.a aVarS = c.s();
            this.f8952c = aVarS;
            if (cVar != null) {
                aVarS.i(cVar);
            }
            return this.f8952c;
        }

        public b e(int i11, c cVar) {
            if (i11 == 0) {
                throw new IllegalArgumentException("Zero is not a valid field number.");
            }
            if (this.f8952c != null && this.f8951b == i11) {
                this.f8952c = null;
                this.f8951b = 0;
            }
            if (this.f8950a.isEmpty()) {
                this.f8950a = new TreeMap();
            }
            this.f8950a.put(Integer.valueOf(i11), cVar);
            return this;
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b1 build() {
            k(0);
            b1 b1VarF = this.f8950a.isEmpty() ? b1.f() : new b1(Collections.unmodifiableMap(this.f8950a), null);
            this.f8950a = null;
            return b1VarF;
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b1 b() {
            return build();
        }

        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b clone() {
            k(0);
            return b1.j().v(new b1(this.f8950a, null));
        }

        public boolean m(int i11) {
            if (i11 != 0) {
                return i11 == this.f8951b || this.f8950a.containsKey(Integer.valueOf(i11));
            }
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }

        public b n(int i11, c cVar) {
            if (i11 == 0) {
                throw new IllegalArgumentException("Zero is not a valid field number.");
            }
            if (m(i11)) {
                k(i11).i(cVar);
            } else {
                e(i11, cVar);
            }
            return this;
        }

        public boolean o(int i11, k kVar) throws IOException {
            int iA = WireFormat.a(i11);
            int iB = WireFormat.b(i11);
            if (iB == 0) {
                k(iA).f(kVar.x());
                return true;
            }
            if (iB == 1) {
                k(iA).c(kVar.t());
                return true;
            }
            if (iB == 2) {
                k(iA).e(kVar.p());
                return true;
            }
            if (iB == 3) {
                b bVarJ = b1.j();
                kVar.v(iA, bVarJ, q.e());
                k(iA).d(bVarJ.build());
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            k(iA).b(kVar.s());
            return true;
        }

        public b r(ByteString byteString) throws InvalidProtocolBufferException {
            try {
                k kVarNewCodedInput = byteString.newCodedInput();
                s(kVarNewCodedInput);
                kVarNewCodedInput.a(0);
                return this;
            } catch (InvalidProtocolBufferException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RuntimeException("Reading from a ByteString threw an IOException (should never happen).", e12);
            }
        }

        public b s(k kVar) throws IOException {
            int I;
            do {
                I = kVar.I();
                if (I == 0) {
                    break;
                }
            } while (o(I, kVar));
            return this;
        }

        @Override // com.google.protobuf.f0.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b w(k kVar, s sVar) throws IOException {
            return s(kVar);
        }

        public b v(b1 b1Var) {
            if (b1Var != b1.f()) {
                for (Map.Entry entry : b1Var.f8949a.entrySet()) {
                    n(((Integer) entry.getKey()).intValue(), (c) entry.getValue());
                }
            }
            return this;
        }

        @Override // com.google.protobuf.f0.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b p(byte[] bArr) throws InvalidProtocolBufferException {
            try {
                k kVarJ = k.j(bArr);
                s(kVarJ);
                kVarJ.a(0);
                return this;
            } catch (InvalidProtocolBufferException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e12);
            }
        }

        @Override // com.google.protobuf.f0.a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b m(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            try {
                k kVarK = k.k(bArr, i11, i12);
                s(kVarK);
                kVarK.a(0);
                return this;
            } catch (InvalidProtocolBufferException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e12);
            }
        }

        @Override // com.google.protobuf.f0.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b l(byte[] bArr, int i11, int i12, s sVar) throws InvalidProtocolBufferException {
            return W(bArr, i11, i12);
        }

        public b z(int i11, int i12) {
            if (i11 == 0) {
                throw new IllegalArgumentException("Zero is not a valid field number.");
            }
            k(i11).f(i12);
            return this;
        }
    }

    /* JADX INFO: compiled from: UnknownFieldSet.java */
    public static final class c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final c f8953f = s().g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<Long> f8954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<Integer> f8955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<Long> f8956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<ByteString> f8957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<b1> f8958e;

        /* JADX INFO: compiled from: UnknownFieldSet.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private c f8959a;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static a h() {
                a aVar = new a();
                aVar.f8959a = new c();
                return aVar;
            }

            public a b(int i11) {
                if (this.f8959a.f8955b == null) {
                    this.f8959a.f8955b = new ArrayList();
                }
                this.f8959a.f8955b.add(Integer.valueOf(i11));
                return this;
            }

            public a c(long j11) {
                if (this.f8959a.f8956c == null) {
                    this.f8959a.f8956c = new ArrayList();
                }
                this.f8959a.f8956c.add(Long.valueOf(j11));
                return this;
            }

            public a d(b1 b1Var) {
                if (this.f8959a.f8958e == null) {
                    this.f8959a.f8958e = new ArrayList();
                }
                this.f8959a.f8958e.add(b1Var);
                return this;
            }

            public a e(ByteString byteString) {
                if (this.f8959a.f8957d == null) {
                    this.f8959a.f8957d = new ArrayList();
                }
                this.f8959a.f8957d.add(byteString);
                return this;
            }

            public a f(long j11) {
                if (this.f8959a.f8954a == null) {
                    this.f8959a.f8954a = new ArrayList();
                }
                this.f8959a.f8954a.add(Long.valueOf(j11));
                return this;
            }

            public c g() {
                if (this.f8959a.f8954a == null) {
                    this.f8959a.f8954a = Collections.emptyList();
                } else {
                    c cVar = this.f8959a;
                    cVar.f8954a = Collections.unmodifiableList(cVar.f8954a);
                }
                if (this.f8959a.f8955b == null) {
                    this.f8959a.f8955b = Collections.emptyList();
                } else {
                    c cVar2 = this.f8959a;
                    cVar2.f8955b = Collections.unmodifiableList(cVar2.f8955b);
                }
                if (this.f8959a.f8956c == null) {
                    this.f8959a.f8956c = Collections.emptyList();
                } else {
                    c cVar3 = this.f8959a;
                    cVar3.f8956c = Collections.unmodifiableList(cVar3.f8956c);
                }
                if (this.f8959a.f8957d == null) {
                    this.f8959a.f8957d = Collections.emptyList();
                } else {
                    c cVar4 = this.f8959a;
                    cVar4.f8957d = Collections.unmodifiableList(cVar4.f8957d);
                }
                if (this.f8959a.f8958e == null) {
                    this.f8959a.f8958e = Collections.emptyList();
                } else {
                    c cVar5 = this.f8959a;
                    cVar5.f8958e = Collections.unmodifiableList(cVar5.f8958e);
                }
                c cVar6 = this.f8959a;
                this.f8959a = null;
                return cVar6;
            }

            public a i(c cVar) {
                if (!cVar.f8954a.isEmpty()) {
                    if (this.f8959a.f8954a == null) {
                        this.f8959a.f8954a = new ArrayList();
                    }
                    this.f8959a.f8954a.addAll(cVar.f8954a);
                }
                if (!cVar.f8955b.isEmpty()) {
                    if (this.f8959a.f8955b == null) {
                        this.f8959a.f8955b = new ArrayList();
                    }
                    this.f8959a.f8955b.addAll(cVar.f8955b);
                }
                if (!cVar.f8956c.isEmpty()) {
                    if (this.f8959a.f8956c == null) {
                        this.f8959a.f8956c = new ArrayList();
                    }
                    this.f8959a.f8956c.addAll(cVar.f8956c);
                }
                if (!cVar.f8957d.isEmpty()) {
                    if (this.f8959a.f8957d == null) {
                        this.f8959a.f8957d = new ArrayList();
                    }
                    this.f8959a.f8957d.addAll(cVar.f8957d);
                }
                if (!cVar.f8958e.isEmpty()) {
                    if (this.f8959a.f8958e == null) {
                        this.f8959a.f8958e = new ArrayList();
                    }
                    this.f8959a.f8958e.addAll(cVar.f8958e);
                }
                return this;
            }
        }

        private Object[] n() {
            return new Object[]{this.f8954a, this.f8955b, this.f8956c, this.f8957d, this.f8958e};
        }

        public static a s() {
            return a.h();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return Arrays.equals(n(), ((c) obj).n());
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(n());
        }

        public List<Integer> k() {
            return this.f8955b;
        }

        public List<Long> l() {
            return this.f8956c;
        }

        public List<b1> m() {
            return this.f8958e;
        }

        public List<ByteString> o() {
            return this.f8957d;
        }

        public int p(int i11) {
            Iterator<Long> it = this.f8954a.iterator();
            int iT = 0;
            while (it.hasNext()) {
                iT += CodedOutputStream.S(i11, it.next().longValue());
            }
            Iterator<Integer> it2 = this.f8955b.iterator();
            while (it2.hasNext()) {
                iT += CodedOutputStream.n(i11, it2.next().intValue());
            }
            Iterator<Long> it3 = this.f8956c.iterator();
            while (it3.hasNext()) {
                iT += CodedOutputStream.p(i11, it3.next().longValue());
            }
            Iterator<ByteString> it4 = this.f8957d.iterator();
            while (it4.hasNext()) {
                iT += CodedOutputStream.h(i11, it4.next());
            }
            Iterator<b1> it5 = this.f8958e.iterator();
            while (it5.hasNext()) {
                iT += CodedOutputStream.t(i11, it5.next());
            }
            return iT;
        }

        public int q(int i11) {
            Iterator<ByteString> it = this.f8957d.iterator();
            int iH = 0;
            while (it.hasNext()) {
                iH += CodedOutputStream.H(i11, it.next());
            }
            return iH;
        }

        public List<Long> r() {
            return this.f8954a;
        }

        public void t(int i11, CodedOutputStream codedOutputStream) throws IOException {
            Iterator<ByteString> it = this.f8957d.iterator();
            while (it.hasNext()) {
                codedOutputStream.D0(i11, it.next());
            }
        }

        public void u(int i11, CodedOutputStream codedOutputStream) throws IOException {
            Iterator<Long> it = this.f8954a.iterator();
            while (it.hasNext()) {
                codedOutputStream.O0(i11, it.next().longValue());
            }
            Iterator<Integer> it2 = this.f8955b.iterator();
            while (it2.hasNext()) {
                codedOutputStream.o0(i11, it2.next().intValue());
            }
            Iterator<Long> it3 = this.f8956c.iterator();
            while (it3.hasNext()) {
                codedOutputStream.q0(i11, it3.next().longValue());
            }
            Iterator<ByteString> it4 = this.f8957d.iterator();
            while (it4.hasNext()) {
                codedOutputStream.i0(i11, it4.next());
            }
            Iterator<b1> it5 = this.f8958e.iterator();
            while (it5.hasNext()) {
                codedOutputStream.u0(i11, it5.next());
            }
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: UnknownFieldSet.java */
    public static final class d extends com.google.protobuf.c<b1> {
        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b1 k(k kVar, s sVar) throws InvalidProtocolBufferException {
            b bVarJ = b1.j();
            try {
                bVarJ.s(kVar);
                return bVarJ.b();
            } catch (InvalidProtocolBufferException e11) {
                throw e11.setUnfinishedMessage(bVarJ.b());
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(bVarJ.b());
            }
        }
    }

    private b1() {
        this.f8949a = null;
    }

    public static b1 f() {
        return f8947b;
    }

    public static b j() {
        return b.j();
    }

    public static b k(b1 b1Var) {
        return j().v(b1Var);
    }

    public static b1 n(ByteString byteString) throws InvalidProtocolBufferException {
        return j().r(byteString).build();
    }

    public Map<Integer, c> e() {
        return this.f8949a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1) && this.f8949a.equals(((b1) obj).f8949a);
    }

    @Override // com.google.protobuf.g0, com.google.protobuf.h0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b1 getDefaultInstanceForType() {
        return f8947b;
    }

    @Override // com.google.protobuf.f0
    public int getSerializedSize() {
        int iP = 0;
        for (Map.Entry<Integer, c> entry : this.f8949a.entrySet()) {
            iP += entry.getValue().p(entry.getKey().intValue());
        }
        return iP;
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final d getParserForType() {
        return f8948c;
    }

    public int hashCode() {
        return this.f8949a.hashCode();
    }

    public int i() {
        int iQ = 0;
        for (Map.Entry<Integer, c> entry : this.f8949a.entrySet()) {
            iQ += entry.getValue().q(entry.getKey().intValue());
        }
        return iQ;
    }

    @Override // com.google.protobuf.g0
    public boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return j();
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return j().v(this);
    }

    public void r(CodedOutputStream codedOutputStream) throws IOException {
        for (Map.Entry<Integer, c> entry : this.f8949a.entrySet()) {
            entry.getValue().t(entry.getKey().intValue(), codedOutputStream);
        }
    }

    @Override // com.google.protobuf.f0
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamA0 = CodedOutputStream.a0(bArr);
            writeTo(codedOutputStreamA0);
            codedOutputStreamA0.d();
            return bArr;
        } catch (IOException e11) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e11);
        }
    }

    @Override // com.google.protobuf.f0
    public ByteString toByteString() {
        try {
            ByteString.e eVarNewCodedBuilder = ByteString.newCodedBuilder(getSerializedSize());
            writeTo(eVarNewCodedBuilder.b());
            return eVarNewCodedBuilder.a();
        } catch (IOException e11) {
            throw new RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", e11);
        }
    }

    public String toString() {
        return TextFormat.q(this);
    }

    @Override // com.google.protobuf.f0
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (Map.Entry<Integer, c> entry : this.f8949a.entrySet()) {
            entry.getValue().u(entry.getKey().intValue(), codedOutputStream);
        }
    }

    b1(Map<Integer, c> map, Map<Integer, c> map2) {
        this.f8949a = map;
    }
}
