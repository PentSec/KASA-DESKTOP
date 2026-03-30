package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.EnumValue;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Option;
import com.google.protobuf.SourceContext;
import com.google.protobuf.a;
import com.google.protobuf.b1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Enum extends GeneratedMessageV3 implements h0 {
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private List<EnumValue> enumvalue_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private List<Option> options_;
    private SourceContext sourceContext_;
    private int syntax_;
    private static final Enum DEFAULT_INSTANCE = new Enum();
    private static final m0<Enum> PARSER = new a();

    static class a extends c<Enum> {
        a() {
        }

        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Enum k(k kVar, s sVar) throws InvalidProtocolBufferException {
            return new Enum(kVar, sVar, null);
        }
    }

    public static final class b extends GeneratedMessageV3.b<b> implements h0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8721e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f8722f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List<EnumValue> f8723g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private q0<EnumValue, EnumValue.b, o> f8724i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List<Option> f8725k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private q0<Option, Option.b, l0> f8726o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private SourceContext f8727p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private r0<SourceContext, SourceContext.b, t0> f8728q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f8729r;

        /* synthetic */ b(a aVar) {
            this();
        }

        private void d0() {
            if ((this.f8721e & 2) != 2) {
                this.f8723g = new ArrayList(this.f8723g);
                this.f8721e |= 2;
            }
        }

        private void e0() {
            if ((this.f8721e & 4) != 4) {
                this.f8725k = new ArrayList(this.f8725k);
                this.f8721e |= 4;
            }
        }

        private q0<EnumValue, EnumValue.b, o> g0() {
            if (this.f8724i == null) {
                this.f8724i = new q0<>(this.f8723g, (this.f8721e & 2) == 2, K(), P());
                this.f8723g = null;
            }
            return this.f8724i;
        }

        private q0<Option, Option.b, l0> h0() {
            if (this.f8726o == null) {
                this.f8726o = new q0<>(this.f8725k, (this.f8721e & 4) == 4, K(), P());
                this.f8725k = null;
            }
            return this.f8726o;
        }

        private void i0() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                g0();
                h0();
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.e M() {
            return a1.f8940f.e(Enum.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.c(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Enum build() {
            Enum enumB = b();
            if (enumB.isInitialized()) {
                return enumB;
            }
            throw a.AbstractC0172a.D(enumB);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public Enum b() {
            Enum r02 = new Enum(this, (a) null);
            r02.name_ = this.f8722f;
            q0<EnumValue, EnumValue.b, o> q0Var = this.f8724i;
            if (q0Var == null) {
                if ((this.f8721e & 2) == 2) {
                    this.f8723g = Collections.unmodifiableList(this.f8723g);
                    this.f8721e &= -3;
                }
                r02.enumvalue_ = this.f8723g;
            } else {
                r02.enumvalue_ = q0Var.d();
            }
            q0<Option, Option.b, l0> q0Var2 = this.f8726o;
            if (q0Var2 == null) {
                if ((this.f8721e & 4) == 4) {
                    this.f8725k = Collections.unmodifiableList(this.f8725k);
                    this.f8721e &= -5;
                }
                r02.options_ = this.f8725k;
            } else {
                r02.options_ = q0Var2.d();
            }
            r0<SourceContext, SourceContext.b, t0> r0Var = this.f8728q;
            if (r0Var == null) {
                r02.sourceContext_ = this.f8727p;
            } else {
                r02.sourceContext_ = (SourceContext) r0Var.b();
            }
            r02.syntax_ = this.f8729r;
            r02.bitField0_ = 0;
            S();
            return r02;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public b o() {
            return (b) super.o();
        }

        @Override // com.google.protobuf.g0, com.google.protobuf.h0
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public Enum getDefaultInstanceForType() {
            return Enum.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return a1.f8939e;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.protobuf.Enum.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.m0 r1 = com.google.protobuf.Enum.access$900()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                com.google.protobuf.Enum r3 = (com.google.protobuf.Enum) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                if (r3 == 0) goto L10
                r2.k0(r3)
            L10:
                return r2
            L11:
                r3 = move-exception
                goto L21
            L13:
                r3 = move-exception
                com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> L11
                com.google.protobuf.Enum r4 = (com.google.protobuf.Enum) r4     // Catch: java.lang.Throwable -> L11
                java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1f
                throw r3     // Catch: java.lang.Throwable -> L1f
            L1f:
                r3 = move-exception
                r0 = r4
            L21:
                if (r0 == 0) goto L26
                r2.k0(r0)
            L26:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Enum.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.Enum$b");
        }

        public b k0(Enum r42) {
            if (r42 == Enum.getDefaultInstance()) {
                return this;
            }
            if (!r42.getName().isEmpty()) {
                this.f8722f = r42.name_;
                T();
            }
            if (this.f8724i == null) {
                if (!r42.enumvalue_.isEmpty()) {
                    if (this.f8723g.isEmpty()) {
                        this.f8723g = r42.enumvalue_;
                        this.f8721e &= -3;
                    } else {
                        d0();
                        this.f8723g.addAll(r42.enumvalue_);
                    }
                    T();
                }
            } else if (!r42.enumvalue_.isEmpty()) {
                if (this.f8724i.i()) {
                    this.f8724i.e();
                    this.f8724i = null;
                    this.f8723g = r42.enumvalue_;
                    this.f8721e &= -3;
                    this.f8724i = GeneratedMessageV3.alwaysUseFieldBuilders ? g0() : null;
                } else {
                    this.f8724i.b(r42.enumvalue_);
                }
            }
            if (this.f8726o == null) {
                if (!r42.options_.isEmpty()) {
                    if (this.f8725k.isEmpty()) {
                        this.f8725k = r42.options_;
                        this.f8721e &= -5;
                    } else {
                        e0();
                        this.f8725k.addAll(r42.options_);
                    }
                    T();
                }
            } else if (!r42.options_.isEmpty()) {
                if (this.f8726o.i()) {
                    this.f8726o.e();
                    this.f8726o = null;
                    this.f8725k = r42.options_;
                    this.f8721e &= -5;
                    this.f8726o = GeneratedMessageV3.alwaysUseFieldBuilders ? h0() : null;
                } else {
                    this.f8726o.b(r42.options_);
                }
            }
            if (r42.hasSourceContext()) {
                m0(r42.getSourceContext());
            }
            if (r42.syntax_ != 0) {
                p0(r42.getSyntaxValue());
            }
            Q(r42.unknownFields);
            T();
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public b x(e0 e0Var) {
            if (e0Var instanceof Enum) {
                return k0((Enum) e0Var);
            }
            super.x(e0Var);
            return this;
        }

        public b m0(SourceContext sourceContext) {
            r0<SourceContext, SourceContext.b, t0> r0Var = this.f8728q;
            if (r0Var == null) {
                SourceContext sourceContext2 = this.f8727p;
                if (sourceContext2 != null) {
                    this.f8727p = SourceContext.newBuilder(sourceContext2).h0(sourceContext).b();
                } else {
                    this.f8727p = sourceContext;
                }
                T();
            } else {
                r0Var.e(sourceContext);
            }
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public final b Q(b1 b1Var) {
            return (b) super.Q(b1Var);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.e0(fieldDescriptor, obj);
        }

        public b p0(int i11) {
            this.f8729r = i11;
            T();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public final b a0(b1 b1Var) {
            return (b) super.X(b1Var);
        }

        /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private b() {
            this.f8722f = "";
            this.f8723g = Collections.emptyList();
            this.f8725k = Collections.emptyList();
            this.f8727p = null;
            this.f8729r = 0;
            i0();
        }

        private b(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f8722f = "";
            this.f8723g = Collections.emptyList();
            this.f8725k = Collections.emptyList();
            this.f8727p = null;
            this.f8729r = 0;
            i0();
        }
    }

    /* synthetic */ Enum(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
        this(kVar, sVar);
    }

    public static Enum getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.b getDescriptor() {
        return a1.f8939e;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Enum parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Enum) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Enum parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.j(byteBuffer);
    }

    public static m0<Enum> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Enum)) {
            return super.equals(obj);
        }
        Enum r52 = (Enum) obj;
        boolean z11 = (((getName().equals(r52.getName())) && getEnumvalueList().equals(r52.getEnumvalueList())) && getOptionsList().equals(r52.getOptionsList())) && hasSourceContext() == r52.hasSourceContext();
        if (hasSourceContext()) {
            z11 = z11 && getSourceContext().equals(r52.getSourceContext());
        }
        return (z11 && this.syntax_ == r52.syntax_) && this.unknownFields.equals(r52.unknownFields);
    }

    public EnumValue getEnumvalue(int i11) {
        return this.enumvalue_.get(i11);
    }

    public int getEnumvalueCount() {
        return this.enumvalue_.size();
    }

    public List<EnumValue> getEnumvalueList() {
        return this.enumvalue_;
    }

    public o getEnumvalueOrBuilder(int i11) {
        return this.enumvalue_.get(i11);
    }

    public List<? extends o> getEnumvalueOrBuilderList() {
        return this.enumvalue_;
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
    public m0<Enum> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) + 0 : 0;
        for (int i12 = 0; i12 < this.enumvalue_.size(); i12++) {
            iComputeStringSize += CodedOutputStream.E(2, this.enumvalue_.get(i12));
        }
        for (int i13 = 0; i13 < this.options_.size(); i13++) {
            iComputeStringSize += CodedOutputStream.E(3, this.options_.get(i13));
        }
        if (this.sourceContext_ != null) {
            iComputeStringSize += CodedOutputStream.E(4, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            iComputeStringSize += CodedOutputStream.l(5, this.syntax_);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public SourceContext getSourceContext() {
        SourceContext sourceContext = this.sourceContext_;
        return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
    }

    public t0 getSourceContextOrBuilder() {
        return getSourceContext();
    }

    public Syntax getSyntax() {
        Syntax syntaxValueOf = Syntax.valueOf(this.syntax_);
        return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
    }

    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
    public final b1 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasSourceContext() {
        return this.sourceContext_ != null;
    }

    @Override // com.google.protobuf.a
    public int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode();
        if (getEnumvalueCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getEnumvalueList().hashCode();
        }
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getOptionsList().hashCode();
        }
        if (hasSourceContext()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getSourceContext().hashCode();
        }
        int iHashCode2 = (((((iHashCode * 37) + 5) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
        return a1.f8940f.e(Enum.class, b.class);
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
        for (int i11 = 0; i11 < this.enumvalue_.size(); i11++) {
            codedOutputStream.A0(2, this.enumvalue_.get(i11));
        }
        for (int i12 = 0; i12 < this.options_.size(); i12++) {
            codedOutputStream.A0(3, this.options_.get(i12));
        }
        if (this.sourceContext_ != null) {
            codedOutputStream.A0(4, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            codedOutputStream.m0(5, this.syntax_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Enum(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static b newBuilder(Enum r12) {
        return DEFAULT_INSTANCE.toBuilder().k0(r12);
    }

    public static Enum parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
        return PARSER.m(byteBuffer, sVar);
    }

    private Enum(GeneratedMessageV3.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Enum parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
        return (Enum) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
    }

    public static Enum parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.c(byteString);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
    public Enum getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).k0(this);
    }

    public static Enum parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        return PARSER.b(byteString, sVar);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b newBuilderForType() {
        return newBuilder();
    }

    private Enum() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.enumvalue_ = Collections.emptyList();
        this.options_ = Collections.emptyList();
        this.syntax_ = 0;
    }

    public static Enum parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.GeneratedMessageV3
    public b newBuilderForType(GeneratedMessageV3.c cVar) {
        return new b(cVar, null);
    }

    public static Enum parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
        return PARSER.n(bArr, sVar);
    }

    public static Enum parseFrom(InputStream inputStream) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Enum parseFrom(InputStream inputStream, s sVar) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
    }

    private Enum(k kVar, s sVar) throws InvalidProtocolBufferException {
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
                    int I = kVar.I();
                    if (I != 0) {
                        if (I == 10) {
                            this.name_ = kVar.H();
                        } else if (I == 18) {
                            if ((i11 & 2) != 2) {
                                this.enumvalue_ = new ArrayList();
                                i11 |= 2;
                            }
                            this.enumvalue_.add((EnumValue) kVar.y(EnumValue.parser(), sVar));
                        } else if (I == 26) {
                            if ((i11 & 4) != 4) {
                                this.options_ = new ArrayList();
                                i11 |= 4;
                            }
                            this.options_.add((Option) kVar.y(Option.parser(), sVar));
                        } else if (I == 34) {
                            SourceContext sourceContext = this.sourceContext_;
                            SourceContext.b builder = sourceContext != null ? sourceContext.toBuilder() : null;
                            SourceContext sourceContext2 = (SourceContext) kVar.y(SourceContext.parser(), sVar);
                            this.sourceContext_ = sourceContext2;
                            if (builder != null) {
                                builder.h0(sourceContext2);
                                this.sourceContext_ = builder.b();
                            }
                        } else if (I != 40) {
                            if (!parseUnknownFieldProto3(kVar, bVarJ, sVar, I)) {
                            }
                        } else {
                            this.syntax_ = kVar.r();
                        }
                    }
                    z11 = true;
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                }
            } finally {
                if ((i11 & 2) == 2) {
                    this.enumvalue_ = Collections.unmodifiableList(this.enumvalue_);
                }
                if ((i11 & 4) == 4) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = bVarJ.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static Enum parseFrom(k kVar) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
    }

    public static Enum parseFrom(k kVar, s sVar) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
    }
}
