package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Method;
import com.google.protobuf.Mixin;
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
public final class Api extends GeneratedMessageV3 implements h0 {
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private List<Method> methods_;
    private List<Mixin> mixins_;
    private volatile Object name_;
    private List<Option> options_;
    private SourceContext sourceContext_;
    private int syntax_;
    private volatile Object version_;
    private static final Api DEFAULT_INSTANCE = new Api();
    private static final m0<Api> PARSER = new a();

    static class a extends c<Api> {
        a() {
        }

        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Api k(k kVar, s sVar) throws InvalidProtocolBufferException {
            return new Api(kVar, sVar, null);
        }
    }

    public static final class b extends GeneratedMessageV3.b<b> implements h0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8404e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f8405f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List<Method> f8406g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private q0<Method, Method.b, i0> f8407i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List<Option> f8408k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private q0<Option, Option.b, l0> f8409o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Object f8410p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private SourceContext f8411q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private r0<SourceContext, SourceContext.b, t0> f8412r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List<Mixin> f8413s;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private q0<Mixin, Mixin.b, j0> f8414v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f8415w;

        /* synthetic */ b(a aVar) {
            this();
        }

        private void d0() {
            if ((this.f8404e & 2) != 2) {
                this.f8406g = new ArrayList(this.f8406g);
                this.f8404e |= 2;
            }
        }

        private void e0() {
            if ((this.f8404e & 32) != 32) {
                this.f8413s = new ArrayList(this.f8413s);
                this.f8404e |= 32;
            }
        }

        private void f0() {
            if ((this.f8404e & 4) != 4) {
                this.f8408k = new ArrayList(this.f8408k);
                this.f8404e |= 4;
            }
        }

        private q0<Method, Method.b, i0> h0() {
            if (this.f8407i == null) {
                this.f8407i = new q0<>(this.f8406g, (this.f8404e & 2) == 2, K(), P());
                this.f8406g = null;
            }
            return this.f8407i;
        }

        private q0<Mixin, Mixin.b, j0> i0() {
            if (this.f8414v == null) {
                this.f8414v = new q0<>(this.f8413s, (this.f8404e & 32) == 32, K(), P());
                this.f8413s = null;
            }
            return this.f8414v;
        }

        private q0<Option, Option.b, l0> j0() {
            if (this.f8409o == null) {
                this.f8409o = new q0<>(this.f8408k, (this.f8404e & 4) == 4, K(), P());
                this.f8408k = null;
            }
            return this.f8409o;
        }

        private void k0() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                h0();
                j0();
                i0();
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.e M() {
            return h.f9060b.e(Api.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.c(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Api build() {
            Api apiB = b();
            if (apiB.isInitialized()) {
                return apiB;
            }
            throw a.AbstractC0172a.D(apiB);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public Api b() {
            Api api = new Api(this, (a) null);
            api.name_ = this.f8405f;
            q0<Method, Method.b, i0> q0Var = this.f8407i;
            if (q0Var == null) {
                if ((this.f8404e & 2) == 2) {
                    this.f8406g = Collections.unmodifiableList(this.f8406g);
                    this.f8404e &= -3;
                }
                api.methods_ = this.f8406g;
            } else {
                api.methods_ = q0Var.d();
            }
            q0<Option, Option.b, l0> q0Var2 = this.f8409o;
            if (q0Var2 == null) {
                if ((this.f8404e & 4) == 4) {
                    this.f8408k = Collections.unmodifiableList(this.f8408k);
                    this.f8404e &= -5;
                }
                api.options_ = this.f8408k;
            } else {
                api.options_ = q0Var2.d();
            }
            api.version_ = this.f8410p;
            r0<SourceContext, SourceContext.b, t0> r0Var = this.f8412r;
            if (r0Var == null) {
                api.sourceContext_ = this.f8411q;
            } else {
                api.sourceContext_ = (SourceContext) r0Var.b();
            }
            q0<Mixin, Mixin.b, j0> q0Var3 = this.f8414v;
            if (q0Var3 == null) {
                if ((this.f8404e & 32) == 32) {
                    this.f8413s = Collections.unmodifiableList(this.f8413s);
                    this.f8404e &= -33;
                }
                api.mixins_ = this.f8413s;
            } else {
                api.mixins_ = q0Var3.d();
            }
            api.syntax_ = this.f8415w;
            api.bitField0_ = 0;
            S();
            return api;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public b o() {
            return (b) super.o();
        }

        @Override // com.google.protobuf.g0, com.google.protobuf.h0
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public Api getDefaultInstanceForType() {
            return Api.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return h.f9059a;
        }

        public b l0(Api api) {
            if (api == Api.getDefaultInstance()) {
                return this;
            }
            if (!api.getName().isEmpty()) {
                this.f8405f = api.name_;
                T();
            }
            if (this.f8407i == null) {
                if (!api.methods_.isEmpty()) {
                    if (this.f8406g.isEmpty()) {
                        this.f8406g = api.methods_;
                        this.f8404e &= -3;
                    } else {
                        d0();
                        this.f8406g.addAll(api.methods_);
                    }
                    T();
                }
            } else if (!api.methods_.isEmpty()) {
                if (this.f8407i.i()) {
                    this.f8407i.e();
                    this.f8407i = null;
                    this.f8406g = api.methods_;
                    this.f8404e &= -3;
                    this.f8407i = GeneratedMessageV3.alwaysUseFieldBuilders ? h0() : null;
                } else {
                    this.f8407i.b(api.methods_);
                }
            }
            if (this.f8409o == null) {
                if (!api.options_.isEmpty()) {
                    if (this.f8408k.isEmpty()) {
                        this.f8408k = api.options_;
                        this.f8404e &= -5;
                    } else {
                        f0();
                        this.f8408k.addAll(api.options_);
                    }
                    T();
                }
            } else if (!api.options_.isEmpty()) {
                if (this.f8409o.i()) {
                    this.f8409o.e();
                    this.f8409o = null;
                    this.f8408k = api.options_;
                    this.f8404e &= -5;
                    this.f8409o = GeneratedMessageV3.alwaysUseFieldBuilders ? j0() : null;
                } else {
                    this.f8409o.b(api.options_);
                }
            }
            if (!api.getVersion().isEmpty()) {
                this.f8410p = api.version_;
                T();
            }
            if (api.hasSourceContext()) {
                o0(api.getSourceContext());
            }
            if (this.f8414v == null) {
                if (!api.mixins_.isEmpty()) {
                    if (this.f8413s.isEmpty()) {
                        this.f8413s = api.mixins_;
                        this.f8404e &= -33;
                    } else {
                        e0();
                        this.f8413s.addAll(api.mixins_);
                    }
                    T();
                }
            } else if (!api.mixins_.isEmpty()) {
                if (this.f8414v.i()) {
                    this.f8414v.e();
                    this.f8414v = null;
                    this.f8413s = api.mixins_;
                    this.f8404e &= -33;
                    this.f8414v = GeneratedMessageV3.alwaysUseFieldBuilders ? i0() : null;
                } else {
                    this.f8414v.b(api.mixins_);
                }
            }
            if (api.syntax_ != 0) {
                r0(api.getSyntaxValue());
            }
            Q(api.unknownFields);
            T();
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.protobuf.Api.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.m0 r1 = com.google.protobuf.Api.access$1100()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                com.google.protobuf.Api r3 = (com.google.protobuf.Api) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                if (r3 == 0) goto L10
                r2.l0(r3)
            L10:
                return r2
            L11:
                r3 = move-exception
                goto L21
            L13:
                r3 = move-exception
                com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> L11
                com.google.protobuf.Api r4 = (com.google.protobuf.Api) r4     // Catch: java.lang.Throwable -> L11
                java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1f
                throw r3     // Catch: java.lang.Throwable -> L1f
            L1f:
                r3 = move-exception
                r0 = r4
            L21:
                if (r0 == 0) goto L26
                r2.l0(r0)
            L26:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Api.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.Api$b");
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public b x(e0 e0Var) {
            if (e0Var instanceof Api) {
                return l0((Api) e0Var);
            }
            super.x(e0Var);
            return this;
        }

        public b o0(SourceContext sourceContext) {
            r0<SourceContext, SourceContext.b, t0> r0Var = this.f8412r;
            if (r0Var == null) {
                SourceContext sourceContext2 = this.f8411q;
                if (sourceContext2 != null) {
                    this.f8411q = SourceContext.newBuilder(sourceContext2).h0(sourceContext).b();
                } else {
                    this.f8411q = sourceContext;
                }
                T();
            } else {
                r0Var.e(sourceContext);
            }
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public final b Q(b1 b1Var) {
            return (b) super.Q(b1Var);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.e0(fieldDescriptor, obj);
        }

        public b r0(int i11) {
            this.f8415w = i11;
            T();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
        public final b a0(b1 b1Var) {
            return (b) super.X(b1Var);
        }

        /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private b() {
            this.f8405f = "";
            this.f8406g = Collections.emptyList();
            this.f8408k = Collections.emptyList();
            this.f8410p = "";
            this.f8411q = null;
            this.f8413s = Collections.emptyList();
            this.f8415w = 0;
            k0();
        }

        private b(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f8405f = "";
            this.f8406g = Collections.emptyList();
            this.f8408k = Collections.emptyList();
            this.f8410p = "";
            this.f8411q = null;
            this.f8413s = Collections.emptyList();
            this.f8415w = 0;
            k0();
        }
    }

    /* synthetic */ Api(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
        this(kVar, sVar);
    }

    public static Api getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.b getDescriptor() {
        return h.f9059a;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Api parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Api) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Api parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.j(byteBuffer);
    }

    public static m0<Api> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Api)) {
            return super.equals(obj);
        }
        Api api = (Api) obj;
        boolean z11 = ((((getName().equals(api.getName())) && getMethodsList().equals(api.getMethodsList())) && getOptionsList().equals(api.getOptionsList())) && getVersion().equals(api.getVersion())) && hasSourceContext() == api.hasSourceContext();
        if (hasSourceContext()) {
            z11 = z11 && getSourceContext().equals(api.getSourceContext());
        }
        return ((z11 && getMixinsList().equals(api.getMixinsList())) && this.syntax_ == api.syntax_) && this.unknownFields.equals(api.unknownFields);
    }

    public Method getMethods(int i11) {
        return this.methods_.get(i11);
    }

    public int getMethodsCount() {
        return this.methods_.size();
    }

    public List<Method> getMethodsList() {
        return this.methods_;
    }

    public i0 getMethodsOrBuilder(int i11) {
        return this.methods_.get(i11);
    }

    public List<? extends i0> getMethodsOrBuilderList() {
        return this.methods_;
    }

    public Mixin getMixins(int i11) {
        return this.mixins_.get(i11);
    }

    public int getMixinsCount() {
        return this.mixins_.size();
    }

    public List<Mixin> getMixinsList() {
        return this.mixins_;
    }

    public j0 getMixinsOrBuilder(int i11) {
        return this.mixins_.get(i11);
    }

    public List<? extends j0> getMixinsOrBuilderList() {
        return this.mixins_;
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
    public m0<Api> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) + 0 : 0;
        for (int i12 = 0; i12 < this.methods_.size(); i12++) {
            iComputeStringSize += CodedOutputStream.E(2, this.methods_.get(i12));
        }
        for (int i13 = 0; i13 < this.options_.size(); i13++) {
            iComputeStringSize += CodedOutputStream.E(3, this.options_.get(i13));
        }
        if (!getVersionBytes().isEmpty()) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.version_);
        }
        if (this.sourceContext_ != null) {
            iComputeStringSize += CodedOutputStream.E(5, getSourceContext());
        }
        for (int i14 = 0; i14 < this.mixins_.size(); i14++) {
            iComputeStringSize += CodedOutputStream.E(6, this.mixins_.get(i14));
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            iComputeStringSize += CodedOutputStream.l(7, this.syntax_);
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

    public String getVersion() {
        Object obj = this.version_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.version_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getVersionBytes() {
        Object obj = this.version_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.version_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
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
        if (getMethodsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getMethodsList().hashCode();
        }
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getOptionsList().hashCode();
        }
        int iHashCode2 = (((iHashCode * 37) + 4) * 53) + getVersion().hashCode();
        if (hasSourceContext()) {
            iHashCode2 = (((iHashCode2 * 37) + 5) * 53) + getSourceContext().hashCode();
        }
        if (getMixinsCount() > 0) {
            iHashCode2 = (((iHashCode2 * 37) + 6) * 53) + getMixinsList().hashCode();
        }
        int iHashCode3 = (((((iHashCode2 * 37) + 7) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
        return h.f9060b.e(Api.class, b.class);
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
        for (int i11 = 0; i11 < this.methods_.size(); i11++) {
            codedOutputStream.A0(2, this.methods_.get(i11));
        }
        for (int i12 = 0; i12 < this.options_.size(); i12++) {
            codedOutputStream.A0(3, this.options_.get(i12));
        }
        if (!getVersionBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.version_);
        }
        if (this.sourceContext_ != null) {
            codedOutputStream.A0(5, getSourceContext());
        }
        for (int i13 = 0; i13 < this.mixins_.size(); i13++) {
            codedOutputStream.A0(6, this.mixins_.get(i13));
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            codedOutputStream.m0(7, this.syntax_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Api(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static b newBuilder(Api api) {
        return DEFAULT_INSTANCE.toBuilder().l0(api);
    }

    public static Api parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
        return PARSER.m(byteBuffer, sVar);
    }

    private Api(GeneratedMessageV3.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Api parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
        return (Api) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
    }

    public static Api parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.c(byteString);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
    public Api getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).l0(this);
    }

    public static Api parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        return PARSER.b(byteString, sVar);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b newBuilderForType() {
        return newBuilder();
    }

    private Api() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.methods_ = Collections.emptyList();
        this.options_ = Collections.emptyList();
        this.version_ = "";
        this.mixins_ = Collections.emptyList();
        this.syntax_ = 0;
    }

    public static Api parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.GeneratedMessageV3
    public b newBuilderForType(GeneratedMessageV3.c cVar) {
        return new b(cVar, null);
    }

    public static Api parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
        return PARSER.n(bArr, sVar);
    }

    public static Api parseFrom(InputStream inputStream) throws IOException {
        return (Api) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Api parseFrom(InputStream inputStream, s sVar) throws IOException {
        return (Api) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
    }

    public static Api parseFrom(k kVar) throws IOException {
        return (Api) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
    }

    private Api(k kVar, s sVar) throws InvalidProtocolBufferException {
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
                                this.methods_ = new ArrayList();
                                i11 |= 2;
                            }
                            this.methods_.add((Method) kVar.y(Method.parser(), sVar));
                        } else if (I == 26) {
                            if ((i11 & 4) != 4) {
                                this.options_ = new ArrayList();
                                i11 |= 4;
                            }
                            this.options_.add((Option) kVar.y(Option.parser(), sVar));
                        } else if (I == 34) {
                            this.version_ = kVar.H();
                        } else if (I == 42) {
                            SourceContext sourceContext = this.sourceContext_;
                            SourceContext.b builder = sourceContext != null ? sourceContext.toBuilder() : null;
                            SourceContext sourceContext2 = (SourceContext) kVar.y(SourceContext.parser(), sVar);
                            this.sourceContext_ = sourceContext2;
                            if (builder != null) {
                                builder.h0(sourceContext2);
                                this.sourceContext_ = builder.b();
                            }
                        } else if (I == 50) {
                            if ((i11 & 32) != 32) {
                                this.mixins_ = new ArrayList();
                                i11 |= 32;
                            }
                            this.mixins_.add((Mixin) kVar.y(Mixin.parser(), sVar));
                        } else if (I != 56) {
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
                    this.methods_ = Collections.unmodifiableList(this.methods_);
                }
                if ((i11 & 4) == 4) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                if ((i11 & 32) == 32) {
                    this.mixins_ = Collections.unmodifiableList(this.mixins_);
                }
                this.unknownFields = bVarJ.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static Api parseFrom(k kVar, s sVar) throws IOException {
        return (Api) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
    }
}
