package com.google.protobuf;

import androidx.databinding.library.baseAdapters.BR;
import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.a;
import com.google.protobuf.b1;
import com.google.protobuf.w;
import io.netty.handler.codec.http.cookie.CookieHeaderNames;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class DescriptorProtos {
    private static final Descriptors.b A;
    private static final GeneratedMessageV3.e B;
    private static final Descriptors.b C;
    private static final GeneratedMessageV3.e D;
    private static final Descriptors.b E;
    private static final GeneratedMessageV3.e F;
    private static final Descriptors.b G;
    private static final GeneratedMessageV3.e H;
    private static final Descriptors.b I;
    private static final GeneratedMessageV3.e J;
    private static final Descriptors.b K;
    private static final GeneratedMessageV3.e L;
    private static final Descriptors.b M;
    private static final GeneratedMessageV3.e N;
    private static final Descriptors.b O;
    private static final GeneratedMessageV3.e P;
    private static final Descriptors.b Q;
    private static final GeneratedMessageV3.e R;
    private static final Descriptors.b S;
    private static final GeneratedMessageV3.e T;
    private static final Descriptors.b U;
    private static final GeneratedMessageV3.e V;
    private static final Descriptors.b W;
    private static final GeneratedMessageV3.e X;
    private static final Descriptors.b Y;
    private static final GeneratedMessageV3.e Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Descriptors.b f8441a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final Descriptors.b f8442a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8443b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8444b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Descriptors.b f8445c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static Descriptors.FileDescriptor f8446c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Descriptors.b f8448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Descriptors.b f8450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Descriptors.b f8452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Descriptors.b f8454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Descriptors.b f8456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Descriptors.b f8458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Descriptors.b f8460q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8461r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Descriptors.b f8462s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8463t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Descriptors.b f8464u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8465v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Descriptors.b f8466w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8467x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Descriptors.b f8468y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8469z;

    public static final class DescriptorProto extends GeneratedMessageV3 implements b {
        public static final int ENUM_TYPE_FIELD_NUMBER = 4;
        public static final int EXTENSION_FIELD_NUMBER = 6;
        public static final int EXTENSION_RANGE_FIELD_NUMBER = 5;
        public static final int FIELD_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NESTED_TYPE_FIELD_NUMBER = 3;
        public static final int ONEOF_DECL_FIELD_NUMBER = 8;
        public static final int OPTIONS_FIELD_NUMBER = 7;
        public static final int RESERVED_NAME_FIELD_NUMBER = 10;
        public static final int RESERVED_RANGE_FIELD_NUMBER = 9;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private List<EnumDescriptorProto> enumType_;
        private List<ExtensionRange> extensionRange_;
        private List<FieldDescriptorProto> extension_;
        private List<FieldDescriptorProto> field_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private List<DescriptorProto> nestedType_;
        private List<OneofDescriptorProto> oneofDecl_;
        private MessageOptions options_;
        private a0 reservedName_;
        private List<ReservedRange> reservedRange_;
        private static final DescriptorProto DEFAULT_INSTANCE = new DescriptorProto();

        @Deprecated
        public static final m0<DescriptorProto> PARSER = new a();

        public static final class ExtensionRange extends GeneratedMessageV3 implements c {
            public static final int END_FIELD_NUMBER = 2;
            public static final int OPTIONS_FIELD_NUMBER = 3;
            public static final int START_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int bitField0_;
            private int end_;
            private byte memoizedIsInitialized;
            private ExtensionRangeOptions options_;
            private int start_;
            private static final ExtensionRange DEFAULT_INSTANCE = new ExtensionRange();

            @Deprecated
            public static final m0<ExtensionRange> PARSER = new a();

            static class a extends com.google.protobuf.c<ExtensionRange> {
                a() {
                }

                @Override // com.google.protobuf.m0
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public ExtensionRange k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                    return new ExtensionRange(kVar, sVar, null);
                }
            }

            public static final class b extends GeneratedMessageV3.b<b> implements c {

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f8470e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private int f8471f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private int f8472g;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private ExtensionRangeOptions f8473i;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                private r0<ExtensionRangeOptions, ExtensionRangeOptions.b, g> f8474k;

                /* synthetic */ b(a aVar) {
                    this();
                }

                private r0<ExtensionRangeOptions, ExtensionRangeOptions.b, g> f0() {
                    if (this.f8474k == null) {
                        this.f8474k = new r0<>(e0(), K(), P());
                        this.f8473i = null;
                    }
                    return this.f8474k;
                }

                private void g0() {
                    if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                        f0();
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                protected GeneratedMessageV3.e M() {
                    return DescriptorProtos.f8451h.e(ExtensionRange.class, b.class);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.c(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
                public ExtensionRange build() {
                    ExtensionRange extensionRangeB = b();
                    if (extensionRangeB.isInitialized()) {
                        return extensionRangeB;
                    }
                    throw a.AbstractC0172a.D(extensionRangeB);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
                public ExtensionRange b() {
                    ExtensionRange extensionRange = new ExtensionRange(this, (a) null);
                    int i11 = this.f8470e;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    extensionRange.start_ = this.f8471f;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    extensionRange.end_ = this.f8472g;
                    if ((i11 & 4) == 4) {
                        i12 |= 4;
                    }
                    r0<ExtensionRangeOptions, ExtensionRangeOptions.b, g> r0Var = this.f8474k;
                    if (r0Var == null) {
                        extensionRange.options_ = this.f8473i;
                    } else {
                        extensionRange.options_ = (ExtensionRangeOptions) r0Var.b();
                    }
                    extensionRange.bitField0_ = i12;
                    S();
                    return extensionRange;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public b o() {
                    return (b) super.o();
                }

                @Override // com.google.protobuf.g0, com.google.protobuf.h0
                /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
                public ExtensionRange getDefaultInstanceForType() {
                    return ExtensionRange.getDefaultInstance();
                }

                public ExtensionRangeOptions e0() {
                    r0<ExtensionRangeOptions, ExtensionRangeOptions.b, g> r0Var = this.f8474k;
                    if (r0Var != null) {
                        return (ExtensionRangeOptions) r0Var.d();
                    }
                    ExtensionRangeOptions extensionRangeOptions = this.f8473i;
                    return extensionRangeOptions == null ? ExtensionRangeOptions.getDefaultInstance() : extensionRangeOptions;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
                public Descriptors.b getDescriptorForType() {
                    return DescriptorProtos.f8450g;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public com.google.protobuf.DescriptorProtos.DescriptorProto.ExtensionRange.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$DescriptorProto$ExtensionRange> r1 = com.google.protobuf.DescriptorProtos.DescriptorProto.ExtensionRange.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        com.google.protobuf.DescriptorProtos$DescriptorProto$ExtensionRange r3 = (com.google.protobuf.DescriptorProtos.DescriptorProto.ExtensionRange) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.i0(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1f
                    L11:
                        r3 = move-exception
                        com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                        com.google.protobuf.DescriptorProtos$DescriptorProto$ExtensionRange r4 = (com.google.protobuf.DescriptorProtos.DescriptorProto.ExtensionRange) r4     // Catch: java.lang.Throwable -> Lf
                        java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                        throw r3     // Catch: java.lang.Throwable -> L1d
                    L1d:
                        r3 = move-exception
                        r0 = r4
                    L1f:
                        if (r0 == 0) goto L24
                        r2.i0(r0)
                    L24:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.DescriptorProto.ExtensionRange.b.I(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$DescriptorProto$ExtensionRange$b");
                }

                public b i0(ExtensionRange extensionRange) {
                    if (extensionRange == ExtensionRange.getDefaultInstance()) {
                        return this;
                    }
                    if (extensionRange.hasStart()) {
                        o0(extensionRange.getStart());
                    }
                    if (extensionRange.hasEnd()) {
                        m0(extensionRange.getEnd());
                    }
                    if (extensionRange.hasOptions()) {
                        k0(extensionRange.getOptions());
                    }
                    C(extensionRange.unknownFields);
                    T();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public b x(e0 e0Var) {
                    if (e0Var instanceof ExtensionRange) {
                        return i0((ExtensionRange) e0Var);
                    }
                    super.x(e0Var);
                    return this;
                }

                public b k0(ExtensionRangeOptions extensionRangeOptions) {
                    ExtensionRangeOptions extensionRangeOptions2;
                    r0<ExtensionRangeOptions, ExtensionRangeOptions.b, g> r0Var = this.f8474k;
                    if (r0Var == null) {
                        if ((this.f8470e & 4) != 4 || (extensionRangeOptions2 = this.f8473i) == null || extensionRangeOptions2 == ExtensionRangeOptions.getDefaultInstance()) {
                            this.f8473i = extensionRangeOptions;
                        } else {
                            this.f8473i = ExtensionRangeOptions.newBuilder(this.f8473i).p0(extensionRangeOptions).b();
                        }
                        T();
                    } else {
                        r0Var.e(extensionRangeOptions);
                    }
                    this.f8470e |= 4;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final b Q(b1 b1Var) {
                    return (b) super.Q(b1Var);
                }

                public b m0(int i11) {
                    this.f8470e |= 2;
                    this.f8472g = i11;
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.e0(fieldDescriptor, obj);
                }

                public b o0(int i11) {
                    this.f8470e |= 1;
                    this.f8471f = i11;
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final b a0(b1 b1Var) {
                    return (b) super.a0(b1Var);
                }

                /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                    this(cVar);
                }

                private b() {
                    this.f8473i = null;
                    g0();
                }

                private b(GeneratedMessageV3.c cVar) {
                    super(cVar);
                    this.f8473i = null;
                    g0();
                }
            }

            /* synthetic */ ExtensionRange(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
                this(kVar, sVar);
            }

            public static ExtensionRange getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.b getDescriptor() {
                return DescriptorProtos.f8450g;
            }

            public static b newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static ExtensionRange parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ExtensionRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static ExtensionRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.j(byteBuffer);
            }

            public static m0<ExtensionRange> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ExtensionRange)) {
                    return super.equals(obj);
                }
                ExtensionRange extensionRange = (ExtensionRange) obj;
                boolean z11 = hasStart() == extensionRange.hasStart();
                if (hasStart()) {
                    z11 = z11 && getStart() == extensionRange.getStart();
                }
                boolean z12 = z11 && hasEnd() == extensionRange.hasEnd();
                if (hasEnd()) {
                    z12 = z12 && getEnd() == extensionRange.getEnd();
                }
                boolean z13 = z12 && hasOptions() == extensionRange.hasOptions();
                if (hasOptions()) {
                    z13 = z13 && getOptions().equals(extensionRange.getOptions());
                }
                return z13 && this.unknownFields.equals(extensionRange.unknownFields);
            }

            public int getEnd() {
                return this.end_;
            }

            public ExtensionRangeOptions getOptions() {
                ExtensionRangeOptions extensionRangeOptions = this.options_;
                return extensionRangeOptions == null ? ExtensionRangeOptions.getDefaultInstance() : extensionRangeOptions;
            }

            public g getOptionsOrBuilder() {
                ExtensionRangeOptions extensionRangeOptions = this.options_;
                return extensionRangeOptions == null ? ExtensionRangeOptions.getDefaultInstance() : extensionRangeOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public m0<ExtensionRange> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
            public int getSerializedSize() {
                int i11 = this.memoizedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iV = (this.bitField0_ & 1) == 1 ? 0 + CodedOutputStream.v(1, this.start_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    iV += CodedOutputStream.v(2, this.end_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    iV += CodedOutputStream.E(3, getOptions());
                }
                int serializedSize = iV + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            public int getStart() {
                return this.start_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
            public final b1 getUnknownFields() {
                return this.unknownFields;
            }

            public boolean hasEnd() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasOptions() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasStart() {
                return (this.bitField0_ & 1) == 1;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i11 = this.memoizedHashCode;
                if (i11 != 0) {
                    return i11;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasStart()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getStart();
                }
                if (hasEnd()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getEnd();
                }
                if (hasOptions()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + getOptions().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
                return DescriptorProtos.f8451h.e(ExtensionRange.class, b.class);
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
                if (!hasOptions() || getOptions().isInitialized()) {
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.w0(1, this.start_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.w0(2, this.end_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    codedOutputStream.A0(3, getOptions());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            /* synthetic */ ExtensionRange(GeneratedMessageV3.b bVar, a aVar) {
                this(bVar);
            }

            public static b newBuilder(ExtensionRange extensionRange) {
                return DEFAULT_INSTANCE.toBuilder().i0(extensionRange);
            }

            public static ExtensionRange parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.m(byteBuffer, sVar);
            }

            private ExtensionRange(GeneratedMessageV3.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static ExtensionRange parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (ExtensionRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
            }

            public static ExtensionRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.c(byteString);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
            public ExtensionRange getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b toBuilder() {
                a aVar = null;
                return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
            }

            public static ExtensionRange parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.b(byteString, sVar);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b newBuilderForType() {
                return newBuilder();
            }

            private ExtensionRange() {
                this.memoizedIsInitialized = (byte) -1;
                this.start_ = 0;
                this.end_ = 0;
            }

            public static ExtensionRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.a(bArr);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public b newBuilderForType(GeneratedMessageV3.c cVar) {
                return new b(cVar, null);
            }

            public static ExtensionRange parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.n(bArr, sVar);
            }

            public static ExtensionRange parseFrom(InputStream inputStream) throws IOException {
                return (ExtensionRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            private ExtensionRange(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                this();
                sVar.getClass();
                b1.b bVarJ = b1.j();
                boolean z11 = false;
                while (!z11) {
                    try {
                        try {
                            int I = kVar.I();
                            if (I != 0) {
                                if (I == 8) {
                                    this.bitField0_ |= 1;
                                    this.start_ = kVar.w();
                                } else if (I == 16) {
                                    this.bitField0_ |= 2;
                                    this.end_ = kVar.w();
                                } else if (I != 26) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    ExtensionRangeOptions.b builder = (this.bitField0_ & 4) == 4 ? this.options_.toBuilder() : null;
                                    ExtensionRangeOptions extensionRangeOptions = (ExtensionRangeOptions) kVar.y(ExtensionRangeOptions.PARSER, sVar);
                                    this.options_ = extensionRangeOptions;
                                    if (builder != null) {
                                        builder.p0(extensionRangeOptions);
                                        this.options_ = builder.b();
                                    }
                                    this.bitField0_ |= 4;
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

            public static ExtensionRange parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (ExtensionRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
            }

            public static ExtensionRange parseFrom(com.google.protobuf.k kVar) throws IOException {
                return (ExtensionRange) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
            }

            public static ExtensionRange parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
                return (ExtensionRange) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
            }
        }

        public static final class ReservedRange extends GeneratedMessageV3 implements d {
            public static final int END_FIELD_NUMBER = 2;
            public static final int START_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int bitField0_;
            private int end_;
            private byte memoizedIsInitialized;
            private int start_;
            private static final ReservedRange DEFAULT_INSTANCE = new ReservedRange();

            @Deprecated
            public static final m0<ReservedRange> PARSER = new a();

            static class a extends com.google.protobuf.c<ReservedRange> {
                a() {
                }

                @Override // com.google.protobuf.m0
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public ReservedRange k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                    return new ReservedRange(kVar, sVar, null);
                }
            }

            public static final class b extends GeneratedMessageV3.b<b> implements d {

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f8475e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private int f8476f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private int f8477g;

                /* synthetic */ b(a aVar) {
                    this();
                }

                private void e0() {
                    boolean z11 = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                protected GeneratedMessageV3.e M() {
                    return DescriptorProtos.f8453j.e(ReservedRange.class, b.class);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
                public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.c(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
                public ReservedRange build() {
                    ReservedRange reservedRangeB = b();
                    if (reservedRangeB.isInitialized()) {
                        return reservedRangeB;
                    }
                    throw a.AbstractC0172a.D(reservedRangeB);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
                public ReservedRange b() {
                    ReservedRange reservedRange = new ReservedRange(this, (a) null);
                    int i11 = this.f8475e;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    reservedRange.start_ = this.f8476f;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    reservedRange.end_ = this.f8477g;
                    reservedRange.bitField0_ = i12;
                    S();
                    return reservedRange;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public b o() {
                    return (b) super.o();
                }

                @Override // com.google.protobuf.g0, com.google.protobuf.h0
                /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
                public ReservedRange getDefaultInstanceForType() {
                    return ReservedRange.getDefaultInstance();
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public com.google.protobuf.DescriptorProtos.DescriptorProto.ReservedRange.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$DescriptorProto$ReservedRange> r1 = com.google.protobuf.DescriptorProtos.DescriptorProto.ReservedRange.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        com.google.protobuf.DescriptorProtos$DescriptorProto$ReservedRange r3 = (com.google.protobuf.DescriptorProtos.DescriptorProto.ReservedRange) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.g0(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1f
                    L11:
                        r3 = move-exception
                        com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                        com.google.protobuf.DescriptorProtos$DescriptorProto$ReservedRange r4 = (com.google.protobuf.DescriptorProtos.DescriptorProto.ReservedRange) r4     // Catch: java.lang.Throwable -> Lf
                        java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                        throw r3     // Catch: java.lang.Throwable -> L1d
                    L1d:
                        r3 = move-exception
                        r0 = r4
                    L1f:
                        if (r0 == 0) goto L24
                        r2.g0(r0)
                    L24:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.DescriptorProto.ReservedRange.b.j(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$DescriptorProto$ReservedRange$b");
                }

                public b g0(ReservedRange reservedRange) {
                    if (reservedRange == ReservedRange.getDefaultInstance()) {
                        return this;
                    }
                    if (reservedRange.hasStart()) {
                        l0(reservedRange.getStart());
                    }
                    if (reservedRange.hasEnd()) {
                        j0(reservedRange.getEnd());
                    }
                    Q(reservedRange.unknownFields);
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
                public Descriptors.b getDescriptorForType() {
                    return DescriptorProtos.f8452i;
                }

                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
                public b x(e0 e0Var) {
                    if (e0Var instanceof ReservedRange) {
                        return g0((ReservedRange) e0Var);
                    }
                    super.x(e0Var);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
                public final b Q(b1 b1Var) {
                    return (b) super.Q(b1Var);
                }

                public b j0(int i11) {
                    this.f8475e |= 2;
                    this.f8477g = i11;
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
                public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.e0(fieldDescriptor, obj);
                }

                public b l0(int i11) {
                    this.f8475e |= 1;
                    this.f8476f = i11;
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
                public final b a0(b1 b1Var) {
                    return (b) super.a0(b1Var);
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

            /* synthetic */ ReservedRange(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
                this(kVar, sVar);
            }

            public static ReservedRange getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.b getDescriptor() {
                return DescriptorProtos.f8452i;
            }

            public static b newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static ReservedRange parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ReservedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static ReservedRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.j(byteBuffer);
            }

            public static m0<ReservedRange> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ReservedRange)) {
                    return super.equals(obj);
                }
                ReservedRange reservedRange = (ReservedRange) obj;
                boolean z11 = hasStart() == reservedRange.hasStart();
                if (hasStart()) {
                    z11 = z11 && getStart() == reservedRange.getStart();
                }
                boolean z12 = z11 && hasEnd() == reservedRange.hasEnd();
                if (hasEnd()) {
                    z12 = z12 && getEnd() == reservedRange.getEnd();
                }
                return z12 && this.unknownFields.equals(reservedRange.unknownFields);
            }

            public int getEnd() {
                return this.end_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public m0<ReservedRange> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
            public int getSerializedSize() {
                int i11 = this.memoizedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iV = (this.bitField0_ & 1) == 1 ? 0 + CodedOutputStream.v(1, this.start_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    iV += CodedOutputStream.v(2, this.end_);
                }
                int serializedSize = iV + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            public int getStart() {
                return this.start_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
            public final b1 getUnknownFields() {
                return this.unknownFields;
            }

            public boolean hasEnd() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasStart() {
                return (this.bitField0_ & 1) == 1;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i11 = this.memoizedHashCode;
                if (i11 != 0) {
                    return i11;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasStart()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getStart();
                }
                if (hasEnd()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getEnd();
                }
                int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
                return DescriptorProtos.f8453j.e(ReservedRange.class, b.class);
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
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.w0(1, this.start_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.w0(2, this.end_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            /* synthetic */ ReservedRange(GeneratedMessageV3.b bVar, a aVar) {
                this(bVar);
            }

            public static b newBuilder(ReservedRange reservedRange) {
                return DEFAULT_INSTANCE.toBuilder().g0(reservedRange);
            }

            public static ReservedRange parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.m(byteBuffer, sVar);
            }

            private ReservedRange(GeneratedMessageV3.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static ReservedRange parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (ReservedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
            }

            public static ReservedRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.c(byteString);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
            public ReservedRange getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b toBuilder() {
                a aVar = null;
                return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).g0(this);
            }

            public static ReservedRange parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.b(byteString, sVar);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b newBuilderForType() {
                return newBuilder();
            }

            private ReservedRange() {
                this.memoizedIsInitialized = (byte) -1;
                this.start_ = 0;
                this.end_ = 0;
            }

            public static ReservedRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.a(bArr);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public b newBuilderForType(GeneratedMessageV3.c cVar) {
                return new b(cVar, null);
            }

            public static ReservedRange parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.n(bArr, sVar);
            }

            public static ReservedRange parseFrom(InputStream inputStream) throws IOException {
                return (ReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            private ReservedRange(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                this();
                sVar.getClass();
                b1.b bVarJ = b1.j();
                boolean z11 = false;
                while (!z11) {
                    try {
                        try {
                            int I = kVar.I();
                            if (I != 0) {
                                if (I == 8) {
                                    this.bitField0_ |= 1;
                                    this.start_ = kVar.w();
                                } else if (I != 16) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    this.bitField0_ |= 2;
                                    this.end_ = kVar.w();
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

            public static ReservedRange parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (ReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
            }

            public static ReservedRange parseFrom(com.google.protobuf.k kVar) throws IOException {
                return (ReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
            }

            public static ReservedRange parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
                return (ReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
            }
        }

        static class a extends com.google.protobuf.c<DescriptorProto> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public DescriptorProto k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new DescriptorProto(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements b {
            private r0<MessageOptions, MessageOptions.b, l> A;
            private List<ReservedRange> B;
            private q0<ReservedRange, ReservedRange.b, d> H;
            private a0 I;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8478e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f8479f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List<FieldDescriptorProto> f8480g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private q0<FieldDescriptorProto, FieldDescriptorProto.b, h> f8481i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private List<FieldDescriptorProto> f8482k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private q0<FieldDescriptorProto, FieldDescriptorProto.b, h> f8483o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private List<DescriptorProto> f8484p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private q0<DescriptorProto, b, b> f8485q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private List<EnumDescriptorProto> f8486r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private q0<EnumDescriptorProto, EnumDescriptorProto.b, c> f8487s;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private List<ExtensionRange> f8488v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private q0<ExtensionRange, ExtensionRange.b, c> f8489w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private List<OneofDescriptorProto> f8490x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private q0<OneofDescriptorProto, OneofDescriptorProto.b, o> f8491y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private MessageOptions f8492z;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void e0() {
                if ((this.f8478e & 16) != 16) {
                    this.f8486r = new ArrayList(this.f8486r);
                    this.f8478e |= 16;
                }
            }

            private void f0() {
                if ((this.f8478e & 4) != 4) {
                    this.f8482k = new ArrayList(this.f8482k);
                    this.f8478e |= 4;
                }
            }

            private void g0() {
                if ((this.f8478e & 32) != 32) {
                    this.f8488v = new ArrayList(this.f8488v);
                    this.f8478e |= 32;
                }
            }

            private void h0() {
                if ((this.f8478e & 2) != 2) {
                    this.f8480g = new ArrayList(this.f8480g);
                    this.f8478e |= 2;
                }
            }

            private void i0() {
                if ((this.f8478e & 8) != 8) {
                    this.f8484p = new ArrayList(this.f8484p);
                    this.f8478e |= 8;
                }
            }

            private void j0() {
                if ((this.f8478e & 64) != 64) {
                    this.f8490x = new ArrayList(this.f8490x);
                    this.f8478e |= 64;
                }
            }

            private void k0() {
                if ((this.f8478e & 512) != 512) {
                    this.I = new z(this.I);
                    this.f8478e |= 512;
                }
            }

            private void l0() {
                if ((this.f8478e & 256) != 256) {
                    this.B = new ArrayList(this.B);
                    this.f8478e |= 256;
                }
            }

            private q0<EnumDescriptorProto, EnumDescriptorProto.b, c> n0() {
                if (this.f8487s == null) {
                    this.f8487s = new q0<>(this.f8486r, (this.f8478e & 16) == 16, K(), P());
                    this.f8486r = null;
                }
                return this.f8487s;
            }

            private q0<FieldDescriptorProto, FieldDescriptorProto.b, h> o0() {
                if (this.f8483o == null) {
                    this.f8483o = new q0<>(this.f8482k, (this.f8478e & 4) == 4, K(), P());
                    this.f8482k = null;
                }
                return this.f8483o;
            }

            private q0<ExtensionRange, ExtensionRange.b, c> p0() {
                if (this.f8489w == null) {
                    this.f8489w = new q0<>(this.f8488v, (this.f8478e & 32) == 32, K(), P());
                    this.f8488v = null;
                }
                return this.f8489w;
            }

            private q0<FieldDescriptorProto, FieldDescriptorProto.b, h> q0() {
                if (this.f8481i == null) {
                    this.f8481i = new q0<>(this.f8480g, (this.f8478e & 2) == 2, K(), P());
                    this.f8480g = null;
                }
                return this.f8481i;
            }

            private q0<DescriptorProto, b, b> r0() {
                if (this.f8485q == null) {
                    this.f8485q = new q0<>(this.f8484p, (this.f8478e & 8) == 8, K(), P());
                    this.f8484p = null;
                }
                return this.f8485q;
            }

            private q0<OneofDescriptorProto, OneofDescriptorProto.b, o> s0() {
                if (this.f8491y == null) {
                    this.f8491y = new q0<>(this.f8490x, (this.f8478e & 64) == 64, K(), P());
                    this.f8490x = null;
                }
                return this.f8491y;
            }

            private r0<MessageOptions, MessageOptions.b, l> u0() {
                if (this.A == null) {
                    this.A = new r0<>(t0(), K(), P());
                    this.f8492z = null;
                }
                return this.A;
            }

            private q0<ReservedRange, ReservedRange.b, d> v0() {
                if (this.H == null) {
                    this.H = new q0<>(this.B, (this.f8478e & 256) == 256, K(), P());
                    this.B = null;
                }
                return this.H;
            }

            private void w0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    q0();
                    o0();
                    r0();
                    n0();
                    p0();
                    s0();
                    u0();
                    v0();
                }
            }

            public b A0(MessageOptions messageOptions) {
                MessageOptions messageOptions2;
                r0<MessageOptions, MessageOptions.b, l> r0Var = this.A;
                if (r0Var == null) {
                    if ((this.f8478e & 128) != 128 || (messageOptions2 = this.f8492z) == null || messageOptions2 == MessageOptions.getDefaultInstance()) {
                        this.f8492z = messageOptions;
                    } else {
                        this.f8492z = MessageOptions.newBuilder(this.f8492z).p0(messageOptions).b();
                    }
                    T();
                } else {
                    r0Var.e(messageOptions);
                }
                this.f8478e |= 128;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b D0(String str) {
                str.getClass();
                this.f8478e |= 1;
                this.f8479f = str;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8449f.e(DescriptorProto.class, b.class);
            }

            public b Y(ExtensionRange extensionRange) {
                q0<ExtensionRange, ExtensionRange.b, c> q0Var = this.f8489w;
                if (q0Var == null) {
                    extensionRange.getClass();
                    g0();
                    this.f8488v.add(extensionRange);
                    T();
                } else {
                    q0Var.c(extensionRange);
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public DescriptorProto build() {
                DescriptorProto descriptorProtoB = b();
                if (descriptorProtoB.isInitialized()) {
                    return descriptorProtoB;
                }
                throw a.AbstractC0172a.D(descriptorProtoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public DescriptorProto b() {
                DescriptorProto descriptorProto = new DescriptorProto(this, (a) null);
                int i11 = this.f8478e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                descriptorProto.name_ = this.f8479f;
                q0<FieldDescriptorProto, FieldDescriptorProto.b, h> q0Var = this.f8481i;
                if (q0Var == null) {
                    if ((this.f8478e & 2) == 2) {
                        this.f8480g = Collections.unmodifiableList(this.f8480g);
                        this.f8478e &= -3;
                    }
                    descriptorProto.field_ = this.f8480g;
                } else {
                    descriptorProto.field_ = q0Var.d();
                }
                q0<FieldDescriptorProto, FieldDescriptorProto.b, h> q0Var2 = this.f8483o;
                if (q0Var2 == null) {
                    if ((this.f8478e & 4) == 4) {
                        this.f8482k = Collections.unmodifiableList(this.f8482k);
                        this.f8478e &= -5;
                    }
                    descriptorProto.extension_ = this.f8482k;
                } else {
                    descriptorProto.extension_ = q0Var2.d();
                }
                q0<DescriptorProto, b, b> q0Var3 = this.f8485q;
                if (q0Var3 == null) {
                    if ((this.f8478e & 8) == 8) {
                        this.f8484p = Collections.unmodifiableList(this.f8484p);
                        this.f8478e &= -9;
                    }
                    descriptorProto.nestedType_ = this.f8484p;
                } else {
                    descriptorProto.nestedType_ = q0Var3.d();
                }
                q0<EnumDescriptorProto, EnumDescriptorProto.b, c> q0Var4 = this.f8487s;
                if (q0Var4 == null) {
                    if ((this.f8478e & 16) == 16) {
                        this.f8486r = Collections.unmodifiableList(this.f8486r);
                        this.f8478e &= -17;
                    }
                    descriptorProto.enumType_ = this.f8486r;
                } else {
                    descriptorProto.enumType_ = q0Var4.d();
                }
                q0<ExtensionRange, ExtensionRange.b, c> q0Var5 = this.f8489w;
                if (q0Var5 == null) {
                    if ((this.f8478e & 32) == 32) {
                        this.f8488v = Collections.unmodifiableList(this.f8488v);
                        this.f8478e &= -33;
                    }
                    descriptorProto.extensionRange_ = this.f8488v;
                } else {
                    descriptorProto.extensionRange_ = q0Var5.d();
                }
                q0<OneofDescriptorProto, OneofDescriptorProto.b, o> q0Var6 = this.f8491y;
                if (q0Var6 == null) {
                    if ((this.f8478e & 64) == 64) {
                        this.f8490x = Collections.unmodifiableList(this.f8490x);
                        this.f8478e &= -65;
                    }
                    descriptorProto.oneofDecl_ = this.f8490x;
                } else {
                    descriptorProto.oneofDecl_ = q0Var6.d();
                }
                if ((i11 & 128) == 128) {
                    i12 |= 2;
                }
                r0<MessageOptions, MessageOptions.b, l> r0Var = this.A;
                if (r0Var == null) {
                    descriptorProto.options_ = this.f8492z;
                } else {
                    descriptorProto.options_ = (MessageOptions) r0Var.b();
                }
                q0<ReservedRange, ReservedRange.b, d> q0Var7 = this.H;
                if (q0Var7 == null) {
                    if ((this.f8478e & 256) == 256) {
                        this.B = Collections.unmodifiableList(this.B);
                        this.f8478e &= -257;
                    }
                    descriptorProto.reservedRange_ = this.B;
                } else {
                    descriptorProto.reservedRange_ = q0Var7.d();
                }
                if ((this.f8478e & 512) == 512) {
                    this.I = this.I.w();
                    this.f8478e &= -513;
                }
                descriptorProto.reservedName_ = this.I;
                descriptorProto.bitField0_ = i12;
                S();
                return descriptorProto;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8448e;
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public DescriptorProto getDefaultInstanceForType() {
                return DescriptorProto.getDefaultInstance();
            }

            public MessageOptions t0() {
                r0<MessageOptions, MessageOptions.b, l> r0Var = this.A;
                if (r0Var != null) {
                    return (MessageOptions) r0Var.d();
                }
                MessageOptions messageOptions = this.f8492z;
                return messageOptions == null ? MessageOptions.getDefaultInstance() : messageOptions;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.DescriptorProto.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$DescriptorProto> r1 = com.google.protobuf.DescriptorProtos.DescriptorProto.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$DescriptorProto r3 = (com.google.protobuf.DescriptorProtos.DescriptorProto) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.y0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$DescriptorProto r4 = (com.google.protobuf.DescriptorProtos.DescriptorProto) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.y0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.DescriptorProto.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$DescriptorProto$b");
            }

            public b y0(DescriptorProto descriptorProto) {
                if (descriptorProto == DescriptorProto.getDefaultInstance()) {
                    return this;
                }
                if (descriptorProto.hasName()) {
                    this.f8478e |= 1;
                    this.f8479f = descriptorProto.name_;
                    T();
                }
                if (this.f8481i == null) {
                    if (!descriptorProto.field_.isEmpty()) {
                        if (this.f8480g.isEmpty()) {
                            this.f8480g = descriptorProto.field_;
                            this.f8478e &= -3;
                        } else {
                            h0();
                            this.f8480g.addAll(descriptorProto.field_);
                        }
                        T();
                    }
                } else if (!descriptorProto.field_.isEmpty()) {
                    if (this.f8481i.i()) {
                        this.f8481i.e();
                        this.f8481i = null;
                        this.f8480g = descriptorProto.field_;
                        this.f8478e &= -3;
                        this.f8481i = GeneratedMessageV3.alwaysUseFieldBuilders ? q0() : null;
                    } else {
                        this.f8481i.b(descriptorProto.field_);
                    }
                }
                if (this.f8483o == null) {
                    if (!descriptorProto.extension_.isEmpty()) {
                        if (this.f8482k.isEmpty()) {
                            this.f8482k = descriptorProto.extension_;
                            this.f8478e &= -5;
                        } else {
                            f0();
                            this.f8482k.addAll(descriptorProto.extension_);
                        }
                        T();
                    }
                } else if (!descriptorProto.extension_.isEmpty()) {
                    if (this.f8483o.i()) {
                        this.f8483o.e();
                        this.f8483o = null;
                        this.f8482k = descriptorProto.extension_;
                        this.f8478e &= -5;
                        this.f8483o = GeneratedMessageV3.alwaysUseFieldBuilders ? o0() : null;
                    } else {
                        this.f8483o.b(descriptorProto.extension_);
                    }
                }
                if (this.f8485q == null) {
                    if (!descriptorProto.nestedType_.isEmpty()) {
                        if (this.f8484p.isEmpty()) {
                            this.f8484p = descriptorProto.nestedType_;
                            this.f8478e &= -9;
                        } else {
                            i0();
                            this.f8484p.addAll(descriptorProto.nestedType_);
                        }
                        T();
                    }
                } else if (!descriptorProto.nestedType_.isEmpty()) {
                    if (this.f8485q.i()) {
                        this.f8485q.e();
                        this.f8485q = null;
                        this.f8484p = descriptorProto.nestedType_;
                        this.f8478e &= -9;
                        this.f8485q = GeneratedMessageV3.alwaysUseFieldBuilders ? r0() : null;
                    } else {
                        this.f8485q.b(descriptorProto.nestedType_);
                    }
                }
                if (this.f8487s == null) {
                    if (!descriptorProto.enumType_.isEmpty()) {
                        if (this.f8486r.isEmpty()) {
                            this.f8486r = descriptorProto.enumType_;
                            this.f8478e &= -17;
                        } else {
                            e0();
                            this.f8486r.addAll(descriptorProto.enumType_);
                        }
                        T();
                    }
                } else if (!descriptorProto.enumType_.isEmpty()) {
                    if (this.f8487s.i()) {
                        this.f8487s.e();
                        this.f8487s = null;
                        this.f8486r = descriptorProto.enumType_;
                        this.f8478e &= -17;
                        this.f8487s = GeneratedMessageV3.alwaysUseFieldBuilders ? n0() : null;
                    } else {
                        this.f8487s.b(descriptorProto.enumType_);
                    }
                }
                if (this.f8489w == null) {
                    if (!descriptorProto.extensionRange_.isEmpty()) {
                        if (this.f8488v.isEmpty()) {
                            this.f8488v = descriptorProto.extensionRange_;
                            this.f8478e &= -33;
                        } else {
                            g0();
                            this.f8488v.addAll(descriptorProto.extensionRange_);
                        }
                        T();
                    }
                } else if (!descriptorProto.extensionRange_.isEmpty()) {
                    if (this.f8489w.i()) {
                        this.f8489w.e();
                        this.f8489w = null;
                        this.f8488v = descriptorProto.extensionRange_;
                        this.f8478e &= -33;
                        this.f8489w = GeneratedMessageV3.alwaysUseFieldBuilders ? p0() : null;
                    } else {
                        this.f8489w.b(descriptorProto.extensionRange_);
                    }
                }
                if (this.f8491y == null) {
                    if (!descriptorProto.oneofDecl_.isEmpty()) {
                        if (this.f8490x.isEmpty()) {
                            this.f8490x = descriptorProto.oneofDecl_;
                            this.f8478e &= -65;
                        } else {
                            j0();
                            this.f8490x.addAll(descriptorProto.oneofDecl_);
                        }
                        T();
                    }
                } else if (!descriptorProto.oneofDecl_.isEmpty()) {
                    if (this.f8491y.i()) {
                        this.f8491y.e();
                        this.f8491y = null;
                        this.f8490x = descriptorProto.oneofDecl_;
                        this.f8478e &= -65;
                        this.f8491y = GeneratedMessageV3.alwaysUseFieldBuilders ? s0() : null;
                    } else {
                        this.f8491y.b(descriptorProto.oneofDecl_);
                    }
                }
                if (descriptorProto.hasOptions()) {
                    A0(descriptorProto.getOptions());
                }
                if (this.H == null) {
                    if (!descriptorProto.reservedRange_.isEmpty()) {
                        if (this.B.isEmpty()) {
                            this.B = descriptorProto.reservedRange_;
                            this.f8478e &= -257;
                        } else {
                            l0();
                            this.B.addAll(descriptorProto.reservedRange_);
                        }
                        T();
                    }
                } else if (!descriptorProto.reservedRange_.isEmpty()) {
                    if (this.H.i()) {
                        this.H.e();
                        this.H = null;
                        this.B = descriptorProto.reservedRange_;
                        this.f8478e &= -257;
                        this.H = GeneratedMessageV3.alwaysUseFieldBuilders ? v0() : null;
                    } else {
                        this.H.b(descriptorProto.reservedRange_);
                    }
                }
                if (!descriptorProto.reservedName_.isEmpty()) {
                    if (this.I.isEmpty()) {
                        this.I = descriptorProto.reservedName_;
                        this.f8478e &= -513;
                    } else {
                        k0();
                        this.I.addAll(descriptorProto.reservedName_);
                    }
                    T();
                }
                Q(descriptorProto.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof DescriptorProto) {
                    return y0((DescriptorProto) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8479f = "";
                this.f8480g = Collections.emptyList();
                this.f8482k = Collections.emptyList();
                this.f8484p = Collections.emptyList();
                this.f8486r = Collections.emptyList();
                this.f8488v = Collections.emptyList();
                this.f8490x = Collections.emptyList();
                this.f8492z = null;
                this.B = Collections.emptyList();
                this.I = z.f9193d;
                w0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8479f = "";
                this.f8480g = Collections.emptyList();
                this.f8482k = Collections.emptyList();
                this.f8484p = Collections.emptyList();
                this.f8486r = Collections.emptyList();
                this.f8488v = Collections.emptyList();
                this.f8490x = Collections.emptyList();
                this.f8492z = null;
                this.B = Collections.emptyList();
                this.I = z.f9193d;
                w0();
            }
        }

        public interface c extends h0 {
        }

        public interface d extends h0 {
        }

        /* synthetic */ DescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static DescriptorProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8448e;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static DescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<DescriptorProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DescriptorProto)) {
                return super.equals(obj);
            }
            DescriptorProto descriptorProto = (DescriptorProto) obj;
            boolean z11 = hasName() == descriptorProto.hasName();
            if (hasName()) {
                z11 = z11 && getName().equals(descriptorProto.getName());
            }
            boolean z12 = ((((((z11 && getFieldList().equals(descriptorProto.getFieldList())) && getExtensionList().equals(descriptorProto.getExtensionList())) && getNestedTypeList().equals(descriptorProto.getNestedTypeList())) && getEnumTypeList().equals(descriptorProto.getEnumTypeList())) && getExtensionRangeList().equals(descriptorProto.getExtensionRangeList())) && getOneofDeclList().equals(descriptorProto.getOneofDeclList())) && hasOptions() == descriptorProto.hasOptions();
            if (hasOptions()) {
                z12 = z12 && getOptions().equals(descriptorProto.getOptions());
            }
            return ((z12 && getReservedRangeList().equals(descriptorProto.getReservedRangeList())) && m66getReservedNameList().equals(descriptorProto.m66getReservedNameList())) && this.unknownFields.equals(descriptorProto.unknownFields);
        }

        public EnumDescriptorProto getEnumType(int i11) {
            return this.enumType_.get(i11);
        }

        public int getEnumTypeCount() {
            return this.enumType_.size();
        }

        public List<EnumDescriptorProto> getEnumTypeList() {
            return this.enumType_;
        }

        public c getEnumTypeOrBuilder(int i11) {
            return this.enumType_.get(i11);
        }

        public List<? extends c> getEnumTypeOrBuilderList() {
            return this.enumType_;
        }

        public FieldDescriptorProto getExtension(int i11) {
            return this.extension_.get(i11);
        }

        public int getExtensionCount() {
            return this.extension_.size();
        }

        public List<FieldDescriptorProto> getExtensionList() {
            return this.extension_;
        }

        public h getExtensionOrBuilder(int i11) {
            return this.extension_.get(i11);
        }

        public List<? extends h> getExtensionOrBuilderList() {
            return this.extension_;
        }

        public ExtensionRange getExtensionRange(int i11) {
            return this.extensionRange_.get(i11);
        }

        public int getExtensionRangeCount() {
            return this.extensionRange_.size();
        }

        public List<ExtensionRange> getExtensionRangeList() {
            return this.extensionRange_;
        }

        public c getExtensionRangeOrBuilder(int i11) {
            return this.extensionRange_.get(i11);
        }

        public List<? extends c> getExtensionRangeOrBuilderList() {
            return this.extensionRange_;
        }

        public FieldDescriptorProto getField(int i11) {
            return this.field_.get(i11);
        }

        public int getFieldCount() {
            return this.field_.size();
        }

        public List<FieldDescriptorProto> getFieldList() {
            return this.field_;
        }

        public h getFieldOrBuilder(int i11) {
            return this.field_.get(i11);
        }

        public List<? extends h> getFieldOrBuilderList() {
            return this.field_;
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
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

        public DescriptorProto getNestedType(int i11) {
            return this.nestedType_.get(i11);
        }

        public int getNestedTypeCount() {
            return this.nestedType_.size();
        }

        public List<DescriptorProto> getNestedTypeList() {
            return this.nestedType_;
        }

        public b getNestedTypeOrBuilder(int i11) {
            return this.nestedType_.get(i11);
        }

        public List<? extends b> getNestedTypeOrBuilderList() {
            return this.nestedType_;
        }

        public OneofDescriptorProto getOneofDecl(int i11) {
            return this.oneofDecl_.get(i11);
        }

        public int getOneofDeclCount() {
            return this.oneofDecl_.size();
        }

        public List<OneofDescriptorProto> getOneofDeclList() {
            return this.oneofDecl_;
        }

        public o getOneofDeclOrBuilder(int i11) {
            return this.oneofDecl_.get(i11);
        }

        public List<? extends o> getOneofDeclOrBuilderList() {
            return this.oneofDecl_;
        }

        public MessageOptions getOptions() {
            MessageOptions messageOptions = this.options_;
            return messageOptions == null ? MessageOptions.getDefaultInstance() : messageOptions;
        }

        public l getOptionsOrBuilder() {
            MessageOptions messageOptions = this.options_;
            return messageOptions == null ? MessageOptions.getDefaultInstance() : messageOptions;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<DescriptorProto> getParserForType() {
            return PARSER;
        }

        public String getReservedName(int i11) {
            return this.reservedName_.get(i11);
        }

        public ByteString getReservedNameBytes(int i11) {
            return this.reservedName_.L(i11);
        }

        public int getReservedNameCount() {
            return this.reservedName_.size();
        }

        public ReservedRange getReservedRange(int i11) {
            return this.reservedRange_.get(i11);
        }

        public int getReservedRangeCount() {
            return this.reservedRange_.size();
        }

        public List<ReservedRange> getReservedRangeList() {
            return this.reservedRange_;
        }

        public d getReservedRangeOrBuilder(int i11) {
            return this.reservedRange_.get(i11);
        }

        public List<? extends d> getReservedRangeOrBuilderList() {
            return this.reservedRange_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? GeneratedMessageV3.computeStringSize(1, this.name_) + 0 : 0;
            for (int i12 = 0; i12 < this.field_.size(); i12++) {
                iComputeStringSize += CodedOutputStream.E(2, this.field_.get(i12));
            }
            for (int i13 = 0; i13 < this.nestedType_.size(); i13++) {
                iComputeStringSize += CodedOutputStream.E(3, this.nestedType_.get(i13));
            }
            for (int i14 = 0; i14 < this.enumType_.size(); i14++) {
                iComputeStringSize += CodedOutputStream.E(4, this.enumType_.get(i14));
            }
            for (int i15 = 0; i15 < this.extensionRange_.size(); i15++) {
                iComputeStringSize += CodedOutputStream.E(5, this.extensionRange_.get(i15));
            }
            for (int i16 = 0; i16 < this.extension_.size(); i16++) {
                iComputeStringSize += CodedOutputStream.E(6, this.extension_.get(i16));
            }
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += CodedOutputStream.E(7, getOptions());
            }
            for (int i17 = 0; i17 < this.oneofDecl_.size(); i17++) {
                iComputeStringSize += CodedOutputStream.E(8, this.oneofDecl_.get(i17));
            }
            for (int i18 = 0; i18 < this.reservedRange_.size(); i18++) {
                iComputeStringSize += CodedOutputStream.E(9, this.reservedRange_.get(i18));
            }
            int iComputeStringSizeNoTag = 0;
            for (int i19 = 0; i19 < this.reservedName_.size(); i19++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.reservedName_.getRaw(i19));
            }
            int size = iComputeStringSize + iComputeStringSizeNoTag + (m66getReservedNameList().size() * 1) + this.unknownFields.getSerializedSize();
            this.memoizedSize = size;
            return size;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasName()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (getFieldCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getFieldList().hashCode();
            }
            if (getExtensionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + getExtensionList().hashCode();
            }
            if (getNestedTypeCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getNestedTypeList().hashCode();
            }
            if (getEnumTypeCount() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getEnumTypeList().hashCode();
            }
            if (getExtensionRangeCount() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + getExtensionRangeList().hashCode();
            }
            if (getOneofDeclCount() > 0) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + getOneofDeclList().hashCode();
            }
            if (hasOptions()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getOptions().hashCode();
            }
            if (getReservedRangeCount() > 0) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + getReservedRangeList().hashCode();
            }
            if (getReservedNameCount() > 0) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + m66getReservedNameList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8449f.e(DescriptorProto.class, b.class);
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
            for (int i11 = 0; i11 < getFieldCount(); i11++) {
                if (!getField(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i12 = 0; i12 < getExtensionCount(); i12++) {
                if (!getExtension(i12).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i13 = 0; i13 < getNestedTypeCount(); i13++) {
                if (!getNestedType(i13).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i14 = 0; i14 < getEnumTypeCount(); i14++) {
                if (!getEnumType(i14).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i15 = 0; i15 < getExtensionRangeCount(); i15++) {
                if (!getExtensionRange(i15).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i16 = 0; i16 < getOneofDeclCount(); i16++) {
                if (!getOneofDecl(i16).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (!hasOptions() || getOptions().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            for (int i11 = 0; i11 < this.field_.size(); i11++) {
                codedOutputStream.A0(2, this.field_.get(i11));
            }
            for (int i12 = 0; i12 < this.nestedType_.size(); i12++) {
                codedOutputStream.A0(3, this.nestedType_.get(i12));
            }
            for (int i13 = 0; i13 < this.enumType_.size(); i13++) {
                codedOutputStream.A0(4, this.enumType_.get(i13));
            }
            for (int i14 = 0; i14 < this.extensionRange_.size(); i14++) {
                codedOutputStream.A0(5, this.extensionRange_.get(i14));
            }
            for (int i15 = 0; i15 < this.extension_.size(); i15++) {
                codedOutputStream.A0(6, this.extension_.get(i15));
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.A0(7, getOptions());
            }
            for (int i16 = 0; i16 < this.oneofDecl_.size(); i16++) {
                codedOutputStream.A0(8, this.oneofDecl_.get(i16));
            }
            for (int i17 = 0; i17 < this.reservedRange_.size(); i17++) {
                codedOutputStream.A0(9, this.reservedRange_.get(i17));
            }
            for (int i18 = 0; i18 < this.reservedName_.size(); i18++) {
                GeneratedMessageV3.writeString(codedOutputStream, 10, this.reservedName_.getRaw(i18));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ DescriptorProto(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(DescriptorProto descriptorProto) {
            return DEFAULT_INSTANCE.toBuilder().y0(descriptorProto);
        }

        public static DescriptorProto parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        /* JADX INFO: renamed from: getReservedNameList, reason: merged with bridge method [inline-methods] */
        public p0 m66getReservedNameList() {
            return this.reservedName_;
        }

        private DescriptorProto(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static DescriptorProto parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (DescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static DescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public DescriptorProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).y0(this);
        }

        public static DescriptorProto parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private DescriptorProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.field_ = Collections.emptyList();
            this.extension_ = Collections.emptyList();
            this.nestedType_ = Collections.emptyList();
            this.enumType_ = Collections.emptyList();
            this.extensionRange_ = Collections.emptyList();
            this.oneofDecl_ = Collections.emptyList();
            this.reservedRange_ = Collections.emptyList();
            this.reservedName_ = z.f9193d;
        }

        public static DescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static DescriptorProto parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static DescriptorProto parseFrom(InputStream inputStream) throws IOException {
            return (DescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DescriptorProto parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (DescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static DescriptorProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (DescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static DescriptorProto parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (DescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }

        private DescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                try {
                    try {
                        int I = kVar.I();
                        switch (I) {
                            case 0:
                                z11 = true;
                                break;
                            case 10:
                                ByteString byteStringP = kVar.p();
                                this.bitField0_ |= 1;
                                this.name_ = byteStringP;
                                break;
                            case 18:
                                if ((i11 & 2) != 2) {
                                    this.field_ = new ArrayList();
                                    i11 |= 2;
                                }
                                this.field_.add((FieldDescriptorProto) kVar.y(FieldDescriptorProto.PARSER, sVar));
                                break;
                            case 26:
                                if ((i11 & 8) != 8) {
                                    this.nestedType_ = new ArrayList();
                                    i11 |= 8;
                                }
                                this.nestedType_.add((DescriptorProto) kVar.y(PARSER, sVar));
                                break;
                            case 34:
                                if ((i11 & 16) != 16) {
                                    this.enumType_ = new ArrayList();
                                    i11 |= 16;
                                }
                                this.enumType_.add((EnumDescriptorProto) kVar.y(EnumDescriptorProto.PARSER, sVar));
                                break;
                            case 42:
                                if ((i11 & 32) != 32) {
                                    this.extensionRange_ = new ArrayList();
                                    i11 |= 32;
                                }
                                this.extensionRange_.add((ExtensionRange) kVar.y(ExtensionRange.PARSER, sVar));
                                break;
                            case 50:
                                if ((i11 & 4) != 4) {
                                    this.extension_ = new ArrayList();
                                    i11 |= 4;
                                }
                                this.extension_.add((FieldDescriptorProto) kVar.y(FieldDescriptorProto.PARSER, sVar));
                                break;
                            case 58:
                                MessageOptions.b builder = (this.bitField0_ & 2) == 2 ? this.options_.toBuilder() : null;
                                MessageOptions messageOptions = (MessageOptions) kVar.y(MessageOptions.PARSER, sVar);
                                this.options_ = messageOptions;
                                if (builder != null) {
                                    builder.p0(messageOptions);
                                    this.options_ = builder.b();
                                }
                                this.bitField0_ |= 2;
                                break;
                            case 66:
                                if ((i11 & 64) != 64) {
                                    this.oneofDecl_ = new ArrayList();
                                    i11 |= 64;
                                }
                                this.oneofDecl_.add((OneofDescriptorProto) kVar.y(OneofDescriptorProto.PARSER, sVar));
                                break;
                            case 74:
                                if ((i11 & 256) != 256) {
                                    this.reservedRange_ = new ArrayList();
                                    i11 |= 256;
                                }
                                this.reservedRange_.add((ReservedRange) kVar.y(ReservedRange.PARSER, sVar));
                                break;
                            case 82:
                                ByteString byteStringP2 = kVar.p();
                                if ((i11 & 512) != 512) {
                                    this.reservedName_ = new z();
                                    i11 |= 512;
                                }
                                this.reservedName_.d(byteStringP2);
                                break;
                            default:
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    z11 = true;
                                }
                                break;
                        }
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if ((i11 & 2) == 2) {
                        this.field_ = Collections.unmodifiableList(this.field_);
                    }
                    if ((i11 & 8) == 8) {
                        this.nestedType_ = Collections.unmodifiableList(this.nestedType_);
                    }
                    if ((i11 & 16) == 16) {
                        this.enumType_ = Collections.unmodifiableList(this.enumType_);
                    }
                    if ((i11 & 32) == 32) {
                        this.extensionRange_ = Collections.unmodifiableList(this.extensionRange_);
                    }
                    if ((i11 & 4) == 4) {
                        this.extension_ = Collections.unmodifiableList(this.extension_);
                    }
                    if ((i11 & 64) == 64) {
                        this.oneofDecl_ = Collections.unmodifiableList(this.oneofDecl_);
                    }
                    if ((i11 & 256) == 256) {
                        this.reservedRange_ = Collections.unmodifiableList(this.reservedRange_);
                    }
                    if ((i11 & 512) == 512) {
                        this.reservedName_ = this.reservedName_.w();
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if ((i11 & 2) == 2) {
                this.field_ = Collections.unmodifiableList(this.field_);
            }
            if ((i11 & 8) == 8) {
                this.nestedType_ = Collections.unmodifiableList(this.nestedType_);
            }
            if ((i11 & 16) == 16) {
                this.enumType_ = Collections.unmodifiableList(this.enumType_);
            }
            if ((i11 & 32) == 32) {
                this.extensionRange_ = Collections.unmodifiableList(this.extensionRange_);
            }
            if ((i11 & 4) == 4) {
                this.extension_ = Collections.unmodifiableList(this.extension_);
            }
            if ((i11 & 64) == 64) {
                this.oneofDecl_ = Collections.unmodifiableList(this.oneofDecl_);
            }
            if ((i11 & 256) == 256) {
                this.reservedRange_ = Collections.unmodifiableList(this.reservedRange_);
            }
            if ((i11 & 512) == 512) {
                this.reservedName_ = this.reservedName_.w();
            }
            this.unknownFields = bVarJ.build();
            makeExtensionsImmutable();
        }
    }

    public static final class EnumDescriptorProto extends GeneratedMessageV3 implements c {
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        public static final int RESERVED_NAME_FIELD_NUMBER = 5;
        public static final int RESERVED_RANGE_FIELD_NUMBER = 4;
        public static final int VALUE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private EnumOptions options_;
        private a0 reservedName_;
        private List<EnumReservedRange> reservedRange_;
        private List<EnumValueDescriptorProto> value_;
        private static final EnumDescriptorProto DEFAULT_INSTANCE = new EnumDescriptorProto();

        @Deprecated
        public static final m0<EnumDescriptorProto> PARSER = new a();

        public static final class EnumReservedRange extends GeneratedMessageV3 implements c {
            public static final int END_FIELD_NUMBER = 2;
            public static final int START_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int bitField0_;
            private int end_;
            private byte memoizedIsInitialized;
            private int start_;
            private static final EnumReservedRange DEFAULT_INSTANCE = new EnumReservedRange();

            @Deprecated
            public static final m0<EnumReservedRange> PARSER = new a();

            static class a extends com.google.protobuf.c<EnumReservedRange> {
                a() {
                }

                @Override // com.google.protobuf.m0
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public EnumReservedRange k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                    return new EnumReservedRange(kVar, sVar, null);
                }
            }

            public static final class b extends GeneratedMessageV3.b<b> implements c {

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f8493e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private int f8494f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private int f8495g;

                /* synthetic */ b(a aVar) {
                    this();
                }

                private void e0() {
                    boolean z11 = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                protected GeneratedMessageV3.e M() {
                    return DescriptorProtos.f8463t.e(EnumReservedRange.class, b.class);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
                public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.c(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
                public EnumReservedRange build() {
                    EnumReservedRange enumReservedRangeB = b();
                    if (enumReservedRangeB.isInitialized()) {
                        return enumReservedRangeB;
                    }
                    throw a.AbstractC0172a.D(enumReservedRangeB);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
                public EnumReservedRange b() {
                    EnumReservedRange enumReservedRange = new EnumReservedRange(this, (a) null);
                    int i11 = this.f8493e;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    enumReservedRange.start_ = this.f8494f;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    enumReservedRange.end_ = this.f8495g;
                    enumReservedRange.bitField0_ = i12;
                    S();
                    return enumReservedRange;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
                public b o() {
                    return (b) super.o();
                }

                @Override // com.google.protobuf.g0, com.google.protobuf.h0
                /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
                public EnumReservedRange getDefaultInstanceForType() {
                    return EnumReservedRange.getDefaultInstance();
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public com.google.protobuf.DescriptorProtos.EnumDescriptorProto.EnumReservedRange.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$EnumDescriptorProto$EnumReservedRange> r1 = com.google.protobuf.DescriptorProtos.EnumDescriptorProto.EnumReservedRange.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        com.google.protobuf.DescriptorProtos$EnumDescriptorProto$EnumReservedRange r3 = (com.google.protobuf.DescriptorProtos.EnumDescriptorProto.EnumReservedRange) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.g0(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1f
                    L11:
                        r3 = move-exception
                        com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                        com.google.protobuf.DescriptorProtos$EnumDescriptorProto$EnumReservedRange r4 = (com.google.protobuf.DescriptorProtos.EnumDescriptorProto.EnumReservedRange) r4     // Catch: java.lang.Throwable -> Lf
                        java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                        throw r3     // Catch: java.lang.Throwable -> L1d
                    L1d:
                        r3 = move-exception
                        r0 = r4
                    L1f:
                        if (r0 == 0) goto L24
                        r2.g0(r0)
                    L24:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.EnumDescriptorProto.EnumReservedRange.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$EnumDescriptorProto$EnumReservedRange$b");
                }

                public b g0(EnumReservedRange enumReservedRange) {
                    if (enumReservedRange == EnumReservedRange.getDefaultInstance()) {
                        return this;
                    }
                    if (enumReservedRange.hasStart()) {
                        l0(enumReservedRange.getStart());
                    }
                    if (enumReservedRange.hasEnd()) {
                        j0(enumReservedRange.getEnd());
                    }
                    Q(enumReservedRange.unknownFields);
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
                public Descriptors.b getDescriptorForType() {
                    return DescriptorProtos.f8462s;
                }

                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
                public b x(e0 e0Var) {
                    if (e0Var instanceof EnumReservedRange) {
                        return g0((EnumReservedRange) e0Var);
                    }
                    super.x(e0Var);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
                public final b Q(b1 b1Var) {
                    return (b) super.Q(b1Var);
                }

                public b j0(int i11) {
                    this.f8493e |= 2;
                    this.f8495g = i11;
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
                public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.e0(fieldDescriptor, obj);
                }

                public b l0(int i11) {
                    this.f8493e |= 1;
                    this.f8494f = i11;
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
                public final b a0(b1 b1Var) {
                    return (b) super.a0(b1Var);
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

            /* synthetic */ EnumReservedRange(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
                this(kVar, sVar);
            }

            public static EnumReservedRange getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.b getDescriptor() {
                return DescriptorProtos.f8462s;
            }

            public static b newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static EnumReservedRange parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (EnumReservedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static EnumReservedRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.j(byteBuffer);
            }

            public static m0<EnumReservedRange> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof EnumReservedRange)) {
                    return super.equals(obj);
                }
                EnumReservedRange enumReservedRange = (EnumReservedRange) obj;
                boolean z11 = hasStart() == enumReservedRange.hasStart();
                if (hasStart()) {
                    z11 = z11 && getStart() == enumReservedRange.getStart();
                }
                boolean z12 = z11 && hasEnd() == enumReservedRange.hasEnd();
                if (hasEnd()) {
                    z12 = z12 && getEnd() == enumReservedRange.getEnd();
                }
                return z12 && this.unknownFields.equals(enumReservedRange.unknownFields);
            }

            public int getEnd() {
                return this.end_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public m0<EnumReservedRange> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
            public int getSerializedSize() {
                int i11 = this.memoizedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iV = (this.bitField0_ & 1) == 1 ? 0 + CodedOutputStream.v(1, this.start_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    iV += CodedOutputStream.v(2, this.end_);
                }
                int serializedSize = iV + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            public int getStart() {
                return this.start_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
            public final b1 getUnknownFields() {
                return this.unknownFields;
            }

            public boolean hasEnd() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasStart() {
                return (this.bitField0_ & 1) == 1;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i11 = this.memoizedHashCode;
                if (i11 != 0) {
                    return i11;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasStart()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getStart();
                }
                if (hasEnd()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getEnd();
                }
                int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
                return DescriptorProtos.f8463t.e(EnumReservedRange.class, b.class);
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
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.w0(1, this.start_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.w0(2, this.end_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            /* synthetic */ EnumReservedRange(GeneratedMessageV3.b bVar, a aVar) {
                this(bVar);
            }

            public static b newBuilder(EnumReservedRange enumReservedRange) {
                return DEFAULT_INSTANCE.toBuilder().g0(enumReservedRange);
            }

            public static EnumReservedRange parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.m(byteBuffer, sVar);
            }

            private EnumReservedRange(GeneratedMessageV3.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static EnumReservedRange parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (EnumReservedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
            }

            public static EnumReservedRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.c(byteString);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
            public EnumReservedRange getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b toBuilder() {
                a aVar = null;
                return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).g0(this);
            }

            public static EnumReservedRange parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.b(byteString, sVar);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b newBuilderForType() {
                return newBuilder();
            }

            private EnumReservedRange() {
                this.memoizedIsInitialized = (byte) -1;
                this.start_ = 0;
                this.end_ = 0;
            }

            public static EnumReservedRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.a(bArr);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public b newBuilderForType(GeneratedMessageV3.c cVar) {
                return new b(cVar, null);
            }

            public static EnumReservedRange parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.n(bArr, sVar);
            }

            public static EnumReservedRange parseFrom(InputStream inputStream) throws IOException {
                return (EnumReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            private EnumReservedRange(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                this();
                sVar.getClass();
                b1.b bVarJ = b1.j();
                boolean z11 = false;
                while (!z11) {
                    try {
                        try {
                            int I = kVar.I();
                            if (I != 0) {
                                if (I == 8) {
                                    this.bitField0_ |= 1;
                                    this.start_ = kVar.w();
                                } else if (I != 16) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    this.bitField0_ |= 2;
                                    this.end_ = kVar.w();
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

            public static EnumReservedRange parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (EnumReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
            }

            public static EnumReservedRange parseFrom(com.google.protobuf.k kVar) throws IOException {
                return (EnumReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
            }

            public static EnumReservedRange parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
                return (EnumReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
            }
        }

        static class a extends com.google.protobuf.c<EnumDescriptorProto> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public EnumDescriptorProto k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new EnumDescriptorProto(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements c {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8496e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f8497f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List<EnumValueDescriptorProto> f8498g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private q0<EnumValueDescriptorProto, EnumValueDescriptorProto.b, e> f8499i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private EnumOptions f8500k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private r0<EnumOptions, EnumOptions.b, d> f8501o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private List<EnumReservedRange> f8502p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private q0<EnumReservedRange, EnumReservedRange.b, c> f8503q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private a0 f8504r;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void d0() {
                if ((this.f8496e & 16) != 16) {
                    this.f8504r = new z(this.f8504r);
                    this.f8496e |= 16;
                }
            }

            private void e0() {
                if ((this.f8496e & 8) != 8) {
                    this.f8502p = new ArrayList(this.f8502p);
                    this.f8496e |= 8;
                }
            }

            private void f0() {
                if ((this.f8496e & 2) != 2) {
                    this.f8498g = new ArrayList(this.f8498g);
                    this.f8496e |= 2;
                }
            }

            private r0<EnumOptions, EnumOptions.b, d> i0() {
                if (this.f8501o == null) {
                    this.f8501o = new r0<>(h0(), K(), P());
                    this.f8500k = null;
                }
                return this.f8501o;
            }

            private q0<EnumReservedRange, EnumReservedRange.b, c> j0() {
                if (this.f8503q == null) {
                    this.f8503q = new q0<>(this.f8502p, (this.f8496e & 8) == 8, K(), P());
                    this.f8502p = null;
                }
                return this.f8503q;
            }

            private q0<EnumValueDescriptorProto, EnumValueDescriptorProto.b, e> k0() {
                if (this.f8499i == null) {
                    this.f8499i = new q0<>(this.f8498g, (this.f8496e & 2) == 2, K(), P());
                    this.f8498g = null;
                }
                return this.f8499i;
            }

            private void l0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    k0();
                    i0();
                    j0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8461r.e(EnumDescriptorProto.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public EnumDescriptorProto build() {
                EnumDescriptorProto enumDescriptorProtoB = b();
                if (enumDescriptorProtoB.isInitialized()) {
                    return enumDescriptorProtoB;
                }
                throw a.AbstractC0172a.D(enumDescriptorProtoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public EnumDescriptorProto b() {
                EnumDescriptorProto enumDescriptorProto = new EnumDescriptorProto(this, (a) null);
                int i11 = this.f8496e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                enumDescriptorProto.name_ = this.f8497f;
                q0<EnumValueDescriptorProto, EnumValueDescriptorProto.b, e> q0Var = this.f8499i;
                if (q0Var == null) {
                    if ((this.f8496e & 2) == 2) {
                        this.f8498g = Collections.unmodifiableList(this.f8498g);
                        this.f8496e &= -3;
                    }
                    enumDescriptorProto.value_ = this.f8498g;
                } else {
                    enumDescriptorProto.value_ = q0Var.d();
                }
                if ((i11 & 4) == 4) {
                    i12 |= 2;
                }
                r0<EnumOptions, EnumOptions.b, d> r0Var = this.f8501o;
                if (r0Var == null) {
                    enumDescriptorProto.options_ = this.f8500k;
                } else {
                    enumDescriptorProto.options_ = (EnumOptions) r0Var.b();
                }
                q0<EnumReservedRange, EnumReservedRange.b, c> q0Var2 = this.f8503q;
                if (q0Var2 == null) {
                    if ((this.f8496e & 8) == 8) {
                        this.f8502p = Collections.unmodifiableList(this.f8502p);
                        this.f8496e &= -9;
                    }
                    enumDescriptorProto.reservedRange_ = this.f8502p;
                } else {
                    enumDescriptorProto.reservedRange_ = q0Var2.d();
                }
                if ((this.f8496e & 16) == 16) {
                    this.f8504r = this.f8504r.w();
                    this.f8496e &= -17;
                }
                enumDescriptorProto.reservedName_ = this.f8504r;
                enumDescriptorProto.bitField0_ = i12;
                S();
                return enumDescriptorProto;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public EnumDescriptorProto getDefaultInstanceForType() {
                return EnumDescriptorProto.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8460q;
            }

            public EnumOptions h0() {
                r0<EnumOptions, EnumOptions.b, d> r0Var = this.f8501o;
                if (r0Var != null) {
                    return (EnumOptions) r0Var.d();
                }
                EnumOptions enumOptions = this.f8500k;
                return enumOptions == null ? EnumOptions.getDefaultInstance() : enumOptions;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.EnumDescriptorProto.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$EnumDescriptorProto> r1 = com.google.protobuf.DescriptorProtos.EnumDescriptorProto.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$EnumDescriptorProto r3 = (com.google.protobuf.DescriptorProtos.EnumDescriptorProto) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.n0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$EnumDescriptorProto r4 = (com.google.protobuf.DescriptorProtos.EnumDescriptorProto) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.n0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.EnumDescriptorProto.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$EnumDescriptorProto$b");
            }

            public b n0(EnumDescriptorProto enumDescriptorProto) {
                if (enumDescriptorProto == EnumDescriptorProto.getDefaultInstance()) {
                    return this;
                }
                if (enumDescriptorProto.hasName()) {
                    this.f8496e |= 1;
                    this.f8497f = enumDescriptorProto.name_;
                    T();
                }
                if (this.f8499i == null) {
                    if (!enumDescriptorProto.value_.isEmpty()) {
                        if (this.f8498g.isEmpty()) {
                            this.f8498g = enumDescriptorProto.value_;
                            this.f8496e &= -3;
                        } else {
                            f0();
                            this.f8498g.addAll(enumDescriptorProto.value_);
                        }
                        T();
                    }
                } else if (!enumDescriptorProto.value_.isEmpty()) {
                    if (this.f8499i.i()) {
                        this.f8499i.e();
                        this.f8499i = null;
                        this.f8498g = enumDescriptorProto.value_;
                        this.f8496e &= -3;
                        this.f8499i = GeneratedMessageV3.alwaysUseFieldBuilders ? k0() : null;
                    } else {
                        this.f8499i.b(enumDescriptorProto.value_);
                    }
                }
                if (enumDescriptorProto.hasOptions()) {
                    p0(enumDescriptorProto.getOptions());
                }
                if (this.f8503q == null) {
                    if (!enumDescriptorProto.reservedRange_.isEmpty()) {
                        if (this.f8502p.isEmpty()) {
                            this.f8502p = enumDescriptorProto.reservedRange_;
                            this.f8496e &= -9;
                        } else {
                            e0();
                            this.f8502p.addAll(enumDescriptorProto.reservedRange_);
                        }
                        T();
                    }
                } else if (!enumDescriptorProto.reservedRange_.isEmpty()) {
                    if (this.f8503q.i()) {
                        this.f8503q.e();
                        this.f8503q = null;
                        this.f8502p = enumDescriptorProto.reservedRange_;
                        this.f8496e &= -9;
                        this.f8503q = GeneratedMessageV3.alwaysUseFieldBuilders ? j0() : null;
                    } else {
                        this.f8503q.b(enumDescriptorProto.reservedRange_);
                    }
                }
                if (!enumDescriptorProto.reservedName_.isEmpty()) {
                    if (this.f8504r.isEmpty()) {
                        this.f8504r = enumDescriptorProto.reservedName_;
                        this.f8496e &= -17;
                    } else {
                        d0();
                        this.f8504r.addAll(enumDescriptorProto.reservedName_);
                    }
                    T();
                }
                Q(enumDescriptorProto.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof EnumDescriptorProto) {
                    return n0((EnumDescriptorProto) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b p0(EnumOptions enumOptions) {
                EnumOptions enumOptions2;
                r0<EnumOptions, EnumOptions.b, d> r0Var = this.f8501o;
                if (r0Var == null) {
                    if ((this.f8496e & 4) != 4 || (enumOptions2 = this.f8500k) == null || enumOptions2 == EnumOptions.getDefaultInstance()) {
                        this.f8500k = enumOptions;
                    } else {
                        this.f8500k = EnumOptions.newBuilder(this.f8500k).p0(enumOptions).b();
                    }
                    T();
                } else {
                    r0Var.e(enumOptions);
                }
                this.f8496e |= 4;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8497f = "";
                this.f8498g = Collections.emptyList();
                this.f8500k = null;
                this.f8502p = Collections.emptyList();
                this.f8504r = z.f9193d;
                l0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8497f = "";
                this.f8498g = Collections.emptyList();
                this.f8500k = null;
                this.f8502p = Collections.emptyList();
                this.f8504r = z.f9193d;
                l0();
            }
        }

        public interface c extends h0 {
        }

        /* synthetic */ EnumDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static EnumDescriptorProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8460q;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static EnumDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EnumDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EnumDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<EnumDescriptorProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EnumDescriptorProto)) {
                return super.equals(obj);
            }
            EnumDescriptorProto enumDescriptorProto = (EnumDescriptorProto) obj;
            boolean z11 = hasName() == enumDescriptorProto.hasName();
            if (hasName()) {
                z11 = z11 && getName().equals(enumDescriptorProto.getName());
            }
            boolean z12 = (z11 && getValueList().equals(enumDescriptorProto.getValueList())) && hasOptions() == enumDescriptorProto.hasOptions();
            if (hasOptions()) {
                z12 = z12 && getOptions().equals(enumDescriptorProto.getOptions());
            }
            return ((z12 && getReservedRangeList().equals(enumDescriptorProto.getReservedRangeList())) && m67getReservedNameList().equals(enumDescriptorProto.m67getReservedNameList())) && this.unknownFields.equals(enumDescriptorProto.unknownFields);
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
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

        public EnumOptions getOptions() {
            EnumOptions enumOptions = this.options_;
            return enumOptions == null ? EnumOptions.getDefaultInstance() : enumOptions;
        }

        public d getOptionsOrBuilder() {
            EnumOptions enumOptions = this.options_;
            return enumOptions == null ? EnumOptions.getDefaultInstance() : enumOptions;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<EnumDescriptorProto> getParserForType() {
            return PARSER;
        }

        public String getReservedName(int i11) {
            return this.reservedName_.get(i11);
        }

        public ByteString getReservedNameBytes(int i11) {
            return this.reservedName_.L(i11);
        }

        public int getReservedNameCount() {
            return this.reservedName_.size();
        }

        public EnumReservedRange getReservedRange(int i11) {
            return this.reservedRange_.get(i11);
        }

        public int getReservedRangeCount() {
            return this.reservedRange_.size();
        }

        public List<EnumReservedRange> getReservedRangeList() {
            return this.reservedRange_;
        }

        public c getReservedRangeOrBuilder(int i11) {
            return this.reservedRange_.get(i11);
        }

        public List<? extends c> getReservedRangeOrBuilderList() {
            return this.reservedRange_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? GeneratedMessageV3.computeStringSize(1, this.name_) + 0 : 0;
            for (int i12 = 0; i12 < this.value_.size(); i12++) {
                iComputeStringSize += CodedOutputStream.E(2, this.value_.get(i12));
            }
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += CodedOutputStream.E(3, getOptions());
            }
            for (int i13 = 0; i13 < this.reservedRange_.size(); i13++) {
                iComputeStringSize += CodedOutputStream.E(4, this.reservedRange_.get(i13));
            }
            int iComputeStringSizeNoTag = 0;
            for (int i14 = 0; i14 < this.reservedName_.size(); i14++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.reservedName_.getRaw(i14));
            }
            int size = iComputeStringSize + iComputeStringSizeNoTag + (m67getReservedNameList().size() * 1) + this.unknownFields.getSerializedSize();
            this.memoizedSize = size;
            return size;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public EnumValueDescriptorProto getValue(int i11) {
            return this.value_.get(i11);
        }

        public int getValueCount() {
            return this.value_.size();
        }

        public List<EnumValueDescriptorProto> getValueList() {
            return this.value_;
        }

        public e getValueOrBuilder(int i11) {
            return this.value_.get(i11);
        }

        public List<? extends e> getValueOrBuilderList() {
            return this.value_;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasName()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (getValueCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getValueList().hashCode();
            }
            if (hasOptions()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getOptions().hashCode();
            }
            if (getReservedRangeCount() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getReservedRangeList().hashCode();
            }
            if (getReservedNameCount() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + m67getReservedNameList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8461r.e(EnumDescriptorProto.class, b.class);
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
            for (int i11 = 0; i11 < getValueCount(); i11++) {
                if (!getValue(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (!hasOptions() || getOptions().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            for (int i11 = 0; i11 < this.value_.size(); i11++) {
                codedOutputStream.A0(2, this.value_.get(i11));
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.A0(3, getOptions());
            }
            for (int i12 = 0; i12 < this.reservedRange_.size(); i12++) {
                codedOutputStream.A0(4, this.reservedRange_.get(i12));
            }
            for (int i13 = 0; i13 < this.reservedName_.size(); i13++) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.reservedName_.getRaw(i13));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ EnumDescriptorProto(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(EnumDescriptorProto enumDescriptorProto) {
            return DEFAULT_INSTANCE.toBuilder().n0(enumDescriptorProto);
        }

        public static EnumDescriptorProto parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        /* JADX INFO: renamed from: getReservedNameList, reason: merged with bridge method [inline-methods] */
        public p0 m67getReservedNameList() {
            return this.reservedName_;
        }

        private EnumDescriptorProto(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static EnumDescriptorProto parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (EnumDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static EnumDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public EnumDescriptorProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).n0(this);
        }

        public static EnumDescriptorProto parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private EnumDescriptorProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.value_ = Collections.emptyList();
            this.reservedRange_ = Collections.emptyList();
            this.reservedName_ = z.f9193d;
        }

        public static EnumDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static EnumDescriptorProto parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static EnumDescriptorProto parseFrom(InputStream inputStream) throws IOException {
            return (EnumDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static EnumDescriptorProto parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (EnumDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        private EnumDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                                ByteString byteStringP = kVar.p();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.name_ = byteStringP;
                            } else if (I == 18) {
                                if ((i11 & 2) != 2) {
                                    this.value_ = new ArrayList();
                                    i11 |= 2;
                                }
                                this.value_.add((EnumValueDescriptorProto) kVar.y(EnumValueDescriptorProto.PARSER, sVar));
                            } else if (I == 26) {
                                EnumOptions.b builder = (this.bitField0_ & 2) == 2 ? this.options_.toBuilder() : null;
                                EnumOptions enumOptions = (EnumOptions) kVar.y(EnumOptions.PARSER, sVar);
                                this.options_ = enumOptions;
                                if (builder != null) {
                                    builder.p0(enumOptions);
                                    this.options_ = builder.b();
                                }
                                this.bitField0_ |= 2;
                            } else if (I == 34) {
                                if ((i11 & 8) != 8) {
                                    this.reservedRange_ = new ArrayList();
                                    i11 |= 8;
                                }
                                this.reservedRange_.add((EnumReservedRange) kVar.y(EnumReservedRange.PARSER, sVar));
                            } else if (I != 42) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                ByteString byteStringP2 = kVar.p();
                                if ((i11 & 16) != 16) {
                                    this.reservedName_ = new z();
                                    i11 |= 16;
                                }
                                this.reservedName_.d(byteStringP2);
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
                        this.value_ = Collections.unmodifiableList(this.value_);
                    }
                    if ((i11 & 8) == 8) {
                        this.reservedRange_ = Collections.unmodifiableList(this.reservedRange_);
                    }
                    if ((i11 & 16) == 16) {
                        this.reservedName_ = this.reservedName_.w();
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static EnumDescriptorProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (EnumDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static EnumDescriptorProto parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (EnumDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class EnumOptions extends GeneratedMessageV3.ExtendableMessage<EnumOptions> implements d {
        public static final int ALLOW_ALIAS_FIELD_NUMBER = 2;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private static final long serialVersionUID = 0;
        private boolean allowAlias_;
        private int bitField0_;
        private boolean deprecated_;
        private byte memoizedIsInitialized;
        private List<UninterpretedOption> uninterpretedOption_;
        private static final EnumOptions DEFAULT_INSTANCE = new EnumOptions();

        @Deprecated
        public static final m0<EnumOptions> PARSER = new a();

        static class a extends com.google.protobuf.c<EnumOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public EnumOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new EnumOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<EnumOptions, b> implements d {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8505f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private boolean f8506g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f8507i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private List<UninterpretedOption> f8508k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private q0<UninterpretedOption, UninterpretedOption.b, t> f8509o;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8505f & 4) != 4) {
                    this.f8508k = new ArrayList(this.f8508k);
                    this.f8505f |= 4;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.f8509o == null) {
                    this.f8509o = new q0<>(this.f8508k, (this.f8505f & 4) == 4, K(), P());
                    this.f8508k = null;
                }
                return this.f8509o;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.J.e(EnumOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.I;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public EnumOptions build() {
                EnumOptions enumOptionsB = b();
                if (enumOptionsB.isInitialized()) {
                    return enumOptionsB;
                }
                throw a.AbstractC0172a.D(enumOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public EnumOptions b() {
                EnumOptions enumOptions = new EnumOptions(this, (a) null);
                int i11 = this.f8505f;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                enumOptions.allowAlias_ = this.f8506g;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                enumOptions.deprecated_ = this.f8507i;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.f8509o;
                if (q0Var == null) {
                    if ((this.f8505f & 4) == 4) {
                        this.f8508k = Collections.unmodifiableList(this.f8508k);
                        this.f8505f &= -5;
                    }
                    enumOptions.uninterpretedOption_ = this.f8508k;
                } else {
                    enumOptions.uninterpretedOption_ = q0Var.d();
                }
                enumOptions.bitField0_ = i12;
                S();
                return enumOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public EnumOptions getDefaultInstanceForType() {
                return EnumOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.EnumOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$EnumOptions> r1 = com.google.protobuf.DescriptorProtos.EnumOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$EnumOptions r3 = (com.google.protobuf.DescriptorProtos.EnumOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$EnumOptions r4 = (com.google.protobuf.DescriptorProtos.EnumOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.EnumOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$EnumOptions$b");
            }

            public b p0(EnumOptions enumOptions) {
                if (enumOptions == EnumOptions.getDefaultInstance()) {
                    return this;
                }
                if (enumOptions.hasAllowAlias()) {
                    s0(enumOptions.getAllowAlias());
                }
                if (enumOptions.hasDeprecated()) {
                    t0(enumOptions.getDeprecated());
                }
                if (this.f8509o == null) {
                    if (!enumOptions.uninterpretedOption_.isEmpty()) {
                        if (this.f8508k.isEmpty()) {
                            this.f8508k = enumOptions.uninterpretedOption_;
                            this.f8505f &= -5;
                        } else {
                            k0();
                            this.f8508k.addAll(enumOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!enumOptions.uninterpretedOption_.isEmpty()) {
                    if (this.f8509o.i()) {
                        this.f8509o.e();
                        this.f8509o = null;
                        this.f8508k = enumOptions.uninterpretedOption_;
                        this.f8505f &= -5;
                        this.f8509o = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8509o.b(enumOptions.uninterpretedOption_);
                    }
                }
                d0(enumOptions);
                Q(enumOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof EnumOptions) {
                    return p0((EnumOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b s0(boolean z11) {
                this.f8505f |= 1;
                this.f8506g = z11;
                T();
                return this;
            }

            public b t0(boolean z11) {
                this.f8505f |= 2;
                this.f8507i = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8508k = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8508k = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ EnumOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static EnumOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.I;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static EnumOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EnumOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EnumOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<EnumOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EnumOptions)) {
                return super.equals(obj);
            }
            EnumOptions enumOptions = (EnumOptions) obj;
            boolean z11 = hasAllowAlias() == enumOptions.hasAllowAlias();
            if (hasAllowAlias()) {
                z11 = z11 && getAllowAlias() == enumOptions.getAllowAlias();
            }
            boolean z12 = z11 && hasDeprecated() == enumOptions.hasDeprecated();
            if (hasDeprecated()) {
                z12 = z12 && getDeprecated() == enumOptions.getDeprecated();
            }
            return ((z12 && getUninterpretedOptionList().equals(enumOptions.getUninterpretedOptionList())) && this.unknownFields.equals(enumOptions.unknownFields)) && getExtensionFields().equals(enumOptions.getExtensionFields());
        }

        public boolean getAllowAlias() {
            return this.allowAlias_;
        }

        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<EnumOptions> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = (this.bitField0_ & 1) == 1 ? CodedOutputStream.e(2, this.allowAlias_) + 0 : 0;
            if ((this.bitField0_ & 2) == 2) {
                iE += CodedOutputStream.e(3, this.deprecated_);
            }
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iE += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iE + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasAllowAlias() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasDeprecated() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasAllowAlias()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + w.d(getAllowAlias());
            }
            if (hasDeprecated()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + w.d(getDeprecated());
            }
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.J.e(EnumOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.e0(2, this.allowAlias_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.e0(3, this.deprecated_);
            }
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ EnumOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(EnumOptions enumOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(enumOptions);
        }

        public static EnumOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private EnumOptions(GeneratedMessageV3.d<EnumOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static EnumOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (EnumOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static EnumOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public EnumOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static EnumOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private EnumOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.allowAlias_ = false;
            this.deprecated_ = false;
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static EnumOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static EnumOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static EnumOptions parseFrom(InputStream inputStream) throws IOException {
            return (EnumOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static EnumOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (EnumOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        private EnumOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                            if (I == 16) {
                                this.bitField0_ |= 1;
                                this.allowAlias_ = kVar.o();
                            } else if (I == 24) {
                                this.bitField0_ |= 2;
                                this.deprecated_ = kVar.o();
                            } else if (I != 7994) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if ((i11 & 4) != 4) {
                                    this.uninterpretedOption_ = new ArrayList();
                                    i11 |= 4;
                                }
                                this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if ((i11 & 4) == 4) {
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static EnumOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (EnumOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static EnumOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (EnumOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class EnumValueDescriptorProto extends GeneratedMessageV3 implements e {
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NUMBER_FIELD_NUMBER = 2;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private int number_;
        private EnumValueOptions options_;
        private static final EnumValueDescriptorProto DEFAULT_INSTANCE = new EnumValueDescriptorProto();

        @Deprecated
        public static final m0<EnumValueDescriptorProto> PARSER = new a();

        static class a extends com.google.protobuf.c<EnumValueDescriptorProto> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public EnumValueDescriptorProto k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new EnumValueDescriptorProto(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements e {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8510e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f8511f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f8512g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private EnumValueOptions f8513i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private r0<EnumValueOptions, EnumValueOptions.b, f> f8514k;

            /* synthetic */ b(a aVar) {
                this();
            }

            private r0<EnumValueOptions, EnumValueOptions.b, f> f0() {
                if (this.f8514k == null) {
                    this.f8514k = new r0<>(e0(), K(), P());
                    this.f8513i = null;
                }
                return this.f8514k;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8465v.e(EnumValueDescriptorProto.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public EnumValueDescriptorProto build() {
                EnumValueDescriptorProto enumValueDescriptorProtoB = b();
                if (enumValueDescriptorProtoB.isInitialized()) {
                    return enumValueDescriptorProtoB;
                }
                throw a.AbstractC0172a.D(enumValueDescriptorProtoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public EnumValueDescriptorProto b() {
                EnumValueDescriptorProto enumValueDescriptorProto = new EnumValueDescriptorProto(this, (a) null);
                int i11 = this.f8510e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                enumValueDescriptorProto.name_ = this.f8511f;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                enumValueDescriptorProto.number_ = this.f8512g;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                r0<EnumValueOptions, EnumValueOptions.b, f> r0Var = this.f8514k;
                if (r0Var == null) {
                    enumValueDescriptorProto.options_ = this.f8513i;
                } else {
                    enumValueDescriptorProto.options_ = (EnumValueOptions) r0Var.b();
                }
                enumValueDescriptorProto.bitField0_ = i12;
                S();
                return enumValueDescriptorProto;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public EnumValueDescriptorProto getDefaultInstanceForType() {
                return EnumValueDescriptorProto.getDefaultInstance();
            }

            public EnumValueOptions e0() {
                r0<EnumValueOptions, EnumValueOptions.b, f> r0Var = this.f8514k;
                if (r0Var != null) {
                    return (EnumValueOptions) r0Var.d();
                }
                EnumValueOptions enumValueOptions = this.f8513i;
                return enumValueOptions == null ? EnumValueOptions.getDefaultInstance() : enumValueOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8464u;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.EnumValueDescriptorProto.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$EnumValueDescriptorProto> r1 = com.google.protobuf.DescriptorProtos.EnumValueDescriptorProto.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$EnumValueDescriptorProto r3 = (com.google.protobuf.DescriptorProtos.EnumValueDescriptorProto) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.i0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$EnumValueDescriptorProto r4 = (com.google.protobuf.DescriptorProtos.EnumValueDescriptorProto) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.i0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.EnumValueDescriptorProto.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$EnumValueDescriptorProto$b");
            }

            public b i0(EnumValueDescriptorProto enumValueDescriptorProto) {
                if (enumValueDescriptorProto == EnumValueDescriptorProto.getDefaultInstance()) {
                    return this;
                }
                if (enumValueDescriptorProto.hasName()) {
                    this.f8510e |= 1;
                    this.f8511f = enumValueDescriptorProto.name_;
                    T();
                }
                if (enumValueDescriptorProto.hasNumber()) {
                    o0(enumValueDescriptorProto.getNumber());
                }
                if (enumValueDescriptorProto.hasOptions()) {
                    k0(enumValueDescriptorProto.getOptions());
                }
                Q(enumValueDescriptorProto.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof EnumValueDescriptorProto) {
                    return i0((EnumValueDescriptorProto) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b k0(EnumValueOptions enumValueOptions) {
                EnumValueOptions enumValueOptions2;
                r0<EnumValueOptions, EnumValueOptions.b, f> r0Var = this.f8514k;
                if (r0Var == null) {
                    if ((this.f8510e & 4) != 4 || (enumValueOptions2 = this.f8513i) == null || enumValueOptions2 == EnumValueOptions.getDefaultInstance()) {
                        this.f8513i = enumValueOptions;
                    } else {
                        this.f8513i = EnumValueOptions.newBuilder(this.f8513i).p0(enumValueOptions).b();
                    }
                    T();
                } else {
                    r0Var.e(enumValueOptions);
                }
                this.f8510e |= 4;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b n0(String str) {
                str.getClass();
                this.f8510e |= 1;
                this.f8511f = str;
                T();
                return this;
            }

            public b o0(int i11) {
                this.f8510e |= 2;
                this.f8512g = i11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8511f = "";
                this.f8513i = null;
                g0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8511f = "";
                this.f8513i = null;
                g0();
            }
        }

        /* synthetic */ EnumValueDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static EnumValueDescriptorProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8464u;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static EnumValueDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EnumValueDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EnumValueDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<EnumValueDescriptorProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EnumValueDescriptorProto)) {
                return super.equals(obj);
            }
            EnumValueDescriptorProto enumValueDescriptorProto = (EnumValueDescriptorProto) obj;
            boolean z11 = hasName() == enumValueDescriptorProto.hasName();
            if (hasName()) {
                z11 = z11 && getName().equals(enumValueDescriptorProto.getName());
            }
            boolean z12 = z11 && hasNumber() == enumValueDescriptorProto.hasNumber();
            if (hasNumber()) {
                z12 = z12 && getNumber() == enumValueDescriptorProto.getNumber();
            }
            boolean z13 = z12 && hasOptions() == enumValueDescriptorProto.hasOptions();
            if (hasOptions()) {
                z13 = z13 && getOptions().equals(enumValueDescriptorProto.getOptions());
            }
            return z13 && this.unknownFields.equals(enumValueDescriptorProto.unknownFields);
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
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

        public EnumValueOptions getOptions() {
            EnumValueOptions enumValueOptions = this.options_;
            return enumValueOptions == null ? EnumValueOptions.getDefaultInstance() : enumValueOptions;
        }

        public f getOptionsOrBuilder() {
            EnumValueOptions enumValueOptions = this.options_;
            return enumValueOptions == null ? EnumValueOptions.getDefaultInstance() : enumValueOptions;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<EnumValueDescriptorProto> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? 0 + GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += CodedOutputStream.v(2, this.number_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iComputeStringSize += CodedOutputStream.E(3, getOptions());
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasNumber() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 4) == 4;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasName()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (hasNumber()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getNumber();
            }
            if (hasOptions()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getOptions().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8465v.e(EnumValueDescriptorProto.class, b.class);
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
            if (!hasOptions() || getOptions().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.w0(2, this.number_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.A0(3, getOptions());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ EnumValueDescriptorProto(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(EnumValueDescriptorProto enumValueDescriptorProto) {
            return DEFAULT_INSTANCE.toBuilder().i0(enumValueDescriptorProto);
        }

        public static EnumValueDescriptorProto parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private EnumValueDescriptorProto(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static EnumValueDescriptorProto parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (EnumValueDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static EnumValueDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public EnumValueDescriptorProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
        }

        public static EnumValueDescriptorProto parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private EnumValueDescriptorProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.number_ = 0;
        }

        public static EnumValueDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static EnumValueDescriptorProto parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static EnumValueDescriptorProto parseFrom(InputStream inputStream) throws IOException {
            return (EnumValueDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private EnumValueDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                                ByteString byteStringP = kVar.p();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.name_ = byteStringP;
                            } else if (I == 16) {
                                this.bitField0_ |= 2;
                                this.number_ = kVar.w();
                            } else if (I != 26) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                EnumValueOptions.b builder = (this.bitField0_ & 4) == 4 ? this.options_.toBuilder() : null;
                                EnumValueOptions enumValueOptions = (EnumValueOptions) kVar.y(EnumValueOptions.PARSER, sVar);
                                this.options_ = enumValueOptions;
                                if (builder != null) {
                                    builder.p0(enumValueOptions);
                                    this.options_ = builder.b();
                                }
                                this.bitField0_ |= 4;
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

        public static EnumValueDescriptorProto parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (EnumValueDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static EnumValueDescriptorProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (EnumValueDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static EnumValueDescriptorProto parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (EnumValueDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class EnumValueOptions extends GeneratedMessageV3.ExtendableMessage<EnumValueOptions> implements f {
        public static final int DEPRECATED_FIELD_NUMBER = 1;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private boolean deprecated_;
        private byte memoizedIsInitialized;
        private List<UninterpretedOption> uninterpretedOption_;
        private static final EnumValueOptions DEFAULT_INSTANCE = new EnumValueOptions();

        @Deprecated
        public static final m0<EnumValueOptions> PARSER = new a();

        static class a extends com.google.protobuf.c<EnumValueOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public EnumValueOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new EnumValueOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<EnumValueOptions, b> implements f {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8515f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private boolean f8516g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private List<UninterpretedOption> f8517i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private q0<UninterpretedOption, UninterpretedOption.b, t> f8518k;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8515f & 2) != 2) {
                    this.f8517i = new ArrayList(this.f8517i);
                    this.f8515f |= 2;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.f8518k == null) {
                    this.f8518k = new q0<>(this.f8517i, (this.f8515f & 2) == 2, K(), P());
                    this.f8517i = null;
                }
                return this.f8518k;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.L.e(EnumValueOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.K;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public EnumValueOptions build() {
                EnumValueOptions enumValueOptionsB = b();
                if (enumValueOptionsB.isInitialized()) {
                    return enumValueOptionsB;
                }
                throw a.AbstractC0172a.D(enumValueOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public EnumValueOptions b() {
                EnumValueOptions enumValueOptions = new EnumValueOptions(this, (a) null);
                int i11 = (this.f8515f & 1) != 1 ? 0 : 1;
                enumValueOptions.deprecated_ = this.f8516g;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.f8518k;
                if (q0Var == null) {
                    if ((this.f8515f & 2) == 2) {
                        this.f8517i = Collections.unmodifiableList(this.f8517i);
                        this.f8515f &= -3;
                    }
                    enumValueOptions.uninterpretedOption_ = this.f8517i;
                } else {
                    enumValueOptions.uninterpretedOption_ = q0Var.d();
                }
                enumValueOptions.bitField0_ = i11;
                S();
                return enumValueOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public EnumValueOptions getDefaultInstanceForType() {
                return EnumValueOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.EnumValueOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$EnumValueOptions> r1 = com.google.protobuf.DescriptorProtos.EnumValueOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$EnumValueOptions r3 = (com.google.protobuf.DescriptorProtos.EnumValueOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$EnumValueOptions r4 = (com.google.protobuf.DescriptorProtos.EnumValueOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.EnumValueOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$EnumValueOptions$b");
            }

            public b p0(EnumValueOptions enumValueOptions) {
                if (enumValueOptions == EnumValueOptions.getDefaultInstance()) {
                    return this;
                }
                if (enumValueOptions.hasDeprecated()) {
                    s0(enumValueOptions.getDeprecated());
                }
                if (this.f8518k == null) {
                    if (!enumValueOptions.uninterpretedOption_.isEmpty()) {
                        if (this.f8517i.isEmpty()) {
                            this.f8517i = enumValueOptions.uninterpretedOption_;
                            this.f8515f &= -3;
                        } else {
                            k0();
                            this.f8517i.addAll(enumValueOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!enumValueOptions.uninterpretedOption_.isEmpty()) {
                    if (this.f8518k.i()) {
                        this.f8518k.e();
                        this.f8518k = null;
                        this.f8517i = enumValueOptions.uninterpretedOption_;
                        this.f8515f &= -3;
                        this.f8518k = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8518k.b(enumValueOptions.uninterpretedOption_);
                    }
                }
                d0(enumValueOptions);
                Q(enumValueOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof EnumValueOptions) {
                    return p0((EnumValueOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b s0(boolean z11) {
                this.f8515f |= 1;
                this.f8516g = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8517i = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8517i = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ EnumValueOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static EnumValueOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.K;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static EnumValueOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EnumValueOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EnumValueOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<EnumValueOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EnumValueOptions)) {
                return super.equals(obj);
            }
            EnumValueOptions enumValueOptions = (EnumValueOptions) obj;
            boolean z11 = hasDeprecated() == enumValueOptions.hasDeprecated();
            if (hasDeprecated()) {
                z11 = z11 && getDeprecated() == enumValueOptions.getDeprecated();
            }
            return ((z11 && getUninterpretedOptionList().equals(enumValueOptions.getUninterpretedOptionList())) && this.unknownFields.equals(enumValueOptions.unknownFields)) && getExtensionFields().equals(enumValueOptions.getExtensionFields());
        }

        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<EnumValueOptions> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = (this.bitField0_ & 1) == 1 ? CodedOutputStream.e(1, this.deprecated_) + 0 : 0;
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iE += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iE + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasDeprecated() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDeprecated()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + w.d(getDeprecated());
            }
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.L.e(EnumValueOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.e0(1, this.deprecated_);
            }
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ EnumValueOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(EnumValueOptions enumValueOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(enumValueOptions);
        }

        public static EnumValueOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private EnumValueOptions(GeneratedMessageV3.d<EnumValueOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static EnumValueOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (EnumValueOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static EnumValueOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public EnumValueOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static EnumValueOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private EnumValueOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.deprecated_ = false;
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static EnumValueOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static EnumValueOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static EnumValueOptions parseFrom(InputStream inputStream) throws IOException {
            return (EnumValueOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private EnumValueOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                                if (I == 8) {
                                    this.bitField0_ |= 1;
                                    this.deprecated_ = kVar.o();
                                } else if (I != 7994) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    if ((i11 & 2) != 2) {
                                        this.uninterpretedOption_ = new ArrayList();
                                        i11 |= 2;
                                    }
                                    this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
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
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static EnumValueOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (EnumValueOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static EnumValueOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (EnumValueOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static EnumValueOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (EnumValueOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class ExtensionRangeOptions extends GeneratedMessageV3.ExtendableMessage<ExtensionRangeOptions> implements g {
        private static final ExtensionRangeOptions DEFAULT_INSTANCE = new ExtensionRangeOptions();

        @Deprecated
        public static final m0<ExtensionRangeOptions> PARSER = new a();
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private List<UninterpretedOption> uninterpretedOption_;

        static class a extends com.google.protobuf.c<ExtensionRangeOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public ExtensionRangeOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new ExtensionRangeOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<ExtensionRangeOptions, b> implements g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8519f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List<UninterpretedOption> f8520g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private q0<UninterpretedOption, UninterpretedOption.b, t> f8521i;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8519f & 1) != 1) {
                    this.f8520g = new ArrayList(this.f8520g);
                    this.f8519f |= 1;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.f8521i == null) {
                    this.f8521i = new q0<>(this.f8520g, (this.f8519f & 1) == 1, K(), P());
                    this.f8520g = null;
                }
                return this.f8521i;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8455l.e(ExtensionRangeOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8454k;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public ExtensionRangeOptions build() {
                ExtensionRangeOptions extensionRangeOptionsB = b();
                if (extensionRangeOptionsB.isInitialized()) {
                    return extensionRangeOptionsB;
                }
                throw a.AbstractC0172a.D(extensionRangeOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public ExtensionRangeOptions b() {
                ExtensionRangeOptions extensionRangeOptions = new ExtensionRangeOptions(this, (a) null);
                int i11 = this.f8519f;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.f8521i;
                if (q0Var == null) {
                    if ((i11 & 1) == 1) {
                        this.f8520g = Collections.unmodifiableList(this.f8520g);
                        this.f8519f &= -2;
                    }
                    extensionRangeOptions.uninterpretedOption_ = this.f8520g;
                } else {
                    extensionRangeOptions.uninterpretedOption_ = q0Var.d();
                }
                S();
                return extensionRangeOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public ExtensionRangeOptions getDefaultInstanceForType() {
                return ExtensionRangeOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.ExtensionRangeOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$ExtensionRangeOptions> r1 = com.google.protobuf.DescriptorProtos.ExtensionRangeOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$ExtensionRangeOptions r3 = (com.google.protobuf.DescriptorProtos.ExtensionRangeOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$ExtensionRangeOptions r4 = (com.google.protobuf.DescriptorProtos.ExtensionRangeOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.ExtensionRangeOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$ExtensionRangeOptions$b");
            }

            public b p0(ExtensionRangeOptions extensionRangeOptions) {
                if (extensionRangeOptions == ExtensionRangeOptions.getDefaultInstance()) {
                    return this;
                }
                if (this.f8521i == null) {
                    if (!extensionRangeOptions.uninterpretedOption_.isEmpty()) {
                        if (this.f8520g.isEmpty()) {
                            this.f8520g = extensionRangeOptions.uninterpretedOption_;
                            this.f8519f &= -2;
                        } else {
                            k0();
                            this.f8520g.addAll(extensionRangeOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!extensionRangeOptions.uninterpretedOption_.isEmpty()) {
                    if (this.f8521i.i()) {
                        this.f8521i.e();
                        this.f8521i = null;
                        this.f8520g = extensionRangeOptions.uninterpretedOption_;
                        this.f8519f &= -2;
                        this.f8521i = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8521i.b(extensionRangeOptions.uninterpretedOption_);
                    }
                }
                d0(extensionRangeOptions);
                Q(extensionRangeOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof ExtensionRangeOptions) {
                    return p0((ExtensionRangeOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8520g = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8520g = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ ExtensionRangeOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static ExtensionRangeOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8454k;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static ExtensionRangeOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExtensionRangeOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ExtensionRangeOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<ExtensionRangeOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ExtensionRangeOptions)) {
                return super.equals(obj);
            }
            ExtensionRangeOptions extensionRangeOptions = (ExtensionRangeOptions) obj;
            return ((getUninterpretedOptionList().equals(extensionRangeOptions.getUninterpretedOptionList())) && this.unknownFields.equals(extensionRangeOptions.unknownFields)) && getExtensionFields().equals(extensionRangeOptions.getExtensionFields());
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<ExtensionRangeOptions> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = 0;
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iE += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iE + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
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
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8455l.e(ExtensionRangeOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ ExtensionRangeOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(ExtensionRangeOptions extensionRangeOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(extensionRangeOptions);
        }

        public static ExtensionRangeOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private ExtensionRangeOptions(GeneratedMessageV3.d<ExtensionRangeOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ExtensionRangeOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (ExtensionRangeOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static ExtensionRangeOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public ExtensionRangeOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static ExtensionRangeOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private ExtensionRangeOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static ExtensionRangeOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static ExtensionRangeOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static ExtensionRangeOptions parseFrom(InputStream inputStream) throws IOException {
            return (ExtensionRangeOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private ExtensionRangeOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                if (z11) {
                    break;
                }
                try {
                    try {
                        int I = kVar.I();
                        if (I != 0) {
                            if (I != 7994) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if (!(z12 & true)) {
                                    this.uninterpretedOption_ = new ArrayList();
                                    z12 |= true;
                                }
                                this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if (z12 & true) {
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static ExtensionRangeOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (ExtensionRangeOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static ExtensionRangeOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (ExtensionRangeOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static ExtensionRangeOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (ExtensionRangeOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class FieldDescriptorProto extends GeneratedMessageV3 implements h {
        public static final int DEFAULT_VALUE_FIELD_NUMBER = 7;
        public static final int EXTENDEE_FIELD_NUMBER = 2;
        public static final int JSON_NAME_FIELD_NUMBER = 10;
        public static final int LABEL_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NUMBER_FIELD_NUMBER = 3;
        public static final int ONEOF_INDEX_FIELD_NUMBER = 9;
        public static final int OPTIONS_FIELD_NUMBER = 8;
        public static final int TYPE_FIELD_NUMBER = 5;
        public static final int TYPE_NAME_FIELD_NUMBER = 6;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object defaultValue_;
        private volatile Object extendee_;
        private volatile Object jsonName_;
        private int label_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private int number_;
        private int oneofIndex_;
        private FieldOptions options_;
        private volatile Object typeName_;
        private int type_;
        private static final FieldDescriptorProto DEFAULT_INSTANCE = new FieldDescriptorProto();

        @Deprecated
        public static final m0<FieldDescriptorProto> PARSER = new a();

        public enum Label implements o0 {
            LABEL_OPTIONAL(1),
            LABEL_REQUIRED(2),
            LABEL_REPEATED(3);

            public static final int LABEL_OPTIONAL_VALUE = 1;
            public static final int LABEL_REPEATED_VALUE = 3;
            public static final int LABEL_REQUIRED_VALUE = 2;
            private final int value;
            private static final w.b<Label> internalValueMap = new a();
            private static final Label[] VALUES = values();

            static class a implements w.b<Label> {
                a() {
                }
            }

            Label(int i11) {
                this.value = i11;
            }

            public static Label forNumber(int i11) {
                if (i11 == 1) {
                    return LABEL_OPTIONAL;
                }
                if (i11 == 2) {
                    return LABEL_REQUIRED;
                }
                if (i11 != 3) {
                    return null;
                }
                return LABEL_REPEATED;
            }

            public static final Descriptors.c getDescriptor() {
                return FieldDescriptorProto.getDescriptor().k().get(1);
            }

            public static w.b<Label> internalGetValueMap() {
                return internalValueMap;
            }

            public final Descriptors.c getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.w.a
            public final int getNumber() {
                return this.value;
            }

            public final Descriptors.d getValueDescriptor() {
                return getDescriptor().i().get(ordinal());
            }

            @Deprecated
            public static Label valueOf(int i11) {
                return forNumber(i11);
            }

            public static Label valueOf(Descriptors.d dVar) {
                if (dVar.g() == getDescriptor()) {
                    return VALUES[dVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum Type implements o0 {
            TYPE_DOUBLE(1),
            TYPE_FLOAT(2),
            TYPE_INT64(3),
            TYPE_UINT64(4),
            TYPE_INT32(5),
            TYPE_FIXED64(6),
            TYPE_FIXED32(7),
            TYPE_BOOL(8),
            TYPE_STRING(9),
            TYPE_GROUP(10),
            TYPE_MESSAGE(11),
            TYPE_BYTES(12),
            TYPE_UINT32(13),
            TYPE_ENUM(14),
            TYPE_SFIXED32(15),
            TYPE_SFIXED64(16),
            TYPE_SINT32(17),
            TYPE_SINT64(18);

            public static final int TYPE_BOOL_VALUE = 8;
            public static final int TYPE_BYTES_VALUE = 12;
            public static final int TYPE_DOUBLE_VALUE = 1;
            public static final int TYPE_ENUM_VALUE = 14;
            public static final int TYPE_FIXED32_VALUE = 7;
            public static final int TYPE_FIXED64_VALUE = 6;
            public static final int TYPE_FLOAT_VALUE = 2;
            public static final int TYPE_GROUP_VALUE = 10;
            public static final int TYPE_INT32_VALUE = 5;
            public static final int TYPE_INT64_VALUE = 3;
            public static final int TYPE_MESSAGE_VALUE = 11;
            public static final int TYPE_SFIXED32_VALUE = 15;
            public static final int TYPE_SFIXED64_VALUE = 16;
            public static final int TYPE_SINT32_VALUE = 17;
            public static final int TYPE_SINT64_VALUE = 18;
            public static final int TYPE_STRING_VALUE = 9;
            public static final int TYPE_UINT32_VALUE = 13;
            public static final int TYPE_UINT64_VALUE = 4;
            private final int value;
            private static final w.b<Type> internalValueMap = new a();
            private static final Type[] VALUES = values();

            static class a implements w.b<Type> {
                a() {
                }
            }

            Type(int i11) {
                this.value = i11;
            }

            public static Type forNumber(int i11) {
                switch (i11) {
                    case 1:
                        return TYPE_DOUBLE;
                    case 2:
                        return TYPE_FLOAT;
                    case 3:
                        return TYPE_INT64;
                    case 4:
                        return TYPE_UINT64;
                    case 5:
                        return TYPE_INT32;
                    case 6:
                        return TYPE_FIXED64;
                    case 7:
                        return TYPE_FIXED32;
                    case 8:
                        return TYPE_BOOL;
                    case 9:
                        return TYPE_STRING;
                    case 10:
                        return TYPE_GROUP;
                    case 11:
                        return TYPE_MESSAGE;
                    case 12:
                        return TYPE_BYTES;
                    case 13:
                        return TYPE_UINT32;
                    case 14:
                        return TYPE_ENUM;
                    case 15:
                        return TYPE_SFIXED32;
                    case 16:
                        return TYPE_SFIXED64;
                    case 17:
                        return TYPE_SINT32;
                    case 18:
                        return TYPE_SINT64;
                    default:
                        return null;
                }
            }

            public static final Descriptors.c getDescriptor() {
                return FieldDescriptorProto.getDescriptor().k().get(0);
            }

            public static w.b<Type> internalGetValueMap() {
                return internalValueMap;
            }

            public final Descriptors.c getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.w.a
            public final int getNumber() {
                return this.value;
            }

            public final Descriptors.d getValueDescriptor() {
                return getDescriptor().i().get(ordinal());
            }

            @Deprecated
            public static Type valueOf(int i11) {
                return forNumber(i11);
            }

            public static Type valueOf(Descriptors.d dVar) {
                if (dVar.g() == getDescriptor()) {
                    return VALUES[dVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        static class a extends com.google.protobuf.c<FieldDescriptorProto> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public FieldDescriptorProto k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new FieldDescriptorProto(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements h {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8522e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f8523f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f8524g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f8525i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private int f8526k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private Object f8527o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private Object f8528p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private Object f8529q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f8530r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private Object f8531s;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private FieldOptions f8532v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private r0<FieldOptions, FieldOptions.b, i> f8533w;

            /* synthetic */ b(a aVar) {
                this();
            }

            private r0<FieldOptions, FieldOptions.b, i> f0() {
                if (this.f8533w == null) {
                    this.f8533w = new r0<>(e0(), K(), P());
                    this.f8532v = null;
                }
                return this.f8533w;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8457n.e(FieldDescriptorProto.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public FieldDescriptorProto build() {
                FieldDescriptorProto fieldDescriptorProtoB = b();
                if (fieldDescriptorProtoB.isInitialized()) {
                    return fieldDescriptorProtoB;
                }
                throw a.AbstractC0172a.D(fieldDescriptorProtoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public FieldDescriptorProto b() {
                FieldDescriptorProto fieldDescriptorProto = new FieldDescriptorProto(this, (a) null);
                int i11 = this.f8522e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                fieldDescriptorProto.name_ = this.f8523f;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                fieldDescriptorProto.number_ = this.f8524g;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                fieldDescriptorProto.label_ = this.f8525i;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                fieldDescriptorProto.type_ = this.f8526k;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                fieldDescriptorProto.typeName_ = this.f8527o;
                if ((i11 & 32) == 32) {
                    i12 |= 32;
                }
                fieldDescriptorProto.extendee_ = this.f8528p;
                if ((i11 & 64) == 64) {
                    i12 |= 64;
                }
                fieldDescriptorProto.defaultValue_ = this.f8529q;
                if ((i11 & 128) == 128) {
                    i12 |= 128;
                }
                fieldDescriptorProto.oneofIndex_ = this.f8530r;
                if ((i11 & 256) == 256) {
                    i12 |= 256;
                }
                fieldDescriptorProto.jsonName_ = this.f8531s;
                if ((i11 & 512) == 512) {
                    i12 |= 512;
                }
                r0<FieldOptions, FieldOptions.b, i> r0Var = this.f8533w;
                if (r0Var == null) {
                    fieldDescriptorProto.options_ = this.f8532v;
                } else {
                    fieldDescriptorProto.options_ = (FieldOptions) r0Var.b();
                }
                fieldDescriptorProto.bitField0_ = i12;
                S();
                return fieldDescriptorProto;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public FieldDescriptorProto getDefaultInstanceForType() {
                return FieldDescriptorProto.getDefaultInstance();
            }

            public FieldOptions e0() {
                r0<FieldOptions, FieldOptions.b, i> r0Var = this.f8533w;
                if (r0Var != null) {
                    return (FieldOptions) r0Var.d();
                }
                FieldOptions fieldOptions = this.f8532v;
                return fieldOptions == null ? FieldOptions.getDefaultInstance() : fieldOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8456m;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.FieldDescriptorProto.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$FieldDescriptorProto> r1 = com.google.protobuf.DescriptorProtos.FieldDescriptorProto.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$FieldDescriptorProto r3 = (com.google.protobuf.DescriptorProtos.FieldDescriptorProto) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.i0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$FieldDescriptorProto r4 = (com.google.protobuf.DescriptorProtos.FieldDescriptorProto) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.i0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.FieldDescriptorProto.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$FieldDescriptorProto$b");
            }

            public b i0(FieldDescriptorProto fieldDescriptorProto) {
                if (fieldDescriptorProto == FieldDescriptorProto.getDefaultInstance()) {
                    return this;
                }
                if (fieldDescriptorProto.hasName()) {
                    this.f8522e |= 1;
                    this.f8523f = fieldDescriptorProto.name_;
                    T();
                }
                if (fieldDescriptorProto.hasNumber()) {
                    o0(fieldDescriptorProto.getNumber());
                }
                if (fieldDescriptorProto.hasLabel()) {
                    n0(fieldDescriptorProto.getLabel());
                }
                if (fieldDescriptorProto.hasType()) {
                    q0(fieldDescriptorProto.getType());
                }
                if (fieldDescriptorProto.hasTypeName()) {
                    this.f8522e |= 16;
                    this.f8527o = fieldDescriptorProto.typeName_;
                    T();
                }
                if (fieldDescriptorProto.hasExtendee()) {
                    this.f8522e |= 32;
                    this.f8528p = fieldDescriptorProto.extendee_;
                    T();
                }
                if (fieldDescriptorProto.hasDefaultValue()) {
                    this.f8522e |= 64;
                    this.f8529q = fieldDescriptorProto.defaultValue_;
                    T();
                }
                if (fieldDescriptorProto.hasOneofIndex()) {
                    p0(fieldDescriptorProto.getOneofIndex());
                }
                if (fieldDescriptorProto.hasJsonName()) {
                    this.f8522e |= 256;
                    this.f8531s = fieldDescriptorProto.jsonName_;
                    T();
                }
                if (fieldDescriptorProto.hasOptions()) {
                    k0(fieldDescriptorProto.getOptions());
                }
                Q(fieldDescriptorProto.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof FieldDescriptorProto) {
                    return i0((FieldDescriptorProto) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b k0(FieldOptions fieldOptions) {
                FieldOptions fieldOptions2;
                r0<FieldOptions, FieldOptions.b, i> r0Var = this.f8533w;
                if (r0Var == null) {
                    if ((this.f8522e & 512) != 512 || (fieldOptions2 = this.f8532v) == null || fieldOptions2 == FieldOptions.getDefaultInstance()) {
                        this.f8532v = fieldOptions;
                    } else {
                        this.f8532v = FieldOptions.newBuilder(this.f8532v).p0(fieldOptions).b();
                    }
                    T();
                } else {
                    r0Var.e(fieldOptions);
                }
                this.f8522e |= 512;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b n0(Label label) {
                label.getClass();
                this.f8522e |= 4;
                this.f8525i = label.getNumber();
                T();
                return this;
            }

            public b o0(int i11) {
                this.f8522e |= 2;
                this.f8524g = i11;
                T();
                return this;
            }

            public b p0(int i11) {
                this.f8522e |= 128;
                this.f8530r = i11;
                T();
                return this;
            }

            public b q0(Type type) {
                type.getClass();
                this.f8522e |= 8;
                this.f8526k = type.getNumber();
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8523f = "";
                this.f8525i = 1;
                this.f8526k = 1;
                this.f8527o = "";
                this.f8528p = "";
                this.f8529q = "";
                this.f8531s = "";
                this.f8532v = null;
                g0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8523f = "";
                this.f8525i = 1;
                this.f8526k = 1;
                this.f8527o = "";
                this.f8528p = "";
                this.f8529q = "";
                this.f8531s = "";
                this.f8532v = null;
                g0();
            }
        }

        /* synthetic */ FieldDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static FieldDescriptorProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8456m;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static FieldDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FieldDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FieldDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<FieldDescriptorProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FieldDescriptorProto)) {
                return super.equals(obj);
            }
            FieldDescriptorProto fieldDescriptorProto = (FieldDescriptorProto) obj;
            boolean z11 = hasName() == fieldDescriptorProto.hasName();
            if (hasName()) {
                z11 = z11 && getName().equals(fieldDescriptorProto.getName());
            }
            boolean z12 = z11 && hasNumber() == fieldDescriptorProto.hasNumber();
            if (hasNumber()) {
                z12 = z12 && getNumber() == fieldDescriptorProto.getNumber();
            }
            boolean z13 = z12 && hasLabel() == fieldDescriptorProto.hasLabel();
            if (hasLabel()) {
                z13 = z13 && this.label_ == fieldDescriptorProto.label_;
            }
            boolean z14 = z13 && hasType() == fieldDescriptorProto.hasType();
            if (hasType()) {
                z14 = z14 && this.type_ == fieldDescriptorProto.type_;
            }
            boolean z15 = z14 && hasTypeName() == fieldDescriptorProto.hasTypeName();
            if (hasTypeName()) {
                z15 = z15 && getTypeName().equals(fieldDescriptorProto.getTypeName());
            }
            boolean z16 = z15 && hasExtendee() == fieldDescriptorProto.hasExtendee();
            if (hasExtendee()) {
                z16 = z16 && getExtendee().equals(fieldDescriptorProto.getExtendee());
            }
            boolean z17 = z16 && hasDefaultValue() == fieldDescriptorProto.hasDefaultValue();
            if (hasDefaultValue()) {
                z17 = z17 && getDefaultValue().equals(fieldDescriptorProto.getDefaultValue());
            }
            boolean z18 = z17 && hasOneofIndex() == fieldDescriptorProto.hasOneofIndex();
            if (hasOneofIndex()) {
                z18 = z18 && getOneofIndex() == fieldDescriptorProto.getOneofIndex();
            }
            boolean z19 = z18 && hasJsonName() == fieldDescriptorProto.hasJsonName();
            if (hasJsonName()) {
                z19 = z19 && getJsonName().equals(fieldDescriptorProto.getJsonName());
            }
            boolean z21 = z19 && hasOptions() == fieldDescriptorProto.hasOptions();
            if (hasOptions()) {
                z21 = z21 && getOptions().equals(fieldDescriptorProto.getOptions());
            }
            return z21 && this.unknownFields.equals(fieldDescriptorProto.unknownFields);
        }

        public String getDefaultValue() {
            Object obj = this.defaultValue_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.defaultValue_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getDefaultValueBytes() {
            Object obj = this.defaultValue_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.defaultValue_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getExtendee() {
            Object obj = this.extendee_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.extendee_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getExtendeeBytes() {
            Object obj = this.extendee_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.extendee_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getJsonName() {
            Object obj = this.jsonName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.jsonName_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getJsonNameBytes() {
            Object obj = this.jsonName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.jsonName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public Label getLabel() {
            Label labelValueOf = Label.valueOf(this.label_);
            return labelValueOf == null ? Label.LABEL_OPTIONAL : labelValueOf;
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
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

        public int getOneofIndex() {
            return this.oneofIndex_;
        }

        public FieldOptions getOptions() {
            FieldOptions fieldOptions = this.options_;
            return fieldOptions == null ? FieldOptions.getDefaultInstance() : fieldOptions;
        }

        public i getOptionsOrBuilder() {
            FieldOptions fieldOptions = this.options_;
            return fieldOptions == null ? FieldOptions.getDefaultInstance() : fieldOptions;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<FieldDescriptorProto> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? 0 + GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
            if ((this.bitField0_ & 32) == 32) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.extendee_);
            }
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += CodedOutputStream.v(3, this.number_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iComputeStringSize += CodedOutputStream.l(4, this.label_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iComputeStringSize += CodedOutputStream.l(5, this.type_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.typeName_);
            }
            if ((this.bitField0_ & 64) == 64) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(7, this.defaultValue_);
            }
            if ((this.bitField0_ & 512) == 512) {
                iComputeStringSize += CodedOutputStream.E(8, getOptions());
            }
            if ((this.bitField0_ & 128) == 128) {
                iComputeStringSize += CodedOutputStream.v(9, this.oneofIndex_);
            }
            if ((this.bitField0_ & 256) == 256) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(10, this.jsonName_);
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public Type getType() {
            Type typeValueOf = Type.valueOf(this.type_);
            return typeValueOf == null ? Type.TYPE_DOUBLE : typeValueOf;
        }

        public String getTypeName() {
            Object obj = this.typeName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.typeName_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getTypeNameBytes() {
            Object obj = this.typeName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.typeName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasDefaultValue() {
            return (this.bitField0_ & 64) == 64;
        }

        public boolean hasExtendee() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasJsonName() {
            return (this.bitField0_ & 256) == 256;
        }

        public boolean hasLabel() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasNumber() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasOneofIndex() {
            return (this.bitField0_ & 128) == 128;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 512) == 512;
        }

        public boolean hasType() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasTypeName() {
            return (this.bitField0_ & 16) == 16;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasName()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (hasNumber()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getNumber();
            }
            if (hasLabel()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + this.label_;
            }
            if (hasType()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + this.type_;
            }
            if (hasTypeName()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + getTypeName().hashCode();
            }
            if (hasExtendee()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getExtendee().hashCode();
            }
            if (hasDefaultValue()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getDefaultValue().hashCode();
            }
            if (hasOneofIndex()) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + getOneofIndex();
            }
            if (hasJsonName()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + getJsonName().hashCode();
            }
            if (hasOptions()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + getOptions().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8457n.e(FieldDescriptorProto.class, b.class);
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
            if (!hasOptions() || getOptions().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            if ((this.bitField0_ & 32) == 32) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.extendee_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.w0(3, this.number_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m0(4, this.label_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m0(5, this.type_);
            }
            if ((this.bitField0_ & 16) == 16) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.typeName_);
            }
            if ((this.bitField0_ & 64) == 64) {
                GeneratedMessageV3.writeString(codedOutputStream, 7, this.defaultValue_);
            }
            if ((this.bitField0_ & 512) == 512) {
                codedOutputStream.A0(8, getOptions());
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.w0(9, this.oneofIndex_);
            }
            if ((this.bitField0_ & 256) == 256) {
                GeneratedMessageV3.writeString(codedOutputStream, 10, this.jsonName_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ FieldDescriptorProto(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(FieldDescriptorProto fieldDescriptorProto) {
            return DEFAULT_INSTANCE.toBuilder().i0(fieldDescriptorProto);
        }

        public static FieldDescriptorProto parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private FieldDescriptorProto(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static FieldDescriptorProto parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FieldDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static FieldDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public FieldDescriptorProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
        }

        public static FieldDescriptorProto parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private FieldDescriptorProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.number_ = 0;
            this.label_ = 1;
            this.type_ = 1;
            this.typeName_ = "";
            this.extendee_ = "";
            this.defaultValue_ = "";
            this.oneofIndex_ = 0;
            this.jsonName_ = "";
        }

        public static FieldDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static FieldDescriptorProto parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static FieldDescriptorProto parseFrom(InputStream inputStream) throws IOException {
            return (FieldDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FieldDescriptorProto parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FieldDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static FieldDescriptorProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (FieldDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static FieldDescriptorProto parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (FieldDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }

        private FieldDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int I = kVar.I();
                        switch (I) {
                            case 0:
                                z11 = true;
                                break;
                            case 10:
                                ByteString byteStringP = kVar.p();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.name_ = byteStringP;
                                break;
                            case 18:
                                ByteString byteStringP2 = kVar.p();
                                this.bitField0_ |= 32;
                                this.extendee_ = byteStringP2;
                                break;
                            case 24:
                                this.bitField0_ |= 2;
                                this.number_ = kVar.w();
                                break;
                            case 32:
                                int iR = kVar.r();
                                if (Label.valueOf(iR) == null) {
                                    bVarJ.z(4, iR);
                                } else {
                                    this.bitField0_ |= 4;
                                    this.label_ = iR;
                                }
                                break;
                            case 40:
                                int iR2 = kVar.r();
                                if (Type.valueOf(iR2) == null) {
                                    bVarJ.z(5, iR2);
                                } else {
                                    this.bitField0_ |= 8;
                                    this.type_ = iR2;
                                }
                                break;
                            case 50:
                                ByteString byteStringP3 = kVar.p();
                                this.bitField0_ |= 16;
                                this.typeName_ = byteStringP3;
                                break;
                            case 58:
                                ByteString byteStringP4 = kVar.p();
                                this.bitField0_ |= 64;
                                this.defaultValue_ = byteStringP4;
                                break;
                            case 66:
                                FieldOptions.b builder = (this.bitField0_ & 512) == 512 ? this.options_.toBuilder() : null;
                                FieldOptions fieldOptions = (FieldOptions) kVar.y(FieldOptions.PARSER, sVar);
                                this.options_ = fieldOptions;
                                if (builder != null) {
                                    builder.p0(fieldOptions);
                                    this.options_ = builder.b();
                                }
                                this.bitField0_ |= 512;
                                break;
                            case 72:
                                this.bitField0_ |= 128;
                                this.oneofIndex_ = kVar.w();
                                break;
                            case 82:
                                ByteString byteStringP5 = kVar.p();
                                this.bitField0_ |= 256;
                                this.jsonName_ = byteStringP5;
                                break;
                            default:
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    z11 = true;
                                }
                                break;
                        }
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
    }

    public static final class FieldOptions extends GeneratedMessageV3.ExtendableMessage<FieldOptions> implements i {
        public static final int CTYPE_FIELD_NUMBER = 1;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int JSTYPE_FIELD_NUMBER = 6;
        public static final int LAZY_FIELD_NUMBER = 5;
        public static final int PACKED_FIELD_NUMBER = 2;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        public static final int WEAK_FIELD_NUMBER = 10;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private int ctype_;
        private boolean deprecated_;
        private int jstype_;
        private boolean lazy_;
        private byte memoizedIsInitialized;
        private boolean packed_;
        private List<UninterpretedOption> uninterpretedOption_;
        private boolean weak_;
        private static final FieldOptions DEFAULT_INSTANCE = new FieldOptions();

        @Deprecated
        public static final m0<FieldOptions> PARSER = new a();

        public enum CType implements o0 {
            STRING(0),
            CORD(1),
            STRING_PIECE(2);

            public static final int CORD_VALUE = 1;
            public static final int STRING_PIECE_VALUE = 2;
            public static final int STRING_VALUE = 0;
            private final int value;
            private static final w.b<CType> internalValueMap = new a();
            private static final CType[] VALUES = values();

            static class a implements w.b<CType> {
                a() {
                }
            }

            CType(int i11) {
                this.value = i11;
            }

            public static CType forNumber(int i11) {
                if (i11 == 0) {
                    return STRING;
                }
                if (i11 == 1) {
                    return CORD;
                }
                if (i11 != 2) {
                    return null;
                }
                return STRING_PIECE;
            }

            public static final Descriptors.c getDescriptor() {
                return FieldOptions.getDescriptor().k().get(0);
            }

            public static w.b<CType> internalGetValueMap() {
                return internalValueMap;
            }

            public final Descriptors.c getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.w.a
            public final int getNumber() {
                return this.value;
            }

            public final Descriptors.d getValueDescriptor() {
                return getDescriptor().i().get(ordinal());
            }

            @Deprecated
            public static CType valueOf(int i11) {
                return forNumber(i11);
            }

            public static CType valueOf(Descriptors.d dVar) {
                if (dVar.g() == getDescriptor()) {
                    return VALUES[dVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum JSType implements o0 {
            JS_NORMAL(0),
            JS_STRING(1),
            JS_NUMBER(2);

            public static final int JS_NORMAL_VALUE = 0;
            public static final int JS_NUMBER_VALUE = 2;
            public static final int JS_STRING_VALUE = 1;
            private final int value;
            private static final w.b<JSType> internalValueMap = new a();
            private static final JSType[] VALUES = values();

            static class a implements w.b<JSType> {
                a() {
                }
            }

            JSType(int i11) {
                this.value = i11;
            }

            public static JSType forNumber(int i11) {
                if (i11 == 0) {
                    return JS_NORMAL;
                }
                if (i11 == 1) {
                    return JS_STRING;
                }
                if (i11 != 2) {
                    return null;
                }
                return JS_NUMBER;
            }

            public static final Descriptors.c getDescriptor() {
                return FieldOptions.getDescriptor().k().get(1);
            }

            public static w.b<JSType> internalGetValueMap() {
                return internalValueMap;
            }

            public final Descriptors.c getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.w.a
            public final int getNumber() {
                return this.value;
            }

            public final Descriptors.d getValueDescriptor() {
                return getDescriptor().i().get(ordinal());
            }

            @Deprecated
            public static JSType valueOf(int i11) {
                return forNumber(i11);
            }

            public static JSType valueOf(Descriptors.d dVar) {
                if (dVar.g() == getDescriptor()) {
                    return VALUES[dVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        static class a extends com.google.protobuf.c<FieldOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public FieldOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new FieldOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<FieldOptions, b> implements i {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8534f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f8535g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f8536i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private int f8537k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private boolean f8538o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private boolean f8539p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private boolean f8540q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private List<UninterpretedOption> f8541r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private q0<UninterpretedOption, UninterpretedOption.b, t> f8542s;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8534f & 64) != 64) {
                    this.f8541r = new ArrayList(this.f8541r);
                    this.f8534f |= 64;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.f8542s == null) {
                    this.f8542s = new q0<>(this.f8541r, (this.f8534f & 64) == 64, K(), P());
                    this.f8541r = null;
                }
                return this.f8542s;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.F.e(FieldOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.E;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public FieldOptions build() {
                FieldOptions fieldOptionsB = b();
                if (fieldOptionsB.isInitialized()) {
                    return fieldOptionsB;
                }
                throw a.AbstractC0172a.D(fieldOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public FieldOptions b() {
                FieldOptions fieldOptions = new FieldOptions(this, (a) null);
                int i11 = this.f8534f;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                fieldOptions.ctype_ = this.f8535g;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                fieldOptions.packed_ = this.f8536i;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                fieldOptions.jstype_ = this.f8537k;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                fieldOptions.lazy_ = this.f8538o;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                fieldOptions.deprecated_ = this.f8539p;
                if ((i11 & 32) == 32) {
                    i12 |= 32;
                }
                fieldOptions.weak_ = this.f8540q;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.f8542s;
                if (q0Var == null) {
                    if ((this.f8534f & 64) == 64) {
                        this.f8541r = Collections.unmodifiableList(this.f8541r);
                        this.f8534f &= -65;
                    }
                    fieldOptions.uninterpretedOption_ = this.f8541r;
                } else {
                    fieldOptions.uninterpretedOption_ = q0Var.d();
                }
                fieldOptions.bitField0_ = i12;
                S();
                return fieldOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public FieldOptions getDefaultInstanceForType() {
                return FieldOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.FieldOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$FieldOptions> r1 = com.google.protobuf.DescriptorProtos.FieldOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$FieldOptions r3 = (com.google.protobuf.DescriptorProtos.FieldOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$FieldOptions r4 = (com.google.protobuf.DescriptorProtos.FieldOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.FieldOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$FieldOptions$b");
            }

            public b p0(FieldOptions fieldOptions) {
                if (fieldOptions == FieldOptions.getDefaultInstance()) {
                    return this;
                }
                if (fieldOptions.hasCtype()) {
                    s0(fieldOptions.getCtype());
                }
                if (fieldOptions.hasPacked()) {
                    x0(fieldOptions.getPacked());
                }
                if (fieldOptions.hasJstype()) {
                    v0(fieldOptions.getJstype());
                }
                if (fieldOptions.hasLazy()) {
                    w0(fieldOptions.getLazy());
                }
                if (fieldOptions.hasDeprecated()) {
                    t0(fieldOptions.getDeprecated());
                }
                if (fieldOptions.hasWeak()) {
                    z0(fieldOptions.getWeak());
                }
                if (this.f8542s == null) {
                    if (!fieldOptions.uninterpretedOption_.isEmpty()) {
                        if (this.f8541r.isEmpty()) {
                            this.f8541r = fieldOptions.uninterpretedOption_;
                            this.f8534f &= -65;
                        } else {
                            k0();
                            this.f8541r.addAll(fieldOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!fieldOptions.uninterpretedOption_.isEmpty()) {
                    if (this.f8542s.i()) {
                        this.f8542s.e();
                        this.f8542s = null;
                        this.f8541r = fieldOptions.uninterpretedOption_;
                        this.f8534f &= -65;
                        this.f8542s = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8542s.b(fieldOptions.uninterpretedOption_);
                    }
                }
                d0(fieldOptions);
                Q(fieldOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof FieldOptions) {
                    return p0((FieldOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b s0(CType cType) {
                cType.getClass();
                this.f8534f |= 1;
                this.f8535g = cType.getNumber();
                T();
                return this;
            }

            public b t0(boolean z11) {
                this.f8534f |= 16;
                this.f8539p = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b v0(JSType jSType) {
                jSType.getClass();
                this.f8534f |= 4;
                this.f8537k = jSType.getNumber();
                T();
                return this;
            }

            public b w0(boolean z11) {
                this.f8534f |= 8;
                this.f8538o = z11;
                T();
                return this;
            }

            public b x0(boolean z11) {
                this.f8534f |= 2;
                this.f8536i = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            public b z0(boolean z11) {
                this.f8534f |= 32;
                this.f8540q = z11;
                T();
                return this;
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8535g = 0;
                this.f8537k = 0;
                this.f8541r = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8535g = 0;
                this.f8537k = 0;
                this.f8541r = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ FieldOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static FieldOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.E;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static FieldOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FieldOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FieldOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<FieldOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FieldOptions)) {
                return super.equals(obj);
            }
            FieldOptions fieldOptions = (FieldOptions) obj;
            boolean z11 = hasCtype() == fieldOptions.hasCtype();
            if (hasCtype()) {
                z11 = z11 && this.ctype_ == fieldOptions.ctype_;
            }
            boolean z12 = z11 && hasPacked() == fieldOptions.hasPacked();
            if (hasPacked()) {
                z12 = z12 && getPacked() == fieldOptions.getPacked();
            }
            boolean z13 = z12 && hasJstype() == fieldOptions.hasJstype();
            if (hasJstype()) {
                z13 = z13 && this.jstype_ == fieldOptions.jstype_;
            }
            boolean z14 = z13 && hasLazy() == fieldOptions.hasLazy();
            if (hasLazy()) {
                z14 = z14 && getLazy() == fieldOptions.getLazy();
            }
            boolean z15 = z14 && hasDeprecated() == fieldOptions.hasDeprecated();
            if (hasDeprecated()) {
                z15 = z15 && getDeprecated() == fieldOptions.getDeprecated();
            }
            boolean z16 = z15 && hasWeak() == fieldOptions.hasWeak();
            if (hasWeak()) {
                z16 = z16 && getWeak() == fieldOptions.getWeak();
            }
            return ((z16 && getUninterpretedOptionList().equals(fieldOptions.getUninterpretedOptionList())) && this.unknownFields.equals(fieldOptions.unknownFields)) && getExtensionFields().equals(fieldOptions.getExtensionFields());
        }

        public CType getCtype() {
            CType cTypeValueOf = CType.valueOf(this.ctype_);
            return cTypeValueOf == null ? CType.STRING : cTypeValueOf;
        }

        public boolean getDeprecated() {
            return this.deprecated_;
        }

        public JSType getJstype() {
            JSType jSTypeValueOf = JSType.valueOf(this.jstype_);
            return jSTypeValueOf == null ? JSType.JS_NORMAL : jSTypeValueOf;
        }

        public boolean getLazy() {
            return this.lazy_;
        }

        public boolean getPacked() {
            return this.packed_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<FieldOptions> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iL = (this.bitField0_ & 1) == 1 ? CodedOutputStream.l(1, this.ctype_) + 0 : 0;
            if ((this.bitField0_ & 2) == 2) {
                iL += CodedOutputStream.e(2, this.packed_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iL += CodedOutputStream.e(3, this.deprecated_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iL += CodedOutputStream.e(5, this.lazy_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iL += CodedOutputStream.l(6, this.jstype_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iL += CodedOutputStream.e(10, this.weak_);
            }
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iL += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iL + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean getWeak() {
            return this.weak_;
        }

        public boolean hasCtype() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasDeprecated() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasJstype() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasLazy() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasPacked() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasWeak() {
            return (this.bitField0_ & 32) == 32;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasCtype()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + this.ctype_;
            }
            if (hasPacked()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + w.d(getPacked());
            }
            if (hasJstype()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + this.jstype_;
            }
            if (hasLazy()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + w.d(getLazy());
            }
            if (hasDeprecated()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + w.d(getDeprecated());
            }
            if (hasWeak()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + w.d(getWeak());
            }
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.F.e(FieldOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m0(1, this.ctype_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.e0(2, this.packed_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.e0(3, this.deprecated_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.e0(5, this.lazy_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m0(6, this.jstype_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.e0(10, this.weak_);
            }
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ FieldOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(FieldOptions fieldOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(fieldOptions);
        }

        public static FieldOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private FieldOptions(GeneratedMessageV3.d<FieldOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static FieldOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FieldOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static FieldOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public FieldOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static FieldOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private FieldOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.ctype_ = 0;
            this.packed_ = false;
            this.jstype_ = 0;
            this.lazy_ = false;
            this.deprecated_ = false;
            this.weak_ = false;
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static FieldOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static FieldOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static FieldOptions parseFrom(InputStream inputStream) throws IOException {
            return (FieldOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FieldOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FieldOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static FieldOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (FieldOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static FieldOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (FieldOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }

        private FieldOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                            if (I == 8) {
                                int iR = kVar.r();
                                if (CType.valueOf(iR) == null) {
                                    bVarJ.z(1, iR);
                                } else {
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.ctype_ = iR;
                                }
                            } else if (I == 16) {
                                this.bitField0_ |= 2;
                                this.packed_ = kVar.o();
                            } else if (I == 24) {
                                this.bitField0_ |= 16;
                                this.deprecated_ = kVar.o();
                            } else if (I == 40) {
                                this.bitField0_ |= 8;
                                this.lazy_ = kVar.o();
                            } else if (I == 48) {
                                int iR2 = kVar.r();
                                if (JSType.valueOf(iR2) == null) {
                                    bVarJ.z(6, iR2);
                                } else {
                                    this.bitField0_ |= 4;
                                    this.jstype_ = iR2;
                                }
                            } else if (I == 80) {
                                this.bitField0_ |= 32;
                                this.weak_ = kVar.o();
                            } else if (I != 7994) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if ((i11 & 64) != 64) {
                                    this.uninterpretedOption_ = new ArrayList();
                                    i11 |= 64;
                                }
                                this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if ((i11 & 64) == 64) {
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }
    }

    public static final class FileDescriptorProto extends GeneratedMessageV3 implements j {
        public static final int DEPENDENCY_FIELD_NUMBER = 3;
        public static final int ENUM_TYPE_FIELD_NUMBER = 5;
        public static final int EXTENSION_FIELD_NUMBER = 7;
        public static final int MESSAGE_TYPE_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 8;
        public static final int PACKAGE_FIELD_NUMBER = 2;
        public static final int PUBLIC_DEPENDENCY_FIELD_NUMBER = 10;
        public static final int SERVICE_FIELD_NUMBER = 6;
        public static final int SOURCE_CODE_INFO_FIELD_NUMBER = 9;
        public static final int SYNTAX_FIELD_NUMBER = 12;
        public static final int WEAK_DEPENDENCY_FIELD_NUMBER = 11;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private a0 dependency_;
        private List<EnumDescriptorProto> enumType_;
        private List<FieldDescriptorProto> extension_;
        private byte memoizedIsInitialized;
        private List<DescriptorProto> messageType_;
        private volatile Object name_;
        private FileOptions options_;
        private volatile Object package_;
        private List<Integer> publicDependency_;
        private List<ServiceDescriptorProto> service_;
        private SourceCodeInfo sourceCodeInfo_;
        private volatile Object syntax_;
        private List<Integer> weakDependency_;
        private static final FileDescriptorProto DEFAULT_INSTANCE = new FileDescriptorProto();

        @Deprecated
        public static final m0<FileDescriptorProto> PARSER = new a();

        static class a extends com.google.protobuf.c<FileDescriptorProto> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public FileDescriptorProto k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new FileDescriptorProto(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements j {
            private r0<FileOptions, FileOptions.b, k> A;
            private SourceCodeInfo B;
            private r0<SourceCodeInfo, SourceCodeInfo.b, s> H;
            private Object I;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8543e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f8544f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Object f8545g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private a0 f8546i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private List<Integer> f8547k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private List<Integer> f8548o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private List<DescriptorProto> f8549p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private q0<DescriptorProto, DescriptorProto.b, b> f8550q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private List<EnumDescriptorProto> f8551r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private q0<EnumDescriptorProto, EnumDescriptorProto.b, c> f8552s;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private List<ServiceDescriptorProto> f8553v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private q0<ServiceDescriptorProto, ServiceDescriptorProto.b, q> f8554w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private List<FieldDescriptorProto> f8555x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private q0<FieldDescriptorProto, FieldDescriptorProto.b, h> f8556y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private FileOptions f8557z;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void e0() {
                if ((this.f8543e & 4) != 4) {
                    this.f8546i = new z(this.f8546i);
                    this.f8543e |= 4;
                }
            }

            private void f0() {
                if ((this.f8543e & 64) != 64) {
                    this.f8551r = new ArrayList(this.f8551r);
                    this.f8543e |= 64;
                }
            }

            private void g0() {
                if ((this.f8543e & 256) != 256) {
                    this.f8555x = new ArrayList(this.f8555x);
                    this.f8543e |= 256;
                }
            }

            private void h0() {
                if ((this.f8543e & 32) != 32) {
                    this.f8549p = new ArrayList(this.f8549p);
                    this.f8543e |= 32;
                }
            }

            private void i0() {
                if ((this.f8543e & 8) != 8) {
                    this.f8547k = new ArrayList(this.f8547k);
                    this.f8543e |= 8;
                }
            }

            private void j0() {
                if ((this.f8543e & 128) != 128) {
                    this.f8553v = new ArrayList(this.f8553v);
                    this.f8543e |= 128;
                }
            }

            private void k0() {
                if ((this.f8543e & 16) != 16) {
                    this.f8548o = new ArrayList(this.f8548o);
                    this.f8543e |= 16;
                }
            }

            private q0<EnumDescriptorProto, EnumDescriptorProto.b, c> m0() {
                if (this.f8552s == null) {
                    this.f8552s = new q0<>(this.f8551r, (this.f8543e & 64) == 64, K(), P());
                    this.f8551r = null;
                }
                return this.f8552s;
            }

            private q0<FieldDescriptorProto, FieldDescriptorProto.b, h> n0() {
                if (this.f8556y == null) {
                    this.f8556y = new q0<>(this.f8555x, (this.f8543e & 256) == 256, K(), P());
                    this.f8555x = null;
                }
                return this.f8556y;
            }

            private q0<DescriptorProto, DescriptorProto.b, b> o0() {
                if (this.f8550q == null) {
                    this.f8550q = new q0<>(this.f8549p, (this.f8543e & 32) == 32, K(), P());
                    this.f8549p = null;
                }
                return this.f8550q;
            }

            private r0<FileOptions, FileOptions.b, k> q0() {
                if (this.A == null) {
                    this.A = new r0<>(p0(), K(), P());
                    this.f8557z = null;
                }
                return this.A;
            }

            private q0<ServiceDescriptorProto, ServiceDescriptorProto.b, q> r0() {
                if (this.f8554w == null) {
                    this.f8554w = new q0<>(this.f8553v, (this.f8543e & 128) == 128, K(), P());
                    this.f8553v = null;
                }
                return this.f8554w;
            }

            private r0<SourceCodeInfo, SourceCodeInfo.b, s> t0() {
                if (this.H == null) {
                    this.H = new r0<>(s0(), K(), P());
                    this.B = null;
                }
                return this.H;
            }

            private void u0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    o0();
                    m0();
                    r0();
                    n0();
                    q0();
                    t0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b C0(String str) {
                str.getClass();
                this.f8543e |= 1;
                this.f8544f = str;
                T();
                return this;
            }

            public b D0(String str) {
                str.getClass();
                this.f8543e |= 2;
                this.f8545g = str;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8447d.e(FileDescriptorProto.class, b.class);
            }

            public b Y(DescriptorProto descriptorProto) {
                q0<DescriptorProto, DescriptorProto.b, b> q0Var = this.f8550q;
                if (q0Var == null) {
                    descriptorProto.getClass();
                    h0();
                    this.f8549p.add(descriptorProto);
                    T();
                } else {
                    q0Var.c(descriptorProto);
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public FileDescriptorProto build() {
                FileDescriptorProto fileDescriptorProtoB = b();
                if (fileDescriptorProtoB.isInitialized()) {
                    return fileDescriptorProtoB;
                }
                throw a.AbstractC0172a.D(fileDescriptorProtoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public FileDescriptorProto b() {
                FileDescriptorProto fileDescriptorProto = new FileDescriptorProto(this, (a) null);
                int i11 = this.f8543e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                fileDescriptorProto.name_ = this.f8544f;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                fileDescriptorProto.package_ = this.f8545g;
                if ((this.f8543e & 4) == 4) {
                    this.f8546i = this.f8546i.w();
                    this.f8543e &= -5;
                }
                fileDescriptorProto.dependency_ = this.f8546i;
                if ((this.f8543e & 8) == 8) {
                    this.f8547k = Collections.unmodifiableList(this.f8547k);
                    this.f8543e &= -9;
                }
                fileDescriptorProto.publicDependency_ = this.f8547k;
                if ((this.f8543e & 16) == 16) {
                    this.f8548o = Collections.unmodifiableList(this.f8548o);
                    this.f8543e &= -17;
                }
                fileDescriptorProto.weakDependency_ = this.f8548o;
                q0<DescriptorProto, DescriptorProto.b, b> q0Var = this.f8550q;
                if (q0Var == null) {
                    if ((this.f8543e & 32) == 32) {
                        this.f8549p = Collections.unmodifiableList(this.f8549p);
                        this.f8543e &= -33;
                    }
                    fileDescriptorProto.messageType_ = this.f8549p;
                } else {
                    fileDescriptorProto.messageType_ = q0Var.d();
                }
                q0<EnumDescriptorProto, EnumDescriptorProto.b, c> q0Var2 = this.f8552s;
                if (q0Var2 == null) {
                    if ((this.f8543e & 64) == 64) {
                        this.f8551r = Collections.unmodifiableList(this.f8551r);
                        this.f8543e &= -65;
                    }
                    fileDescriptorProto.enumType_ = this.f8551r;
                } else {
                    fileDescriptorProto.enumType_ = q0Var2.d();
                }
                q0<ServiceDescriptorProto, ServiceDescriptorProto.b, q> q0Var3 = this.f8554w;
                if (q0Var3 == null) {
                    if ((this.f8543e & 128) == 128) {
                        this.f8553v = Collections.unmodifiableList(this.f8553v);
                        this.f8543e &= -129;
                    }
                    fileDescriptorProto.service_ = this.f8553v;
                } else {
                    fileDescriptorProto.service_ = q0Var3.d();
                }
                q0<FieldDescriptorProto, FieldDescriptorProto.b, h> q0Var4 = this.f8556y;
                if (q0Var4 == null) {
                    if ((this.f8543e & 256) == 256) {
                        this.f8555x = Collections.unmodifiableList(this.f8555x);
                        this.f8543e &= -257;
                    }
                    fileDescriptorProto.extension_ = this.f8555x;
                } else {
                    fileDescriptorProto.extension_ = q0Var4.d();
                }
                if ((i11 & 512) == 512) {
                    i12 |= 4;
                }
                r0<FileOptions, FileOptions.b, k> r0Var = this.A;
                if (r0Var == null) {
                    fileDescriptorProto.options_ = this.f8557z;
                } else {
                    fileDescriptorProto.options_ = (FileOptions) r0Var.b();
                }
                if ((i11 & 1024) == 1024) {
                    i12 |= 8;
                }
                r0<SourceCodeInfo, SourceCodeInfo.b, s> r0Var2 = this.H;
                if (r0Var2 == null) {
                    fileDescriptorProto.sourceCodeInfo_ = this.B;
                } else {
                    fileDescriptorProto.sourceCodeInfo_ = (SourceCodeInfo) r0Var2.b();
                }
                if ((i11 & 2048) == 2048) {
                    i12 |= 16;
                }
                fileDescriptorProto.syntax_ = this.I;
                fileDescriptorProto.bitField0_ = i12;
                S();
                return fileDescriptorProto;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8445c;
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public FileDescriptorProto getDefaultInstanceForType() {
                return FileDescriptorProto.getDefaultInstance();
            }

            public FileOptions p0() {
                r0<FileOptions, FileOptions.b, k> r0Var = this.A;
                if (r0Var != null) {
                    return (FileOptions) r0Var.d();
                }
                FileOptions fileOptions = this.f8557z;
                return fileOptions == null ? FileOptions.getDefaultInstance() : fileOptions;
            }

            public SourceCodeInfo s0() {
                r0<SourceCodeInfo, SourceCodeInfo.b, s> r0Var = this.H;
                if (r0Var != null) {
                    return (SourceCodeInfo) r0Var.d();
                }
                SourceCodeInfo sourceCodeInfo = this.B;
                return sourceCodeInfo == null ? SourceCodeInfo.getDefaultInstance() : sourceCodeInfo;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.FileDescriptorProto.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$FileDescriptorProto> r1 = com.google.protobuf.DescriptorProtos.FileDescriptorProto.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$FileDescriptorProto r3 = (com.google.protobuf.DescriptorProtos.FileDescriptorProto) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.w0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$FileDescriptorProto r4 = (com.google.protobuf.DescriptorProtos.FileDescriptorProto) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.w0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.FileDescriptorProto.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$FileDescriptorProto$b");
            }

            public b w0(FileDescriptorProto fileDescriptorProto) {
                if (fileDescriptorProto == FileDescriptorProto.getDefaultInstance()) {
                    return this;
                }
                if (fileDescriptorProto.hasName()) {
                    this.f8543e |= 1;
                    this.f8544f = fileDescriptorProto.name_;
                    T();
                }
                if (fileDescriptorProto.hasPackage()) {
                    this.f8543e |= 2;
                    this.f8545g = fileDescriptorProto.package_;
                    T();
                }
                if (!fileDescriptorProto.dependency_.isEmpty()) {
                    if (this.f8546i.isEmpty()) {
                        this.f8546i = fileDescriptorProto.dependency_;
                        this.f8543e &= -5;
                    } else {
                        e0();
                        this.f8546i.addAll(fileDescriptorProto.dependency_);
                    }
                    T();
                }
                if (!fileDescriptorProto.publicDependency_.isEmpty()) {
                    if (this.f8547k.isEmpty()) {
                        this.f8547k = fileDescriptorProto.publicDependency_;
                        this.f8543e &= -9;
                    } else {
                        i0();
                        this.f8547k.addAll(fileDescriptorProto.publicDependency_);
                    }
                    T();
                }
                if (!fileDescriptorProto.weakDependency_.isEmpty()) {
                    if (this.f8548o.isEmpty()) {
                        this.f8548o = fileDescriptorProto.weakDependency_;
                        this.f8543e &= -17;
                    } else {
                        k0();
                        this.f8548o.addAll(fileDescriptorProto.weakDependency_);
                    }
                    T();
                }
                if (this.f8550q == null) {
                    if (!fileDescriptorProto.messageType_.isEmpty()) {
                        if (this.f8549p.isEmpty()) {
                            this.f8549p = fileDescriptorProto.messageType_;
                            this.f8543e &= -33;
                        } else {
                            h0();
                            this.f8549p.addAll(fileDescriptorProto.messageType_);
                        }
                        T();
                    }
                } else if (!fileDescriptorProto.messageType_.isEmpty()) {
                    if (this.f8550q.i()) {
                        this.f8550q.e();
                        this.f8550q = null;
                        this.f8549p = fileDescriptorProto.messageType_;
                        this.f8543e &= -33;
                        this.f8550q = GeneratedMessageV3.alwaysUseFieldBuilders ? o0() : null;
                    } else {
                        this.f8550q.b(fileDescriptorProto.messageType_);
                    }
                }
                if (this.f8552s == null) {
                    if (!fileDescriptorProto.enumType_.isEmpty()) {
                        if (this.f8551r.isEmpty()) {
                            this.f8551r = fileDescriptorProto.enumType_;
                            this.f8543e &= -65;
                        } else {
                            f0();
                            this.f8551r.addAll(fileDescriptorProto.enumType_);
                        }
                        T();
                    }
                } else if (!fileDescriptorProto.enumType_.isEmpty()) {
                    if (this.f8552s.i()) {
                        this.f8552s.e();
                        this.f8552s = null;
                        this.f8551r = fileDescriptorProto.enumType_;
                        this.f8543e &= -65;
                        this.f8552s = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8552s.b(fileDescriptorProto.enumType_);
                    }
                }
                if (this.f8554w == null) {
                    if (!fileDescriptorProto.service_.isEmpty()) {
                        if (this.f8553v.isEmpty()) {
                            this.f8553v = fileDescriptorProto.service_;
                            this.f8543e &= -129;
                        } else {
                            j0();
                            this.f8553v.addAll(fileDescriptorProto.service_);
                        }
                        T();
                    }
                } else if (!fileDescriptorProto.service_.isEmpty()) {
                    if (this.f8554w.i()) {
                        this.f8554w.e();
                        this.f8554w = null;
                        this.f8553v = fileDescriptorProto.service_;
                        this.f8543e &= -129;
                        this.f8554w = GeneratedMessageV3.alwaysUseFieldBuilders ? r0() : null;
                    } else {
                        this.f8554w.b(fileDescriptorProto.service_);
                    }
                }
                if (this.f8556y == null) {
                    if (!fileDescriptorProto.extension_.isEmpty()) {
                        if (this.f8555x.isEmpty()) {
                            this.f8555x = fileDescriptorProto.extension_;
                            this.f8543e &= -257;
                        } else {
                            g0();
                            this.f8555x.addAll(fileDescriptorProto.extension_);
                        }
                        T();
                    }
                } else if (!fileDescriptorProto.extension_.isEmpty()) {
                    if (this.f8556y.i()) {
                        this.f8556y.e();
                        this.f8556y = null;
                        this.f8555x = fileDescriptorProto.extension_;
                        this.f8543e &= -257;
                        this.f8556y = GeneratedMessageV3.alwaysUseFieldBuilders ? n0() : null;
                    } else {
                        this.f8556y.b(fileDescriptorProto.extension_);
                    }
                }
                if (fileDescriptorProto.hasOptions()) {
                    y0(fileDescriptorProto.getOptions());
                }
                if (fileDescriptorProto.hasSourceCodeInfo()) {
                    z0(fileDescriptorProto.getSourceCodeInfo());
                }
                if (fileDescriptorProto.hasSyntax()) {
                    this.f8543e |= 2048;
                    this.I = fileDescriptorProto.syntax_;
                    T();
                }
                Q(fileDescriptorProto.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof FileDescriptorProto) {
                    return w0((FileDescriptorProto) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b y0(FileOptions fileOptions) {
                FileOptions fileOptions2;
                r0<FileOptions, FileOptions.b, k> r0Var = this.A;
                if (r0Var == null) {
                    if ((this.f8543e & 512) != 512 || (fileOptions2 = this.f8557z) == null || fileOptions2 == FileOptions.getDefaultInstance()) {
                        this.f8557z = fileOptions;
                    } else {
                        this.f8557z = FileOptions.newBuilder(this.f8557z).p0(fileOptions).b();
                    }
                    T();
                } else {
                    r0Var.e(fileOptions);
                }
                this.f8543e |= 512;
                return this;
            }

            public b z0(SourceCodeInfo sourceCodeInfo) {
                SourceCodeInfo sourceCodeInfo2;
                r0<SourceCodeInfo, SourceCodeInfo.b, s> r0Var = this.H;
                if (r0Var == null) {
                    if ((this.f8543e & 1024) != 1024 || (sourceCodeInfo2 = this.B) == null || sourceCodeInfo2 == SourceCodeInfo.getDefaultInstance()) {
                        this.B = sourceCodeInfo;
                    } else {
                        this.B = SourceCodeInfo.newBuilder(this.B).i0(sourceCodeInfo).b();
                    }
                    T();
                } else {
                    r0Var.e(sourceCodeInfo);
                }
                this.f8543e |= 1024;
                return this;
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8544f = "";
                this.f8545g = "";
                this.f8546i = z.f9193d;
                this.f8547k = Collections.emptyList();
                this.f8548o = Collections.emptyList();
                this.f8549p = Collections.emptyList();
                this.f8551r = Collections.emptyList();
                this.f8553v = Collections.emptyList();
                this.f8555x = Collections.emptyList();
                this.f8557z = null;
                this.B = null;
                this.I = "";
                u0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8544f = "";
                this.f8545g = "";
                this.f8546i = z.f9193d;
                this.f8547k = Collections.emptyList();
                this.f8548o = Collections.emptyList();
                this.f8549p = Collections.emptyList();
                this.f8551r = Collections.emptyList();
                this.f8553v = Collections.emptyList();
                this.f8555x = Collections.emptyList();
                this.f8557z = null;
                this.B = null;
                this.I = "";
                u0();
            }
        }

        /* synthetic */ FileDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static FileDescriptorProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8445c;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static FileDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FileDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FileDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<FileDescriptorProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FileDescriptorProto)) {
                return super.equals(obj);
            }
            FileDescriptorProto fileDescriptorProto = (FileDescriptorProto) obj;
            boolean z11 = hasName() == fileDescriptorProto.hasName();
            if (hasName()) {
                z11 = z11 && getName().equals(fileDescriptorProto.getName());
            }
            boolean z12 = z11 && hasPackage() == fileDescriptorProto.hasPackage();
            if (hasPackage()) {
                z12 = z12 && getPackage().equals(fileDescriptorProto.getPackage());
            }
            boolean z13 = (((((((z12 && m68getDependencyList().equals(fileDescriptorProto.m68getDependencyList())) && getPublicDependencyList().equals(fileDescriptorProto.getPublicDependencyList())) && getWeakDependencyList().equals(fileDescriptorProto.getWeakDependencyList())) && getMessageTypeList().equals(fileDescriptorProto.getMessageTypeList())) && getEnumTypeList().equals(fileDescriptorProto.getEnumTypeList())) && getServiceList().equals(fileDescriptorProto.getServiceList())) && getExtensionList().equals(fileDescriptorProto.getExtensionList())) && hasOptions() == fileDescriptorProto.hasOptions();
            if (hasOptions()) {
                z13 = z13 && getOptions().equals(fileDescriptorProto.getOptions());
            }
            boolean z14 = z13 && hasSourceCodeInfo() == fileDescriptorProto.hasSourceCodeInfo();
            if (hasSourceCodeInfo()) {
                z14 = z14 && getSourceCodeInfo().equals(fileDescriptorProto.getSourceCodeInfo());
            }
            boolean z15 = z14 && hasSyntax() == fileDescriptorProto.hasSyntax();
            if (hasSyntax()) {
                z15 = z15 && getSyntax().equals(fileDescriptorProto.getSyntax());
            }
            return z15 && this.unknownFields.equals(fileDescriptorProto.unknownFields);
        }

        public String getDependency(int i11) {
            return this.dependency_.get(i11);
        }

        public ByteString getDependencyBytes(int i11) {
            return this.dependency_.L(i11);
        }

        public int getDependencyCount() {
            return this.dependency_.size();
        }

        public EnumDescriptorProto getEnumType(int i11) {
            return this.enumType_.get(i11);
        }

        public int getEnumTypeCount() {
            return this.enumType_.size();
        }

        public List<EnumDescriptorProto> getEnumTypeList() {
            return this.enumType_;
        }

        public c getEnumTypeOrBuilder(int i11) {
            return this.enumType_.get(i11);
        }

        public List<? extends c> getEnumTypeOrBuilderList() {
            return this.enumType_;
        }

        public FieldDescriptorProto getExtension(int i11) {
            return this.extension_.get(i11);
        }

        public int getExtensionCount() {
            return this.extension_.size();
        }

        public List<FieldDescriptorProto> getExtensionList() {
            return this.extension_;
        }

        public h getExtensionOrBuilder(int i11) {
            return this.extension_.get(i11);
        }

        public List<? extends h> getExtensionOrBuilderList() {
            return this.extension_;
        }

        public DescriptorProto getMessageType(int i11) {
            return this.messageType_.get(i11);
        }

        public int getMessageTypeCount() {
            return this.messageType_.size();
        }

        public List<DescriptorProto> getMessageTypeList() {
            return this.messageType_;
        }

        public b getMessageTypeOrBuilder(int i11) {
            return this.messageType_.get(i11);
        }

        public List<? extends b> getMessageTypeOrBuilderList() {
            return this.messageType_;
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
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

        public FileOptions getOptions() {
            FileOptions fileOptions = this.options_;
            return fileOptions == null ? FileOptions.getDefaultInstance() : fileOptions;
        }

        public k getOptionsOrBuilder() {
            FileOptions fileOptions = this.options_;
            return fileOptions == null ? FileOptions.getDefaultInstance() : fileOptions;
        }

        public String getPackage() {
            Object obj = this.package_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.package_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getPackageBytes() {
            Object obj = this.package_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.package_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<FileDescriptorProto> getParserForType() {
            return PARSER;
        }

        public int getPublicDependency(int i11) {
            return this.publicDependency_.get(i11).intValue();
        }

        public int getPublicDependencyCount() {
            return this.publicDependency_.size();
        }

        public List<Integer> getPublicDependencyList() {
            return this.publicDependency_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? GeneratedMessageV3.computeStringSize(1, this.name_) + 0 : 0;
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.package_);
            }
            int iComputeStringSizeNoTag = 0;
            for (int i12 = 0; i12 < this.dependency_.size(); i12++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.dependency_.getRaw(i12));
            }
            int size = iComputeStringSize + iComputeStringSizeNoTag + (m68getDependencyList().size() * 1);
            for (int i13 = 0; i13 < this.messageType_.size(); i13++) {
                size += CodedOutputStream.E(4, this.messageType_.get(i13));
            }
            for (int i14 = 0; i14 < this.enumType_.size(); i14++) {
                size += CodedOutputStream.E(5, this.enumType_.get(i14));
            }
            for (int i15 = 0; i15 < this.service_.size(); i15++) {
                size += CodedOutputStream.E(6, this.service_.get(i15));
            }
            for (int i16 = 0; i16 < this.extension_.size(); i16++) {
                size += CodedOutputStream.E(7, this.extension_.get(i16));
            }
            if ((this.bitField0_ & 4) == 4) {
                size += CodedOutputStream.E(8, getOptions());
            }
            if ((this.bitField0_ & 8) == 8) {
                size += CodedOutputStream.E(9, getSourceCodeInfo());
            }
            int iW = 0;
            for (int i17 = 0; i17 < this.publicDependency_.size(); i17++) {
                iW += CodedOutputStream.w(this.publicDependency_.get(i17).intValue());
            }
            int size2 = size + iW + (getPublicDependencyList().size() * 1);
            int iW2 = 0;
            for (int i18 = 0; i18 < this.weakDependency_.size(); i18++) {
                iW2 += CodedOutputStream.w(this.weakDependency_.get(i18).intValue());
            }
            int size3 = size2 + iW2 + (getWeakDependencyList().size() * 1);
            if ((this.bitField0_ & 16) == 16) {
                size3 += GeneratedMessageV3.computeStringSize(12, this.syntax_);
            }
            int serializedSize = size3 + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public ServiceDescriptorProto getService(int i11) {
            return this.service_.get(i11);
        }

        public int getServiceCount() {
            return this.service_.size();
        }

        public List<ServiceDescriptorProto> getServiceList() {
            return this.service_;
        }

        public q getServiceOrBuilder(int i11) {
            return this.service_.get(i11);
        }

        public List<? extends q> getServiceOrBuilderList() {
            return this.service_;
        }

        public SourceCodeInfo getSourceCodeInfo() {
            SourceCodeInfo sourceCodeInfo = this.sourceCodeInfo_;
            return sourceCodeInfo == null ? SourceCodeInfo.getDefaultInstance() : sourceCodeInfo;
        }

        public s getSourceCodeInfoOrBuilder() {
            SourceCodeInfo sourceCodeInfo = this.sourceCodeInfo_;
            return sourceCodeInfo == null ? SourceCodeInfo.getDefaultInstance() : sourceCodeInfo;
        }

        public String getSyntax() {
            Object obj = this.syntax_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.syntax_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getSyntaxBytes() {
            Object obj = this.syntax_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.syntax_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public int getWeakDependency(int i11) {
            return this.weakDependency_.get(i11).intValue();
        }

        public int getWeakDependencyCount() {
            return this.weakDependency_.size();
        }

        public List<Integer> getWeakDependencyList() {
            return this.weakDependency_;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasPackage() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasSourceCodeInfo() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasSyntax() {
            return (this.bitField0_ & 16) == 16;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasName()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (hasPackage()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getPackage().hashCode();
            }
            if (getDependencyCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + m68getDependencyList().hashCode();
            }
            if (getPublicDependencyCount() > 0) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + getPublicDependencyList().hashCode();
            }
            if (getWeakDependencyCount() > 0) {
                iHashCode = (((iHashCode * 37) + 11) * 53) + getWeakDependencyList().hashCode();
            }
            if (getMessageTypeCount() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getMessageTypeList().hashCode();
            }
            if (getEnumTypeCount() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + getEnumTypeList().hashCode();
            }
            if (getServiceCount() > 0) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + getServiceList().hashCode();
            }
            if (getExtensionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getExtensionList().hashCode();
            }
            if (hasOptions()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + getOptions().hashCode();
            }
            if (hasSourceCodeInfo()) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + getSourceCodeInfo().hashCode();
            }
            if (hasSyntax()) {
                iHashCode = (((iHashCode * 37) + 12) * 53) + getSyntax().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8447d.e(FileDescriptorProto.class, b.class);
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
            for (int i11 = 0; i11 < getMessageTypeCount(); i11++) {
                if (!getMessageType(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i12 = 0; i12 < getEnumTypeCount(); i12++) {
                if (!getEnumType(i12).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i13 = 0; i13 < getServiceCount(); i13++) {
                if (!getService(i13).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i14 = 0; i14 < getExtensionCount(); i14++) {
                if (!getExtension(i14).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (!hasOptions() || getOptions().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            if ((this.bitField0_ & 2) == 2) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.package_);
            }
            for (int i11 = 0; i11 < this.dependency_.size(); i11++) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.dependency_.getRaw(i11));
            }
            for (int i12 = 0; i12 < this.messageType_.size(); i12++) {
                codedOutputStream.A0(4, this.messageType_.get(i12));
            }
            for (int i13 = 0; i13 < this.enumType_.size(); i13++) {
                codedOutputStream.A0(5, this.enumType_.get(i13));
            }
            for (int i14 = 0; i14 < this.service_.size(); i14++) {
                codedOutputStream.A0(6, this.service_.get(i14));
            }
            for (int i15 = 0; i15 < this.extension_.size(); i15++) {
                codedOutputStream.A0(7, this.extension_.get(i15));
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.A0(8, getOptions());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.A0(9, getSourceCodeInfo());
            }
            for (int i16 = 0; i16 < this.publicDependency_.size(); i16++) {
                codedOutputStream.w0(10, this.publicDependency_.get(i16).intValue());
            }
            for (int i17 = 0; i17 < this.weakDependency_.size(); i17++) {
                codedOutputStream.w0(11, this.weakDependency_.get(i17).intValue());
            }
            if ((this.bitField0_ & 16) == 16) {
                GeneratedMessageV3.writeString(codedOutputStream, 12, this.syntax_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ FileDescriptorProto(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(FileDescriptorProto fileDescriptorProto) {
            return DEFAULT_INSTANCE.toBuilder().w0(fileDescriptorProto);
        }

        public static FileDescriptorProto parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        /* JADX INFO: renamed from: getDependencyList, reason: merged with bridge method [inline-methods] */
        public p0 m68getDependencyList() {
            return this.dependency_;
        }

        private FileDescriptorProto(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static FileDescriptorProto parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FileDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static FileDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public FileDescriptorProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).w0(this);
        }

        public static FileDescriptorProto parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private FileDescriptorProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.package_ = "";
            this.dependency_ = z.f9193d;
            this.publicDependency_ = Collections.emptyList();
            this.weakDependency_ = Collections.emptyList();
            this.messageType_ = Collections.emptyList();
            this.enumType_ = Collections.emptyList();
            this.service_ = Collections.emptyList();
            this.extension_ = Collections.emptyList();
            this.syntax_ = "";
        }

        public static FileDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static FileDescriptorProto parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static FileDescriptorProto parseFrom(InputStream inputStream) throws IOException {
            return (FileDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FileDescriptorProto parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FileDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static FileDescriptorProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (FileDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static FileDescriptorProto parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (FileDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r3v3 */
        private FileDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                int i12 = 256;
                ?? unknownField = 256;
                if (z11) {
                    return;
                }
                try {
                    try {
                        try {
                            int I = kVar.I();
                            switch (I) {
                                case 0:
                                    z11 = true;
                                    break;
                                case 10:
                                    ByteString byteStringP = kVar.p();
                                    this.bitField0_ |= 1;
                                    this.name_ = byteStringP;
                                    break;
                                case 18:
                                    ByteString byteStringP2 = kVar.p();
                                    this.bitField0_ |= 2;
                                    this.package_ = byteStringP2;
                                    break;
                                case 26:
                                    ByteString byteStringP3 = kVar.p();
                                    if ((i11 & 4) != 4) {
                                        this.dependency_ = new z();
                                        i11 |= 4;
                                    }
                                    this.dependency_.d(byteStringP3);
                                    break;
                                case 34:
                                    if ((i11 & 32) != 32) {
                                        this.messageType_ = new ArrayList();
                                        i11 |= 32;
                                    }
                                    this.messageType_.add((DescriptorProto) kVar.y(DescriptorProto.PARSER, sVar));
                                    break;
                                case 42:
                                    if ((i11 & 64) != 64) {
                                        this.enumType_ = new ArrayList();
                                        i11 |= 64;
                                    }
                                    this.enumType_.add((EnumDescriptorProto) kVar.y(EnumDescriptorProto.PARSER, sVar));
                                    break;
                                case 50:
                                    if ((i11 & 128) != 128) {
                                        this.service_ = new ArrayList();
                                        i11 |= 128;
                                    }
                                    this.service_.add((ServiceDescriptorProto) kVar.y(ServiceDescriptorProto.PARSER, sVar));
                                    break;
                                case 58:
                                    if ((i11 & 256) != 256) {
                                        this.extension_ = new ArrayList();
                                        i11 |= 256;
                                    }
                                    this.extension_.add((FieldDescriptorProto) kVar.y(FieldDescriptorProto.PARSER, sVar));
                                    break;
                                case 66:
                                    FileOptions.b builder = (this.bitField0_ & 4) == 4 ? this.options_.toBuilder() : null;
                                    FileOptions fileOptions = (FileOptions) kVar.y(FileOptions.PARSER, sVar);
                                    this.options_ = fileOptions;
                                    if (builder != null) {
                                        builder.p0(fileOptions);
                                        this.options_ = builder.b();
                                    }
                                    this.bitField0_ |= 4;
                                    break;
                                case 74:
                                    SourceCodeInfo.b builder2 = (this.bitField0_ & 8) == 8 ? this.sourceCodeInfo_.toBuilder() : null;
                                    SourceCodeInfo sourceCodeInfo = (SourceCodeInfo) kVar.y(SourceCodeInfo.PARSER, sVar);
                                    this.sourceCodeInfo_ = sourceCodeInfo;
                                    if (builder2 != null) {
                                        builder2.i0(sourceCodeInfo);
                                        this.sourceCodeInfo_ = builder2.b();
                                    }
                                    this.bitField0_ |= 8;
                                    break;
                                case 80:
                                    if ((i11 & 8) != 8) {
                                        this.publicDependency_ = new ArrayList();
                                        i11 |= 8;
                                    }
                                    this.publicDependency_.add(Integer.valueOf(kVar.w()));
                                    break;
                                case 82:
                                    int iN = kVar.n(kVar.A());
                                    if ((i11 & 8) != 8 && kVar.d() > 0) {
                                        this.publicDependency_ = new ArrayList();
                                        i11 |= 8;
                                    }
                                    while (kVar.d() > 0) {
                                        this.publicDependency_.add(Integer.valueOf(kVar.w()));
                                    }
                                    kVar.m(iN);
                                    break;
                                case 88:
                                    if ((i11 & 16) != 16) {
                                        this.weakDependency_ = new ArrayList();
                                        i11 |= 16;
                                    }
                                    this.weakDependency_.add(Integer.valueOf(kVar.w()));
                                    break;
                                case 90:
                                    int iN2 = kVar.n(kVar.A());
                                    if ((i11 & 16) != 16 && kVar.d() > 0) {
                                        this.weakDependency_ = new ArrayList();
                                        i11 |= 16;
                                    }
                                    while (kVar.d() > 0) {
                                        this.weakDependency_.add(Integer.valueOf(kVar.w()));
                                    }
                                    kVar.m(iN2);
                                    break;
                                case 98:
                                    ByteString byteStringP4 = kVar.p();
                                    this.bitField0_ |= 16;
                                    this.syntax_ = byteStringP4;
                                    break;
                                default:
                                    unknownField = parseUnknownField(kVar, bVarJ, sVar, I);
                                    if (unknownField == 0) {
                                        z11 = true;
                                    }
                                    break;
                            }
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if ((i11 & 4) == 4) {
                        this.dependency_ = this.dependency_.w();
                    }
                    if ((i11 & 32) == 32) {
                        this.messageType_ = Collections.unmodifiableList(this.messageType_);
                    }
                    if ((i11 & 64) == 64) {
                        this.enumType_ = Collections.unmodifiableList(this.enumType_);
                    }
                    if ((i11 & 128) == 128) {
                        this.service_ = Collections.unmodifiableList(this.service_);
                    }
                    if ((i11 & 256) == unknownField) {
                        this.extension_ = Collections.unmodifiableList(this.extension_);
                    }
                    if ((i11 & 8) == 8) {
                        this.publicDependency_ = Collections.unmodifiableList(this.publicDependency_);
                    }
                    if ((i11 & 16) == 16) {
                        this.weakDependency_ = Collections.unmodifiableList(this.weakDependency_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }
    }

    public static final class FileDescriptorSet extends GeneratedMessageV3 implements h0 {
        public static final int FILE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<FileDescriptorProto> file_;
        private byte memoizedIsInitialized;
        private static final FileDescriptorSet DEFAULT_INSTANCE = new FileDescriptorSet();

        @Deprecated
        public static final m0<FileDescriptorSet> PARSER = new a();

        static class a extends com.google.protobuf.c<FileDescriptorSet> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public FileDescriptorSet k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new FileDescriptorSet(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements h0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8558e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private List<FileDescriptorProto> f8559f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private q0<FileDescriptorProto, FileDescriptorProto.b, j> f8560g;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void d0() {
                if ((this.f8558e & 1) != 1) {
                    this.f8559f = new ArrayList(this.f8559f);
                    this.f8558e |= 1;
                }
            }

            private q0<FileDescriptorProto, FileDescriptorProto.b, j> f0() {
                if (this.f8560g == null) {
                    this.f8560g = new q0<>(this.f8559f, (this.f8558e & 1) == 1, K(), P());
                    this.f8559f = null;
                }
                return this.f8560g;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8443b.e(FileDescriptorSet.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public FileDescriptorSet build() {
                FileDescriptorSet fileDescriptorSetB = b();
                if (fileDescriptorSetB.isInitialized()) {
                    return fileDescriptorSetB;
                }
                throw a.AbstractC0172a.D(fileDescriptorSetB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public FileDescriptorSet b() {
                FileDescriptorSet fileDescriptorSet = new FileDescriptorSet(this, (a) null);
                int i11 = this.f8558e;
                q0<FileDescriptorProto, FileDescriptorProto.b, j> q0Var = this.f8560g;
                if (q0Var == null) {
                    if ((i11 & 1) == 1) {
                        this.f8559f = Collections.unmodifiableList(this.f8559f);
                        this.f8558e &= -2;
                    }
                    fileDescriptorSet.file_ = this.f8559f;
                } else {
                    fileDescriptorSet.file_ = q0Var.d();
                }
                S();
                return fileDescriptorSet;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public FileDescriptorSet getDefaultInstanceForType() {
                return FileDescriptorSet.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8441a;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.FileDescriptorSet.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$FileDescriptorSet> r1 = com.google.protobuf.DescriptorProtos.FileDescriptorSet.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$FileDescriptorSet r3 = (com.google.protobuf.DescriptorProtos.FileDescriptorSet) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.i0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$FileDescriptorSet r4 = (com.google.protobuf.DescriptorProtos.FileDescriptorSet) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.i0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.FileDescriptorSet.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$FileDescriptorSet$b");
            }

            public b i0(FileDescriptorSet fileDescriptorSet) {
                if (fileDescriptorSet == FileDescriptorSet.getDefaultInstance()) {
                    return this;
                }
                if (this.f8560g == null) {
                    if (!fileDescriptorSet.file_.isEmpty()) {
                        if (this.f8559f.isEmpty()) {
                            this.f8559f = fileDescriptorSet.file_;
                            this.f8558e &= -2;
                        } else {
                            d0();
                            this.f8559f.addAll(fileDescriptorSet.file_);
                        }
                        T();
                    }
                } else if (!fileDescriptorSet.file_.isEmpty()) {
                    if (this.f8560g.i()) {
                        this.f8560g.e();
                        this.f8560g = null;
                        this.f8559f = fileDescriptorSet.file_;
                        this.f8558e &= -2;
                        this.f8560g = GeneratedMessageV3.alwaysUseFieldBuilders ? f0() : null;
                    } else {
                        this.f8560g.b(fileDescriptorSet.file_);
                    }
                }
                Q(fileDescriptorSet.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof FileDescriptorSet) {
                    return i0((FileDescriptorSet) e0Var);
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

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8559f = Collections.emptyList();
                g0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8559f = Collections.emptyList();
                g0();
            }
        }

        /* synthetic */ FileDescriptorSet(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static FileDescriptorSet getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8441a;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static FileDescriptorSet parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FileDescriptorSet) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FileDescriptorSet parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<FileDescriptorSet> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FileDescriptorSet)) {
                return super.equals(obj);
            }
            FileDescriptorSet fileDescriptorSet = (FileDescriptorSet) obj;
            return (getFileList().equals(fileDescriptorSet.getFileList())) && this.unknownFields.equals(fileDescriptorSet.unknownFields);
        }

        public FileDescriptorProto getFile(int i11) {
            return this.file_.get(i11);
        }

        public int getFileCount() {
            return this.file_.size();
        }

        public List<FileDescriptorProto> getFileList() {
            return this.file_;
        }

        public j getFileOrBuilder(int i11) {
            return this.file_.get(i11);
        }

        public List<? extends j> getFileOrBuilderList() {
            return this.file_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<FileDescriptorSet> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = 0;
            for (int i12 = 0; i12 < this.file_.size(); i12++) {
                iE += CodedOutputStream.E(1, this.file_.get(i12));
            }
            int serializedSize = iE + this.unknownFields.getSerializedSize();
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
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getFileCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getFileList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8443b.e(FileDescriptorSet.class, b.class);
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
            for (int i11 = 0; i11 < getFileCount(); i11++) {
                if (!getFile(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            for (int i11 = 0; i11 < this.file_.size(); i11++) {
                codedOutputStream.A0(1, this.file_.get(i11));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ FileDescriptorSet(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(FileDescriptorSet fileDescriptorSet) {
            return DEFAULT_INSTANCE.toBuilder().i0(fileDescriptorSet);
        }

        public static FileDescriptorSet parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private FileDescriptorSet(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static FileDescriptorSet parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FileDescriptorSet) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static FileDescriptorSet parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public FileDescriptorSet getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
        }

        public static FileDescriptorSet parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private FileDescriptorSet() {
            this.memoizedIsInitialized = (byte) -1;
            this.file_ = Collections.emptyList();
        }

        public static FileDescriptorSet parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static FileDescriptorSet parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static FileDescriptorSet parseFrom(InputStream inputStream) throws IOException {
            return (FileDescriptorSet) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private FileDescriptorSet(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                if (z11) {
                    break;
                }
                try {
                    try {
                        int I = kVar.I();
                        if (I != 0) {
                            if (I != 10) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if (!(z12 & true)) {
                                    this.file_ = new ArrayList();
                                    z12 |= true;
                                }
                                this.file_.add((FileDescriptorProto) kVar.y(FileDescriptorProto.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if (z12 & true) {
                        this.file_ = Collections.unmodifiableList(this.file_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static FileDescriptorSet parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FileDescriptorSet) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static FileDescriptorSet parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (FileDescriptorSet) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static FileDescriptorSet parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (FileDescriptorSet) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class FileOptions extends GeneratedMessageV3.ExtendableMessage<FileOptions> implements k {
        public static final int CC_ENABLE_ARENAS_FIELD_NUMBER = 31;
        public static final int CC_GENERIC_SERVICES_FIELD_NUMBER = 16;
        public static final int CSHARP_NAMESPACE_FIELD_NUMBER = 37;
        public static final int DEPRECATED_FIELD_NUMBER = 23;
        public static final int GO_PACKAGE_FIELD_NUMBER = 11;
        public static final int JAVA_GENERATE_EQUALS_AND_HASH_FIELD_NUMBER = 20;
        public static final int JAVA_GENERIC_SERVICES_FIELD_NUMBER = 17;
        public static final int JAVA_MULTIPLE_FILES_FIELD_NUMBER = 10;
        public static final int JAVA_OUTER_CLASSNAME_FIELD_NUMBER = 8;
        public static final int JAVA_PACKAGE_FIELD_NUMBER = 1;
        public static final int JAVA_STRING_CHECK_UTF8_FIELD_NUMBER = 27;
        public static final int OBJC_CLASS_PREFIX_FIELD_NUMBER = 36;
        public static final int OPTIMIZE_FOR_FIELD_NUMBER = 9;
        public static final int PHP_CLASS_PREFIX_FIELD_NUMBER = 40;
        public static final int PHP_GENERIC_SERVICES_FIELD_NUMBER = 42;
        public static final int PHP_METADATA_NAMESPACE_FIELD_NUMBER = 44;
        public static final int PHP_NAMESPACE_FIELD_NUMBER = 41;
        public static final int PY_GENERIC_SERVICES_FIELD_NUMBER = 18;
        public static final int RUBY_PACKAGE_FIELD_NUMBER = 45;
        public static final int SWIFT_PREFIX_FIELD_NUMBER = 39;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private boolean ccEnableArenas_;
        private boolean ccGenericServices_;
        private volatile Object csharpNamespace_;
        private boolean deprecated_;
        private volatile Object goPackage_;
        private boolean javaGenerateEqualsAndHash_;
        private boolean javaGenericServices_;
        private boolean javaMultipleFiles_;
        private volatile Object javaOuterClassname_;
        private volatile Object javaPackage_;
        private boolean javaStringCheckUtf8_;
        private byte memoizedIsInitialized;
        private volatile Object objcClassPrefix_;
        private int optimizeFor_;
        private volatile Object phpClassPrefix_;
        private boolean phpGenericServices_;
        private volatile Object phpMetadataNamespace_;
        private volatile Object phpNamespace_;
        private boolean pyGenericServices_;
        private volatile Object rubyPackage_;
        private volatile Object swiftPrefix_;
        private List<UninterpretedOption> uninterpretedOption_;
        private static final FileOptions DEFAULT_INSTANCE = new FileOptions();

        @Deprecated
        public static final m0<FileOptions> PARSER = new a();

        public enum OptimizeMode implements o0 {
            SPEED(1),
            CODE_SIZE(2),
            LITE_RUNTIME(3);

            public static final int CODE_SIZE_VALUE = 2;
            public static final int LITE_RUNTIME_VALUE = 3;
            public static final int SPEED_VALUE = 1;
            private final int value;
            private static final w.b<OptimizeMode> internalValueMap = new a();
            private static final OptimizeMode[] VALUES = values();

            static class a implements w.b<OptimizeMode> {
                a() {
                }
            }

            OptimizeMode(int i11) {
                this.value = i11;
            }

            public static OptimizeMode forNumber(int i11) {
                if (i11 == 1) {
                    return SPEED;
                }
                if (i11 == 2) {
                    return CODE_SIZE;
                }
                if (i11 != 3) {
                    return null;
                }
                return LITE_RUNTIME;
            }

            public static final Descriptors.c getDescriptor() {
                return FileOptions.getDescriptor().k().get(0);
            }

            public static w.b<OptimizeMode> internalGetValueMap() {
                return internalValueMap;
            }

            public final Descriptors.c getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.w.a
            public final int getNumber() {
                return this.value;
            }

            public final Descriptors.d getValueDescriptor() {
                return getDescriptor().i().get(ordinal());
            }

            @Deprecated
            public static OptimizeMode valueOf(int i11) {
                return forNumber(i11);
            }

            public static OptimizeMode valueOf(Descriptors.d dVar) {
                if (dVar.g() == getDescriptor()) {
                    return VALUES[dVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        static class a extends com.google.protobuf.c<FileOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public FileOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new FileOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<FileOptions, b> implements k {
            private Object A;
            private Object B;
            private Object H;
            private Object I;
            private Object L;
            private Object M;
            private Object P;
            private List<UninterpretedOption> Q;
            private q0<UninterpretedOption, UninterpretedOption.b, t> W;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8561f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Object f8562g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private Object f8563i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f8564k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private boolean f8565o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private boolean f8566p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f8567q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private Object f8568r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private boolean f8569s;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private boolean f8570v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private boolean f8571w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private boolean f8572x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private boolean f8573y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private boolean f8574z;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8561f & 1048576) != 1048576) {
                    this.Q = new ArrayList(this.Q);
                    this.f8561f |= 1048576;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.W == null) {
                    this.W = new q0<>(this.Q, (this.f8561f & 1048576) == 1048576, K(), P());
                    this.Q = null;
                }
                return this.W;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            public b A0(OptimizeMode optimizeMode) {
                optimizeMode.getClass();
                this.f8561f |= 32;
                this.f8567q = optimizeMode.getNumber();
                T();
                return this;
            }

            public b B0(boolean z11) {
                this.f8561f |= 1024;
                this.f8572x = z11;
                T();
                return this;
            }

            public b C0(boolean z11) {
                this.f8561f |= 512;
                this.f8571w = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.B.e(FileOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.A;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public FileOptions build() {
                FileOptions fileOptionsB = b();
                if (fileOptionsB.isInitialized()) {
                    return fileOptionsB;
                }
                throw a.AbstractC0172a.D(fileOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public FileOptions b() {
                FileOptions fileOptions = new FileOptions(this, (a) null);
                int i11 = this.f8561f;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                fileOptions.javaPackage_ = this.f8562g;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                fileOptions.javaOuterClassname_ = this.f8563i;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                fileOptions.javaMultipleFiles_ = this.f8564k;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                fileOptions.javaGenerateEqualsAndHash_ = this.f8565o;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                fileOptions.javaStringCheckUtf8_ = this.f8566p;
                if ((i11 & 32) == 32) {
                    i12 |= 32;
                }
                fileOptions.optimizeFor_ = this.f8567q;
                if ((i11 & 64) == 64) {
                    i12 |= 64;
                }
                fileOptions.goPackage_ = this.f8568r;
                if ((i11 & 128) == 128) {
                    i12 |= 128;
                }
                fileOptions.ccGenericServices_ = this.f8569s;
                if ((i11 & 256) == 256) {
                    i12 |= 256;
                }
                fileOptions.javaGenericServices_ = this.f8570v;
                if ((i11 & 512) == 512) {
                    i12 |= 512;
                }
                fileOptions.pyGenericServices_ = this.f8571w;
                if ((i11 & 1024) == 1024) {
                    i12 |= 1024;
                }
                fileOptions.phpGenericServices_ = this.f8572x;
                if ((i11 & 2048) == 2048) {
                    i12 |= 2048;
                }
                fileOptions.deprecated_ = this.f8573y;
                if ((i11 & 4096) == 4096) {
                    i12 |= 4096;
                }
                fileOptions.ccEnableArenas_ = this.f8574z;
                if ((i11 & 8192) == 8192) {
                    i12 |= 8192;
                }
                fileOptions.objcClassPrefix_ = this.A;
                if ((i11 & 16384) == 16384) {
                    i12 |= 16384;
                }
                fileOptions.csharpNamespace_ = this.B;
                if ((i11 & 32768) == 32768) {
                    i12 |= 32768;
                }
                fileOptions.swiftPrefix_ = this.H;
                if ((i11 & 65536) == 65536) {
                    i12 |= 65536;
                }
                fileOptions.phpClassPrefix_ = this.I;
                if ((i11 & 131072) == 131072) {
                    i12 |= 131072;
                }
                fileOptions.phpNamespace_ = this.L;
                if ((i11 & 262144) == 262144) {
                    i12 |= 262144;
                }
                fileOptions.phpMetadataNamespace_ = this.M;
                if ((i11 & 524288) == 524288) {
                    i12 |= 524288;
                }
                fileOptions.rubyPackage_ = this.P;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.W;
                if (q0Var == null) {
                    if ((this.f8561f & 1048576) == 1048576) {
                        this.Q = Collections.unmodifiableList(this.Q);
                        this.f8561f &= -1048577;
                    }
                    fileOptions.uninterpretedOption_ = this.Q;
                } else {
                    fileOptions.uninterpretedOption_ = q0Var.d();
                }
                fileOptions.bitField0_ = i12;
                S();
                return fileOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public FileOptions getDefaultInstanceForType() {
                return FileOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.FileOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$FileOptions> r1 = com.google.protobuf.DescriptorProtos.FileOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$FileOptions r3 = (com.google.protobuf.DescriptorProtos.FileOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$FileOptions r4 = (com.google.protobuf.DescriptorProtos.FileOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.FileOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$FileOptions$b");
            }

            public b p0(FileOptions fileOptions) {
                if (fileOptions == FileOptions.getDefaultInstance()) {
                    return this;
                }
                if (fileOptions.hasJavaPackage()) {
                    this.f8561f |= 1;
                    this.f8562g = fileOptions.javaPackage_;
                    T();
                }
                if (fileOptions.hasJavaOuterClassname()) {
                    this.f8561f |= 2;
                    this.f8563i = fileOptions.javaOuterClassname_;
                    T();
                }
                if (fileOptions.hasJavaMultipleFiles()) {
                    y0(fileOptions.getJavaMultipleFiles());
                }
                if (fileOptions.hasJavaGenerateEqualsAndHash()) {
                    w0(fileOptions.getJavaGenerateEqualsAndHash());
                }
                if (fileOptions.hasJavaStringCheckUtf8()) {
                    z0(fileOptions.getJavaStringCheckUtf8());
                }
                if (fileOptions.hasOptimizeFor()) {
                    A0(fileOptions.getOptimizeFor());
                }
                if (fileOptions.hasGoPackage()) {
                    this.f8561f |= 64;
                    this.f8568r = fileOptions.goPackage_;
                    T();
                }
                if (fileOptions.hasCcGenericServices()) {
                    t0(fileOptions.getCcGenericServices());
                }
                if (fileOptions.hasJavaGenericServices()) {
                    x0(fileOptions.getJavaGenericServices());
                }
                if (fileOptions.hasPyGenericServices()) {
                    C0(fileOptions.getPyGenericServices());
                }
                if (fileOptions.hasPhpGenericServices()) {
                    B0(fileOptions.getPhpGenericServices());
                }
                if (fileOptions.hasDeprecated()) {
                    u0(fileOptions.getDeprecated());
                }
                if (fileOptions.hasCcEnableArenas()) {
                    s0(fileOptions.getCcEnableArenas());
                }
                if (fileOptions.hasObjcClassPrefix()) {
                    this.f8561f |= 8192;
                    this.A = fileOptions.objcClassPrefix_;
                    T();
                }
                if (fileOptions.hasCsharpNamespace()) {
                    this.f8561f |= 16384;
                    this.B = fileOptions.csharpNamespace_;
                    T();
                }
                if (fileOptions.hasSwiftPrefix()) {
                    this.f8561f |= 32768;
                    this.H = fileOptions.swiftPrefix_;
                    T();
                }
                if (fileOptions.hasPhpClassPrefix()) {
                    this.f8561f |= 65536;
                    this.I = fileOptions.phpClassPrefix_;
                    T();
                }
                if (fileOptions.hasPhpNamespace()) {
                    this.f8561f |= 131072;
                    this.L = fileOptions.phpNamespace_;
                    T();
                }
                if (fileOptions.hasPhpMetadataNamespace()) {
                    this.f8561f |= 262144;
                    this.M = fileOptions.phpMetadataNamespace_;
                    T();
                }
                if (fileOptions.hasRubyPackage()) {
                    this.f8561f |= 524288;
                    this.P = fileOptions.rubyPackage_;
                    T();
                }
                if (this.W == null) {
                    if (!fileOptions.uninterpretedOption_.isEmpty()) {
                        if (this.Q.isEmpty()) {
                            this.Q = fileOptions.uninterpretedOption_;
                            this.f8561f &= -1048577;
                        } else {
                            k0();
                            this.Q.addAll(fileOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!fileOptions.uninterpretedOption_.isEmpty()) {
                    if (this.W.i()) {
                        this.W.e();
                        this.W = null;
                        this.Q = fileOptions.uninterpretedOption_;
                        this.f8561f = (-1048577) & this.f8561f;
                        this.W = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.W.b(fileOptions.uninterpretedOption_);
                    }
                }
                d0(fileOptions);
                Q(fileOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof FileOptions) {
                    return p0((FileOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b s0(boolean z11) {
                this.f8561f |= 4096;
                this.f8574z = z11;
                T();
                return this;
            }

            public b t0(boolean z11) {
                this.f8561f |= 128;
                this.f8569s = z11;
                T();
                return this;
            }

            public b u0(boolean z11) {
                this.f8561f |= 2048;
                this.f8573y = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            @Deprecated
            public b w0(boolean z11) {
                this.f8561f |= 8;
                this.f8565o = z11;
                T();
                return this;
            }

            public b x0(boolean z11) {
                this.f8561f |= 256;
                this.f8570v = z11;
                T();
                return this;
            }

            public b y0(boolean z11) {
                this.f8561f |= 4;
                this.f8564k = z11;
                T();
                return this;
            }

            public b z0(boolean z11) {
                this.f8561f |= 16;
                this.f8566p = z11;
                T();
                return this;
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8562g = "";
                this.f8563i = "";
                this.f8567q = 1;
                this.f8568r = "";
                this.A = "";
                this.B = "";
                this.H = "";
                this.I = "";
                this.L = "";
                this.M = "";
                this.P = "";
                this.Q = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8562g = "";
                this.f8563i = "";
                this.f8567q = 1;
                this.f8568r = "";
                this.A = "";
                this.B = "";
                this.H = "";
                this.I = "";
                this.L = "";
                this.M = "";
                this.P = "";
                this.Q = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ FileOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static FileOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.A;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static FileOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FileOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FileOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<FileOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FileOptions)) {
                return super.equals(obj);
            }
            FileOptions fileOptions = (FileOptions) obj;
            boolean z11 = hasJavaPackage() == fileOptions.hasJavaPackage();
            if (hasJavaPackage()) {
                z11 = z11 && getJavaPackage().equals(fileOptions.getJavaPackage());
            }
            boolean z12 = z11 && hasJavaOuterClassname() == fileOptions.hasJavaOuterClassname();
            if (hasJavaOuterClassname()) {
                z12 = z12 && getJavaOuterClassname().equals(fileOptions.getJavaOuterClassname());
            }
            boolean z13 = z12 && hasJavaMultipleFiles() == fileOptions.hasJavaMultipleFiles();
            if (hasJavaMultipleFiles()) {
                z13 = z13 && getJavaMultipleFiles() == fileOptions.getJavaMultipleFiles();
            }
            boolean z14 = z13 && hasJavaGenerateEqualsAndHash() == fileOptions.hasJavaGenerateEqualsAndHash();
            if (hasJavaGenerateEqualsAndHash()) {
                z14 = z14 && getJavaGenerateEqualsAndHash() == fileOptions.getJavaGenerateEqualsAndHash();
            }
            boolean z15 = z14 && hasJavaStringCheckUtf8() == fileOptions.hasJavaStringCheckUtf8();
            if (hasJavaStringCheckUtf8()) {
                z15 = z15 && getJavaStringCheckUtf8() == fileOptions.getJavaStringCheckUtf8();
            }
            boolean z16 = z15 && hasOptimizeFor() == fileOptions.hasOptimizeFor();
            if (hasOptimizeFor()) {
                z16 = z16 && this.optimizeFor_ == fileOptions.optimizeFor_;
            }
            boolean z17 = z16 && hasGoPackage() == fileOptions.hasGoPackage();
            if (hasGoPackage()) {
                z17 = z17 && getGoPackage().equals(fileOptions.getGoPackage());
            }
            boolean z18 = z17 && hasCcGenericServices() == fileOptions.hasCcGenericServices();
            if (hasCcGenericServices()) {
                z18 = z18 && getCcGenericServices() == fileOptions.getCcGenericServices();
            }
            boolean z19 = z18 && hasJavaGenericServices() == fileOptions.hasJavaGenericServices();
            if (hasJavaGenericServices()) {
                z19 = z19 && getJavaGenericServices() == fileOptions.getJavaGenericServices();
            }
            boolean z21 = z19 && hasPyGenericServices() == fileOptions.hasPyGenericServices();
            if (hasPyGenericServices()) {
                z21 = z21 && getPyGenericServices() == fileOptions.getPyGenericServices();
            }
            boolean z22 = z21 && hasPhpGenericServices() == fileOptions.hasPhpGenericServices();
            if (hasPhpGenericServices()) {
                z22 = z22 && getPhpGenericServices() == fileOptions.getPhpGenericServices();
            }
            boolean z23 = z22 && hasDeprecated() == fileOptions.hasDeprecated();
            if (hasDeprecated()) {
                z23 = z23 && getDeprecated() == fileOptions.getDeprecated();
            }
            boolean z24 = z23 && hasCcEnableArenas() == fileOptions.hasCcEnableArenas();
            if (hasCcEnableArenas()) {
                z24 = z24 && getCcEnableArenas() == fileOptions.getCcEnableArenas();
            }
            boolean z25 = z24 && hasObjcClassPrefix() == fileOptions.hasObjcClassPrefix();
            if (hasObjcClassPrefix()) {
                z25 = z25 && getObjcClassPrefix().equals(fileOptions.getObjcClassPrefix());
            }
            boolean z26 = z25 && hasCsharpNamespace() == fileOptions.hasCsharpNamespace();
            if (hasCsharpNamespace()) {
                z26 = z26 && getCsharpNamespace().equals(fileOptions.getCsharpNamespace());
            }
            boolean z27 = z26 && hasSwiftPrefix() == fileOptions.hasSwiftPrefix();
            if (hasSwiftPrefix()) {
                z27 = z27 && getSwiftPrefix().equals(fileOptions.getSwiftPrefix());
            }
            boolean z28 = z27 && hasPhpClassPrefix() == fileOptions.hasPhpClassPrefix();
            if (hasPhpClassPrefix()) {
                z28 = z28 && getPhpClassPrefix().equals(fileOptions.getPhpClassPrefix());
            }
            boolean z29 = z28 && hasPhpNamespace() == fileOptions.hasPhpNamespace();
            if (hasPhpNamespace()) {
                z29 = z29 && getPhpNamespace().equals(fileOptions.getPhpNamespace());
            }
            boolean z31 = z29 && hasPhpMetadataNamespace() == fileOptions.hasPhpMetadataNamespace();
            if (hasPhpMetadataNamespace()) {
                z31 = z31 && getPhpMetadataNamespace().equals(fileOptions.getPhpMetadataNamespace());
            }
            boolean z32 = z31 && hasRubyPackage() == fileOptions.hasRubyPackage();
            if (hasRubyPackage()) {
                z32 = z32 && getRubyPackage().equals(fileOptions.getRubyPackage());
            }
            return ((z32 && getUninterpretedOptionList().equals(fileOptions.getUninterpretedOptionList())) && this.unknownFields.equals(fileOptions.unknownFields)) && getExtensionFields().equals(fileOptions.getExtensionFields());
        }

        public boolean getCcEnableArenas() {
            return this.ccEnableArenas_;
        }

        public boolean getCcGenericServices() {
            return this.ccGenericServices_;
        }

        public String getCsharpNamespace() {
            Object obj = this.csharpNamespace_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.csharpNamespace_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getCsharpNamespaceBytes() {
            Object obj = this.csharpNamespace_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.csharpNamespace_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public boolean getDeprecated() {
            return this.deprecated_;
        }

        public String getGoPackage() {
            Object obj = this.goPackage_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.goPackage_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getGoPackageBytes() {
            Object obj = this.goPackage_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.goPackage_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Deprecated
        public boolean getJavaGenerateEqualsAndHash() {
            return this.javaGenerateEqualsAndHash_;
        }

        public boolean getJavaGenericServices() {
            return this.javaGenericServices_;
        }

        public boolean getJavaMultipleFiles() {
            return this.javaMultipleFiles_;
        }

        public String getJavaOuterClassname() {
            Object obj = this.javaOuterClassname_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.javaOuterClassname_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getJavaOuterClassnameBytes() {
            Object obj = this.javaOuterClassname_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.javaOuterClassname_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getJavaPackage() {
            Object obj = this.javaPackage_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.javaPackage_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getJavaPackageBytes() {
            Object obj = this.javaPackage_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.javaPackage_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public boolean getJavaStringCheckUtf8() {
            return this.javaStringCheckUtf8_;
        }

        public String getObjcClassPrefix() {
            Object obj = this.objcClassPrefix_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.objcClassPrefix_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getObjcClassPrefixBytes() {
            Object obj = this.objcClassPrefix_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.objcClassPrefix_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public OptimizeMode getOptimizeFor() {
            OptimizeMode optimizeModeValueOf = OptimizeMode.valueOf(this.optimizeFor_);
            return optimizeModeValueOf == null ? OptimizeMode.SPEED : optimizeModeValueOf;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<FileOptions> getParserForType() {
            return PARSER;
        }

        public String getPhpClassPrefix() {
            Object obj = this.phpClassPrefix_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.phpClassPrefix_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getPhpClassPrefixBytes() {
            Object obj = this.phpClassPrefix_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.phpClassPrefix_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public boolean getPhpGenericServices() {
            return this.phpGenericServices_;
        }

        public String getPhpMetadataNamespace() {
            Object obj = this.phpMetadataNamespace_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.phpMetadataNamespace_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getPhpMetadataNamespaceBytes() {
            Object obj = this.phpMetadataNamespace_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.phpMetadataNamespace_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getPhpNamespace() {
            Object obj = this.phpNamespace_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.phpNamespace_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getPhpNamespaceBytes() {
            Object obj = this.phpNamespace_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.phpNamespace_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public boolean getPyGenericServices() {
            return this.pyGenericServices_;
        }

        public String getRubyPackage() {
            Object obj = this.rubyPackage_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.rubyPackage_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getRubyPackageBytes() {
            Object obj = this.rubyPackage_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.rubyPackage_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? GeneratedMessageV3.computeStringSize(1, this.javaPackage_) + 0 : 0;
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(8, this.javaOuterClassname_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iComputeStringSize += CodedOutputStream.l(9, this.optimizeFor_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iComputeStringSize += CodedOutputStream.e(10, this.javaMultipleFiles_);
            }
            if ((this.bitField0_ & 64) == 64) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(11, this.goPackage_);
            }
            if ((this.bitField0_ & 128) == 128) {
                iComputeStringSize += CodedOutputStream.e(16, this.ccGenericServices_);
            }
            if ((this.bitField0_ & 256) == 256) {
                iComputeStringSize += CodedOutputStream.e(17, this.javaGenericServices_);
            }
            if ((this.bitField0_ & 512) == 512) {
                iComputeStringSize += CodedOutputStream.e(18, this.pyGenericServices_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iComputeStringSize += CodedOutputStream.e(20, this.javaGenerateEqualsAndHash_);
            }
            if ((this.bitField0_ & 2048) == 2048) {
                iComputeStringSize += CodedOutputStream.e(23, this.deprecated_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iComputeStringSize += CodedOutputStream.e(27, this.javaStringCheckUtf8_);
            }
            if ((this.bitField0_ & 4096) == 4096) {
                iComputeStringSize += CodedOutputStream.e(31, this.ccEnableArenas_);
            }
            if ((this.bitField0_ & 8192) == 8192) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(36, this.objcClassPrefix_);
            }
            if ((this.bitField0_ & 16384) == 16384) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(37, this.csharpNamespace_);
            }
            if ((this.bitField0_ & 32768) == 32768) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(39, this.swiftPrefix_);
            }
            if ((this.bitField0_ & 65536) == 65536) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(40, this.phpClassPrefix_);
            }
            if ((this.bitField0_ & 131072) == 131072) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(41, this.phpNamespace_);
            }
            if ((this.bitField0_ & 1024) == 1024) {
                iComputeStringSize += CodedOutputStream.e(42, this.phpGenericServices_);
            }
            if ((this.bitField0_ & 262144) == 262144) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(44, this.phpMetadataNamespace_);
            }
            if ((this.bitField0_ & 524288) == 524288) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(45, this.rubyPackage_);
            }
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iComputeStringSize += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iComputeStringSize + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public String getSwiftPrefix() {
            Object obj = this.swiftPrefix_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.swiftPrefix_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getSwiftPrefixBytes() {
            Object obj = this.swiftPrefix_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.swiftPrefix_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasCcEnableArenas() {
            return (this.bitField0_ & 4096) == 4096;
        }

        public boolean hasCcGenericServices() {
            return (this.bitField0_ & 128) == 128;
        }

        public boolean hasCsharpNamespace() {
            return (this.bitField0_ & 16384) == 16384;
        }

        public boolean hasDeprecated() {
            return (this.bitField0_ & 2048) == 2048;
        }

        public boolean hasGoPackage() {
            return (this.bitField0_ & 64) == 64;
        }

        @Deprecated
        public boolean hasJavaGenerateEqualsAndHash() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasJavaGenericServices() {
            return (this.bitField0_ & 256) == 256;
        }

        public boolean hasJavaMultipleFiles() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasJavaOuterClassname() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasJavaPackage() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasJavaStringCheckUtf8() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasObjcClassPrefix() {
            return (this.bitField0_ & 8192) == 8192;
        }

        public boolean hasOptimizeFor() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasPhpClassPrefix() {
            return (this.bitField0_ & 65536) == 65536;
        }

        public boolean hasPhpGenericServices() {
            return (this.bitField0_ & 1024) == 1024;
        }

        public boolean hasPhpMetadataNamespace() {
            return (this.bitField0_ & 262144) == 262144;
        }

        public boolean hasPhpNamespace() {
            return (this.bitField0_ & 131072) == 131072;
        }

        public boolean hasPyGenericServices() {
            return (this.bitField0_ & 512) == 512;
        }

        public boolean hasRubyPackage() {
            return (this.bitField0_ & 524288) == 524288;
        }

        public boolean hasSwiftPrefix() {
            return (this.bitField0_ & 32768) == 32768;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasJavaPackage()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getJavaPackage().hashCode();
            }
            if (hasJavaOuterClassname()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + getJavaOuterClassname().hashCode();
            }
            if (hasJavaMultipleFiles()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + w.d(getJavaMultipleFiles());
            }
            if (hasJavaGenerateEqualsAndHash()) {
                iHashCode = (((iHashCode * 37) + 20) * 53) + w.d(getJavaGenerateEqualsAndHash());
            }
            if (hasJavaStringCheckUtf8()) {
                iHashCode = (((iHashCode * 37) + 27) * 53) + w.d(getJavaStringCheckUtf8());
            }
            if (hasOptimizeFor()) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + this.optimizeFor_;
            }
            if (hasGoPackage()) {
                iHashCode = (((iHashCode * 37) + 11) * 53) + getGoPackage().hashCode();
            }
            if (hasCcGenericServices()) {
                iHashCode = (((iHashCode * 37) + 16) * 53) + w.d(getCcGenericServices());
            }
            if (hasJavaGenericServices()) {
                iHashCode = (((iHashCode * 37) + 17) * 53) + w.d(getJavaGenericServices());
            }
            if (hasPyGenericServices()) {
                iHashCode = (((iHashCode * 37) + 18) * 53) + w.d(getPyGenericServices());
            }
            if (hasPhpGenericServices()) {
                iHashCode = (((iHashCode * 37) + 42) * 53) + w.d(getPhpGenericServices());
            }
            if (hasDeprecated()) {
                iHashCode = (((iHashCode * 37) + 23) * 53) + w.d(getDeprecated());
            }
            if (hasCcEnableArenas()) {
                iHashCode = (((iHashCode * 37) + 31) * 53) + w.d(getCcEnableArenas());
            }
            if (hasObjcClassPrefix()) {
                iHashCode = (((iHashCode * 37) + 36) * 53) + getObjcClassPrefix().hashCode();
            }
            if (hasCsharpNamespace()) {
                iHashCode = (((iHashCode * 37) + 37) * 53) + getCsharpNamespace().hashCode();
            }
            if (hasSwiftPrefix()) {
                iHashCode = (((iHashCode * 37) + 39) * 53) + getSwiftPrefix().hashCode();
            }
            if (hasPhpClassPrefix()) {
                iHashCode = (((iHashCode * 37) + 40) * 53) + getPhpClassPrefix().hashCode();
            }
            if (hasPhpNamespace()) {
                iHashCode = (((iHashCode * 37) + 41) * 53) + getPhpNamespace().hashCode();
            }
            if (hasPhpMetadataNamespace()) {
                iHashCode = (((iHashCode * 37) + 44) * 53) + getPhpMetadataNamespace().hashCode();
            }
            if (hasRubyPackage()) {
                iHashCode = (((iHashCode * 37) + 45) * 53) + getRubyPackage().hashCode();
            }
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.B.e(FileOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.javaPackage_);
            }
            if ((this.bitField0_ & 2) == 2) {
                GeneratedMessageV3.writeString(codedOutputStream, 8, this.javaOuterClassname_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.m0(9, this.optimizeFor_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.e0(10, this.javaMultipleFiles_);
            }
            if ((this.bitField0_ & 64) == 64) {
                GeneratedMessageV3.writeString(codedOutputStream, 11, this.goPackage_);
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.e0(16, this.ccGenericServices_);
            }
            if ((this.bitField0_ & 256) == 256) {
                codedOutputStream.e0(17, this.javaGenericServices_);
            }
            if ((this.bitField0_ & 512) == 512) {
                codedOutputStream.e0(18, this.pyGenericServices_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.e0(20, this.javaGenerateEqualsAndHash_);
            }
            if ((this.bitField0_ & 2048) == 2048) {
                codedOutputStream.e0(23, this.deprecated_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.e0(27, this.javaStringCheckUtf8_);
            }
            if ((this.bitField0_ & 4096) == 4096) {
                codedOutputStream.e0(31, this.ccEnableArenas_);
            }
            if ((this.bitField0_ & 8192) == 8192) {
                GeneratedMessageV3.writeString(codedOutputStream, 36, this.objcClassPrefix_);
            }
            if ((this.bitField0_ & 16384) == 16384) {
                GeneratedMessageV3.writeString(codedOutputStream, 37, this.csharpNamespace_);
            }
            if ((this.bitField0_ & 32768) == 32768) {
                GeneratedMessageV3.writeString(codedOutputStream, 39, this.swiftPrefix_);
            }
            if ((this.bitField0_ & 65536) == 65536) {
                GeneratedMessageV3.writeString(codedOutputStream, 40, this.phpClassPrefix_);
            }
            if ((this.bitField0_ & 131072) == 131072) {
                GeneratedMessageV3.writeString(codedOutputStream, 41, this.phpNamespace_);
            }
            if ((this.bitField0_ & 1024) == 1024) {
                codedOutputStream.e0(42, this.phpGenericServices_);
            }
            if ((this.bitField0_ & 262144) == 262144) {
                GeneratedMessageV3.writeString(codedOutputStream, 44, this.phpMetadataNamespace_);
            }
            if ((this.bitField0_ & 524288) == 524288) {
                GeneratedMessageV3.writeString(codedOutputStream, 45, this.rubyPackage_);
            }
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ FileOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(FileOptions fileOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(fileOptions);
        }

        public static FileOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private FileOptions(GeneratedMessageV3.d<FileOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static FileOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FileOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static FileOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public FileOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static FileOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private FileOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.javaPackage_ = "";
            this.javaOuterClassname_ = "";
            this.javaMultipleFiles_ = false;
            this.javaGenerateEqualsAndHash_ = false;
            this.javaStringCheckUtf8_ = false;
            this.optimizeFor_ = 1;
            this.goPackage_ = "";
            this.ccGenericServices_ = false;
            this.javaGenericServices_ = false;
            this.pyGenericServices_ = false;
            this.phpGenericServices_ = false;
            this.deprecated_ = false;
            this.ccEnableArenas_ = false;
            this.objcClassPrefix_ = "";
            this.csharpNamespace_ = "";
            this.swiftPrefix_ = "";
            this.phpClassPrefix_ = "";
            this.phpNamespace_ = "";
            this.phpMetadataNamespace_ = "";
            this.rubyPackage_ = "";
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static FileOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static FileOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static FileOptions parseFrom(InputStream inputStream) throws IOException {
            return (FileOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FileOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (FileOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static FileOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (FileOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static FileOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (FileOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r3v4 */
        private FileOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                char c11 = 0;
                ?? unknownField = 1048576;
                int i12 = 1048576;
                if (z11) {
                    return;
                }
                try {
                    try {
                        try {
                            int I = kVar.I();
                            switch (I) {
                                case 0:
                                    z11 = true;
                                    break;
                                case 10:
                                    ByteString byteStringP = kVar.p();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.javaPackage_ = byteStringP;
                                    break;
                                case 66:
                                    ByteString byteStringP2 = kVar.p();
                                    this.bitField0_ |= 2;
                                    this.javaOuterClassname_ = byteStringP2;
                                    break;
                                case 72:
                                    int iR = kVar.r();
                                    if (OptimizeMode.valueOf(iR) == null) {
                                        bVarJ.z(9, iR);
                                    } else {
                                        this.bitField0_ |= 32;
                                        this.optimizeFor_ = iR;
                                    }
                                    break;
                                case 80:
                                    this.bitField0_ |= 4;
                                    this.javaMultipleFiles_ = kVar.o();
                                    break;
                                case 90:
                                    ByteString byteStringP3 = kVar.p();
                                    this.bitField0_ |= 64;
                                    this.goPackage_ = byteStringP3;
                                    break;
                                case 128:
                                    this.bitField0_ |= 128;
                                    this.ccGenericServices_ = kVar.o();
                                    break;
                                case BR.mapNameVisible /* 136 */:
                                    this.bitField0_ |= 256;
                                    this.javaGenericServices_ = kVar.o();
                                    break;
                                case BR.monthSelectedListener /* 144 */:
                                    this.bitField0_ |= 512;
                                    this.pyGenericServices_ = kVar.o();
                                    break;
                                case BR.playbackViewModel /* 160 */:
                                    this.bitField0_ |= 8;
                                    this.javaGenerateEqualsAndHash_ = kVar.o();
                                    break;
                                case BR.showDivider /* 184 */:
                                    this.bitField0_ |= 2048;
                                    this.deprecated_ = kVar.o();
                                    break;
                                case BR.videoPlayViewModel /* 216 */:
                                    this.bitField0_ |= 16;
                                    this.javaStringCheckUtf8_ = kVar.o();
                                    break;
                                case 248:
                                    this.bitField0_ |= 4096;
                                    this.ccEnableArenas_ = kVar.o();
                                    break;
                                case 290:
                                    ByteString byteStringP4 = kVar.p();
                                    this.bitField0_ |= 8192;
                                    this.objcClassPrefix_ = byteStringP4;
                                    break;
                                case 298:
                                    ByteString byteStringP5 = kVar.p();
                                    this.bitField0_ |= 16384;
                                    this.csharpNamespace_ = byteStringP5;
                                    break;
                                case 314:
                                    ByteString byteStringP6 = kVar.p();
                                    this.bitField0_ |= 32768;
                                    this.swiftPrefix_ = byteStringP6;
                                    break;
                                case 322:
                                    ByteString byteStringP7 = kVar.p();
                                    this.bitField0_ |= 65536;
                                    this.phpClassPrefix_ = byteStringP7;
                                    break;
                                case 330:
                                    ByteString byteStringP8 = kVar.p();
                                    this.bitField0_ |= 131072;
                                    this.phpNamespace_ = byteStringP8;
                                    break;
                                case 336:
                                    this.bitField0_ |= 1024;
                                    this.phpGenericServices_ = kVar.o();
                                    break;
                                case 354:
                                    ByteString byteStringP9 = kVar.p();
                                    this.bitField0_ |= 262144;
                                    this.phpMetadataNamespace_ = byteStringP9;
                                    break;
                                case 362:
                                    ByteString byteStringP10 = kVar.p();
                                    this.bitField0_ |= 524288;
                                    this.rubyPackage_ = byteStringP10;
                                    break;
                                case 7994:
                                    int i13 = (i11 == true ? 1 : 0) & 1048576;
                                    i11 = i11;
                                    if (i13 != 1048576) {
                                        this.uninterpretedOption_ = new ArrayList();
                                        i11 = (i11 == true ? 1 : 0) | 1048576;
                                    }
                                    this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
                                    break;
                                default:
                                    unknownField = parseUnknownField(kVar, bVarJ, sVar, I);
                                    if (unknownField == 0) {
                                        z11 = true;
                                    }
                                    break;
                            }
                        } catch (IOException e11) {
                            throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                        }
                    } catch (InvalidProtocolBufferException e12) {
                        throw e12.setUnfinishedMessage(this);
                    }
                } finally {
                    if (((i11 == true ? 1 : 0) & unknownField) == unknownField) {
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }
    }

    public static final class GeneratedCodeInfo extends GeneratedMessageV3 implements h0 {
        public static final int ANNOTATION_FIELD_NUMBER = 1;
        private static final GeneratedCodeInfo DEFAULT_INSTANCE = new GeneratedCodeInfo();

        @Deprecated
        public static final m0<GeneratedCodeInfo> PARSER = new a();
        private static final long serialVersionUID = 0;
        private List<Annotation> annotation_;
        private byte memoizedIsInitialized;

        public static final class Annotation extends GeneratedMessageV3 implements b {
            public static final int BEGIN_FIELD_NUMBER = 3;
            public static final int END_FIELD_NUMBER = 4;
            public static final int PATH_FIELD_NUMBER = 1;
            public static final int SOURCE_FILE_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private int begin_;
            private int bitField0_;
            private int end_;
            private byte memoizedIsInitialized;
            private int pathMemoizedSerializedSize;
            private List<Integer> path_;
            private volatile Object sourceFile_;
            private static final Annotation DEFAULT_INSTANCE = new Annotation();

            @Deprecated
            public static final m0<Annotation> PARSER = new a();

            static class a extends com.google.protobuf.c<Annotation> {
                a() {
                }

                @Override // com.google.protobuf.m0
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public Annotation k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                    return new Annotation(kVar, sVar, null);
                }
            }

            public static final class b extends GeneratedMessageV3.b<b> implements b {

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f8575e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private List<Integer> f8576f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private Object f8577g;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private int f8578i;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                private int f8579k;

                /* synthetic */ b(a aVar) {
                    this();
                }

                private void d0() {
                    if ((this.f8575e & 1) != 1) {
                        this.f8576f = new ArrayList(this.f8576f);
                        this.f8575e |= 1;
                    }
                }

                private void f0() {
                    boolean z11 = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                protected GeneratedMessageV3.e M() {
                    return DescriptorProtos.f8444b0.e(Annotation.class, b.class);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
                public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.c(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
                public Annotation build() {
                    Annotation annotationB = b();
                    if (annotationB.isInitialized()) {
                        return annotationB;
                    }
                    throw a.AbstractC0172a.D(annotationB);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
                public Annotation b() {
                    Annotation annotation = new Annotation(this, (a) null);
                    int i11 = this.f8575e;
                    if ((i11 & 1) == 1) {
                        this.f8576f = Collections.unmodifiableList(this.f8576f);
                        this.f8575e &= -2;
                    }
                    annotation.path_ = this.f8576f;
                    int i12 = (i11 & 2) != 2 ? 0 : 1;
                    annotation.sourceFile_ = this.f8577g;
                    if ((i11 & 4) == 4) {
                        i12 |= 2;
                    }
                    annotation.begin_ = this.f8578i;
                    if ((i11 & 8) == 8) {
                        i12 |= 4;
                    }
                    annotation.end_ = this.f8579k;
                    annotation.bitField0_ = i12;
                    S();
                    return annotation;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
                public b o() {
                    return (b) super.o();
                }

                @Override // com.google.protobuf.g0, com.google.protobuf.h0
                /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
                public Annotation getDefaultInstanceForType() {
                    return Annotation.getDefaultInstance();
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.Annotation.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$GeneratedCodeInfo$Annotation> r1 = com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.Annotation.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        com.google.protobuf.DescriptorProtos$GeneratedCodeInfo$Annotation r3 = (com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.Annotation) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.h0(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1f
                    L11:
                        r3 = move-exception
                        com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                        com.google.protobuf.DescriptorProtos$GeneratedCodeInfo$Annotation r4 = (com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.Annotation) r4     // Catch: java.lang.Throwable -> Lf
                        java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                        throw r3     // Catch: java.lang.Throwable -> L1d
                    L1d:
                        r3 = move-exception
                        r0 = r4
                    L1f:
                        if (r0 == 0) goto L24
                        r2.h0(r0)
                    L24:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.Annotation.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$GeneratedCodeInfo$Annotation$b");
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
                public Descriptors.b getDescriptorForType() {
                    return DescriptorProtos.f8442a0;
                }

                public b h0(Annotation annotation) {
                    if (annotation == Annotation.getDefaultInstance()) {
                        return this;
                    }
                    if (!annotation.path_.isEmpty()) {
                        if (this.f8576f.isEmpty()) {
                            this.f8576f = annotation.path_;
                            this.f8575e &= -2;
                        } else {
                            d0();
                            this.f8576f.addAll(annotation.path_);
                        }
                        T();
                    }
                    if (annotation.hasSourceFile()) {
                        this.f8575e |= 2;
                        this.f8577g = annotation.sourceFile_;
                        T();
                    }
                    if (annotation.hasBegin()) {
                        k0(annotation.getBegin());
                    }
                    if (annotation.hasEnd()) {
                        l0(annotation.getEnd());
                    }
                    Q(annotation.unknownFields);
                    T();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
                public b x(e0 e0Var) {
                    if (e0Var instanceof Annotation) {
                        return h0((Annotation) e0Var);
                    }
                    super.x(e0Var);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
                public final b Q(b1 b1Var) {
                    return (b) super.Q(b1Var);
                }

                public b k0(int i11) {
                    this.f8575e |= 4;
                    this.f8578i = i11;
                    T();
                    return this;
                }

                public b l0(int i11) {
                    this.f8575e |= 8;
                    this.f8579k = i11;
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
                public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.e0(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
                public final b a0(b1 b1Var) {
                    return (b) super.a0(b1Var);
                }

                /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                    this(cVar);
                }

                private b() {
                    this.f8576f = Collections.emptyList();
                    this.f8577g = "";
                    f0();
                }

                private b(GeneratedMessageV3.c cVar) {
                    super(cVar);
                    this.f8576f = Collections.emptyList();
                    this.f8577g = "";
                    f0();
                }
            }

            /* synthetic */ Annotation(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
                this(kVar, sVar);
            }

            public static Annotation getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.b getDescriptor() {
                return DescriptorProtos.f8442a0;
            }

            public static b newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Annotation parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Annotation) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Annotation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.j(byteBuffer);
            }

            public static m0<Annotation> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Annotation)) {
                    return super.equals(obj);
                }
                Annotation annotation = (Annotation) obj;
                boolean z11 = (getPathList().equals(annotation.getPathList())) && hasSourceFile() == annotation.hasSourceFile();
                if (hasSourceFile()) {
                    z11 = z11 && getSourceFile().equals(annotation.getSourceFile());
                }
                boolean z12 = z11 && hasBegin() == annotation.hasBegin();
                if (hasBegin()) {
                    z12 = z12 && getBegin() == annotation.getBegin();
                }
                boolean z13 = z12 && hasEnd() == annotation.hasEnd();
                if (hasEnd()) {
                    z13 = z13 && getEnd() == annotation.getEnd();
                }
                return z13 && this.unknownFields.equals(annotation.unknownFields);
            }

            public int getBegin() {
                return this.begin_;
            }

            public int getEnd() {
                return this.end_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public m0<Annotation> getParserForType() {
                return PARSER;
            }

            public int getPath(int i11) {
                return this.path_.get(i11).intValue();
            }

            public int getPathCount() {
                return this.path_.size();
            }

            public List<Integer> getPathList() {
                return this.path_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
            public int getSerializedSize() {
                int i11 = this.memoizedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iW = 0;
                for (int i12 = 0; i12 < this.path_.size(); i12++) {
                    iW += CodedOutputStream.w(this.path_.get(i12).intValue());
                }
                int iV = 0 + iW;
                if (!getPathList().isEmpty()) {
                    iV = iV + 1 + CodedOutputStream.w(iW);
                }
                this.pathMemoizedSerializedSize = iW;
                if ((this.bitField0_ & 1) == 1) {
                    iV += GeneratedMessageV3.computeStringSize(2, this.sourceFile_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    iV += CodedOutputStream.v(3, this.begin_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    iV += CodedOutputStream.v(4, this.end_);
                }
                int serializedSize = iV + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            public String getSourceFile() {
                Object obj = this.sourceFile_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.sourceFile_ = stringUtf8;
                }
                return stringUtf8;
            }

            public ByteString getSourceFileBytes() {
                Object obj = this.sourceFile_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.sourceFile_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
            public final b1 getUnknownFields() {
                return this.unknownFields;
            }

            public boolean hasBegin() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasEnd() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasSourceFile() {
                return (this.bitField0_ & 1) == 1;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i11 = this.memoizedHashCode;
                if (i11 != 0) {
                    return i11;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (getPathCount() > 0) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getPathList().hashCode();
                }
                if (hasSourceFile()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getSourceFile().hashCode();
                }
                if (hasBegin()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + getBegin();
                }
                if (hasEnd()) {
                    iHashCode = (((iHashCode * 37) + 4) * 53) + getEnd();
                }
                int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
                return DescriptorProtos.f8444b0.e(Annotation.class, b.class);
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
                getSerializedSize();
                if (getPathList().size() > 0) {
                    codedOutputStream.N0(10);
                    codedOutputStream.N0(this.pathMemoizedSerializedSize);
                }
                for (int i11 = 0; i11 < this.path_.size(); i11++) {
                    codedOutputStream.x0(this.path_.get(i11).intValue());
                }
                if ((this.bitField0_ & 1) == 1) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.sourceFile_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.w0(3, this.begin_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    codedOutputStream.w0(4, this.end_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            /* synthetic */ Annotation(GeneratedMessageV3.b bVar, a aVar) {
                this(bVar);
            }

            public static b newBuilder(Annotation annotation) {
                return DEFAULT_INSTANCE.toBuilder().h0(annotation);
            }

            public static Annotation parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.m(byteBuffer, sVar);
            }

            private Annotation(GeneratedMessageV3.b<?> bVar) {
                super(bVar);
                this.pathMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Annotation parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (Annotation) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
            }

            public static Annotation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.c(byteString);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
            public Annotation getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b toBuilder() {
                a aVar = null;
                return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).h0(this);
            }

            public static Annotation parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.b(byteString, sVar);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b newBuilderForType() {
                return newBuilder();
            }

            public static Annotation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.a(bArr);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public b newBuilderForType(GeneratedMessageV3.c cVar) {
                return new b(cVar, null);
            }

            private Annotation() {
                this.pathMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = (byte) -1;
                this.path_ = Collections.emptyList();
                this.sourceFile_ = "";
                this.begin_ = 0;
                this.end_ = 0;
            }

            public static Annotation parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.n(bArr, sVar);
            }

            public static Annotation parseFrom(InputStream inputStream) throws IOException {
                return (Annotation) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Annotation parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (Annotation) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
            }

            public static Annotation parseFrom(com.google.protobuf.k kVar) throws IOException {
                return (Annotation) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
            }

            private Annotation(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                this();
                sVar.getClass();
                b1.b bVarJ = b1.j();
                boolean z11 = false;
                boolean z12 = false;
                while (true) {
                    if (z11) {
                        break;
                    }
                    try {
                        try {
                            int I = kVar.I();
                            if (I != 0) {
                                if (I == 8) {
                                    if (!(z12 & true)) {
                                        this.path_ = new ArrayList();
                                        z12 |= true;
                                    }
                                    this.path_.add(Integer.valueOf(kVar.w()));
                                } else if (I == 10) {
                                    int iN = kVar.n(kVar.A());
                                    if (!(z12 & true) && kVar.d() > 0) {
                                        this.path_ = new ArrayList();
                                        z12 |= true;
                                    }
                                    while (kVar.d() > 0) {
                                        this.path_.add(Integer.valueOf(kVar.w()));
                                    }
                                    kVar.m(iN);
                                } else if (I == 18) {
                                    ByteString byteStringP = kVar.p();
                                    this.bitField0_ |= 1;
                                    this.sourceFile_ = byteStringP;
                                } else if (I == 24) {
                                    this.bitField0_ |= 2;
                                    this.begin_ = kVar.w();
                                } else if (I != 32) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    this.bitField0_ |= 4;
                                    this.end_ = kVar.w();
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        } catch (IOException e12) {
                            throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                        }
                    } finally {
                        if (z12 & true) {
                            this.path_ = Collections.unmodifiableList(this.path_);
                        }
                        this.unknownFields = bVarJ.build();
                        makeExtensionsImmutable();
                    }
                }
            }

            public static Annotation parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
                return (Annotation) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
            }
        }

        static class a extends com.google.protobuf.c<GeneratedCodeInfo> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public GeneratedCodeInfo k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new GeneratedCodeInfo(kVar, sVar, null);
            }
        }

        public interface b extends h0 {
        }

        public static final class c extends GeneratedMessageV3.b<c> implements h0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8580e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private List<Annotation> f8581f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private q0<Annotation, Annotation.b, b> f8582g;

            /* synthetic */ c(a aVar) {
                this();
            }

            private void d0() {
                if ((this.f8580e & 1) != 1) {
                    this.f8581f = new ArrayList(this.f8581f);
                    this.f8580e |= 1;
                }
            }

            private q0<Annotation, Annotation.b, b> e0() {
                if (this.f8582g == null) {
                    this.f8582g = new q0<>(this.f8581f, (this.f8580e & 1) == 1, K(), P());
                    this.f8581f = null;
                }
                return this.f8582g;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    e0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.Z.e(GeneratedCodeInfo.class, c.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public c c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (c) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public GeneratedCodeInfo build() {
                GeneratedCodeInfo generatedCodeInfoB = b();
                if (generatedCodeInfoB.isInitialized()) {
                    return generatedCodeInfoB;
                }
                throw a.AbstractC0172a.D(generatedCodeInfoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public GeneratedCodeInfo b() {
                GeneratedCodeInfo generatedCodeInfo = new GeneratedCodeInfo(this, (a) null);
                int i11 = this.f8580e;
                q0<Annotation, Annotation.b, b> q0Var = this.f8582g;
                if (q0Var == null) {
                    if ((i11 & 1) == 1) {
                        this.f8581f = Collections.unmodifiableList(this.f8581f);
                        this.f8580e &= -2;
                    }
                    generatedCodeInfo.annotation_ = this.f8581f;
                } else {
                    generatedCodeInfo.annotation_ = q0Var.d();
                }
                S();
                return generatedCodeInfo;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public c o() {
                return (c) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
            public GeneratedCodeInfo getDefaultInstanceForType() {
                return GeneratedCodeInfo.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.Y;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.c w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$GeneratedCodeInfo> r1 = com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$GeneratedCodeInfo r3 = (com.google.protobuf.DescriptorProtos.GeneratedCodeInfo) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.i0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$GeneratedCodeInfo r4 = (com.google.protobuf.DescriptorProtos.GeneratedCodeInfo) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.i0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.c.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$GeneratedCodeInfo$c");
            }

            public c i0(GeneratedCodeInfo generatedCodeInfo) {
                if (generatedCodeInfo == GeneratedCodeInfo.getDefaultInstance()) {
                    return this;
                }
                if (this.f8582g == null) {
                    if (!generatedCodeInfo.annotation_.isEmpty()) {
                        if (this.f8581f.isEmpty()) {
                            this.f8581f = generatedCodeInfo.annotation_;
                            this.f8580e &= -2;
                        } else {
                            d0();
                            this.f8581f.addAll(generatedCodeInfo.annotation_);
                        }
                        T();
                    }
                } else if (!generatedCodeInfo.annotation_.isEmpty()) {
                    if (this.f8582g.i()) {
                        this.f8582g.e();
                        this.f8582g = null;
                        this.f8581f = generatedCodeInfo.annotation_;
                        this.f8580e &= -2;
                        this.f8582g = GeneratedMessageV3.alwaysUseFieldBuilders ? e0() : null;
                    } else {
                        this.f8582g.b(generatedCodeInfo.annotation_);
                    }
                }
                Q(generatedCodeInfo.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public c x(e0 e0Var) {
                if (e0Var instanceof GeneratedCodeInfo) {
                    return i0((GeneratedCodeInfo) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
            public final c Q(b1 b1Var) {
                return (c) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public c e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (c) super.e0(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public final c a0(b1 b1Var) {
                return (c) super.a0(b1Var);
            }

            /* synthetic */ c(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private c() {
                this.f8581f = Collections.emptyList();
                g0();
            }

            private c(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8581f = Collections.emptyList();
                g0();
            }
        }

        /* synthetic */ GeneratedCodeInfo(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static GeneratedCodeInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.Y;
        }

        public static c newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GeneratedCodeInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GeneratedCodeInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GeneratedCodeInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<GeneratedCodeInfo> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GeneratedCodeInfo)) {
                return super.equals(obj);
            }
            GeneratedCodeInfo generatedCodeInfo = (GeneratedCodeInfo) obj;
            return (getAnnotationList().equals(generatedCodeInfo.getAnnotationList())) && this.unknownFields.equals(generatedCodeInfo.unknownFields);
        }

        public Annotation getAnnotation(int i11) {
            return this.annotation_.get(i11);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public b getAnnotationOrBuilder(int i11) {
            return this.annotation_.get(i11);
        }

        public List<? extends b> getAnnotationOrBuilderList() {
            return this.annotation_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<GeneratedCodeInfo> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = 0;
            for (int i12 = 0; i12 < this.annotation_.size(); i12++) {
                iE += CodedOutputStream.E(1, this.annotation_.get(i12));
            }
            int serializedSize = iE + this.unknownFields.getSerializedSize();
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
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getAnnotationCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getAnnotationList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.Z.e(GeneratedCodeInfo.class, c.class);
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
            for (int i11 = 0; i11 < this.annotation_.size(); i11++) {
                codedOutputStream.A0(1, this.annotation_.get(i11));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ GeneratedCodeInfo(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static c newBuilder(GeneratedCodeInfo generatedCodeInfo) {
            return DEFAULT_INSTANCE.toBuilder().i0(generatedCodeInfo);
        }

        public static GeneratedCodeInfo parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private GeneratedCodeInfo(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GeneratedCodeInfo parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (GeneratedCodeInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static GeneratedCodeInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public GeneratedCodeInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public c toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new c(aVar) : new c(aVar).i0(this);
        }

        public static GeneratedCodeInfo parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public c newBuilderForType() {
            return newBuilder();
        }

        private GeneratedCodeInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.annotation_ = Collections.emptyList();
        }

        public static GeneratedCodeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public c newBuilderForType(GeneratedMessageV3.c cVar) {
            return new c(cVar, null);
        }

        public static GeneratedCodeInfo parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static GeneratedCodeInfo parseFrom(InputStream inputStream) throws IOException {
            return (GeneratedCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private GeneratedCodeInfo(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                if (z11) {
                    break;
                }
                try {
                    try {
                        int I = kVar.I();
                        if (I != 0) {
                            if (I != 10) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if (!(z12 & true)) {
                                    this.annotation_ = new ArrayList();
                                    z12 |= true;
                                }
                                this.annotation_.add((Annotation) kVar.y(Annotation.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if (z12 & true) {
                        this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static GeneratedCodeInfo parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (GeneratedCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static GeneratedCodeInfo parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (GeneratedCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static GeneratedCodeInfo parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (GeneratedCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class MessageOptions extends GeneratedMessageV3.ExtendableMessage<MessageOptions> implements l {
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int MAP_ENTRY_FIELD_NUMBER = 7;
        public static final int MESSAGE_SET_WIRE_FORMAT_FIELD_NUMBER = 1;
        public static final int NO_STANDARD_DESCRIPTOR_ACCESSOR_FIELD_NUMBER = 2;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private boolean deprecated_;
        private boolean mapEntry_;
        private byte memoizedIsInitialized;
        private boolean messageSetWireFormat_;
        private boolean noStandardDescriptorAccessor_;
        private List<UninterpretedOption> uninterpretedOption_;
        private static final MessageOptions DEFAULT_INSTANCE = new MessageOptions();

        @Deprecated
        public static final m0<MessageOptions> PARSER = new a();

        static class a extends com.google.protobuf.c<MessageOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public MessageOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new MessageOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<MessageOptions, b> implements l {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8583f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private boolean f8584g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f8585i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f8586k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private boolean f8587o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private List<UninterpretedOption> f8588p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private q0<UninterpretedOption, UninterpretedOption.b, t> f8589q;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8583f & 16) != 16) {
                    this.f8588p = new ArrayList(this.f8588p);
                    this.f8583f |= 16;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.f8589q == null) {
                    this.f8589q = new q0<>(this.f8588p, (this.f8583f & 16) == 16, K(), P());
                    this.f8588p = null;
                }
                return this.f8589q;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.D.e(MessageOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.C;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public MessageOptions build() {
                MessageOptions messageOptionsB = b();
                if (messageOptionsB.isInitialized()) {
                    return messageOptionsB;
                }
                throw a.AbstractC0172a.D(messageOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public MessageOptions b() {
                MessageOptions messageOptions = new MessageOptions(this, (a) null);
                int i11 = this.f8583f;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                messageOptions.messageSetWireFormat_ = this.f8584g;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                messageOptions.noStandardDescriptorAccessor_ = this.f8585i;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                messageOptions.deprecated_ = this.f8586k;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                messageOptions.mapEntry_ = this.f8587o;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.f8589q;
                if (q0Var == null) {
                    if ((this.f8583f & 16) == 16) {
                        this.f8588p = Collections.unmodifiableList(this.f8588p);
                        this.f8583f &= -17;
                    }
                    messageOptions.uninterpretedOption_ = this.f8588p;
                } else {
                    messageOptions.uninterpretedOption_ = q0Var.d();
                }
                messageOptions.bitField0_ = i12;
                S();
                return messageOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public MessageOptions getDefaultInstanceForType() {
                return MessageOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.MessageOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$MessageOptions> r1 = com.google.protobuf.DescriptorProtos.MessageOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$MessageOptions r3 = (com.google.protobuf.DescriptorProtos.MessageOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$MessageOptions r4 = (com.google.protobuf.DescriptorProtos.MessageOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.MessageOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$MessageOptions$b");
            }

            public b p0(MessageOptions messageOptions) {
                if (messageOptions == MessageOptions.getDefaultInstance()) {
                    return this;
                }
                if (messageOptions.hasMessageSetWireFormat()) {
                    v0(messageOptions.getMessageSetWireFormat());
                }
                if (messageOptions.hasNoStandardDescriptorAccessor()) {
                    w0(messageOptions.getNoStandardDescriptorAccessor());
                }
                if (messageOptions.hasDeprecated()) {
                    s0(messageOptions.getDeprecated());
                }
                if (messageOptions.hasMapEntry()) {
                    u0(messageOptions.getMapEntry());
                }
                if (this.f8589q == null) {
                    if (!messageOptions.uninterpretedOption_.isEmpty()) {
                        if (this.f8588p.isEmpty()) {
                            this.f8588p = messageOptions.uninterpretedOption_;
                            this.f8583f &= -17;
                        } else {
                            k0();
                            this.f8588p.addAll(messageOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!messageOptions.uninterpretedOption_.isEmpty()) {
                    if (this.f8589q.i()) {
                        this.f8589q.e();
                        this.f8589q = null;
                        this.f8588p = messageOptions.uninterpretedOption_;
                        this.f8583f &= -17;
                        this.f8589q = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8589q.b(messageOptions.uninterpretedOption_);
                    }
                }
                d0(messageOptions);
                Q(messageOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof MessageOptions) {
                    return p0((MessageOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b s0(boolean z11) {
                this.f8583f |= 4;
                this.f8586k = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b u0(boolean z11) {
                this.f8583f |= 8;
                this.f8587o = z11;
                T();
                return this;
            }

            public b v0(boolean z11) {
                this.f8583f |= 1;
                this.f8584g = z11;
                T();
                return this;
            }

            public b w0(boolean z11) {
                this.f8583f |= 2;
                this.f8585i = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8588p = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8588p = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ MessageOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static MessageOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.C;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static MessageOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MessageOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MessageOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<MessageOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MessageOptions)) {
                return super.equals(obj);
            }
            MessageOptions messageOptions = (MessageOptions) obj;
            boolean z11 = hasMessageSetWireFormat() == messageOptions.hasMessageSetWireFormat();
            if (hasMessageSetWireFormat()) {
                z11 = z11 && getMessageSetWireFormat() == messageOptions.getMessageSetWireFormat();
            }
            boolean z12 = z11 && hasNoStandardDescriptorAccessor() == messageOptions.hasNoStandardDescriptorAccessor();
            if (hasNoStandardDescriptorAccessor()) {
                z12 = z12 && getNoStandardDescriptorAccessor() == messageOptions.getNoStandardDescriptorAccessor();
            }
            boolean z13 = z12 && hasDeprecated() == messageOptions.hasDeprecated();
            if (hasDeprecated()) {
                z13 = z13 && getDeprecated() == messageOptions.getDeprecated();
            }
            boolean z14 = z13 && hasMapEntry() == messageOptions.hasMapEntry();
            if (hasMapEntry()) {
                z14 = z14 && getMapEntry() == messageOptions.getMapEntry();
            }
            return ((z14 && getUninterpretedOptionList().equals(messageOptions.getUninterpretedOptionList())) && this.unknownFields.equals(messageOptions.unknownFields)) && getExtensionFields().equals(messageOptions.getExtensionFields());
        }

        public boolean getDeprecated() {
            return this.deprecated_;
        }

        public boolean getMapEntry() {
            return this.mapEntry_;
        }

        public boolean getMessageSetWireFormat() {
            return this.messageSetWireFormat_;
        }

        public boolean getNoStandardDescriptorAccessor() {
            return this.noStandardDescriptorAccessor_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<MessageOptions> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = (this.bitField0_ & 1) == 1 ? CodedOutputStream.e(1, this.messageSetWireFormat_) + 0 : 0;
            if ((this.bitField0_ & 2) == 2) {
                iE += CodedOutputStream.e(2, this.noStandardDescriptorAccessor_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iE += CodedOutputStream.e(3, this.deprecated_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iE += CodedOutputStream.e(7, this.mapEntry_);
            }
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iE += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iE + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasDeprecated() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasMapEntry() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasMessageSetWireFormat() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasNoStandardDescriptorAccessor() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasMessageSetWireFormat()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + w.d(getMessageSetWireFormat());
            }
            if (hasNoStandardDescriptorAccessor()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + w.d(getNoStandardDescriptorAccessor());
            }
            if (hasDeprecated()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + w.d(getDeprecated());
            }
            if (hasMapEntry()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + w.d(getMapEntry());
            }
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.D.e(MessageOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.e0(1, this.messageSetWireFormat_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.e0(2, this.noStandardDescriptorAccessor_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.e0(3, this.deprecated_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.e0(7, this.mapEntry_);
            }
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ MessageOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(MessageOptions messageOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(messageOptions);
        }

        public static MessageOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private MessageOptions(GeneratedMessageV3.d<MessageOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static MessageOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (MessageOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static MessageOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public MessageOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static MessageOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private MessageOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.messageSetWireFormat_ = false;
            this.noStandardDescriptorAccessor_ = false;
            this.deprecated_ = false;
            this.mapEntry_ = false;
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static MessageOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static MessageOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static MessageOptions parseFrom(InputStream inputStream) throws IOException {
            return (MessageOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MessageOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (MessageOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static MessageOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (MessageOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        private MessageOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                            if (I == 8) {
                                this.bitField0_ |= 1;
                                this.messageSetWireFormat_ = kVar.o();
                            } else if (I == 16) {
                                this.bitField0_ |= 2;
                                this.noStandardDescriptorAccessor_ = kVar.o();
                            } else if (I == 24) {
                                this.bitField0_ |= 4;
                                this.deprecated_ = kVar.o();
                            } else if (I == 56) {
                                this.bitField0_ |= 8;
                                this.mapEntry_ = kVar.o();
                            } else if (I != 7994) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if ((i11 & 16) != 16) {
                                    this.uninterpretedOption_ = new ArrayList();
                                    i11 |= 16;
                                }
                                this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if ((i11 & 16) == 16) {
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static MessageOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (MessageOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class MethodDescriptorProto extends GeneratedMessageV3 implements m {
        public static final int CLIENT_STREAMING_FIELD_NUMBER = 5;
        public static final int INPUT_TYPE_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 4;
        public static final int OUTPUT_TYPE_FIELD_NUMBER = 3;
        public static final int SERVER_STREAMING_FIELD_NUMBER = 6;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private boolean clientStreaming_;
        private volatile Object inputType_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private MethodOptions options_;
        private volatile Object outputType_;
        private boolean serverStreaming_;
        private static final MethodDescriptorProto DEFAULT_INSTANCE = new MethodDescriptorProto();

        @Deprecated
        public static final m0<MethodDescriptorProto> PARSER = new a();

        static class a extends com.google.protobuf.c<MethodDescriptorProto> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public MethodDescriptorProto k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new MethodDescriptorProto(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements m {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8590e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f8591f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Object f8592g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private Object f8593i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private MethodOptions f8594k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private r0<MethodOptions, MethodOptions.b, n> f8595o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private boolean f8596p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private boolean f8597q;

            /* synthetic */ b(a aVar) {
                this();
            }

            private r0<MethodOptions, MethodOptions.b, n> f0() {
                if (this.f8595o == null) {
                    this.f8595o = new r0<>(e0(), K(), P());
                    this.f8594k = null;
                }
                return this.f8595o;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8469z.e(MethodDescriptorProto.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public MethodDescriptorProto build() {
                MethodDescriptorProto methodDescriptorProtoB = b();
                if (methodDescriptorProtoB.isInitialized()) {
                    return methodDescriptorProtoB;
                }
                throw a.AbstractC0172a.D(methodDescriptorProtoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public MethodDescriptorProto b() {
                MethodDescriptorProto methodDescriptorProto = new MethodDescriptorProto(this, (a) null);
                int i11 = this.f8590e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                methodDescriptorProto.name_ = this.f8591f;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                methodDescriptorProto.inputType_ = this.f8592g;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                methodDescriptorProto.outputType_ = this.f8593i;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                r0<MethodOptions, MethodOptions.b, n> r0Var = this.f8595o;
                if (r0Var == null) {
                    methodDescriptorProto.options_ = this.f8594k;
                } else {
                    methodDescriptorProto.options_ = (MethodOptions) r0Var.b();
                }
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                methodDescriptorProto.clientStreaming_ = this.f8596p;
                if ((i11 & 32) == 32) {
                    i12 |= 32;
                }
                methodDescriptorProto.serverStreaming_ = this.f8597q;
                methodDescriptorProto.bitField0_ = i12;
                S();
                return methodDescriptorProto;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public MethodDescriptorProto getDefaultInstanceForType() {
                return MethodDescriptorProto.getDefaultInstance();
            }

            public MethodOptions e0() {
                r0<MethodOptions, MethodOptions.b, n> r0Var = this.f8595o;
                if (r0Var != null) {
                    return (MethodOptions) r0Var.d();
                }
                MethodOptions methodOptions = this.f8594k;
                return methodOptions == null ? MethodOptions.getDefaultInstance() : methodOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8468y;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.MethodDescriptorProto.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$MethodDescriptorProto> r1 = com.google.protobuf.DescriptorProtos.MethodDescriptorProto.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$MethodDescriptorProto r3 = (com.google.protobuf.DescriptorProtos.MethodDescriptorProto) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.i0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$MethodDescriptorProto r4 = (com.google.protobuf.DescriptorProtos.MethodDescriptorProto) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.i0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.MethodDescriptorProto.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$MethodDescriptorProto$b");
            }

            public b i0(MethodDescriptorProto methodDescriptorProto) {
                if (methodDescriptorProto == MethodDescriptorProto.getDefaultInstance()) {
                    return this;
                }
                if (methodDescriptorProto.hasName()) {
                    this.f8590e |= 1;
                    this.f8591f = methodDescriptorProto.name_;
                    T();
                }
                if (methodDescriptorProto.hasInputType()) {
                    this.f8590e |= 2;
                    this.f8592g = methodDescriptorProto.inputType_;
                    T();
                }
                if (methodDescriptorProto.hasOutputType()) {
                    this.f8590e |= 4;
                    this.f8593i = methodDescriptorProto.outputType_;
                    T();
                }
                if (methodDescriptorProto.hasOptions()) {
                    k0(methodDescriptorProto.getOptions());
                }
                if (methodDescriptorProto.hasClientStreaming()) {
                    m0(methodDescriptorProto.getClientStreaming());
                }
                if (methodDescriptorProto.hasServerStreaming()) {
                    o0(methodDescriptorProto.getServerStreaming());
                }
                Q(methodDescriptorProto.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof MethodDescriptorProto) {
                    return i0((MethodDescriptorProto) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b k0(MethodOptions methodOptions) {
                MethodOptions methodOptions2;
                r0<MethodOptions, MethodOptions.b, n> r0Var = this.f8595o;
                if (r0Var == null) {
                    if ((this.f8590e & 8) != 8 || (methodOptions2 = this.f8594k) == null || methodOptions2 == MethodOptions.getDefaultInstance()) {
                        this.f8594k = methodOptions;
                    } else {
                        this.f8594k = MethodOptions.newBuilder(this.f8594k).p0(methodOptions).b();
                    }
                    T();
                } else {
                    r0Var.e(methodOptions);
                }
                this.f8590e |= 8;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b m0(boolean z11) {
                this.f8590e |= 16;
                this.f8596p = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b o0(boolean z11) {
                this.f8590e |= 32;
                this.f8597q = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8591f = "";
                this.f8592g = "";
                this.f8593i = "";
                this.f8594k = null;
                g0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8591f = "";
                this.f8592g = "";
                this.f8593i = "";
                this.f8594k = null;
                g0();
            }
        }

        /* synthetic */ MethodDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static MethodDescriptorProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8468y;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static MethodDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MethodDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MethodDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<MethodDescriptorProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MethodDescriptorProto)) {
                return super.equals(obj);
            }
            MethodDescriptorProto methodDescriptorProto = (MethodDescriptorProto) obj;
            boolean z11 = hasName() == methodDescriptorProto.hasName();
            if (hasName()) {
                z11 = z11 && getName().equals(methodDescriptorProto.getName());
            }
            boolean z12 = z11 && hasInputType() == methodDescriptorProto.hasInputType();
            if (hasInputType()) {
                z12 = z12 && getInputType().equals(methodDescriptorProto.getInputType());
            }
            boolean z13 = z12 && hasOutputType() == methodDescriptorProto.hasOutputType();
            if (hasOutputType()) {
                z13 = z13 && getOutputType().equals(methodDescriptorProto.getOutputType());
            }
            boolean z14 = z13 && hasOptions() == methodDescriptorProto.hasOptions();
            if (hasOptions()) {
                z14 = z14 && getOptions().equals(methodDescriptorProto.getOptions());
            }
            boolean z15 = z14 && hasClientStreaming() == methodDescriptorProto.hasClientStreaming();
            if (hasClientStreaming()) {
                z15 = z15 && getClientStreaming() == methodDescriptorProto.getClientStreaming();
            }
            boolean z16 = z15 && hasServerStreaming() == methodDescriptorProto.hasServerStreaming();
            if (hasServerStreaming()) {
                z16 = z16 && getServerStreaming() == methodDescriptorProto.getServerStreaming();
            }
            return z16 && this.unknownFields.equals(methodDescriptorProto.unknownFields);
        }

        public boolean getClientStreaming() {
            return this.clientStreaming_;
        }

        public String getInputType() {
            Object obj = this.inputType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.inputType_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getInputTypeBytes() {
            Object obj = this.inputType_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.inputType_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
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

        public MethodOptions getOptions() {
            MethodOptions methodOptions = this.options_;
            return methodOptions == null ? MethodOptions.getDefaultInstance() : methodOptions;
        }

        public n getOptionsOrBuilder() {
            MethodOptions methodOptions = this.options_;
            return methodOptions == null ? MethodOptions.getDefaultInstance() : methodOptions;
        }

        public String getOutputType() {
            Object obj = this.outputType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.outputType_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getOutputTypeBytes() {
            Object obj = this.outputType_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.outputType_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<MethodDescriptorProto> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? 0 + GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.inputType_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.outputType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iComputeStringSize += CodedOutputStream.E(4, getOptions());
            }
            if ((this.bitField0_ & 16) == 16) {
                iComputeStringSize += CodedOutputStream.e(5, this.clientStreaming_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iComputeStringSize += CodedOutputStream.e(6, this.serverStreaming_);
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean getServerStreaming() {
            return this.serverStreaming_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasClientStreaming() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasInputType() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasOutputType() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasServerStreaming() {
            return (this.bitField0_ & 32) == 32;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasName()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (hasInputType()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getInputType().hashCode();
            }
            if (hasOutputType()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getOutputType().hashCode();
            }
            if (hasOptions()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getOptions().hashCode();
            }
            if (hasClientStreaming()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + w.d(getClientStreaming());
            }
            if (hasServerStreaming()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + w.d(getServerStreaming());
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8469z.e(MethodDescriptorProto.class, b.class);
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
            if (!hasOptions() || getOptions().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            if ((this.bitField0_ & 2) == 2) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.inputType_);
            }
            if ((this.bitField0_ & 4) == 4) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.outputType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.A0(4, getOptions());
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.e0(5, this.clientStreaming_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.e0(6, this.serverStreaming_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ MethodDescriptorProto(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(MethodDescriptorProto methodDescriptorProto) {
            return DEFAULT_INSTANCE.toBuilder().i0(methodDescriptorProto);
        }

        public static MethodDescriptorProto parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private MethodDescriptorProto(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static MethodDescriptorProto parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (MethodDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static MethodDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public MethodDescriptorProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
        }

        public static MethodDescriptorProto parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private MethodDescriptorProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.inputType_ = "";
            this.outputType_ = "";
            this.clientStreaming_ = false;
            this.serverStreaming_ = false;
        }

        public static MethodDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static MethodDescriptorProto parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static MethodDescriptorProto parseFrom(InputStream inputStream) throws IOException {
            return (MethodDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MethodDescriptorProto parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (MethodDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static MethodDescriptorProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (MethodDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        private MethodDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        try {
                            int I = kVar.I();
                            if (I != 0) {
                                if (I == 10) {
                                    ByteString byteStringP = kVar.p();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.name_ = byteStringP;
                                } else if (I == 18) {
                                    ByteString byteStringP2 = kVar.p();
                                    this.bitField0_ |= 2;
                                    this.inputType_ = byteStringP2;
                                } else if (I == 26) {
                                    ByteString byteStringP3 = kVar.p();
                                    this.bitField0_ |= 4;
                                    this.outputType_ = byteStringP3;
                                } else if (I == 34) {
                                    MethodOptions.b builder = (this.bitField0_ & 8) == 8 ? this.options_.toBuilder() : null;
                                    MethodOptions methodOptions = (MethodOptions) kVar.y(MethodOptions.PARSER, sVar);
                                    this.options_ = methodOptions;
                                    if (builder != null) {
                                        builder.p0(methodOptions);
                                        this.options_ = builder.b();
                                    }
                                    this.bitField0_ |= 8;
                                } else if (I == 40) {
                                    this.bitField0_ |= 16;
                                    this.clientStreaming_ = kVar.o();
                                } else if (I != 48) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    this.bitField0_ |= 32;
                                    this.serverStreaming_ = kVar.o();
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static MethodDescriptorProto parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (MethodDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class MethodOptions extends GeneratedMessageV3.ExtendableMessage<MethodOptions> implements n {
        public static final int DEPRECATED_FIELD_NUMBER = 33;
        public static final int IDEMPOTENCY_LEVEL_FIELD_NUMBER = 34;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private boolean deprecated_;
        private int idempotencyLevel_;
        private byte memoizedIsInitialized;
        private List<UninterpretedOption> uninterpretedOption_;
        private static final MethodOptions DEFAULT_INSTANCE = new MethodOptions();

        @Deprecated
        public static final m0<MethodOptions> PARSER = new a();

        public enum IdempotencyLevel implements o0 {
            IDEMPOTENCY_UNKNOWN(0),
            NO_SIDE_EFFECTS(1),
            IDEMPOTENT(2);

            public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
            public static final int IDEMPOTENT_VALUE = 2;
            public static final int NO_SIDE_EFFECTS_VALUE = 1;
            private final int value;
            private static final w.b<IdempotencyLevel> internalValueMap = new a();
            private static final IdempotencyLevel[] VALUES = values();

            static class a implements w.b<IdempotencyLevel> {
                a() {
                }
            }

            IdempotencyLevel(int i11) {
                this.value = i11;
            }

            public static IdempotencyLevel forNumber(int i11) {
                if (i11 == 0) {
                    return IDEMPOTENCY_UNKNOWN;
                }
                if (i11 == 1) {
                    return NO_SIDE_EFFECTS;
                }
                if (i11 != 2) {
                    return null;
                }
                return IDEMPOTENT;
            }

            public static final Descriptors.c getDescriptor() {
                return MethodOptions.getDescriptor().k().get(0);
            }

            public static w.b<IdempotencyLevel> internalGetValueMap() {
                return internalValueMap;
            }

            public final Descriptors.c getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.w.a
            public final int getNumber() {
                return this.value;
            }

            public final Descriptors.d getValueDescriptor() {
                return getDescriptor().i().get(ordinal());
            }

            @Deprecated
            public static IdempotencyLevel valueOf(int i11) {
                return forNumber(i11);
            }

            public static IdempotencyLevel valueOf(Descriptors.d dVar) {
                if (dVar.g() == getDescriptor()) {
                    return VALUES[dVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        static class a extends com.google.protobuf.c<MethodOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public MethodOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new MethodOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<MethodOptions, b> implements n {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8598f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private boolean f8599g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f8600i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private List<UninterpretedOption> f8601k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private q0<UninterpretedOption, UninterpretedOption.b, t> f8602o;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8598f & 4) != 4) {
                    this.f8601k = new ArrayList(this.f8601k);
                    this.f8598f |= 4;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.f8602o == null) {
                    this.f8602o = new q0<>(this.f8601k, (this.f8598f & 4) == 4, K(), P());
                    this.f8601k = null;
                }
                return this.f8602o;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.P.e(MethodOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.O;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public MethodOptions build() {
                MethodOptions methodOptionsB = b();
                if (methodOptionsB.isInitialized()) {
                    return methodOptionsB;
                }
                throw a.AbstractC0172a.D(methodOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public MethodOptions b() {
                MethodOptions methodOptions = new MethodOptions(this, (a) null);
                int i11 = this.f8598f;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                methodOptions.deprecated_ = this.f8599g;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                methodOptions.idempotencyLevel_ = this.f8600i;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.f8602o;
                if (q0Var == null) {
                    if ((this.f8598f & 4) == 4) {
                        this.f8601k = Collections.unmodifiableList(this.f8601k);
                        this.f8598f &= -5;
                    }
                    methodOptions.uninterpretedOption_ = this.f8601k;
                } else {
                    methodOptions.uninterpretedOption_ = q0Var.d();
                }
                methodOptions.bitField0_ = i12;
                S();
                return methodOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public MethodOptions getDefaultInstanceForType() {
                return MethodOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.MethodOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$MethodOptions> r1 = com.google.protobuf.DescriptorProtos.MethodOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$MethodOptions r3 = (com.google.protobuf.DescriptorProtos.MethodOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$MethodOptions r4 = (com.google.protobuf.DescriptorProtos.MethodOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.MethodOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$MethodOptions$b");
            }

            public b p0(MethodOptions methodOptions) {
                if (methodOptions == MethodOptions.getDefaultInstance()) {
                    return this;
                }
                if (methodOptions.hasDeprecated()) {
                    s0(methodOptions.getDeprecated());
                }
                if (methodOptions.hasIdempotencyLevel()) {
                    u0(methodOptions.getIdempotencyLevel());
                }
                if (this.f8602o == null) {
                    if (!methodOptions.uninterpretedOption_.isEmpty()) {
                        if (this.f8601k.isEmpty()) {
                            this.f8601k = methodOptions.uninterpretedOption_;
                            this.f8598f &= -5;
                        } else {
                            k0();
                            this.f8601k.addAll(methodOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!methodOptions.uninterpretedOption_.isEmpty()) {
                    if (this.f8602o.i()) {
                        this.f8602o.e();
                        this.f8602o = null;
                        this.f8601k = methodOptions.uninterpretedOption_;
                        this.f8598f &= -5;
                        this.f8602o = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8602o.b(methodOptions.uninterpretedOption_);
                    }
                }
                d0(methodOptions);
                Q(methodOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof MethodOptions) {
                    return p0((MethodOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b s0(boolean z11) {
                this.f8598f |= 1;
                this.f8599g = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b u0(IdempotencyLevel idempotencyLevel) {
                idempotencyLevel.getClass();
                this.f8598f |= 2;
                this.f8600i = idempotencyLevel.getNumber();
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8600i = 0;
                this.f8601k = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8600i = 0;
                this.f8601k = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ MethodOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static MethodOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.O;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static MethodOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MethodOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MethodOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<MethodOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MethodOptions)) {
                return super.equals(obj);
            }
            MethodOptions methodOptions = (MethodOptions) obj;
            boolean z11 = hasDeprecated() == methodOptions.hasDeprecated();
            if (hasDeprecated()) {
                z11 = z11 && getDeprecated() == methodOptions.getDeprecated();
            }
            boolean z12 = z11 && hasIdempotencyLevel() == methodOptions.hasIdempotencyLevel();
            if (hasIdempotencyLevel()) {
                z12 = z12 && this.idempotencyLevel_ == methodOptions.idempotencyLevel_;
            }
            return ((z12 && getUninterpretedOptionList().equals(methodOptions.getUninterpretedOptionList())) && this.unknownFields.equals(methodOptions.unknownFields)) && getExtensionFields().equals(methodOptions.getExtensionFields());
        }

        public boolean getDeprecated() {
            return this.deprecated_;
        }

        public IdempotencyLevel getIdempotencyLevel() {
            IdempotencyLevel idempotencyLevelValueOf = IdempotencyLevel.valueOf(this.idempotencyLevel_);
            return idempotencyLevelValueOf == null ? IdempotencyLevel.IDEMPOTENCY_UNKNOWN : idempotencyLevelValueOf;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<MethodOptions> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = (this.bitField0_ & 1) == 1 ? CodedOutputStream.e(33, this.deprecated_) + 0 : 0;
            if ((this.bitField0_ & 2) == 2) {
                iE += CodedOutputStream.l(34, this.idempotencyLevel_);
            }
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iE += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iE + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasDeprecated() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasIdempotencyLevel() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDeprecated()) {
                iHashCode = (((iHashCode * 37) + 33) * 53) + w.d(getDeprecated());
            }
            if (hasIdempotencyLevel()) {
                iHashCode = (((iHashCode * 37) + 34) * 53) + this.idempotencyLevel_;
            }
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.P.e(MethodOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.e0(33, this.deprecated_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m0(34, this.idempotencyLevel_);
            }
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ MethodOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(MethodOptions methodOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(methodOptions);
        }

        public static MethodOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private MethodOptions(GeneratedMessageV3.d<MethodOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static MethodOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (MethodOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static MethodOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public MethodOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static MethodOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private MethodOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.deprecated_ = false;
            this.idempotencyLevel_ = 0;
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static MethodOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static MethodOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static MethodOptions parseFrom(InputStream inputStream) throws IOException {
            return (MethodOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MethodOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (MethodOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        private MethodOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                            if (I == 264) {
                                this.bitField0_ |= 1;
                                this.deprecated_ = kVar.o();
                            } else if (I == 272) {
                                int iR = kVar.r();
                                if (IdempotencyLevel.valueOf(iR) == null) {
                                    bVarJ.z(34, iR);
                                } else {
                                    this.bitField0_ |= 2;
                                    this.idempotencyLevel_ = iR;
                                }
                            } else if (I != 7994) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if ((i11 & 4) != 4) {
                                    this.uninterpretedOption_ = new ArrayList();
                                    i11 |= 4;
                                }
                                this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if ((i11 & 4) == 4) {
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static MethodOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (MethodOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static MethodOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (MethodOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class OneofDescriptorProto extends GeneratedMessageV3 implements o {
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private OneofOptions options_;
        private static final OneofDescriptorProto DEFAULT_INSTANCE = new OneofDescriptorProto();

        @Deprecated
        public static final m0<OneofDescriptorProto> PARSER = new a();

        static class a extends com.google.protobuf.c<OneofDescriptorProto> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public OneofDescriptorProto k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new OneofDescriptorProto(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements o {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8603e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f8604f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private OneofOptions f8605g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private r0<OneofOptions, OneofOptions.b, p> f8606i;

            /* synthetic */ b(a aVar) {
                this();
            }

            private r0<OneofOptions, OneofOptions.b, p> f0() {
                if (this.f8606i == null) {
                    this.f8606i = new r0<>(e0(), K(), P());
                    this.f8605g = null;
                }
                return this.f8606i;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8459p.e(OneofDescriptorProto.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public OneofDescriptorProto build() {
                OneofDescriptorProto oneofDescriptorProtoB = b();
                if (oneofDescriptorProtoB.isInitialized()) {
                    return oneofDescriptorProtoB;
                }
                throw a.AbstractC0172a.D(oneofDescriptorProtoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public OneofDescriptorProto b() {
                OneofDescriptorProto oneofDescriptorProto = new OneofDescriptorProto(this, (a) null);
                int i11 = this.f8603e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                oneofDescriptorProto.name_ = this.f8604f;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                r0<OneofOptions, OneofOptions.b, p> r0Var = this.f8606i;
                if (r0Var == null) {
                    oneofDescriptorProto.options_ = this.f8605g;
                } else {
                    oneofDescriptorProto.options_ = (OneofOptions) r0Var.b();
                }
                oneofDescriptorProto.bitField0_ = i12;
                S();
                return oneofDescriptorProto;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public OneofDescriptorProto getDefaultInstanceForType() {
                return OneofDescriptorProto.getDefaultInstance();
            }

            public OneofOptions e0() {
                r0<OneofOptions, OneofOptions.b, p> r0Var = this.f8606i;
                if (r0Var != null) {
                    return (OneofOptions) r0Var.d();
                }
                OneofOptions oneofOptions = this.f8605g;
                return oneofOptions == null ? OneofOptions.getDefaultInstance() : oneofOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8458o;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.OneofDescriptorProto.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$OneofDescriptorProto> r1 = com.google.protobuf.DescriptorProtos.OneofDescriptorProto.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$OneofDescriptorProto r3 = (com.google.protobuf.DescriptorProtos.OneofDescriptorProto) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.i0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$OneofDescriptorProto r4 = (com.google.protobuf.DescriptorProtos.OneofDescriptorProto) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.i0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.OneofDescriptorProto.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$OneofDescriptorProto$b");
            }

            public b i0(OneofDescriptorProto oneofDescriptorProto) {
                if (oneofDescriptorProto == OneofDescriptorProto.getDefaultInstance()) {
                    return this;
                }
                if (oneofDescriptorProto.hasName()) {
                    this.f8603e |= 1;
                    this.f8604f = oneofDescriptorProto.name_;
                    T();
                }
                if (oneofDescriptorProto.hasOptions()) {
                    k0(oneofDescriptorProto.getOptions());
                }
                Q(oneofDescriptorProto.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof OneofDescriptorProto) {
                    return i0((OneofDescriptorProto) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b k0(OneofOptions oneofOptions) {
                OneofOptions oneofOptions2;
                r0<OneofOptions, OneofOptions.b, p> r0Var = this.f8606i;
                if (r0Var == null) {
                    if ((this.f8603e & 2) != 2 || (oneofOptions2 = this.f8605g) == null || oneofOptions2 == OneofOptions.getDefaultInstance()) {
                        this.f8605g = oneofOptions;
                    } else {
                        this.f8605g = OneofOptions.newBuilder(this.f8605g).p0(oneofOptions).b();
                    }
                    T();
                } else {
                    r0Var.e(oneofOptions);
                }
                this.f8603e |= 2;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8604f = "";
                this.f8605g = null;
                g0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8604f = "";
                this.f8605g = null;
                g0();
            }
        }

        /* synthetic */ OneofDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static OneofDescriptorProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8458o;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static OneofDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OneofDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static OneofDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<OneofDescriptorProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OneofDescriptorProto)) {
                return super.equals(obj);
            }
            OneofDescriptorProto oneofDescriptorProto = (OneofDescriptorProto) obj;
            boolean z11 = hasName() == oneofDescriptorProto.hasName();
            if (hasName()) {
                z11 = z11 && getName().equals(oneofDescriptorProto.getName());
            }
            boolean z12 = z11 && hasOptions() == oneofDescriptorProto.hasOptions();
            if (hasOptions()) {
                z12 = z12 && getOptions().equals(oneofDescriptorProto.getOptions());
            }
            return z12 && this.unknownFields.equals(oneofDescriptorProto.unknownFields);
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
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

        public OneofOptions getOptions() {
            OneofOptions oneofOptions = this.options_;
            return oneofOptions == null ? OneofOptions.getDefaultInstance() : oneofOptions;
        }

        public p getOptionsOrBuilder() {
            OneofOptions oneofOptions = this.options_;
            return oneofOptions == null ? OneofOptions.getDefaultInstance() : oneofOptions;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<OneofDescriptorProto> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? 0 + GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += CodedOutputStream.E(2, getOptions());
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasName()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (hasOptions()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getOptions().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8459p.e(OneofDescriptorProto.class, b.class);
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
            if (!hasOptions() || getOptions().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.A0(2, getOptions());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ OneofDescriptorProto(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(OneofDescriptorProto oneofDescriptorProto) {
            return DEFAULT_INSTANCE.toBuilder().i0(oneofDescriptorProto);
        }

        public static OneofDescriptorProto parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private OneofDescriptorProto(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static OneofDescriptorProto parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (OneofDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static OneofDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public OneofDescriptorProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
        }

        public static OneofDescriptorProto parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private OneofDescriptorProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
        }

        public static OneofDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static OneofDescriptorProto parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static OneofDescriptorProto parseFrom(InputStream inputStream) throws IOException {
            return (OneofDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private OneofDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                                ByteString byteStringP = kVar.p();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.name_ = byteStringP;
                            } else if (I != 18) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                OneofOptions.b builder = (this.bitField0_ & 2) == 2 ? this.options_.toBuilder() : null;
                                OneofOptions oneofOptions = (OneofOptions) kVar.y(OneofOptions.PARSER, sVar);
                                this.options_ = oneofOptions;
                                if (builder != null) {
                                    builder.p0(oneofOptions);
                                    this.options_ = builder.b();
                                }
                                this.bitField0_ |= 2;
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

        public static OneofDescriptorProto parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (OneofDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static OneofDescriptorProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (OneofDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static OneofDescriptorProto parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (OneofDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class OneofOptions extends GeneratedMessageV3.ExtendableMessage<OneofOptions> implements p {
        private static final OneofOptions DEFAULT_INSTANCE = new OneofOptions();

        @Deprecated
        public static final m0<OneofOptions> PARSER = new a();
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private List<UninterpretedOption> uninterpretedOption_;

        static class a extends com.google.protobuf.c<OneofOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public OneofOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new OneofOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<OneofOptions, b> implements p {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8607f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List<UninterpretedOption> f8608g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private q0<UninterpretedOption, UninterpretedOption.b, t> f8609i;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8607f & 1) != 1) {
                    this.f8608g = new ArrayList(this.f8608g);
                    this.f8607f |= 1;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.f8609i == null) {
                    this.f8609i = new q0<>(this.f8608g, (this.f8607f & 1) == 1, K(), P());
                    this.f8608g = null;
                }
                return this.f8609i;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.H.e(OneofOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.G;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public OneofOptions build() {
                OneofOptions oneofOptionsB = b();
                if (oneofOptionsB.isInitialized()) {
                    return oneofOptionsB;
                }
                throw a.AbstractC0172a.D(oneofOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public OneofOptions b() {
                OneofOptions oneofOptions = new OneofOptions(this, (a) null);
                int i11 = this.f8607f;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.f8609i;
                if (q0Var == null) {
                    if ((i11 & 1) == 1) {
                        this.f8608g = Collections.unmodifiableList(this.f8608g);
                        this.f8607f &= -2;
                    }
                    oneofOptions.uninterpretedOption_ = this.f8608g;
                } else {
                    oneofOptions.uninterpretedOption_ = q0Var.d();
                }
                S();
                return oneofOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public OneofOptions getDefaultInstanceForType() {
                return OneofOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.OneofOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$OneofOptions> r1 = com.google.protobuf.DescriptorProtos.OneofOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$OneofOptions r3 = (com.google.protobuf.DescriptorProtos.OneofOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$OneofOptions r4 = (com.google.protobuf.DescriptorProtos.OneofOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.OneofOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$OneofOptions$b");
            }

            public b p0(OneofOptions oneofOptions) {
                if (oneofOptions == OneofOptions.getDefaultInstance()) {
                    return this;
                }
                if (this.f8609i == null) {
                    if (!oneofOptions.uninterpretedOption_.isEmpty()) {
                        if (this.f8608g.isEmpty()) {
                            this.f8608g = oneofOptions.uninterpretedOption_;
                            this.f8607f &= -2;
                        } else {
                            k0();
                            this.f8608g.addAll(oneofOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!oneofOptions.uninterpretedOption_.isEmpty()) {
                    if (this.f8609i.i()) {
                        this.f8609i.e();
                        this.f8609i = null;
                        this.f8608g = oneofOptions.uninterpretedOption_;
                        this.f8607f &= -2;
                        this.f8609i = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8609i.b(oneofOptions.uninterpretedOption_);
                    }
                }
                d0(oneofOptions);
                Q(oneofOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof OneofOptions) {
                    return p0((OneofOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8608g = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8608g = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ OneofOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static OneofOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.G;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static OneofOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OneofOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static OneofOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<OneofOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OneofOptions)) {
                return super.equals(obj);
            }
            OneofOptions oneofOptions = (OneofOptions) obj;
            return ((getUninterpretedOptionList().equals(oneofOptions.getUninterpretedOptionList())) && this.unknownFields.equals(oneofOptions.unknownFields)) && getExtensionFields().equals(oneofOptions.getExtensionFields());
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<OneofOptions> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = 0;
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iE += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iE + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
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
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.H.e(OneofOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ OneofOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(OneofOptions oneofOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(oneofOptions);
        }

        public static OneofOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private OneofOptions(GeneratedMessageV3.d<OneofOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static OneofOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (OneofOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static OneofOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public OneofOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static OneofOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private OneofOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static OneofOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static OneofOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static OneofOptions parseFrom(InputStream inputStream) throws IOException {
            return (OneofOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private OneofOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                if (z11) {
                    break;
                }
                try {
                    try {
                        int I = kVar.I();
                        if (I != 0) {
                            if (I != 7994) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if (!(z12 & true)) {
                                    this.uninterpretedOption_ = new ArrayList();
                                    z12 |= true;
                                }
                                this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if (z12 & true) {
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static OneofOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (OneofOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static OneofOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (OneofOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static OneofOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (OneofOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class ServiceDescriptorProto extends GeneratedMessageV3 implements q {
        public static final int METHOD_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private List<MethodDescriptorProto> method_;
        private volatile Object name_;
        private ServiceOptions options_;
        private static final ServiceDescriptorProto DEFAULT_INSTANCE = new ServiceDescriptorProto();

        @Deprecated
        public static final m0<ServiceDescriptorProto> PARSER = new a();

        static class a extends com.google.protobuf.c<ServiceDescriptorProto> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public ServiceDescriptorProto k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new ServiceDescriptorProto(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements q {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8610e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f8611f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List<MethodDescriptorProto> f8612g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private q0<MethodDescriptorProto, MethodDescriptorProto.b, m> f8613i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private ServiceOptions f8614k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private r0<ServiceOptions, ServiceOptions.b, r> f8615o;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void d0() {
                if ((this.f8610e & 2) != 2) {
                    this.f8612g = new ArrayList(this.f8612g);
                    this.f8610e |= 2;
                }
            }

            private q0<MethodDescriptorProto, MethodDescriptorProto.b, m> f0() {
                if (this.f8613i == null) {
                    this.f8613i = new q0<>(this.f8612g, (this.f8610e & 2) == 2, K(), P());
                    this.f8612g = null;
                }
                return this.f8613i;
            }

            private r0<ServiceOptions, ServiceOptions.b, r> h0() {
                if (this.f8615o == null) {
                    this.f8615o = new r0<>(g0(), K(), P());
                    this.f8614k = null;
                }
                return this.f8615o;
            }

            private void i0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                    h0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.f8467x.e(ServiceDescriptorProto.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public ServiceDescriptorProto build() {
                ServiceDescriptorProto serviceDescriptorProtoB = b();
                if (serviceDescriptorProtoB.isInitialized()) {
                    return serviceDescriptorProtoB;
                }
                throw a.AbstractC0172a.D(serviceDescriptorProtoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public ServiceDescriptorProto b() {
                ServiceDescriptorProto serviceDescriptorProto = new ServiceDescriptorProto(this, (a) null);
                int i11 = this.f8610e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                serviceDescriptorProto.name_ = this.f8611f;
                q0<MethodDescriptorProto, MethodDescriptorProto.b, m> q0Var = this.f8613i;
                if (q0Var == null) {
                    if ((this.f8610e & 2) == 2) {
                        this.f8612g = Collections.unmodifiableList(this.f8612g);
                        this.f8610e &= -3;
                    }
                    serviceDescriptorProto.method_ = this.f8612g;
                } else {
                    serviceDescriptorProto.method_ = q0Var.d();
                }
                if ((i11 & 4) == 4) {
                    i12 |= 2;
                }
                r0<ServiceOptions, ServiceOptions.b, r> r0Var = this.f8615o;
                if (r0Var == null) {
                    serviceDescriptorProto.options_ = this.f8614k;
                } else {
                    serviceDescriptorProto.options_ = (ServiceOptions) r0Var.b();
                }
                serviceDescriptorProto.bitField0_ = i12;
                S();
                return serviceDescriptorProto;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public ServiceDescriptorProto getDefaultInstanceForType() {
                return ServiceDescriptorProto.getDefaultInstance();
            }

            public ServiceOptions g0() {
                r0<ServiceOptions, ServiceOptions.b, r> r0Var = this.f8615o;
                if (r0Var != null) {
                    return (ServiceOptions) r0Var.d();
                }
                ServiceOptions serviceOptions = this.f8614k;
                return serviceOptions == null ? ServiceOptions.getDefaultInstance() : serviceOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.f8466w;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.ServiceDescriptorProto.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$ServiceDescriptorProto> r1 = com.google.protobuf.DescriptorProtos.ServiceDescriptorProto.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$ServiceDescriptorProto r3 = (com.google.protobuf.DescriptorProtos.ServiceDescriptorProto) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.k0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$ServiceDescriptorProto r4 = (com.google.protobuf.DescriptorProtos.ServiceDescriptorProto) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.k0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.ServiceDescriptorProto.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$ServiceDescriptorProto$b");
            }

            public b k0(ServiceDescriptorProto serviceDescriptorProto) {
                if (serviceDescriptorProto == ServiceDescriptorProto.getDefaultInstance()) {
                    return this;
                }
                if (serviceDescriptorProto.hasName()) {
                    this.f8610e |= 1;
                    this.f8611f = serviceDescriptorProto.name_;
                    T();
                }
                if (this.f8613i == null) {
                    if (!serviceDescriptorProto.method_.isEmpty()) {
                        if (this.f8612g.isEmpty()) {
                            this.f8612g = serviceDescriptorProto.method_;
                            this.f8610e &= -3;
                        } else {
                            d0();
                            this.f8612g.addAll(serviceDescriptorProto.method_);
                        }
                        T();
                    }
                } else if (!serviceDescriptorProto.method_.isEmpty()) {
                    if (this.f8613i.i()) {
                        this.f8613i.e();
                        this.f8613i = null;
                        this.f8612g = serviceDescriptorProto.method_;
                        this.f8610e &= -3;
                        this.f8613i = GeneratedMessageV3.alwaysUseFieldBuilders ? f0() : null;
                    } else {
                        this.f8613i.b(serviceDescriptorProto.method_);
                    }
                }
                if (serviceDescriptorProto.hasOptions()) {
                    m0(serviceDescriptorProto.getOptions());
                }
                Q(serviceDescriptorProto.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof ServiceDescriptorProto) {
                    return k0((ServiceDescriptorProto) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b m0(ServiceOptions serviceOptions) {
                ServiceOptions serviceOptions2;
                r0<ServiceOptions, ServiceOptions.b, r> r0Var = this.f8615o;
                if (r0Var == null) {
                    if ((this.f8610e & 4) != 4 || (serviceOptions2 = this.f8614k) == null || serviceOptions2 == ServiceOptions.getDefaultInstance()) {
                        this.f8614k = serviceOptions;
                    } else {
                        this.f8614k = ServiceOptions.newBuilder(this.f8614k).p0(serviceOptions).b();
                    }
                    T();
                } else {
                    r0Var.e(serviceOptions);
                }
                this.f8610e |= 4;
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

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8611f = "";
                this.f8612g = Collections.emptyList();
                this.f8614k = null;
                i0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8611f = "";
                this.f8612g = Collections.emptyList();
                this.f8614k = null;
                i0();
            }
        }

        /* synthetic */ ServiceDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static ServiceDescriptorProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.f8466w;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static ServiceDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ServiceDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ServiceDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<ServiceDescriptorProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ServiceDescriptorProto)) {
                return super.equals(obj);
            }
            ServiceDescriptorProto serviceDescriptorProto = (ServiceDescriptorProto) obj;
            boolean z11 = hasName() == serviceDescriptorProto.hasName();
            if (hasName()) {
                z11 = z11 && getName().equals(serviceDescriptorProto.getName());
            }
            boolean z12 = (z11 && getMethodList().equals(serviceDescriptorProto.getMethodList())) && hasOptions() == serviceDescriptorProto.hasOptions();
            if (hasOptions()) {
                z12 = z12 && getOptions().equals(serviceDescriptorProto.getOptions());
            }
            return z12 && this.unknownFields.equals(serviceDescriptorProto.unknownFields);
        }

        public MethodDescriptorProto getMethod(int i11) {
            return this.method_.get(i11);
        }

        public int getMethodCount() {
            return this.method_.size();
        }

        public List<MethodDescriptorProto> getMethodList() {
            return this.method_;
        }

        public m getMethodOrBuilder(int i11) {
            return this.method_.get(i11);
        }

        public List<? extends m> getMethodOrBuilderList() {
            return this.method_;
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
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

        public ServiceOptions getOptions() {
            ServiceOptions serviceOptions = this.options_;
            return serviceOptions == null ? ServiceOptions.getDefaultInstance() : serviceOptions;
        }

        public r getOptionsOrBuilder() {
            ServiceOptions serviceOptions = this.options_;
            return serviceOptions == null ? ServiceOptions.getDefaultInstance() : serviceOptions;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<ServiceDescriptorProto> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? GeneratedMessageV3.computeStringSize(1, this.name_) + 0 : 0;
            for (int i12 = 0; i12 < this.method_.size(); i12++) {
                iComputeStringSize += CodedOutputStream.E(2, this.method_.get(i12));
            }
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += CodedOutputStream.E(3, getOptions());
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasName()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (getMethodCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMethodList().hashCode();
            }
            if (hasOptions()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getOptions().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.f8467x.e(ServiceDescriptorProto.class, b.class);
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
            for (int i11 = 0; i11 < getMethodCount(); i11++) {
                if (!getMethod(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (!hasOptions() || getOptions().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            for (int i11 = 0; i11 < this.method_.size(); i11++) {
                codedOutputStream.A0(2, this.method_.get(i11));
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.A0(3, getOptions());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ ServiceDescriptorProto(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(ServiceDescriptorProto serviceDescriptorProto) {
            return DEFAULT_INSTANCE.toBuilder().k0(serviceDescriptorProto);
        }

        public static ServiceDescriptorProto parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private ServiceDescriptorProto(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ServiceDescriptorProto parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (ServiceDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static ServiceDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public ServiceDescriptorProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).k0(this);
        }

        public static ServiceDescriptorProto parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private ServiceDescriptorProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.method_ = Collections.emptyList();
        }

        public static ServiceDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static ServiceDescriptorProto parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static ServiceDescriptorProto parseFrom(InputStream inputStream) throws IOException {
            return (ServiceDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private ServiceDescriptorProto(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                                ByteString byteStringP = kVar.p();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.name_ = byteStringP;
                            } else if (I == 18) {
                                if ((i11 & 2) != 2) {
                                    this.method_ = new ArrayList();
                                    i11 |= 2;
                                }
                                this.method_.add((MethodDescriptorProto) kVar.y(MethodDescriptorProto.PARSER, sVar));
                            } else if (I != 26) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                ServiceOptions.b builder = (this.bitField0_ & 2) == 2 ? this.options_.toBuilder() : null;
                                ServiceOptions serviceOptions = (ServiceOptions) kVar.y(ServiceOptions.PARSER, sVar);
                                this.options_ = serviceOptions;
                                if (builder != null) {
                                    builder.p0(serviceOptions);
                                    this.options_ = builder.b();
                                }
                                this.bitField0_ |= 2;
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
                        this.method_ = Collections.unmodifiableList(this.method_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static ServiceDescriptorProto parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (ServiceDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static ServiceDescriptorProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (ServiceDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static ServiceDescriptorProto parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (ServiceDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class ServiceOptions extends GeneratedMessageV3.ExtendableMessage<ServiceOptions> implements r {
        public static final int DEPRECATED_FIELD_NUMBER = 33;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private boolean deprecated_;
        private byte memoizedIsInitialized;
        private List<UninterpretedOption> uninterpretedOption_;
        private static final ServiceOptions DEFAULT_INSTANCE = new ServiceOptions();

        @Deprecated
        public static final m0<ServiceOptions> PARSER = new a();

        static class a extends com.google.protobuf.c<ServiceOptions> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public ServiceOptions k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new ServiceOptions(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.d<ServiceOptions, b> implements r {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f8616f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private boolean f8617g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private List<UninterpretedOption> f8618i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private q0<UninterpretedOption, UninterpretedOption.b, t> f8619k;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void k0() {
                if ((this.f8616f & 2) != 2) {
                    this.f8618i = new ArrayList(this.f8618i);
                    this.f8616f |= 2;
                }
            }

            private q0<UninterpretedOption, UninterpretedOption.b, t> m0() {
                if (this.f8619k == null) {
                    this.f8619k = new q0<>(this.f8618i, (this.f8616f & 2) == 2, K(), P());
                    this.f8618i = null;
                }
                return this.f8619k;
            }

            private void n0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    m0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.N.e(ServiceOptions.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d, com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.M;
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public ServiceOptions build() {
                ServiceOptions serviceOptionsB = b();
                if (serviceOptionsB.isInitialized()) {
                    return serviceOptionsB;
                }
                throw a.AbstractC0172a.D(serviceOptionsB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public ServiceOptions b() {
                ServiceOptions serviceOptions = new ServiceOptions(this, (a) null);
                int i11 = (this.f8616f & 1) != 1 ? 0 : 1;
                serviceOptions.deprecated_ = this.f8617g;
                q0<UninterpretedOption, UninterpretedOption.b, t> q0Var = this.f8619k;
                if (q0Var == null) {
                    if ((this.f8616f & 2) == 2) {
                        this.f8618i = Collections.unmodifiableList(this.f8618i);
                        this.f8616f &= -3;
                    }
                    serviceOptions.uninterpretedOption_ = this.f8618i;
                } else {
                    serviceOptions.uninterpretedOption_ = q0Var.d();
                }
                serviceOptions.bitField0_ = i11;
                S();
                return serviceOptions;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public ServiceOptions getDefaultInstanceForType() {
                return ServiceOptions.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.ServiceOptions.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$ServiceOptions> r1 = com.google.protobuf.DescriptorProtos.ServiceOptions.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$ServiceOptions r3 = (com.google.protobuf.DescriptorProtos.ServiceOptions) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.p0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$ServiceOptions r4 = (com.google.protobuf.DescriptorProtos.ServiceOptions) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.p0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.ServiceOptions.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$ServiceOptions$b");
            }

            public b p0(ServiceOptions serviceOptions) {
                if (serviceOptions == ServiceOptions.getDefaultInstance()) {
                    return this;
                }
                if (serviceOptions.hasDeprecated()) {
                    s0(serviceOptions.getDeprecated());
                }
                if (this.f8619k == null) {
                    if (!serviceOptions.uninterpretedOption_.isEmpty()) {
                        if (this.f8618i.isEmpty()) {
                            this.f8618i = serviceOptions.uninterpretedOption_;
                            this.f8616f &= -3;
                        } else {
                            k0();
                            this.f8618i.addAll(serviceOptions.uninterpretedOption_);
                        }
                        T();
                    }
                } else if (!serviceOptions.uninterpretedOption_.isEmpty()) {
                    if (this.f8619k.i()) {
                        this.f8619k.e();
                        this.f8619k = null;
                        this.f8618i = serviceOptions.uninterpretedOption_;
                        this.f8616f &= -3;
                        this.f8619k = GeneratedMessageV3.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.f8619k.b(serviceOptions.uninterpretedOption_);
                    }
                }
                d0(serviceOptions);
                Q(serviceOptions.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof ServiceOptions) {
                    return p0((ServiceOptions) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b s0(boolean z11) {
                this.f8616f |= 1;
                this.f8617g = z11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.d
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8618i = Collections.emptyList();
                n0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8618i = Collections.emptyList();
                n0();
            }
        }

        /* synthetic */ ServiceOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static ServiceOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.M;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static ServiceOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ServiceOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ServiceOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<ServiceOptions> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ServiceOptions)) {
                return super.equals(obj);
            }
            ServiceOptions serviceOptions = (ServiceOptions) obj;
            boolean z11 = hasDeprecated() == serviceOptions.hasDeprecated();
            if (hasDeprecated()) {
                z11 = z11 && getDeprecated() == serviceOptions.getDeprecated();
            }
            return ((z11 && getUninterpretedOptionList().equals(serviceOptions.getUninterpretedOptionList())) && this.unknownFields.equals(serviceOptions.unknownFields)) && getExtensionFields().equals(serviceOptions.getExtensionFields());
        }

        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<ServiceOptions> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = (this.bitField0_ & 1) == 1 ? CodedOutputStream.e(33, this.deprecated_) + 0 : 0;
            for (int i12 = 0; i12 < this.uninterpretedOption_.size(); i12++) {
                iE += CodedOutputStream.E(999, this.uninterpretedOption_.get(i12));
            }
            int iExtensionsSerializedSize = iE + extensionsSerializedSize() + this.unknownFields.getSerializedSize();
            this.memoizedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public UninterpretedOption getUninterpretedOption(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        public List<UninterpretedOption> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public t getUninterpretedOptionOrBuilder(int i11) {
            return this.uninterpretedOption_.get(i11);
        }

        public List<? extends t> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasDeprecated() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDeprecated()) {
                iHashCode = (((iHashCode * 37) + 33) * 53) + w.d(getDeprecated());
            }
            if (getUninterpretedOptionCount() > 0) {
                iHashCode = (((iHashCode * 37) + 999) * 53) + getUninterpretedOptionList().hashCode();
            }
            int iHashFields = (com.google.protobuf.a.hashFields(iHashCode, getExtensionFields()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashFields;
            return iHashFields;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.N.e(ServiceOptions.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getUninterpretedOptionCount(); i11++) {
                if (!getUninterpretedOption(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.e0(33, this.deprecated_);
            }
            for (int i11 = 0; i11 < this.uninterpretedOption_.size(); i11++) {
                codedOutputStream.A0(999, this.uninterpretedOption_.get(i11));
            }
            aVarNewExtensionWriter.a(536870912, codedOutputStream);
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ ServiceOptions(GeneratedMessageV3.d dVar, a aVar) {
            this(dVar);
        }

        public static b newBuilder(ServiceOptions serviceOptions) {
            return DEFAULT_INSTANCE.toBuilder().p0(serviceOptions);
        }

        public static ServiceOptions parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private ServiceOptions(GeneratedMessageV3.d<ServiceOptions, ?> dVar) {
            super(dVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ServiceOptions parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (ServiceOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static ServiceOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public ServiceOptions getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).p0(this);
        }

        public static ServiceOptions parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.ExtendableMessage, com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private ServiceOptions() {
            this.memoizedIsInitialized = (byte) -1;
            this.deprecated_ = false;
            this.uninterpretedOption_ = Collections.emptyList();
        }

        public static ServiceOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static ServiceOptions parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static ServiceOptions parseFrom(InputStream inputStream) throws IOException {
            return (ServiceOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private ServiceOptions(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                                if (I == 264) {
                                    this.bitField0_ |= 1;
                                    this.deprecated_ = kVar.o();
                                } else if (I != 7994) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    if ((i11 & 2) != 2) {
                                        this.uninterpretedOption_ = new ArrayList();
                                        i11 |= 2;
                                    }
                                    this.uninterpretedOption_.add((UninterpretedOption) kVar.y(UninterpretedOption.PARSER, sVar));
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
                        this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static ServiceOptions parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (ServiceOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static ServiceOptions parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (ServiceOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static ServiceOptions parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (ServiceOptions) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class SourceCodeInfo extends GeneratedMessageV3 implements s {
        public static final int LOCATION_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<Location> location_;
        private byte memoizedIsInitialized;
        private static final SourceCodeInfo DEFAULT_INSTANCE = new SourceCodeInfo();

        @Deprecated
        public static final m0<SourceCodeInfo> PARSER = new a();

        public static final class Location extends GeneratedMessageV3 implements c {
            public static final int LEADING_COMMENTS_FIELD_NUMBER = 3;
            public static final int LEADING_DETACHED_COMMENTS_FIELD_NUMBER = 6;
            public static final int PATH_FIELD_NUMBER = 1;
            public static final int SPAN_FIELD_NUMBER = 2;
            public static final int TRAILING_COMMENTS_FIELD_NUMBER = 4;
            private static final long serialVersionUID = 0;
            private int bitField0_;
            private volatile Object leadingComments_;
            private a0 leadingDetachedComments_;
            private byte memoizedIsInitialized;
            private int pathMemoizedSerializedSize;
            private List<Integer> path_;
            private int spanMemoizedSerializedSize;
            private List<Integer> span_;
            private volatile Object trailingComments_;
            private static final Location DEFAULT_INSTANCE = new Location();

            @Deprecated
            public static final m0<Location> PARSER = new a();

            static class a extends com.google.protobuf.c<Location> {
                a() {
                }

                @Override // com.google.protobuf.m0
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public Location k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                    return new Location(kVar, sVar, null);
                }
            }

            public static final class b extends GeneratedMessageV3.b<b> implements c {

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f8620e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private List<Integer> f8621f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private List<Integer> f8622g;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private Object f8623i;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                private Object f8624k;

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                private a0 f8625o;

                /* synthetic */ b(a aVar) {
                    this();
                }

                private void d0() {
                    if ((this.f8620e & 16) != 16) {
                        this.f8625o = new z(this.f8625o);
                        this.f8620e |= 16;
                    }
                }

                private void e0() {
                    if ((this.f8620e & 1) != 1) {
                        this.f8621f = new ArrayList(this.f8621f);
                        this.f8620e |= 1;
                    }
                }

                private void f0() {
                    if ((this.f8620e & 2) != 2) {
                        this.f8622g = new ArrayList(this.f8622g);
                        this.f8620e |= 2;
                    }
                }

                private void h0() {
                    boolean z11 = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                protected GeneratedMessageV3.e M() {
                    return DescriptorProtos.X.e(Location.class, b.class);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
                public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.c(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
                public Location build() {
                    Location locationB = b();
                    if (locationB.isInitialized()) {
                        return locationB;
                    }
                    throw a.AbstractC0172a.D(locationB);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
                public Location b() {
                    Location location = new Location(this, (a) null);
                    int i11 = this.f8620e;
                    if ((i11 & 1) == 1) {
                        this.f8621f = Collections.unmodifiableList(this.f8621f);
                        this.f8620e &= -2;
                    }
                    location.path_ = this.f8621f;
                    if ((this.f8620e & 2) == 2) {
                        this.f8622g = Collections.unmodifiableList(this.f8622g);
                        this.f8620e &= -3;
                    }
                    location.span_ = this.f8622g;
                    int i12 = (i11 & 4) != 4 ? 0 : 1;
                    location.leadingComments_ = this.f8623i;
                    if ((i11 & 8) == 8) {
                        i12 |= 2;
                    }
                    location.trailingComments_ = this.f8624k;
                    if ((this.f8620e & 16) == 16) {
                        this.f8625o = this.f8625o.w();
                        this.f8620e &= -17;
                    }
                    location.leadingDetachedComments_ = this.f8625o;
                    location.bitField0_ = i12;
                    S();
                    return location;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
                public b o() {
                    return (b) super.o();
                }

                @Override // com.google.protobuf.g0, com.google.protobuf.h0
                /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
                public Location getDefaultInstanceForType() {
                    return Location.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
                public Descriptors.b getDescriptorForType() {
                    return DescriptorProtos.W;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public com.google.protobuf.DescriptorProtos.SourceCodeInfo.Location.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$SourceCodeInfo$Location> r1 = com.google.protobuf.DescriptorProtos.SourceCodeInfo.Location.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        com.google.protobuf.DescriptorProtos$SourceCodeInfo$Location r3 = (com.google.protobuf.DescriptorProtos.SourceCodeInfo.Location) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.j0(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1f
                    L11:
                        r3 = move-exception
                        com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                        com.google.protobuf.DescriptorProtos$SourceCodeInfo$Location r4 = (com.google.protobuf.DescriptorProtos.SourceCodeInfo.Location) r4     // Catch: java.lang.Throwable -> Lf
                        java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                        throw r3     // Catch: java.lang.Throwable -> L1d
                    L1d:
                        r3 = move-exception
                        r0 = r4
                    L1f:
                        if (r0 == 0) goto L24
                        r2.j0(r0)
                    L24:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.SourceCodeInfo.Location.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$SourceCodeInfo$Location$b");
                }

                public b j0(Location location) {
                    if (location == Location.getDefaultInstance()) {
                        return this;
                    }
                    if (!location.path_.isEmpty()) {
                        if (this.f8621f.isEmpty()) {
                            this.f8621f = location.path_;
                            this.f8620e &= -2;
                        } else {
                            e0();
                            this.f8621f.addAll(location.path_);
                        }
                        T();
                    }
                    if (!location.span_.isEmpty()) {
                        if (this.f8622g.isEmpty()) {
                            this.f8622g = location.span_;
                            this.f8620e &= -3;
                        } else {
                            f0();
                            this.f8622g.addAll(location.span_);
                        }
                        T();
                    }
                    if (location.hasLeadingComments()) {
                        this.f8620e |= 4;
                        this.f8623i = location.leadingComments_;
                        T();
                    }
                    if (location.hasTrailingComments()) {
                        this.f8620e |= 8;
                        this.f8624k = location.trailingComments_;
                        T();
                    }
                    if (!location.leadingDetachedComments_.isEmpty()) {
                        if (this.f8625o.isEmpty()) {
                            this.f8625o = location.leadingDetachedComments_;
                            this.f8620e &= -17;
                        } else {
                            d0();
                            this.f8625o.addAll(location.leadingDetachedComments_);
                        }
                        T();
                    }
                    Q(location.unknownFields);
                    T();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
                public b x(e0 e0Var) {
                    if (e0Var instanceof Location) {
                        return j0((Location) e0Var);
                    }
                    super.x(e0Var);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
                public final b Q(b1 b1Var) {
                    return (b) super.Q(b1Var);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
                public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.e0(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
                public final b a0(b1 b1Var) {
                    return (b) super.a0(b1Var);
                }

                /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                    this(cVar);
                }

                private b() {
                    this.f8621f = Collections.emptyList();
                    this.f8622g = Collections.emptyList();
                    this.f8623i = "";
                    this.f8624k = "";
                    this.f8625o = z.f9193d;
                    h0();
                }

                private b(GeneratedMessageV3.c cVar) {
                    super(cVar);
                    this.f8621f = Collections.emptyList();
                    this.f8622g = Collections.emptyList();
                    this.f8623i = "";
                    this.f8624k = "";
                    this.f8625o = z.f9193d;
                    h0();
                }
            }

            /* synthetic */ Location(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
                this(kVar, sVar);
            }

            public static Location getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.b getDescriptor() {
                return DescriptorProtos.W;
            }

            public static b newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Location parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Location) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Location parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.j(byteBuffer);
            }

            public static m0<Location> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Location)) {
                    return super.equals(obj);
                }
                Location location = (Location) obj;
                boolean z11 = ((getPathList().equals(location.getPathList())) && getSpanList().equals(location.getSpanList())) && hasLeadingComments() == location.hasLeadingComments();
                if (hasLeadingComments()) {
                    z11 = z11 && getLeadingComments().equals(location.getLeadingComments());
                }
                boolean z12 = z11 && hasTrailingComments() == location.hasTrailingComments();
                if (hasTrailingComments()) {
                    z12 = z12 && getTrailingComments().equals(location.getTrailingComments());
                }
                return (z12 && m69getLeadingDetachedCommentsList().equals(location.m69getLeadingDetachedCommentsList())) && this.unknownFields.equals(location.unknownFields);
            }

            public String getLeadingComments() {
                Object obj = this.leadingComments_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.leadingComments_ = stringUtf8;
                }
                return stringUtf8;
            }

            public ByteString getLeadingCommentsBytes() {
                Object obj = this.leadingComments_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.leadingComments_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public String getLeadingDetachedComments(int i11) {
                return this.leadingDetachedComments_.get(i11);
            }

            public ByteString getLeadingDetachedCommentsBytes(int i11) {
                return this.leadingDetachedComments_.L(i11);
            }

            public int getLeadingDetachedCommentsCount() {
                return this.leadingDetachedComments_.size();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public m0<Location> getParserForType() {
                return PARSER;
            }

            public int getPath(int i11) {
                return this.path_.get(i11).intValue();
            }

            public int getPathCount() {
                return this.path_.size();
            }

            public List<Integer> getPathList() {
                return this.path_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
            public int getSerializedSize() {
                int i11 = this.memoizedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iW = 0;
                for (int i12 = 0; i12 < this.path_.size(); i12++) {
                    iW += CodedOutputStream.w(this.path_.get(i12).intValue());
                }
                int iW2 = 0 + iW;
                if (!getPathList().isEmpty()) {
                    iW2 = iW2 + 1 + CodedOutputStream.w(iW);
                }
                this.pathMemoizedSerializedSize = iW;
                int iW3 = 0;
                for (int i13 = 0; i13 < this.span_.size(); i13++) {
                    iW3 += CodedOutputStream.w(this.span_.get(i13).intValue());
                }
                int iComputeStringSize = iW2 + iW3;
                if (!getSpanList().isEmpty()) {
                    iComputeStringSize = iComputeStringSize + 1 + CodedOutputStream.w(iW3);
                }
                this.spanMemoizedSerializedSize = iW3;
                if ((this.bitField0_ & 1) == 1) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.leadingComments_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.trailingComments_);
                }
                int iComputeStringSizeNoTag = 0;
                for (int i14 = 0; i14 < this.leadingDetachedComments_.size(); i14++) {
                    iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.leadingDetachedComments_.getRaw(i14));
                }
                int size = iComputeStringSize + iComputeStringSizeNoTag + (m69getLeadingDetachedCommentsList().size() * 1) + this.unknownFields.getSerializedSize();
                this.memoizedSize = size;
                return size;
            }

            public int getSpan(int i11) {
                return this.span_.get(i11).intValue();
            }

            public int getSpanCount() {
                return this.span_.size();
            }

            public List<Integer> getSpanList() {
                return this.span_;
            }

            public String getTrailingComments() {
                Object obj = this.trailingComments_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.trailingComments_ = stringUtf8;
                }
                return stringUtf8;
            }

            public ByteString getTrailingCommentsBytes() {
                Object obj = this.trailingComments_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.trailingComments_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
            public final b1 getUnknownFields() {
                return this.unknownFields;
            }

            public boolean hasLeadingComments() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasTrailingComments() {
                return (this.bitField0_ & 2) == 2;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i11 = this.memoizedHashCode;
                if (i11 != 0) {
                    return i11;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (getPathCount() > 0) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getPathList().hashCode();
                }
                if (getSpanCount() > 0) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getSpanList().hashCode();
                }
                if (hasLeadingComments()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + getLeadingComments().hashCode();
                }
                if (hasTrailingComments()) {
                    iHashCode = (((iHashCode * 37) + 4) * 53) + getTrailingComments().hashCode();
                }
                if (getLeadingDetachedCommentsCount() > 0) {
                    iHashCode = (((iHashCode * 37) + 6) * 53) + m69getLeadingDetachedCommentsList().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
                return DescriptorProtos.X.e(Location.class, b.class);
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
                getSerializedSize();
                if (getPathList().size() > 0) {
                    codedOutputStream.N0(10);
                    codedOutputStream.N0(this.pathMemoizedSerializedSize);
                }
                for (int i11 = 0; i11 < this.path_.size(); i11++) {
                    codedOutputStream.x0(this.path_.get(i11).intValue());
                }
                if (getSpanList().size() > 0) {
                    codedOutputStream.N0(18);
                    codedOutputStream.N0(this.spanMemoizedSerializedSize);
                }
                for (int i12 = 0; i12 < this.span_.size(); i12++) {
                    codedOutputStream.x0(this.span_.get(i12).intValue());
                }
                if ((this.bitField0_ & 1) == 1) {
                    GeneratedMessageV3.writeString(codedOutputStream, 3, this.leadingComments_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    GeneratedMessageV3.writeString(codedOutputStream, 4, this.trailingComments_);
                }
                for (int i13 = 0; i13 < this.leadingDetachedComments_.size(); i13++) {
                    GeneratedMessageV3.writeString(codedOutputStream, 6, this.leadingDetachedComments_.getRaw(i13));
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            /* synthetic */ Location(GeneratedMessageV3.b bVar, a aVar) {
                this(bVar);
            }

            public static b newBuilder(Location location) {
                return DEFAULT_INSTANCE.toBuilder().j0(location);
            }

            public static Location parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.m(byteBuffer, sVar);
            }

            /* JADX INFO: renamed from: getLeadingDetachedCommentsList, reason: merged with bridge method [inline-methods] */
            public p0 m69getLeadingDetachedCommentsList() {
                return this.leadingDetachedComments_;
            }

            private Location(GeneratedMessageV3.b<?> bVar) {
                super(bVar);
                this.pathMemoizedSerializedSize = -1;
                this.spanMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Location parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (Location) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
            }

            public static Location parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.c(byteString);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
            public Location getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b toBuilder() {
                a aVar = null;
                return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).j0(this);
            }

            public static Location parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.b(byteString, sVar);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b newBuilderForType() {
                return newBuilder();
            }

            public static Location parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.a(bArr);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public b newBuilderForType(GeneratedMessageV3.c cVar) {
                return new b(cVar, null);
            }

            public static Location parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.n(bArr, sVar);
            }

            private Location() {
                this.pathMemoizedSerializedSize = -1;
                this.spanMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = (byte) -1;
                this.path_ = Collections.emptyList();
                this.span_ = Collections.emptyList();
                this.leadingComments_ = "";
                this.trailingComments_ = "";
                this.leadingDetachedComments_ = z.f9193d;
            }

            public static Location parseFrom(InputStream inputStream) throws IOException {
                return (Location) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Location parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (Location) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
            }

            public static Location parseFrom(com.google.protobuf.k kVar) throws IOException {
                return (Location) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
            }

            public static Location parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
                return (Location) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
            }

            private Location(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                                    if (I == 8) {
                                        if ((i11 & 1) != 1) {
                                            this.path_ = new ArrayList();
                                            i11 |= 1;
                                        }
                                        this.path_.add(Integer.valueOf(kVar.w()));
                                    } else if (I == 10) {
                                        int iN = kVar.n(kVar.A());
                                        if ((i11 & 1) != 1 && kVar.d() > 0) {
                                            this.path_ = new ArrayList();
                                            i11 |= 1;
                                        }
                                        while (kVar.d() > 0) {
                                            this.path_.add(Integer.valueOf(kVar.w()));
                                        }
                                        kVar.m(iN);
                                    } else if (I == 16) {
                                        if ((i11 & 2) != 2) {
                                            this.span_ = new ArrayList();
                                            i11 |= 2;
                                        }
                                        this.span_.add(Integer.valueOf(kVar.w()));
                                    } else if (I == 18) {
                                        int iN2 = kVar.n(kVar.A());
                                        if ((i11 & 2) != 2 && kVar.d() > 0) {
                                            this.span_ = new ArrayList();
                                            i11 |= 2;
                                        }
                                        while (kVar.d() > 0) {
                                            this.span_.add(Integer.valueOf(kVar.w()));
                                        }
                                        kVar.m(iN2);
                                    } else if (I == 26) {
                                        ByteString byteStringP = kVar.p();
                                        this.bitField0_ |= 1;
                                        this.leadingComments_ = byteStringP;
                                    } else if (I == 34) {
                                        ByteString byteStringP2 = kVar.p();
                                        this.bitField0_ |= 2;
                                        this.trailingComments_ = byteStringP2;
                                    } else if (I != 50) {
                                        if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                        }
                                    } else {
                                        ByteString byteStringP3 = kVar.p();
                                        if ((i11 & 16) != 16) {
                                            this.leadingDetachedComments_ = new z();
                                            i11 |= 16;
                                        }
                                        this.leadingDetachedComments_.d(byteStringP3);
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
                        if ((i11 & 1) == 1) {
                            this.path_ = Collections.unmodifiableList(this.path_);
                        }
                        if ((i11 & 2) == 2) {
                            this.span_ = Collections.unmodifiableList(this.span_);
                        }
                        if ((i11 & 16) == 16) {
                            this.leadingDetachedComments_ = this.leadingDetachedComments_.w();
                        }
                        this.unknownFields = bVarJ.build();
                        makeExtensionsImmutable();
                    }
                }
            }
        }

        static class a extends com.google.protobuf.c<SourceCodeInfo> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public SourceCodeInfo k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new SourceCodeInfo(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements s {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8626e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private List<Location> f8627f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private q0<Location, Location.b, c> f8628g;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void d0() {
                if ((this.f8626e & 1) != 1) {
                    this.f8627f = new ArrayList(this.f8627f);
                    this.f8626e |= 1;
                }
            }

            private q0<Location, Location.b, c> f0() {
                if (this.f8628g == null) {
                    this.f8628g = new q0<>(this.f8627f, (this.f8626e & 1) == 1, K(), P());
                    this.f8627f = null;
                }
                return this.f8628g;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.V.e(SourceCodeInfo.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public SourceCodeInfo build() {
                SourceCodeInfo sourceCodeInfoB = b();
                if (sourceCodeInfoB.isInitialized()) {
                    return sourceCodeInfoB;
                }
                throw a.AbstractC0172a.D(sourceCodeInfoB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public SourceCodeInfo b() {
                SourceCodeInfo sourceCodeInfo = new SourceCodeInfo(this, (a) null);
                int i11 = this.f8626e;
                q0<Location, Location.b, c> q0Var = this.f8628g;
                if (q0Var == null) {
                    if ((i11 & 1) == 1) {
                        this.f8627f = Collections.unmodifiableList(this.f8627f);
                        this.f8626e &= -2;
                    }
                    sourceCodeInfo.location_ = this.f8627f;
                } else {
                    sourceCodeInfo.location_ = q0Var.d();
                }
                S();
                return sourceCodeInfo;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public SourceCodeInfo getDefaultInstanceForType() {
                return SourceCodeInfo.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.U;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.SourceCodeInfo.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$SourceCodeInfo> r1 = com.google.protobuf.DescriptorProtos.SourceCodeInfo.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$SourceCodeInfo r3 = (com.google.protobuf.DescriptorProtos.SourceCodeInfo) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.i0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$SourceCodeInfo r4 = (com.google.protobuf.DescriptorProtos.SourceCodeInfo) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.i0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.SourceCodeInfo.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$SourceCodeInfo$b");
            }

            public b i0(SourceCodeInfo sourceCodeInfo) {
                if (sourceCodeInfo == SourceCodeInfo.getDefaultInstance()) {
                    return this;
                }
                if (this.f8628g == null) {
                    if (!sourceCodeInfo.location_.isEmpty()) {
                        if (this.f8627f.isEmpty()) {
                            this.f8627f = sourceCodeInfo.location_;
                            this.f8626e &= -2;
                        } else {
                            d0();
                            this.f8627f.addAll(sourceCodeInfo.location_);
                        }
                        T();
                    }
                } else if (!sourceCodeInfo.location_.isEmpty()) {
                    if (this.f8628g.i()) {
                        this.f8628g.e();
                        this.f8628g = null;
                        this.f8627f = sourceCodeInfo.location_;
                        this.f8626e &= -2;
                        this.f8628g = GeneratedMessageV3.alwaysUseFieldBuilders ? f0() : null;
                    } else {
                        this.f8628g.b(sourceCodeInfo.location_);
                    }
                }
                Q(sourceCodeInfo.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof SourceCodeInfo) {
                    return i0((SourceCodeInfo) e0Var);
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

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8627f = Collections.emptyList();
                g0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8627f = Collections.emptyList();
                g0();
            }
        }

        public interface c extends h0 {
        }

        /* synthetic */ SourceCodeInfo(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static SourceCodeInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.U;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static SourceCodeInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SourceCodeInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SourceCodeInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<SourceCodeInfo> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SourceCodeInfo)) {
                return super.equals(obj);
            }
            SourceCodeInfo sourceCodeInfo = (SourceCodeInfo) obj;
            return (getLocationList().equals(sourceCodeInfo.getLocationList())) && this.unknownFields.equals(sourceCodeInfo.unknownFields);
        }

        public Location getLocation(int i11) {
            return this.location_.get(i11);
        }

        public int getLocationCount() {
            return this.location_.size();
        }

        public List<Location> getLocationList() {
            return this.location_;
        }

        public c getLocationOrBuilder(int i11) {
            return this.location_.get(i11);
        }

        public List<? extends c> getLocationOrBuilderList() {
            return this.location_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<SourceCodeInfo> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iE = 0;
            for (int i12 = 0; i12 < this.location_.size(); i12++) {
                iE += CodedOutputStream.E(1, this.location_.get(i12));
            }
            int serializedSize = iE + this.unknownFields.getSerializedSize();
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
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getLocationCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getLocationList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.V.e(SourceCodeInfo.class, b.class);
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
            for (int i11 = 0; i11 < this.location_.size(); i11++) {
                codedOutputStream.A0(1, this.location_.get(i11));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ SourceCodeInfo(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(SourceCodeInfo sourceCodeInfo) {
            return DEFAULT_INSTANCE.toBuilder().i0(sourceCodeInfo);
        }

        public static SourceCodeInfo parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private SourceCodeInfo(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SourceCodeInfo parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (SourceCodeInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static SourceCodeInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public SourceCodeInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
        }

        public static SourceCodeInfo parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private SourceCodeInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.location_ = Collections.emptyList();
        }

        public static SourceCodeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static SourceCodeInfo parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static SourceCodeInfo parseFrom(InputStream inputStream) throws IOException {
            return (SourceCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private SourceCodeInfo(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                if (z11) {
                    break;
                }
                try {
                    try {
                        int I = kVar.I();
                        if (I != 0) {
                            if (I != 10) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if (!(z12 & true)) {
                                    this.location_ = new ArrayList();
                                    z12 |= true;
                                }
                                this.location_.add((Location) kVar.y(Location.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if (z12 & true) {
                        this.location_ = Collections.unmodifiableList(this.location_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static SourceCodeInfo parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (SourceCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static SourceCodeInfo parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (SourceCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static SourceCodeInfo parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (SourceCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class UninterpretedOption extends GeneratedMessageV3 implements t {
        public static final int AGGREGATE_VALUE_FIELD_NUMBER = 8;
        public static final int DOUBLE_VALUE_FIELD_NUMBER = 6;
        public static final int IDENTIFIER_VALUE_FIELD_NUMBER = 3;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int NEGATIVE_INT_VALUE_FIELD_NUMBER = 5;
        public static final int POSITIVE_INT_VALUE_FIELD_NUMBER = 4;
        public static final int STRING_VALUE_FIELD_NUMBER = 7;
        private static final long serialVersionUID = 0;
        private volatile Object aggregateValue_;
        private int bitField0_;
        private double doubleValue_;
        private volatile Object identifierValue_;
        private byte memoizedIsInitialized;
        private List<NamePart> name_;
        private long negativeIntValue_;
        private long positiveIntValue_;
        private ByteString stringValue_;
        private static final UninterpretedOption DEFAULT_INSTANCE = new UninterpretedOption();

        @Deprecated
        public static final m0<UninterpretedOption> PARSER = new a();

        public static final class NamePart extends GeneratedMessageV3 implements c {
            public static final int IS_EXTENSION_FIELD_NUMBER = 2;
            public static final int NAME_PART_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int bitField0_;
            private boolean isExtension_;
            private byte memoizedIsInitialized;
            private volatile Object namePart_;
            private static final NamePart DEFAULT_INSTANCE = new NamePart();

            @Deprecated
            public static final m0<NamePart> PARSER = new a();

            static class a extends com.google.protobuf.c<NamePart> {
                a() {
                }

                @Override // com.google.protobuf.m0
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public NamePart k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                    return new NamePart(kVar, sVar, null);
                }
            }

            public static final class b extends GeneratedMessageV3.b<b> implements c {

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f8629e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private Object f8630f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private boolean f8631g;

                /* synthetic */ b(a aVar) {
                    this();
                }

                private void e0() {
                    boolean z11 = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                protected GeneratedMessageV3.e M() {
                    return DescriptorProtos.T.e(NamePart.class, b.class);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
                public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.c(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
                public NamePart build() {
                    NamePart namePartB = b();
                    if (namePartB.isInitialized()) {
                        return namePartB;
                    }
                    throw a.AbstractC0172a.D(namePartB);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
                public NamePart b() {
                    NamePart namePart = new NamePart(this, (a) null);
                    int i11 = this.f8629e;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    namePart.namePart_ = this.f8630f;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    namePart.isExtension_ = this.f8631g;
                    namePart.bitField0_ = i12;
                    S();
                    return namePart;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
                public b o() {
                    return (b) super.o();
                }

                @Override // com.google.protobuf.g0, com.google.protobuf.h0
                /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
                public NamePart getDefaultInstanceForType() {
                    return NamePart.getDefaultInstance();
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public com.google.protobuf.DescriptorProtos.UninterpretedOption.NamePart.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$UninterpretedOption$NamePart> r1 = com.google.protobuf.DescriptorProtos.UninterpretedOption.NamePart.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        com.google.protobuf.DescriptorProtos$UninterpretedOption$NamePart r3 = (com.google.protobuf.DescriptorProtos.UninterpretedOption.NamePart) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.g0(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1f
                    L11:
                        r3 = move-exception
                        com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                        com.google.protobuf.DescriptorProtos$UninterpretedOption$NamePart r4 = (com.google.protobuf.DescriptorProtos.UninterpretedOption.NamePart) r4     // Catch: java.lang.Throwable -> Lf
                        java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                        throw r3     // Catch: java.lang.Throwable -> L1d
                    L1d:
                        r3 = move-exception
                        r0 = r4
                    L1f:
                        if (r0 == 0) goto L24
                        r2.g0(r0)
                    L24:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.UninterpretedOption.NamePart.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$UninterpretedOption$NamePart$b");
                }

                public b g0(NamePart namePart) {
                    if (namePart == NamePart.getDefaultInstance()) {
                        return this;
                    }
                    if (namePart.hasNamePart()) {
                        this.f8629e |= 1;
                        this.f8630f = namePart.namePart_;
                        T();
                    }
                    if (namePart.hasIsExtension()) {
                        k0(namePart.getIsExtension());
                    }
                    Q(namePart.unknownFields);
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
                public Descriptors.b getDescriptorForType() {
                    return DescriptorProtos.S;
                }

                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
                public b x(e0 e0Var) {
                    if (e0Var instanceof NamePart) {
                        return g0((NamePart) e0Var);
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

                public b k0(boolean z11) {
                    this.f8629e |= 2;
                    this.f8631g = z11;
                    T();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
                public final b a0(b1 b1Var) {
                    return (b) super.a0(b1Var);
                }

                /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                    this(cVar);
                }

                private b() {
                    this.f8630f = "";
                    e0();
                }

                private b(GeneratedMessageV3.c cVar) {
                    super(cVar);
                    this.f8630f = "";
                    e0();
                }
            }

            /* synthetic */ NamePart(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
                this(kVar, sVar);
            }

            public static NamePart getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.b getDescriptor() {
                return DescriptorProtos.S;
            }

            public static b newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static NamePart parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (NamePart) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static NamePart parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.j(byteBuffer);
            }

            public static m0<NamePart> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof NamePart)) {
                    return super.equals(obj);
                }
                NamePart namePart = (NamePart) obj;
                boolean z11 = hasNamePart() == namePart.hasNamePart();
                if (hasNamePart()) {
                    z11 = z11 && getNamePart().equals(namePart.getNamePart());
                }
                boolean z12 = z11 && hasIsExtension() == namePart.hasIsExtension();
                if (hasIsExtension()) {
                    z12 = z12 && getIsExtension() == namePart.getIsExtension();
                }
                return z12 && this.unknownFields.equals(namePart.unknownFields);
            }

            public boolean getIsExtension() {
                return this.isExtension_;
            }

            public String getNamePart() {
                Object obj = this.namePart_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.namePart_ = stringUtf8;
                }
                return stringUtf8;
            }

            public ByteString getNamePartBytes() {
                Object obj = this.namePart_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.namePart_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public m0<NamePart> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
            public int getSerializedSize() {
                int i11 = this.memoizedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iComputeStringSize = (this.bitField0_ & 1) == 1 ? 0 + GeneratedMessageV3.computeStringSize(1, this.namePart_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    iComputeStringSize += CodedOutputStream.e(2, this.isExtension_);
                }
                int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
            public final b1 getUnknownFields() {
                return this.unknownFields;
            }

            public boolean hasIsExtension() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasNamePart() {
                return (this.bitField0_ & 1) == 1;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i11 = this.memoizedHashCode;
                if (i11 != 0) {
                    return i11;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasNamePart()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getNamePart().hashCode();
                }
                if (hasIsExtension()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + w.d(getIsExtension());
                }
                int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
                return DescriptorProtos.T.e(NamePart.class, b.class);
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
                if (!hasNamePart()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
                if (hasIsExtension()) {
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if ((this.bitField0_ & 1) == 1) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.namePart_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.e0(2, this.isExtension_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            /* synthetic */ NamePart(GeneratedMessageV3.b bVar, a aVar) {
                this(bVar);
            }

            public static b newBuilder(NamePart namePart) {
                return DEFAULT_INSTANCE.toBuilder().g0(namePart);
            }

            public static NamePart parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.m(byteBuffer, sVar);
            }

            private NamePart(GeneratedMessageV3.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static NamePart parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (NamePart) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
            }

            public static NamePart parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.c(byteString);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
            public NamePart getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b toBuilder() {
                a aVar = null;
                return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).g0(this);
            }

            public static NamePart parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.b(byteString, sVar);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b newBuilderForType() {
                return newBuilder();
            }

            private NamePart() {
                this.memoizedIsInitialized = (byte) -1;
                this.namePart_ = "";
                this.isExtension_ = false;
            }

            public static NamePart parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.a(bArr);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public b newBuilderForType(GeneratedMessageV3.c cVar) {
                return new b(cVar, null);
            }

            public static NamePart parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return PARSER.n(bArr, sVar);
            }

            public static NamePart parseFrom(InputStream inputStream) throws IOException {
                return (NamePart) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            private NamePart(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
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
                                    ByteString byteStringP = kVar.p();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.namePart_ = byteStringP;
                                } else if (I != 16) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    this.bitField0_ |= 2;
                                    this.isExtension_ = kVar.o();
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

            public static NamePart parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
                return (NamePart) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
            }

            public static NamePart parseFrom(com.google.protobuf.k kVar) throws IOException {
                return (NamePart) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
            }

            public static NamePart parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
                return (NamePart) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
            }
        }

        static class a extends com.google.protobuf.c<UninterpretedOption> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public UninterpretedOption k(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
                return new UninterpretedOption(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements t {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8632e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private List<NamePart> f8633f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private q0<NamePart, NamePart.b, c> f8634g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private Object f8635i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private long f8636k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private long f8637o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private double f8638p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private ByteString f8639q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private Object f8640r;

            /* synthetic */ b(a aVar) {
                this();
            }

            private void d0() {
                if ((this.f8632e & 1) != 1) {
                    this.f8633f = new ArrayList(this.f8633f);
                    this.f8632e |= 1;
                }
            }

            private q0<NamePart, NamePart.b, c> f0() {
                if (this.f8634g == null) {
                    this.f8634g = new q0<>(this.f8633f, (this.f8632e & 1) == 1, K(), P());
                    this.f8633f = null;
                }
                return this.f8634g;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return DescriptorProtos.R.e(UninterpretedOption.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public UninterpretedOption build() {
                UninterpretedOption uninterpretedOptionB = b();
                if (uninterpretedOptionB.isInitialized()) {
                    return uninterpretedOptionB;
                }
                throw a.AbstractC0172a.D(uninterpretedOptionB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public UninterpretedOption b() {
                UninterpretedOption uninterpretedOption = new UninterpretedOption(this, (a) null);
                int i11 = this.f8632e;
                q0<NamePart, NamePart.b, c> q0Var = this.f8634g;
                if (q0Var == null) {
                    if ((i11 & 1) == 1) {
                        this.f8633f = Collections.unmodifiableList(this.f8633f);
                        this.f8632e &= -2;
                    }
                    uninterpretedOption.name_ = this.f8633f;
                } else {
                    uninterpretedOption.name_ = q0Var.d();
                }
                int i12 = (i11 & 2) != 2 ? 0 : 1;
                uninterpretedOption.identifierValue_ = this.f8635i;
                if ((i11 & 4) == 4) {
                    i12 |= 2;
                }
                uninterpretedOption.positiveIntValue_ = this.f8636k;
                if ((i11 & 8) == 8) {
                    i12 |= 4;
                }
                uninterpretedOption.negativeIntValue_ = this.f8637o;
                if ((i11 & 16) == 16) {
                    i12 |= 8;
                }
                uninterpretedOption.doubleValue_ = this.f8638p;
                if ((i11 & 32) == 32) {
                    i12 |= 16;
                }
                uninterpretedOption.stringValue_ = this.f8639q;
                if ((i11 & 64) == 64) {
                    i12 |= 32;
                }
                uninterpretedOption.aggregateValue_ = this.f8640r;
                uninterpretedOption.bitField0_ = i12;
                S();
                return uninterpretedOption;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public UninterpretedOption getDefaultInstanceForType() {
                return UninterpretedOption.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return DescriptorProtos.Q;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.DescriptorProtos.UninterpretedOption.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.DescriptorProtos$UninterpretedOption> r1 = com.google.protobuf.DescriptorProtos.UninterpretedOption.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.DescriptorProtos$UninterpretedOption r3 = (com.google.protobuf.DescriptorProtos.UninterpretedOption) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.i0(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.google.protobuf.f0 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.google.protobuf.DescriptorProtos$UninterpretedOption r4 = (com.google.protobuf.DescriptorProtos.UninterpretedOption) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.i0(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.DescriptorProtos.UninterpretedOption.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.DescriptorProtos$UninterpretedOption$b");
            }

            public b i0(UninterpretedOption uninterpretedOption) {
                if (uninterpretedOption == UninterpretedOption.getDefaultInstance()) {
                    return this;
                }
                if (this.f8634g == null) {
                    if (!uninterpretedOption.name_.isEmpty()) {
                        if (this.f8633f.isEmpty()) {
                            this.f8633f = uninterpretedOption.name_;
                            this.f8632e &= -2;
                        } else {
                            d0();
                            this.f8633f.addAll(uninterpretedOption.name_);
                        }
                        T();
                    }
                } else if (!uninterpretedOption.name_.isEmpty()) {
                    if (this.f8634g.i()) {
                        this.f8634g.e();
                        this.f8634g = null;
                        this.f8633f = uninterpretedOption.name_;
                        this.f8632e &= -2;
                        this.f8634g = GeneratedMessageV3.alwaysUseFieldBuilders ? f0() : null;
                    } else {
                        this.f8634g.b(uninterpretedOption.name_);
                    }
                }
                if (uninterpretedOption.hasIdentifierValue()) {
                    this.f8632e |= 2;
                    this.f8635i = uninterpretedOption.identifierValue_;
                    T();
                }
                if (uninterpretedOption.hasPositiveIntValue()) {
                    o0(uninterpretedOption.getPositiveIntValue());
                }
                if (uninterpretedOption.hasNegativeIntValue()) {
                    n0(uninterpretedOption.getNegativeIntValue());
                }
                if (uninterpretedOption.hasDoubleValue()) {
                    l0(uninterpretedOption.getDoubleValue());
                }
                if (uninterpretedOption.hasStringValue()) {
                    p0(uninterpretedOption.getStringValue());
                }
                if (uninterpretedOption.hasAggregateValue()) {
                    this.f8632e |= 64;
                    this.f8640r = uninterpretedOption.aggregateValue_;
                    T();
                }
                Q(uninterpretedOption.unknownFields);
                T();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof UninterpretedOption) {
                    return i0((UninterpretedOption) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
            public final b Q(b1 b1Var) {
                return (b) super.Q(b1Var);
            }

            public b l0(double d11) {
                this.f8632e |= 16;
                this.f8638p = d11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.e0(fieldDescriptor, obj);
            }

            public b n0(long j11) {
                this.f8632e |= 8;
                this.f8637o = j11;
                T();
                return this;
            }

            public b o0(long j11) {
                this.f8632e |= 4;
                this.f8636k = j11;
                T();
                return this;
            }

            public b p0(ByteString byteString) {
                byteString.getClass();
                this.f8632e |= 32;
                this.f8639q = byteString;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private b() {
                this.f8633f = Collections.emptyList();
                this.f8635i = "";
                this.f8639q = ByteString.EMPTY;
                this.f8640r = "";
                g0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8633f = Collections.emptyList();
                this.f8635i = "";
                this.f8639q = ByteString.EMPTY;
                this.f8640r = "";
                g0();
            }
        }

        public interface c extends h0 {
        }

        /* synthetic */ UninterpretedOption(com.google.protobuf.k kVar, com.google.protobuf.s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static UninterpretedOption getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return DescriptorProtos.Q;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static UninterpretedOption parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (UninterpretedOption) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UninterpretedOption parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<UninterpretedOption> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UninterpretedOption)) {
                return super.equals(obj);
            }
            UninterpretedOption uninterpretedOption = (UninterpretedOption) obj;
            boolean z11 = (getNameList().equals(uninterpretedOption.getNameList())) && hasIdentifierValue() == uninterpretedOption.hasIdentifierValue();
            if (hasIdentifierValue()) {
                z11 = z11 && getIdentifierValue().equals(uninterpretedOption.getIdentifierValue());
            }
            boolean z12 = z11 && hasPositiveIntValue() == uninterpretedOption.hasPositiveIntValue();
            if (hasPositiveIntValue()) {
                z12 = z12 && getPositiveIntValue() == uninterpretedOption.getPositiveIntValue();
            }
            boolean z13 = z12 && hasNegativeIntValue() == uninterpretedOption.hasNegativeIntValue();
            if (hasNegativeIntValue()) {
                z13 = z13 && getNegativeIntValue() == uninterpretedOption.getNegativeIntValue();
            }
            boolean z14 = z13 && hasDoubleValue() == uninterpretedOption.hasDoubleValue();
            if (hasDoubleValue()) {
                z14 = z14 && Double.doubleToLongBits(getDoubleValue()) == Double.doubleToLongBits(uninterpretedOption.getDoubleValue());
            }
            boolean z15 = z14 && hasStringValue() == uninterpretedOption.hasStringValue();
            if (hasStringValue()) {
                z15 = z15 && getStringValue().equals(uninterpretedOption.getStringValue());
            }
            boolean z16 = z15 && hasAggregateValue() == uninterpretedOption.hasAggregateValue();
            if (hasAggregateValue()) {
                z16 = z16 && getAggregateValue().equals(uninterpretedOption.getAggregateValue());
            }
            return z16 && this.unknownFields.equals(uninterpretedOption.unknownFields);
        }

        public String getAggregateValue() {
            Object obj = this.aggregateValue_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.aggregateValue_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getAggregateValueBytes() {
            Object obj = this.aggregateValue_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.aggregateValue_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public double getDoubleValue() {
            return this.doubleValue_;
        }

        public String getIdentifierValue() {
            Object obj = this.identifierValue_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.identifierValue_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getIdentifierValueBytes() {
            Object obj = this.identifierValue_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.identifierValue_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public NamePart getName(int i11) {
            return this.name_.get(i11);
        }

        public int getNameCount() {
            return this.name_.size();
        }

        public List<NamePart> getNameList() {
            return this.name_;
        }

        public c getNameOrBuilder(int i11) {
            return this.name_.get(i11);
        }

        public List<? extends c> getNameOrBuilderList() {
            return this.name_;
        }

        public long getNegativeIntValue() {
            return this.negativeIntValue_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<UninterpretedOption> getParserForType() {
            return PARSER;
        }

        public long getPositiveIntValue() {
            return this.positiveIntValue_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = 0;
            for (int i12 = 0; i12 < this.name_.size(); i12++) {
                iComputeStringSize += CodedOutputStream.E(2, this.name_.get(i12));
            }
            if ((this.bitField0_ & 1) == 1) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.identifierValue_);
            }
            if ((this.bitField0_ & 2) == 2) {
                iComputeStringSize += CodedOutputStream.S(4, this.positiveIntValue_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iComputeStringSize += CodedOutputStream.x(5, this.negativeIntValue_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iComputeStringSize += CodedOutputStream.j(6, this.doubleValue_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iComputeStringSize += CodedOutputStream.h(7, this.stringValue_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(8, this.aggregateValue_);
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public ByteString getStringValue() {
            return this.stringValue_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasAggregateValue() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasDoubleValue() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasIdentifierValue() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasNegativeIntValue() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasPositiveIntValue() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasStringValue() {
            return (this.bitField0_ & 16) == 16;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getNameCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getNameList().hashCode();
            }
            if (hasIdentifierValue()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getIdentifierValue().hashCode();
            }
            if (hasPositiveIntValue()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + w.i(getPositiveIntValue());
            }
            if (hasNegativeIntValue()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + w.i(getNegativeIntValue());
            }
            if (hasDoubleValue()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + w.i(Double.doubleToLongBits(getDoubleValue()));
            }
            if (hasStringValue()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getStringValue().hashCode();
            }
            if (hasAggregateValue()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + getAggregateValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return DescriptorProtos.R.e(UninterpretedOption.class, b.class);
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
            for (int i11 = 0; i11 < getNameCount(); i11++) {
                if (!getName(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            for (int i11 = 0; i11 < this.name_.size(); i11++) {
                codedOutputStream.A0(2, this.name_.get(i11));
            }
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.identifierValue_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.O0(4, this.positiveIntValue_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.y0(5, this.negativeIntValue_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.k0(6, this.doubleValue_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.i0(7, this.stringValue_);
            }
            if ((this.bitField0_ & 32) == 32) {
                GeneratedMessageV3.writeString(codedOutputStream, 8, this.aggregateValue_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ UninterpretedOption(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(UninterpretedOption uninterpretedOption) {
            return DEFAULT_INSTANCE.toBuilder().i0(uninterpretedOption);
        }

        public static UninterpretedOption parseFrom(ByteBuffer byteBuffer, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private UninterpretedOption(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static UninterpretedOption parseDelimitedFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (UninterpretedOption) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static UninterpretedOption parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public UninterpretedOption getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
        }

        public static UninterpretedOption parseFrom(ByteString byteString, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private UninterpretedOption() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = Collections.emptyList();
            this.identifierValue_ = "";
            this.positiveIntValue_ = 0L;
            this.negativeIntValue_ = 0L;
            this.doubleValue_ = 0.0d;
            this.stringValue_ = ByteString.EMPTY;
            this.aggregateValue_ = "";
        }

        public static UninterpretedOption parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static UninterpretedOption parseFrom(byte[] bArr, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static UninterpretedOption parseFrom(InputStream inputStream) throws IOException {
            return (UninterpretedOption) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UninterpretedOption parseFrom(InputStream inputStream, com.google.protobuf.s sVar) throws IOException {
            return (UninterpretedOption) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static UninterpretedOption parseFrom(com.google.protobuf.k kVar) throws IOException {
            return (UninterpretedOption) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static UninterpretedOption parseFrom(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws IOException {
            return (UninterpretedOption) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }

        private UninterpretedOption(com.google.protobuf.k kVar, com.google.protobuf.s sVar) throws InvalidProtocolBufferException {
            this();
            sVar.getClass();
            b1.b bVarJ = b1.j();
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                if (z11) {
                    break;
                }
                try {
                    try {
                        try {
                            int I = kVar.I();
                            if (I != 0) {
                                if (I == 18) {
                                    if (!(z12 & true)) {
                                        this.name_ = new ArrayList();
                                        z12 |= true;
                                    }
                                    this.name_.add((NamePart) kVar.y(NamePart.PARSER, sVar));
                                } else if (I == 26) {
                                    ByteString byteStringP = kVar.p();
                                    this.bitField0_ |= 1;
                                    this.identifierValue_ = byteStringP;
                                } else if (I == 32) {
                                    this.bitField0_ |= 2;
                                    this.positiveIntValue_ = kVar.K();
                                } else if (I == 40) {
                                    this.bitField0_ |= 4;
                                    this.negativeIntValue_ = kVar.x();
                                } else if (I == 49) {
                                    this.bitField0_ |= 8;
                                    this.doubleValue_ = kVar.q();
                                } else if (I == 58) {
                                    this.bitField0_ |= 16;
                                    this.stringValue_ = kVar.p();
                                } else if (I != 66) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    ByteString byteStringP2 = kVar.p();
                                    this.bitField0_ = 32 | this.bitField0_;
                                    this.aggregateValue_ = byteStringP2;
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if (z12 & true) {
                        this.name_ = Collections.unmodifiableList(this.name_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }
    }

    static class a implements Descriptors.FileDescriptor.a {
        a() {
        }

        @Override // com.google.protobuf.Descriptors.FileDescriptor.a
        public com.google.protobuf.q a(Descriptors.FileDescriptor fileDescriptor) {
            Descriptors.FileDescriptor unused = DescriptorProtos.f8446c0 = fileDescriptor;
            return null;
        }
    }

    public interface b extends h0 {
    }

    public interface c extends h0 {
    }

    public interface d extends h0 {
    }

    public interface e extends h0 {
    }

    public interface f extends h0 {
    }

    public interface g extends h0 {
    }

    public interface h extends h0 {
    }

    public interface i extends h0 {
    }

    public interface j extends h0 {
    }

    public interface k extends h0 {
    }

    public interface l extends h0 {
    }

    public interface m extends h0 {
    }

    public interface n extends h0 {
    }

    public interface o extends h0 {
    }

    public interface p extends h0 {
    }

    public interface q extends h0 {
    }

    public interface r extends h0 {
    }

    public interface s extends h0 {
    }

    public interface t extends h0 {
    }

    static {
        Descriptors.FileDescriptor.r(new String[]{"\n google/protobuf/descriptor.proto\u0012\u000fgoogle.protobuf\"G\n\u0011FileDescriptorSet\u00122\n\u0004file\u0018\u0001 \u0003(\u000b2$.google.protobuf.FileDescriptorProto\"Û\u0003\n\u0013FileDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000f\n\u0007package\u0018\u0002 \u0001(\t\u0012\u0012\n\ndependency\u0018\u0003 \u0003(\t\u0012\u0019\n\u0011public_dependency\u0018\n \u0003(\u0005\u0012\u0017\n\u000fweak_dependency\u0018\u000b \u0003(\u0005\u00126\n\fmessage_type\u0018\u0004 \u0003(\u000b2 .google.protobuf.DescriptorProto\u00127\n\tenum_type\u0018\u0005 \u0003(\u000b2$.google.protobuf.EnumDescriptorProto\u00128\n\u0007service\u0018\u0006 \u0003(\u000b2'.google.protobuf.ServiceDescriptorProto\u00128\n\textension\u0018\u0007 \u0003(\u000b2%.google.protobuf.FieldDescriptorProto\u0012-\n\u0007options\u0018\b \u0001(\u000b2\u001c.google.protobuf.FileOptions\u00129\n\u0010source_code_info\u0018\t \u0001(\u000b2\u001f.google.protobuf.SourceCodeInfo\u0012\u000e\n\u0006syntax\u0018\f \u0001(\t\"©\u0005\n\u000fDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u00124\n\u0005field\u0018\u0002 \u0003(\u000b2%.google.protobuf.FieldDescriptorProto\u00128\n\textension\u0018\u0006 \u0003(\u000b2%.google.protobuf.FieldDescriptorProto\u00125\n\u000bnested_type\u0018\u0003 \u0003(\u000b2 .google.protobuf.DescriptorProto\u00127\n\tenum_type\u0018\u0004 \u0003(\u000b2$.google.protobuf.EnumDescriptorProto\u0012H\n\u000fextension_range\u0018\u0005 \u0003(\u000b2/.google.protobuf.DescriptorProto.ExtensionRange\u00129\n\noneof_decl\u0018\b \u0003(\u000b2%.google.protobuf.OneofDescriptorProto\u00120\n\u0007options\u0018\u0007 \u0001(\u000b2\u001f.google.protobuf.MessageOptions\u0012F\n\u000ereserved_range\u0018\t \u0003(\u000b2..google.protobuf.DescriptorProto.ReservedRange\u0012\u0015\n\rreserved_name\u0018\n \u0003(\t\u001ae\n\u000eExtensionRange\u0012\r\n\u0005start\u0018\u0001 \u0001(\u0005\u0012\u000b\n\u0003end\u0018\u0002 \u0001(\u0005\u00127\n\u0007options\u0018\u0003 \u0001(\u000b2&.google.protobuf.ExtensionRangeOptions\u001a+\n\rReservedRange\u0012\r\n\u0005start\u0018\u0001 \u0001(\u0005\u0012\u000b\n\u0003end\u0018\u0002 \u0001(\u0005\"g\n\u0015ExtensionRangeOptions\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"¼\u0005\n\u0014FieldDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006number\u0018\u0003 \u0001(\u0005\u0012:\n\u0005label\u0018\u0004 \u0001(\u000e2+.google.protobuf.FieldDescriptorProto.Label\u00128\n\u0004type\u0018\u0005 \u0001(\u000e2*.google.protobuf.FieldDescriptorProto.Type\u0012\u0011\n\ttype_name\u0018\u0006 \u0001(\t\u0012\u0010\n\bextendee\u0018\u0002 \u0001(\t\u0012\u0015\n\rdefault_value\u0018\u0007 \u0001(\t\u0012\u0013\n\u000boneof_index\u0018\t \u0001(\u0005\u0012\u0011\n\tjson_name\u0018\n \u0001(\t\u0012.\n\u0007options\u0018\b \u0001(\u000b2\u001d.google.protobuf.FieldOptions\"¶\u0002\n\u0004Type\u0012\u000f\n\u000bTYPE_DOUBLE\u0010\u0001\u0012\u000e\n\nTYPE_FLOAT\u0010\u0002\u0012\u000e\n\nTYPE_INT64\u0010\u0003\u0012\u000f\n\u000bTYPE_UINT64\u0010\u0004\u0012\u000e\n\nTYPE_INT32\u0010\u0005\u0012\u0010\n\fTYPE_FIXED64\u0010\u0006\u0012\u0010\n\fTYPE_FIXED32\u0010\u0007\u0012\r\n\tTYPE_BOOL\u0010\b\u0012\u000f\n\u000bTYPE_STRING\u0010\t\u0012\u000e\n\nTYPE_GROUP\u0010\n\u0012\u0010\n\fTYPE_MESSAGE\u0010\u000b\u0012\u000e\n\nTYPE_BYTES\u0010\f\u0012\u000f\n\u000bTYPE_UINT32\u0010\r\u0012\r\n\tTYPE_ENUM\u0010\u000e\u0012\u0011\n\rTYPE_SFIXED32\u0010\u000f\u0012\u0011\n\rTYPE_SFIXED64\u0010\u0010\u0012\u000f\n\u000bTYPE_SINT32\u0010\u0011\u0012\u000f\n\u000bTYPE_SINT64\u0010\u0012\"C\n\u0005Label\u0012\u0012\n\u000eLABEL_OPTIONAL\u0010\u0001\u0012\u0012\n\u000eLABEL_REQUIRED\u0010\u0002\u0012\u0012\n\u000eLABEL_REPEATED\u0010\u0003\"T\n\u0014OneofDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012.\n\u0007options\u0018\u0002 \u0001(\u000b2\u001d.google.protobuf.OneofOptions\"¤\u0002\n\u0013EnumDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u00128\n\u0005value\u0018\u0002 \u0003(\u000b2).google.protobuf.EnumValueDescriptorProto\u0012-\n\u0007options\u0018\u0003 \u0001(\u000b2\u001c.google.protobuf.EnumOptions\u0012N\n\u000ereserved_range\u0018\u0004 \u0003(\u000b26.google.protobuf.EnumDescriptorProto.EnumReservedRange\u0012\u0015\n\rreserved_name\u0018\u0005 \u0003(\t\u001a/\n\u0011EnumReservedRange\u0012\r\n\u0005start\u0018\u0001 \u0001(\u0005\u0012\u000b\n\u0003end\u0018\u0002 \u0001(\u0005\"l\n\u0018EnumValueDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006number\u0018\u0002 \u0001(\u0005\u00122\n\u0007options\u0018\u0003 \u0001(\u000b2!.google.protobuf.EnumValueOptions\"\u0090\u0001\n\u0016ServiceDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u00126\n\u0006method\u0018\u0002 \u0003(\u000b2&.google.protobuf.MethodDescriptorProto\u00120\n\u0007options\u0018\u0003 \u0001(\u000b2\u001f.google.protobuf.ServiceOptions\"Á\u0001\n\u0015MethodDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0012\n\ninput_type\u0018\u0002 \u0001(\t\u0012\u0013\n\u000boutput_type\u0018\u0003 \u0001(\t\u0012/\n\u0007options\u0018\u0004 \u0001(\u000b2\u001e.google.protobuf.MethodOptions\u0012\u001f\n\u0010client_streaming\u0018\u0005 \u0001(\b:\u0005false\u0012\u001f\n\u0010server_streaming\u0018\u0006 \u0001(\b:\u0005false\"¦\u0006\n\u000bFileOptions\u0012\u0014\n\fjava_package\u0018\u0001 \u0001(\t\u0012\u001c\n\u0014java_outer_classname\u0018\b \u0001(\t\u0012\"\n\u0013java_multiple_files\u0018\n \u0001(\b:\u0005false\u0012)\n\u001djava_generate_equals_and_hash\u0018\u0014 \u0001(\bB\u0002\u0018\u0001\u0012%\n\u0016java_string_check_utf8\u0018\u001b \u0001(\b:\u0005false\u0012F\n\foptimize_for\u0018\t \u0001(\u000e2).google.protobuf.FileOptions.OptimizeMode:\u0005SPEED\u0012\u0012\n\ngo_package\u0018\u000b \u0001(\t\u0012\"\n\u0013cc_generic_services\u0018\u0010 \u0001(\b:\u0005false\u0012$\n\u0015java_generic_services\u0018\u0011 \u0001(\b:\u0005false\u0012\"\n\u0013py_generic_services\u0018\u0012 \u0001(\b:\u0005false\u0012#\n\u0014php_generic_services\u0018* \u0001(\b:\u0005false\u0012\u0019\n\ndeprecated\u0018\u0017 \u0001(\b:\u0005false\u0012\u001f\n\u0010cc_enable_arenas\u0018\u001f \u0001(\b:\u0005false\u0012\u0019\n\u0011objc_class_prefix\u0018$ \u0001(\t\u0012\u0018\n\u0010csharp_namespace\u0018% \u0001(\t\u0012\u0014\n\fswift_prefix\u0018' \u0001(\t\u0012\u0018\n\u0010php_class_prefix\u0018( \u0001(\t\u0012\u0015\n\rphp_namespace\u0018) \u0001(\t\u0012\u001e\n\u0016php_metadata_namespace\u0018, \u0001(\t\u0012\u0014\n\fruby_package\u0018- \u0001(\t\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption\":\n\fOptimizeMode\u0012\t\n\u0005SPEED\u0010\u0001\u0012\r\n\tCODE_SIZE\u0010\u0002\u0012\u0010\n\fLITE_RUNTIME\u0010\u0003*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b&\u0010'\"ò\u0001\n\u000eMessageOptions\u0012&\n\u0017message_set_wire_format\u0018\u0001 \u0001(\b:\u0005false\u0012.\n\u001fno_standard_descriptor_accessor\u0018\u0002 \u0001(\b:\u0005false\u0012\u0019\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005false\u0012\u0011\n\tmap_entry\u0018\u0007 \u0001(\b\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\b\u0010\tJ\u0004\b\t\u0010\n\"\u009e\u0003\n\fFieldOptions\u0012:\n\u0005ctype\u0018\u0001 \u0001(\u000e2#.google.protobuf.FieldOptions.CType:\u0006STRING\u0012\u000e\n\u0006packed\u0018\u0002 \u0001(\b\u0012?\n\u0006jstype\u0018\u0006 \u0001(\u000e2$.google.protobuf.FieldOptions.JSType:\tJS_NORMAL\u0012\u0013\n\u0004lazy\u0018\u0005 \u0001(\b:\u0005false\u0012\u0019\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005false\u0012\u0013\n\u0004weak\u0018\n \u0001(\b:\u0005false\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption\"/\n\u0005CType\u0012\n\n\u0006STRING\u0010\u0000\u0012\b\n\u0004CORD\u0010\u0001\u0012\u0010\n\fSTRING_PIECE\u0010\u0002\"5\n\u0006JSType\u0012\r\n\tJS_NORMAL\u0010\u0000\u0012\r\n\tJS_STRING\u0010\u0001\u0012\r\n\tJS_NUMBER\u0010\u0002*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\u0004\u0010\u0005\"^\n\fOneofOptions\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"\u0093\u0001\n\u000bEnumOptions\u0012\u0013\n\u000ballow_alias\u0018\u0002 \u0001(\b\u0012\u0019\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005false\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\u0005\u0010\u0006\"}\n\u0010EnumValueOptions\u0012\u0019\n\ndeprecated\u0018\u0001 \u0001(\b:\u0005false\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"{\n\u000eServiceOptions\u0012\u0019\n\ndeprecated\u0018! \u0001(\b:\u0005false\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"\u00ad\u0002\n\rMethodOptions\u0012\u0019\n\ndeprecated\u0018! \u0001(\b:\u0005false\u0012_\n\u0011idempotency_level\u0018\" \u0001(\u000e2/.google.protobuf.MethodOptions.IdempotencyLevel:\u0013IDEMPOTENCY_UNKNOWN\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption\"P\n\u0010IdempotencyLevel\u0012\u0017\n\u0013IDEMPOTENCY_UNKNOWN\u0010\u0000\u0012\u0013\n\u000fNO_SIDE_EFFECTS\u0010\u0001\u0012\u000e\n\nIDEMPOTENT\u0010\u0002*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"\u009e\u0002\n\u0013UninterpretedOption\u0012;\n\u0004name\u0018\u0002 \u0003(\u000b2-.google.protobuf.UninterpretedOption.NamePart\u0012\u0018\n\u0010identifier_value\u0018\u0003 \u0001(\t\u0012\u001a\n\u0012positive_int_value\u0018\u0004 \u0001(\u0004\u0012\u001a\n\u0012negative_int_value\u0018\u0005 \u0001(\u0003\u0012\u0014\n\fdouble_value\u0018\u0006 \u0001(\u0001\u0012\u0014\n\fstring_value\u0018\u0007 \u0001(\f\u0012\u0017\n\u000faggregate_value\u0018\b \u0001(\t\u001a3\n\bNamePart\u0012\u0011\n\tname_part\u0018\u0001 \u0002(\t\u0012\u0014\n\fis_extension\u0018\u0002 \u0002(\b\"Õ\u0001\n\u000eSourceCodeInfo\u0012:\n\blocation\u0018\u0001 \u0003(\u000b2(.google.protobuf.SourceCodeInfo.Location\u001a\u0086\u0001\n\bLocation\u0012\u0010\n\u0004path\u0018\u0001 \u0003(\u0005B\u0002\u0010\u0001\u0012\u0010\n\u0004span\u0018\u0002 \u0003(\u0005B\u0002\u0010\u0001\u0012\u0018\n\u0010leading_comments\u0018\u0003 \u0001(\t\u0012\u0019\n\u0011trailing_comments\u0018\u0004 \u0001(\t\u0012!\n\u0019leading_detached_comments\u0018\u0006 \u0003(\t\"§\u0001\n\u0011GeneratedCodeInfo\u0012A\n\nannotation\u0018\u0001 \u0003(\u000b2-.google.protobuf.GeneratedCodeInfo.Annotation\u001aO\n\nAnnotation\u0012\u0010\n\u0004path\u0018\u0001 \u0003(\u0005B\u0002\u0010\u0001\u0012\u0013\n\u000bsource_file\u0018\u0002 \u0001(\t\u0012\r\n\u0005begin\u0018\u0003 \u0001(\u0005\u0012\u000b\n\u0003end\u0018\u0004 \u0001(\u0005B\u008f\u0001\n\u0013com.google.protobufB\u0010DescriptorProtosH\u0001Z>github.com/golang/protobuf/protoc-gen-go/descriptor;descriptorø\u0001\u0001¢\u0002\u0003GPBª\u0002\u001aGoogle.Protobuf.Reflection"}, new Descriptors.FileDescriptor[0], new a());
        Descriptors.b bVar = d0().k().get(0);
        f8441a = bVar;
        f8443b = new GeneratedMessageV3.e(bVar, new String[]{"File"});
        Descriptors.b bVar2 = d0().k().get(1);
        f8445c = bVar2;
        f8447d = new GeneratedMessageV3.e(bVar2, new String[]{"Name", "Package", "Dependency", "PublicDependency", "WeakDependency", "MessageType", "EnumType", "Service", "Extension", "Options", "SourceCodeInfo", "Syntax"});
        Descriptors.b bVar3 = d0().k().get(2);
        f8448e = bVar3;
        f8449f = new GeneratedMessageV3.e(bVar3, new String[]{"Name", "Field", "Extension", "NestedType", "EnumType", "ExtensionRange", "OneofDecl", "Options", "ReservedRange", "ReservedName"});
        Descriptors.b bVar4 = bVar3.p().get(0);
        f8450g = bVar4;
        f8451h = new GeneratedMessageV3.e(bVar4, new String[]{"Start", "End", "Options"});
        Descriptors.b bVar5 = bVar3.p().get(1);
        f8452i = bVar5;
        f8453j = new GeneratedMessageV3.e(bVar5, new String[]{"Start", "End"});
        Descriptors.b bVar6 = d0().k().get(3);
        f8454k = bVar6;
        f8455l = new GeneratedMessageV3.e(bVar6, new String[]{"UninterpretedOption"});
        Descriptors.b bVar7 = d0().k().get(4);
        f8456m = bVar7;
        f8457n = new GeneratedMessageV3.e(bVar7, new String[]{"Name", "Number", "Label", "Type", "TypeName", "Extendee", "DefaultValue", "OneofIndex", "JsonName", "Options"});
        Descriptors.b bVar8 = d0().k().get(5);
        f8458o = bVar8;
        f8459p = new GeneratedMessageV3.e(bVar8, new String[]{"Name", "Options"});
        Descriptors.b bVar9 = d0().k().get(6);
        f8460q = bVar9;
        f8461r = new GeneratedMessageV3.e(bVar9, new String[]{"Name", "Value", "Options", "ReservedRange", "ReservedName"});
        Descriptors.b bVar10 = bVar9.p().get(0);
        f8462s = bVar10;
        f8463t = new GeneratedMessageV3.e(bVar10, new String[]{"Start", "End"});
        Descriptors.b bVar11 = d0().k().get(7);
        f8464u = bVar11;
        f8465v = new GeneratedMessageV3.e(bVar11, new String[]{"Name", "Number", "Options"});
        Descriptors.b bVar12 = d0().k().get(8);
        f8466w = bVar12;
        f8467x = new GeneratedMessageV3.e(bVar12, new String[]{"Name", "Method", "Options"});
        Descriptors.b bVar13 = d0().k().get(9);
        f8468y = bVar13;
        f8469z = new GeneratedMessageV3.e(bVar13, new String[]{"Name", "InputType", "OutputType", "Options", "ClientStreaming", "ServerStreaming"});
        Descriptors.b bVar14 = d0().k().get(10);
        A = bVar14;
        B = new GeneratedMessageV3.e(bVar14, new String[]{"JavaPackage", "JavaOuterClassname", "JavaMultipleFiles", "JavaGenerateEqualsAndHash", "JavaStringCheckUtf8", "OptimizeFor", "GoPackage", "CcGenericServices", "JavaGenericServices", "PyGenericServices", "PhpGenericServices", "Deprecated", "CcEnableArenas", "ObjcClassPrefix", "CsharpNamespace", "SwiftPrefix", "PhpClassPrefix", "PhpNamespace", "PhpMetadataNamespace", "RubyPackage", "UninterpretedOption"});
        Descriptors.b bVar15 = d0().k().get(11);
        C = bVar15;
        D = new GeneratedMessageV3.e(bVar15, new String[]{"MessageSetWireFormat", "NoStandardDescriptorAccessor", "Deprecated", "MapEntry", "UninterpretedOption"});
        Descriptors.b bVar16 = d0().k().get(12);
        E = bVar16;
        F = new GeneratedMessageV3.e(bVar16, new String[]{"Ctype", "Packed", "Jstype", "Lazy", "Deprecated", "Weak", "UninterpretedOption"});
        Descriptors.b bVar17 = d0().k().get(13);
        G = bVar17;
        H = new GeneratedMessageV3.e(bVar17, new String[]{"UninterpretedOption"});
        Descriptors.b bVar18 = d0().k().get(14);
        I = bVar18;
        J = new GeneratedMessageV3.e(bVar18, new String[]{"AllowAlias", "Deprecated", "UninterpretedOption"});
        Descriptors.b bVar19 = d0().k().get(15);
        K = bVar19;
        L = new GeneratedMessageV3.e(bVar19, new String[]{"Deprecated", "UninterpretedOption"});
        Descriptors.b bVar20 = d0().k().get(16);
        M = bVar20;
        N = new GeneratedMessageV3.e(bVar20, new String[]{"Deprecated", "UninterpretedOption"});
        Descriptors.b bVar21 = d0().k().get(17);
        O = bVar21;
        P = new GeneratedMessageV3.e(bVar21, new String[]{"Deprecated", "IdempotencyLevel", "UninterpretedOption"});
        Descriptors.b bVar22 = d0().k().get(18);
        Q = bVar22;
        R = new GeneratedMessageV3.e(bVar22, new String[]{"Name", "IdentifierValue", "PositiveIntValue", "NegativeIntValue", "DoubleValue", "StringValue", "AggregateValue"});
        Descriptors.b bVar23 = bVar22.p().get(0);
        S = bVar23;
        T = new GeneratedMessageV3.e(bVar23, new String[]{"NamePart", "IsExtension"});
        Descriptors.b bVar24 = d0().k().get(19);
        U = bVar24;
        V = new GeneratedMessageV3.e(bVar24, new String[]{"Location"});
        Descriptors.b bVar25 = bVar24.p().get(0);
        W = bVar25;
        X = new GeneratedMessageV3.e(bVar25, new String[]{CookieHeaderNames.PATH, "Span", "LeadingComments", "TrailingComments", "LeadingDetachedComments"});
        Descriptors.b bVar26 = d0().k().get(20);
        Y = bVar26;
        Z = new GeneratedMessageV3.e(bVar26, new String[]{"Annotation"});
        Descriptors.b bVar27 = bVar26.p().get(0);
        f8442a0 = bVar27;
        f8444b0 = new GeneratedMessageV3.e(bVar27, new String[]{CookieHeaderNames.PATH, "SourceFile", "Begin", "End"});
    }

    public static Descriptors.FileDescriptor d0() {
        return f8446c0;
    }
}
