package com.google.protobuf;

import com.google.protobuf.Any;
import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.a;
import com.google.protobuf.b1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class Option extends GeneratedMessageV3 implements l0 {
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private Any value_;
    private static final Option DEFAULT_INSTANCE = new Option();
    private static final m0<Option> PARSER = new a();

    static class a extends c<Option> {
        a() {
        }

        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Option k(k kVar, s sVar) throws InvalidProtocolBufferException {
            return new Option(kVar, sVar, null);
        }
    }

    public static final class b extends GeneratedMessageV3.b<b> implements l0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f8875e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Any f8876f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private r0<Any, Any.b, f> f8877g;

        /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private void e0() {
            boolean z11 = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.e M() {
            return a1.f8944j.e(Option.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.c(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Option build() {
            Option optionB = b();
            if (optionB.isInitialized()) {
                return optionB;
            }
            throw a.AbstractC0172a.D(optionB);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public Option b() {
            Option option = new Option(this, (a) null);
            option.name_ = this.f8875e;
            r0<Any, Any.b, f> r0Var = this.f8877g;
            if (r0Var == null) {
                option.value_ = this.f8876f;
            } else {
                option.value_ = (Any) r0Var.b();
            }
            S();
            return option;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public b o() {
            return (b) super.o();
        }

        @Override // com.google.protobuf.g0, com.google.protobuf.h0
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public Option getDefaultInstanceForType() {
            return Option.getDefaultInstance();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.protobuf.Option.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.m0 r1 = com.google.protobuf.Option.access$500()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                com.google.protobuf.Option r3 = (com.google.protobuf.Option) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                if (r3 == 0) goto L10
                r2.h0(r3)
            L10:
                return r2
            L11:
                r3 = move-exception
                goto L21
            L13:
                r3 = move-exception
                com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> L11
                com.google.protobuf.Option r4 = (com.google.protobuf.Option) r4     // Catch: java.lang.Throwable -> L11
                java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1f
                throw r3     // Catch: java.lang.Throwable -> L1f
            L1f:
                r3 = move-exception
                r0 = r4
            L21:
                if (r0 == 0) goto L26
                r2.h0(r0)
            L26:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Option.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.Option$b");
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public b x(e0 e0Var) {
            if (e0Var instanceof Option) {
                return h0((Option) e0Var);
            }
            super.x(e0Var);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return a1.f8943i;
        }

        public b h0(Option option) {
            if (option == Option.getDefaultInstance()) {
                return this;
            }
            if (!option.getName().isEmpty()) {
                this.f8875e = option.name_;
                T();
            }
            if (option.hasValue()) {
                j0(option.getValue());
            }
            Q(option.unknownFields);
            T();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public final b Q(b1 b1Var) {
            return (b) super.Q(b1Var);
        }

        public b j0(Any any) {
            r0<Any, Any.b, f> r0Var = this.f8877g;
            if (r0Var == null) {
                Any any2 = this.f8876f;
                if (any2 != null) {
                    this.f8876f = Any.newBuilder(any2).f0(any).b();
                } else {
                    this.f8876f = any;
                }
                T();
            } else {
                r0Var.e(any);
            }
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.e0(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public final b a0(b1 b1Var) {
            return (b) super.X(b1Var);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
            this.f8875e = "";
            this.f8876f = null;
            e0();
        }

        private b(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f8875e = "";
            this.f8876f = null;
            e0();
        }
    }

    /* synthetic */ Option(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
        this(kVar, sVar);
    }

    public static Option getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.b getDescriptor() {
        return a1.f8943i;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Option parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Option) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Option parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.j(byteBuffer);
    }

    public static m0<Option> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Option)) {
            return super.equals(obj);
        }
        Option option = (Option) obj;
        boolean z11 = (getName().equals(option.getName())) && hasValue() == option.hasValue();
        if (hasValue()) {
            z11 = z11 && getValue().equals(option.getValue());
        }
        return z11 && this.unknownFields.equals(option.unknownFields);
    }

    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.name_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public m0<Option> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        int iComputeStringSize = getNameBytes().isEmpty() ? 0 : 0 + GeneratedMessageV3.computeStringSize(1, this.name_);
        if (this.value_ != null) {
            iComputeStringSize += CodedOutputStream.E(2, getValue());
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
    public final b1 getUnknownFields() {
        return this.unknownFields;
    }

    public Any getValue() {
        Any any = this.value_;
        return any == null ? Any.getDefaultInstance() : any;
    }

    public f getValueOrBuilder() {
        return getValue();
    }

    public boolean hasValue() {
        return this.value_ != null;
    }

    @Override // com.google.protobuf.a
    public int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode();
        if (hasValue()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getValue().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
        return a1.f8944j.e(Option.class, b.class);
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
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
        }
        if (this.value_ != null) {
            codedOutputStream.A0(2, getValue());
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Option(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static b newBuilder(Option option) {
        return DEFAULT_INSTANCE.toBuilder().h0(option);
    }

    public static Option parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
        return PARSER.m(byteBuffer, sVar);
    }

    private Option(GeneratedMessageV3.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Option parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
        return (Option) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
    }

    public static Option parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.c(byteString);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
    public Option getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).h0(this);
    }

    public static Option parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        return PARSER.b(byteString, sVar);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b newBuilderForType() {
        return newBuilder();
    }

    private Option() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
    }

    public static Option parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.GeneratedMessageV3
    public b newBuilderForType(GeneratedMessageV3.c cVar) {
        return new b(cVar, null);
    }

    public static Option parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
        return PARSER.n(bArr, sVar);
    }

    public static Option parseFrom(InputStream inputStream) throws IOException {
        return (Option) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private Option(k kVar, s sVar) throws InvalidProtocolBufferException {
        this();
        sVar.getClass();
        b1.b bVarJ = b1.j();
        boolean z11 = false;
        while (!z11) {
            try {
                try {
                    int I = kVar.I();
                    if (I != 0) {
                        if (I == 10) {
                            this.name_ = kVar.H();
                        } else if (I != 18) {
                            if (!parseUnknownFieldProto3(kVar, bVarJ, sVar, I)) {
                            }
                        } else {
                            Any any = this.value_;
                            Any.b builder = any != null ? any.toBuilder() : null;
                            Any any2 = (Any) kVar.y(Any.parser(), sVar);
                            this.value_ = any2;
                            if (builder != null) {
                                builder.f0(any2);
                                this.value_ = builder.b();
                            }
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

    public static Option parseFrom(InputStream inputStream, s sVar) throws IOException {
        return (Option) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
    }

    public static Option parseFrom(k kVar) throws IOException {
        return (Option) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
    }

    public static Option parseFrom(k kVar, s sVar) throws IOException {
        return (Option) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
    }
}
