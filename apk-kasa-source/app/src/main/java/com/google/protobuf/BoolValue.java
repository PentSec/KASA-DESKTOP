package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.a;
import com.google.protobuf.b1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class BoolValue extends GeneratedMessageV3 implements h0 {
    private static final BoolValue DEFAULT_INSTANCE = new BoolValue();
    private static final m0<BoolValue> PARSER = new a();
    public static final int VALUE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private boolean value_;

    static class a extends c<BoolValue> {
        a() {
        }

        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public BoolValue k(k kVar, s sVar) throws InvalidProtocolBufferException {
            return new BoolValue(kVar, sVar, null);
        }
    }

    public static final class b extends GeneratedMessageV3.b<b> implements h0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8416e;

        /* synthetic */ b(a aVar) {
            this();
        }

        private void e0() {
            boolean z11 = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.e M() {
            return f1.f9050n.e(BoolValue.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.c(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public BoolValue build() {
            BoolValue boolValueB = b();
            if (boolValueB.isInitialized()) {
                return boolValueB;
            }
            throw a.AbstractC0172a.D(boolValueB);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public BoolValue b() {
            BoolValue boolValue = new BoolValue(this, (a) null);
            boolValue.value_ = this.f8416e;
            S();
            return boolValue;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public b o() {
            return (b) super.o();
        }

        @Override // com.google.protobuf.g0, com.google.protobuf.h0
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public BoolValue getDefaultInstanceForType() {
            return BoolValue.getDefaultInstance();
        }

        public b f0(BoolValue boolValue) {
            if (boolValue == BoolValue.getDefaultInstance()) {
                return this;
            }
            if (boolValue.getValue()) {
                l0(boolValue.getValue());
            }
            Q(boolValue.unknownFields);
            T();
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.protobuf.BoolValue.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.m0 r1 = com.google.protobuf.BoolValue.access$400()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                com.google.protobuf.BoolValue r3 = (com.google.protobuf.BoolValue) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                if (r3 == 0) goto L10
                r2.f0(r3)
            L10:
                return r2
            L11:
                r3 = move-exception
                goto L21
            L13:
                r3 = move-exception
                com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> L11
                com.google.protobuf.BoolValue r4 = (com.google.protobuf.BoolValue) r4     // Catch: java.lang.Throwable -> L11
                java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1f
                throw r3     // Catch: java.lang.Throwable -> L1f
            L1f:
                r3 = move-exception
                r0 = r4
            L21:
                if (r0 == 0) goto L26
                r2.f0(r0)
            L26:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.BoolValue.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.BoolValue$b");
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return f1.f9049m;
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public b x(e0 e0Var) {
            if (e0Var instanceof BoolValue) {
                return f0((BoolValue) e0Var);
            }
            super.x(e0Var);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public final b Q(b1 b1Var) {
            return (b) super.Q(b1Var);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.e0(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public final b a0(b1 b1Var) {
            return (b) super.X(b1Var);
        }

        public b l0(boolean z11) {
            this.f8416e = z11;
            T();
            return this;
        }

        /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private b() {
            e0();
        }

        private b(GeneratedMessageV3.c cVar) {
            super(cVar);
            e0();
        }
    }

    /* synthetic */ BoolValue(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
        this(kVar, sVar);
    }

    public static BoolValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.b getDescriptor() {
        return f1.f9049m;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static BoolValue of(boolean z11) {
        return newBuilder().l0(z11).build();
    }

    public static BoolValue parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BoolValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static BoolValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.j(byteBuffer);
    }

    public static m0<BoolValue> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BoolValue)) {
            return super.equals(obj);
        }
        BoolValue boolValue = (BoolValue) obj;
        return (getValue() == boolValue.getValue()) && this.unknownFields.equals(boolValue.unknownFields);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public m0<BoolValue> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        boolean z11 = this.value_;
        int iE = (z11 ? 0 + CodedOutputStream.e(1, z11) : 0) + this.unknownFields.getSerializedSize();
        this.memoizedSize = iE;
        return iE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
    public final b1 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean getValue() {
        return this.value_;
    }

    @Override // com.google.protobuf.a
    public int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + w.d(getValue())) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
        return f1.f9050n.e(BoolValue.class, b.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
    public final boolean isInitialized() {
        byte b11 = this.memoizedIsInitialized;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        boolean z11 = this.value_;
        if (z11) {
            codedOutputStream.e0(1, z11);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ BoolValue(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static b newBuilder(BoolValue boolValue) {
        return DEFAULT_INSTANCE.toBuilder().f0(boolValue);
    }

    public static BoolValue parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
        return PARSER.m(byteBuffer, sVar);
    }

    private BoolValue(GeneratedMessageV3.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static BoolValue parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
        return (BoolValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
    }

    public static BoolValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.c(byteString);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
    public BoolValue getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).f0(this);
    }

    public static BoolValue parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        return PARSER.b(byteString, sVar);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b newBuilderForType() {
        return newBuilder();
    }

    private BoolValue() {
        this.memoizedIsInitialized = (byte) -1;
        this.value_ = false;
    }

    public static BoolValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.GeneratedMessageV3
    public b newBuilderForType(GeneratedMessageV3.c cVar) {
        return new b(cVar, null);
    }

    public static BoolValue parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
        return PARSER.n(bArr, sVar);
    }

    public static BoolValue parseFrom(InputStream inputStream) throws IOException {
        return (BoolValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private BoolValue(k kVar, s sVar) throws InvalidProtocolBufferException {
        this();
        sVar.getClass();
        b1.b bVarJ = b1.j();
        boolean z11 = false;
        while (!z11) {
            try {
                try {
                    int I = kVar.I();
                    if (I != 0) {
                        if (I != 8) {
                            if (!parseUnknownFieldProto3(kVar, bVarJ, sVar, I)) {
                            }
                        } else {
                            this.value_ = kVar.o();
                        }
                    }
                    z11 = true;
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                }
            } finally {
                this.unknownFields = bVarJ.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static BoolValue parseFrom(InputStream inputStream, s sVar) throws IOException {
        return (BoolValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
    }

    public static BoolValue parseFrom(k kVar) throws IOException {
        return (BoolValue) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
    }

    public static BoolValue parseFrom(k kVar, s sVar) throws IOException {
        return (BoolValue) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
    }
}
