package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Field;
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
public final class Type extends GeneratedMessageV3 implements h0 {
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private List<Field> fields_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private a0 oneofs_;
    private List<Option> options_;
    private SourceContext sourceContext_;
    private int syntax_;
    private static final Type DEFAULT_INSTANCE = new Type();
    private static final m0<Type> PARSER = new a();

    static class a extends c<Type> {
        a() {
        }

        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Type k(k kVar, s sVar) throws InvalidProtocolBufferException {
            return new Type(kVar, sVar, null);
        }
    }

    public static final class b extends GeneratedMessageV3.b<b> implements h0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8911e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f8912f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List<Field> f8913g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private q0<Field, Field.b, u> f8914i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private a0 f8915k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private List<Option> f8916o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private q0<Option, Option.b, l0> f8917p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private SourceContext f8918q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private r0<SourceContext, SourceContext.b, t0> f8919r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f8920s;

        /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private void d0() {
            if ((this.f8911e & 2) != 2) {
                this.f8913g = new ArrayList(this.f8913g);
                this.f8911e |= 2;
            }
        }

        private void e0() {
            if ((this.f8911e & 4) != 4) {
                this.f8915k = new z(this.f8915k);
                this.f8911e |= 4;
            }
        }

        private void f0() {
            if ((this.f8911e & 8) != 8) {
                this.f8916o = new ArrayList(this.f8916o);
                this.f8911e |= 8;
            }
        }

        private q0<Field, Field.b, u> h0() {
            if (this.f8914i == null) {
                this.f8914i = new q0<>(this.f8913g, (this.f8911e & 2) == 2, K(), P());
                this.f8913g = null;
            }
            return this.f8914i;
        }

        private q0<Option, Option.b, l0> i0() {
            if (this.f8917p == null) {
                this.f8917p = new q0<>(this.f8916o, (this.f8911e & 8) == 8, K(), P());
                this.f8916o = null;
            }
            return this.f8917p;
        }

        private void j0() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                h0();
                i0();
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.e M() {
            return a1.f8936b.e(Type.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.c(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Type build() {
            Type typeB = b();
            if (typeB.isInitialized()) {
                return typeB;
            }
            throw a.AbstractC0172a.D(typeB);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public Type b() {
            Type type = new Type(this, (a) null);
            type.name_ = this.f8912f;
            q0<Field, Field.b, u> q0Var = this.f8914i;
            if (q0Var == null) {
                if ((this.f8911e & 2) == 2) {
                    this.f8913g = Collections.unmodifiableList(this.f8913g);
                    this.f8911e &= -3;
                }
                type.fields_ = this.f8913g;
            } else {
                type.fields_ = q0Var.d();
            }
            if ((this.f8911e & 4) == 4) {
                this.f8915k = this.f8915k.w();
                this.f8911e &= -5;
            }
            type.oneofs_ = this.f8915k;
            q0<Option, Option.b, l0> q0Var2 = this.f8917p;
            if (q0Var2 == null) {
                if ((this.f8911e & 8) == 8) {
                    this.f8916o = Collections.unmodifiableList(this.f8916o);
                    this.f8911e &= -9;
                }
                type.options_ = this.f8916o;
            } else {
                type.options_ = q0Var2.d();
            }
            r0<SourceContext, SourceContext.b, t0> r0Var = this.f8919r;
            if (r0Var == null) {
                type.sourceContext_ = this.f8918q;
            } else {
                type.sourceContext_ = (SourceContext) r0Var.b();
            }
            type.syntax_ = this.f8920s;
            type.bitField0_ = 0;
            S();
            return type;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public b o() {
            return (b) super.o();
        }

        @Override // com.google.protobuf.g0, com.google.protobuf.h0
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public Type getDefaultInstanceForType() {
            return Type.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return a1.f8935a;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.protobuf.Type.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.m0 r1 = com.google.protobuf.Type.access$1000()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                com.google.protobuf.Type r3 = (com.google.protobuf.Type) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                if (r3 == 0) goto L10
                r2.m0(r3)
            L10:
                return r2
            L11:
                r3 = move-exception
                goto L21
            L13:
                r3 = move-exception
                com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> L11
                com.google.protobuf.Type r4 = (com.google.protobuf.Type) r4     // Catch: java.lang.Throwable -> L11
                java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1f
                throw r3     // Catch: java.lang.Throwable -> L1f
            L1f:
                r3 = move-exception
                r0 = r4
            L21:
                if (r0 == 0) goto L26
                r2.m0(r0)
            L26:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Type.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.Type$b");
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public b x(e0 e0Var) {
            if (e0Var instanceof Type) {
                return m0((Type) e0Var);
            }
            super.x(e0Var);
            return this;
        }

        public b m0(Type type) {
            if (type == Type.getDefaultInstance()) {
                return this;
            }
            if (!type.getName().isEmpty()) {
                this.f8912f = type.name_;
                T();
            }
            if (this.f8914i == null) {
                if (!type.fields_.isEmpty()) {
                    if (this.f8913g.isEmpty()) {
                        this.f8913g = type.fields_;
                        this.f8911e &= -3;
                    } else {
                        d0();
                        this.f8913g.addAll(type.fields_);
                    }
                    T();
                }
            } else if (!type.fields_.isEmpty()) {
                if (this.f8914i.i()) {
                    this.f8914i.e();
                    this.f8914i = null;
                    this.f8913g = type.fields_;
                    this.f8911e &= -3;
                    this.f8914i = GeneratedMessageV3.alwaysUseFieldBuilders ? h0() : null;
                } else {
                    this.f8914i.b(type.fields_);
                }
            }
            if (!type.oneofs_.isEmpty()) {
                if (this.f8915k.isEmpty()) {
                    this.f8915k = type.oneofs_;
                    this.f8911e &= -5;
                } else {
                    e0();
                    this.f8915k.addAll(type.oneofs_);
                }
                T();
            }
            if (this.f8917p == null) {
                if (!type.options_.isEmpty()) {
                    if (this.f8916o.isEmpty()) {
                        this.f8916o = type.options_;
                        this.f8911e &= -9;
                    } else {
                        f0();
                        this.f8916o.addAll(type.options_);
                    }
                    T();
                }
            } else if (!type.options_.isEmpty()) {
                if (this.f8917p.i()) {
                    this.f8917p.e();
                    this.f8917p = null;
                    this.f8916o = type.options_;
                    this.f8911e &= -9;
                    this.f8917p = GeneratedMessageV3.alwaysUseFieldBuilders ? i0() : null;
                } else {
                    this.f8917p.b(type.options_);
                }
            }
            if (type.hasSourceContext()) {
                n0(type.getSourceContext());
            }
            if (type.syntax_ != 0) {
                q0(type.getSyntaxValue());
            }
            Q(type.unknownFields);
            T();
            return this;
        }

        public b n0(SourceContext sourceContext) {
            r0<SourceContext, SourceContext.b, t0> r0Var = this.f8919r;
            if (r0Var == null) {
                SourceContext sourceContext2 = this.f8918q;
                if (sourceContext2 != null) {
                    this.f8918q = SourceContext.newBuilder(sourceContext2).h0(sourceContext).b();
                } else {
                    this.f8918q = sourceContext;
                }
                T();
            } else {
                r0Var.e(sourceContext);
            }
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public final b Q(b1 b1Var) {
            return (b) super.Q(b1Var);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.e0(fieldDescriptor, obj);
        }

        public b q0(int i11) {
            this.f8920s = i11;
            T();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public final b a0(b1 b1Var) {
            return (b) super.X(b1Var);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
            this.f8912f = "";
            this.f8913g = Collections.emptyList();
            this.f8915k = z.f9193d;
            this.f8916o = Collections.emptyList();
            this.f8918q = null;
            this.f8920s = 0;
            j0();
        }

        private b(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f8912f = "";
            this.f8913g = Collections.emptyList();
            this.f8915k = z.f9193d;
            this.f8916o = Collections.emptyList();
            this.f8918q = null;
            this.f8920s = 0;
            j0();
        }
    }

    /* synthetic */ Type(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
        this(kVar, sVar);
    }

    public static Type getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.b getDescriptor() {
        return a1.f8935a;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Type parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Type) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Type parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.j(byteBuffer);
    }

    public static m0<Type> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Type)) {
            return super.equals(obj);
        }
        Type type = (Type) obj;
        boolean z11 = ((((getName().equals(type.getName())) && getFieldsList().equals(type.getFieldsList())) && m71getOneofsList().equals(type.m71getOneofsList())) && getOptionsList().equals(type.getOptionsList())) && hasSourceContext() == type.hasSourceContext();
        if (hasSourceContext()) {
            z11 = z11 && getSourceContext().equals(type.getSourceContext());
        }
        return (z11 && this.syntax_ == type.syntax_) && this.unknownFields.equals(type.unknownFields);
    }

    public Field getFields(int i11) {
        return this.fields_.get(i11);
    }

    public int getFieldsCount() {
        return this.fields_.size();
    }

    public List<Field> getFieldsList() {
        return this.fields_;
    }

    public u getFieldsOrBuilder(int i11) {
        return this.fields_.get(i11);
    }

    public List<? extends u> getFieldsOrBuilderList() {
        return this.fields_;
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

    public String getOneofs(int i11) {
        return this.oneofs_.get(i11);
    }

    public ByteString getOneofsBytes(int i11) {
        return this.oneofs_.L(i11);
    }

    public int getOneofsCount() {
        return this.oneofs_.size();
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
    public m0<Type> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) + 0 : 0;
        for (int i12 = 0; i12 < this.fields_.size(); i12++) {
            iComputeStringSize += CodedOutputStream.E(2, this.fields_.get(i12));
        }
        int iComputeStringSizeNoTag = 0;
        for (int i13 = 0; i13 < this.oneofs_.size(); i13++) {
            iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.oneofs_.getRaw(i13));
        }
        int size = iComputeStringSize + iComputeStringSizeNoTag + (m71getOneofsList().size() * 1);
        for (int i14 = 0; i14 < this.options_.size(); i14++) {
            size += CodedOutputStream.E(4, this.options_.get(i14));
        }
        if (this.sourceContext_ != null) {
            size += CodedOutputStream.E(5, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            size += CodedOutputStream.l(6, this.syntax_);
        }
        int serializedSize = size + this.unknownFields.getSerializedSize();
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
        if (getFieldsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getFieldsList().hashCode();
        }
        if (getOneofsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + m71getOneofsList().hashCode();
        }
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getOptionsList().hashCode();
        }
        if (hasSourceContext()) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + getSourceContext().hashCode();
        }
        int iHashCode2 = (((((iHashCode * 37) + 6) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
        return a1.f8936b.e(Type.class, b.class);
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
        for (int i11 = 0; i11 < this.fields_.size(); i11++) {
            codedOutputStream.A0(2, this.fields_.get(i11));
        }
        for (int i12 = 0; i12 < this.oneofs_.size(); i12++) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.oneofs_.getRaw(i12));
        }
        for (int i13 = 0; i13 < this.options_.size(); i13++) {
            codedOutputStream.A0(4, this.options_.get(i13));
        }
        if (this.sourceContext_ != null) {
            codedOutputStream.A0(5, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            codedOutputStream.m0(6, this.syntax_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Type(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static b newBuilder(Type type) {
        return DEFAULT_INSTANCE.toBuilder().m0(type);
    }

    public static Type parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
        return PARSER.m(byteBuffer, sVar);
    }

    /* JADX INFO: renamed from: getOneofsList, reason: merged with bridge method [inline-methods] */
    public p0 m71getOneofsList() {
        return this.oneofs_;
    }

    private Type(GeneratedMessageV3.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Type parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
        return (Type) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
    }

    public static Type parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.c(byteString);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
    public Type getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).m0(this);
    }

    public static Type parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        return PARSER.b(byteString, sVar);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b newBuilderForType() {
        return newBuilder();
    }

    private Type() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.fields_ = Collections.emptyList();
        this.oneofs_ = z.f9193d;
        this.options_ = Collections.emptyList();
        this.syntax_ = 0;
    }

    public static Type parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.GeneratedMessageV3
    public b newBuilderForType(GeneratedMessageV3.c cVar) {
        return new b(cVar, null);
    }

    public static Type parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
        return PARSER.n(bArr, sVar);
    }

    public static Type parseFrom(InputStream inputStream) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Type parseFrom(InputStream inputStream, s sVar) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
    }

    public static Type parseFrom(k kVar) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
    }

    private Type(k kVar, s sVar) throws InvalidProtocolBufferException {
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
                            } else if (I == 18) {
                                if ((i11 & 2) != 2) {
                                    this.fields_ = new ArrayList();
                                    i11 |= 2;
                                }
                                this.fields_.add((Field) kVar.y(Field.parser(), sVar));
                            } else if (I == 26) {
                                String strH = kVar.H();
                                if ((i11 & 4) != 4) {
                                    this.oneofs_ = new z();
                                    i11 |= 4;
                                }
                                this.oneofs_.add(strH);
                            } else if (I == 34) {
                                if ((i11 & 8) != 8) {
                                    this.options_ = new ArrayList();
                                    i11 |= 8;
                                }
                                this.options_.add((Option) kVar.y(Option.parser(), sVar));
                            } else if (I == 42) {
                                SourceContext sourceContext = this.sourceContext_;
                                SourceContext.b builder = sourceContext != null ? sourceContext.toBuilder() : null;
                                SourceContext sourceContext2 = (SourceContext) kVar.y(SourceContext.parser(), sVar);
                                this.sourceContext_ = sourceContext2;
                                if (builder != null) {
                                    builder.h0(sourceContext2);
                                    this.sourceContext_ = builder.b();
                                }
                            } else if (I != 48) {
                                if (!parseUnknownFieldProto3(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                this.syntax_ = kVar.r();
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
                if ((i11 & 2) == 2) {
                    this.fields_ = Collections.unmodifiableList(this.fields_);
                }
                if ((i11 & 4) == 4) {
                    this.oneofs_ = this.oneofs_.w();
                }
                if ((i11 & 8) == 8) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = bVarJ.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static Type parseFrom(k kVar, s sVar) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
    }
}
