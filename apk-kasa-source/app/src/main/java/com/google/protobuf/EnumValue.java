package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Option;
import com.google.protobuf.a;
import com.google.protobuf.b1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class EnumValue extends GeneratedMessageV3 implements o {
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NUMBER_FIELD_NUMBER = 2;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private int number_;
    private List<Option> options_;
    private static final EnumValue DEFAULT_INSTANCE = new EnumValue();
    private static final m0<EnumValue> PARSER = new a();

    static class a extends c<EnumValue> {
        a() {
        }

        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public EnumValue k(k kVar, s sVar) throws InvalidProtocolBufferException {
            return new EnumValue(kVar, sVar, null);
        }
    }

    public static final class b extends GeneratedMessageV3.b<b> implements o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8730e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f8731f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8732g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<Option> f8733i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private q0<Option, Option.b, l0> f8734k;

        /* synthetic */ b(a aVar) {
            this();
        }

        private void d0() {
            if ((this.f8730e & 4) != 4) {
                this.f8733i = new ArrayList(this.f8733i);
                this.f8730e |= 4;
            }
        }

        private q0<Option, Option.b, l0> f0() {
            if (this.f8734k == null) {
                this.f8734k = new q0<>(this.f8733i, (this.f8730e & 4) == 4, K(), P());
                this.f8733i = null;
            }
            return this.f8734k;
        }

        private void g0() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                f0();
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.e M() {
            return a1.f8942h.e(EnumValue.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.c(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public EnumValue build() {
            EnumValue enumValueB = b();
            if (enumValueB.isInitialized()) {
                return enumValueB;
            }
            throw a.AbstractC0172a.D(enumValueB);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public EnumValue b() {
            EnumValue enumValue = new EnumValue(this, (a) null);
            enumValue.name_ = this.f8731f;
            enumValue.number_ = this.f8732g;
            q0<Option, Option.b, l0> q0Var = this.f8734k;
            if (q0Var == null) {
                if ((this.f8730e & 4) == 4) {
                    this.f8733i = Collections.unmodifiableList(this.f8733i);
                    this.f8730e &= -5;
                }
                enumValue.options_ = this.f8733i;
            } else {
                enumValue.options_ = q0Var.d();
            }
            enumValue.bitField0_ = 0;
            S();
            return enumValue;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public b o() {
            return (b) super.o();
        }

        @Override // com.google.protobuf.g0, com.google.protobuf.h0
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public EnumValue getDefaultInstanceForType() {
            return EnumValue.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return a1.f8941g;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.protobuf.EnumValue.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.m0 r1 = com.google.protobuf.EnumValue.access$700()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                com.google.protobuf.EnumValue r3 = (com.google.protobuf.EnumValue) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                if (r3 == 0) goto L10
                r2.i0(r3)
            L10:
                return r2
            L11:
                r3 = move-exception
                goto L21
            L13:
                r3 = move-exception
                com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> L11
                com.google.protobuf.EnumValue r4 = (com.google.protobuf.EnumValue) r4     // Catch: java.lang.Throwable -> L11
                java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1f
                throw r3     // Catch: java.lang.Throwable -> L1f
            L1f:
                r3 = move-exception
                r0 = r4
            L21:
                if (r0 == 0) goto L26
                r2.i0(r0)
            L26:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.EnumValue.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.EnumValue$b");
        }

        public b i0(EnumValue enumValue) {
            if (enumValue == EnumValue.getDefaultInstance()) {
                return this;
            }
            if (!enumValue.getName().isEmpty()) {
                this.f8731f = enumValue.name_;
                T();
            }
            if (enumValue.getNumber() != 0) {
                m0(enumValue.getNumber());
            }
            if (this.f8734k == null) {
                if (!enumValue.options_.isEmpty()) {
                    if (this.f8733i.isEmpty()) {
                        this.f8733i = enumValue.options_;
                        this.f8730e &= -5;
                    } else {
                        d0();
                        this.f8733i.addAll(enumValue.options_);
                    }
                    T();
                }
            } else if (!enumValue.options_.isEmpty()) {
                if (this.f8734k.i()) {
                    this.f8734k.e();
                    this.f8734k = null;
                    this.f8733i = enumValue.options_;
                    this.f8730e &= -5;
                    this.f8734k = GeneratedMessageV3.alwaysUseFieldBuilders ? f0() : null;
                } else {
                    this.f8734k.b(enumValue.options_);
                }
            }
            Q(enumValue.unknownFields);
            T();
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public b x(e0 e0Var) {
            if (e0Var instanceof EnumValue) {
                return i0((EnumValue) e0Var);
            }
            super.x(e0Var);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public final b Q(b1 b1Var) {
            return (b) super.Q(b1Var);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.e0(fieldDescriptor, obj);
        }

        public b m0(int i11) {
            this.f8732g = i11;
            T();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public final b a0(b1 b1Var) {
            return (b) super.X(b1Var);
        }

        /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private b() {
            this.f8731f = "";
            this.f8733i = Collections.emptyList();
            g0();
        }

        private b(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f8731f = "";
            this.f8733i = Collections.emptyList();
            g0();
        }
    }

    /* synthetic */ EnumValue(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
        this(kVar, sVar);
    }

    public static EnumValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.b getDescriptor() {
        return a1.f8941g;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static EnumValue parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (EnumValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EnumValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.j(byteBuffer);
    }

    public static m0<EnumValue> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EnumValue)) {
            return super.equals(obj);
        }
        EnumValue enumValue = (EnumValue) obj;
        return (((getName().equals(enumValue.getName())) && getNumber() == enumValue.getNumber()) && getOptionsList().equals(enumValue.getOptionsList())) && this.unknownFields.equals(enumValue.unknownFields);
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

    public int getNumber() {
        return this.number_;
    }

    public Option getOptions(int i11) {
        return this.options_.get(i11);
    }

    public int getOptionsCount() {
        return this.options_.size();
    }

    public List<Option> getOptionsList() {
        return this.options_;
    }

    public l0 getOptionsOrBuilder(int i11) {
        return this.options_.get(i11);
    }

    public List<? extends l0> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public m0<EnumValue> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) + 0 : 0;
        int i12 = this.number_;
        if (i12 != 0) {
            iComputeStringSize += CodedOutputStream.v(2, i12);
        }
        for (int i13 = 0; i13 < this.options_.size(); i13++) {
            iComputeStringSize += CodedOutputStream.E(3, this.options_.get(i13));
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
    public final b1 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.a
    public int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getNumber();
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getOptionsList().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
        return a1.f8942h.e(EnumValue.class, b.class);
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
        int i11 = this.number_;
        if (i11 != 0) {
            codedOutputStream.w0(2, i11);
        }
        for (int i12 = 0; i12 < this.options_.size(); i12++) {
            codedOutputStream.A0(3, this.options_.get(i12));
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ EnumValue(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static b newBuilder(EnumValue enumValue) {
        return DEFAULT_INSTANCE.toBuilder().i0(enumValue);
    }

    public static EnumValue parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
        return PARSER.m(byteBuffer, sVar);
    }

    private EnumValue(GeneratedMessageV3.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static EnumValue parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
        return (EnumValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
    }

    public static EnumValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.c(byteString);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
    public EnumValue getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
    }

    public static EnumValue parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        return PARSER.b(byteString, sVar);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b newBuilderForType() {
        return newBuilder();
    }

    private EnumValue() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.number_ = 0;
        this.options_ = Collections.emptyList();
    }

    public static EnumValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.GeneratedMessageV3
    public b newBuilderForType(GeneratedMessageV3.c cVar) {
        return new b(cVar, null);
    }

    public static EnumValue parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
        return PARSER.n(bArr, sVar);
    }

    public static EnumValue parseFrom(InputStream inputStream) throws IOException {
        return (EnumValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EnumValue parseFrom(InputStream inputStream, s sVar) throws IOException {
        return (EnumValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
    }

    private EnumValue(k kVar, s sVar) throws InvalidProtocolBufferException {
        this();
        sVar.getClass();
        b1.b bVarJ = b1.j();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (z11) {
                break;
            }
            try {
                try {
                    try {
                        int I = kVar.I();
                        if (I != 0) {
                            if (I == 10) {
                                this.name_ = kVar.H();
                            } else if (I == 16) {
                                this.number_ = kVar.w();
                            } else if (I != 26) {
                                if (!parseUnknownFieldProto3(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if ((i11 & 4) != 4) {
                                    this.options_ = new ArrayList();
                                    i11 |= 4;
                                }
                                this.options_.add((Option) kVar.y(Option.parser(), sVar));
                            }
                        }
                        z11 = true;
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                    }
                } catch (InvalidProtocolBufferException e12) {
                    throw e12.setUnfinishedMessage(this);
                }
            } finally {
                if ((i11 & 4) == 4) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = bVarJ.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static EnumValue parseFrom(k kVar) throws IOException {
        return (EnumValue) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
    }

    public static EnumValue parseFrom(k kVar, s sVar) throws IOException {
        return (EnumValue) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
    }
}
