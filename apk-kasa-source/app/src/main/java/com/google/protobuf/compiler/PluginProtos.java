package com.google.protobuf.compiler;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.a;
import com.google.protobuf.a0;
import com.google.protobuf.b1;
import com.google.protobuf.c;
import com.google.protobuf.e0;
import com.google.protobuf.h0;
import com.google.protobuf.k;
import com.google.protobuf.m0;
import com.google.protobuf.p0;
import com.google.protobuf.q;
import com.google.protobuf.q0;
import com.google.protobuf.r0;
import com.google.protobuf.s;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class PluginProtos {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Descriptors.b f8979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Descriptors.b f8981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Descriptors.b f8983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Descriptors.b f8985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final GeneratedMessageV3.e f8986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Descriptors.FileDescriptor f8987i;

    public static final class CodeGeneratorRequest extends GeneratedMessageV3 implements h0 {
        public static final int COMPILER_VERSION_FIELD_NUMBER = 3;
        public static final int FILE_TO_GENERATE_FIELD_NUMBER = 1;
        public static final int PARAMETER_FIELD_NUMBER = 2;
        public static final int PROTO_FILE_FIELD_NUMBER = 15;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private Version compilerVersion_;
        private a0 fileToGenerate_;
        private byte memoizedIsInitialized;
        private volatile Object parameter_;
        private List<DescriptorProtos.FileDescriptorProto> protoFile_;
        private static final CodeGeneratorRequest DEFAULT_INSTANCE = new CodeGeneratorRequest();

        @Deprecated
        public static final m0<CodeGeneratorRequest> PARSER = new a();

        static class a extends c<CodeGeneratorRequest> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public CodeGeneratorRequest k(k kVar, s sVar) throws InvalidProtocolBufferException {
                return new CodeGeneratorRequest(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements h0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8988e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private a0 f8989f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Object f8990g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private List<DescriptorProtos.FileDescriptorProto> f8991i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private q0<DescriptorProtos.FileDescriptorProto, DescriptorProtos.FileDescriptorProto.b, DescriptorProtos.j> f8992k;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private Version f8993o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private r0<Version, Version.b, b> f8994p;

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private void d0() {
                if ((this.f8988e & 1) != 1) {
                    this.f8989f = new z(this.f8989f);
                    this.f8988e |= 1;
                }
            }

            private void e0() {
                if ((this.f8988e & 4) != 4) {
                    this.f8991i = new ArrayList(this.f8991i);
                    this.f8988e |= 4;
                }
            }

            private r0<Version, Version.b, b> g0() {
                if (this.f8994p == null) {
                    this.f8994p = new r0<>(f0(), K(), P());
                    this.f8993o = null;
                }
                return this.f8994p;
            }

            private q0<DescriptorProtos.FileDescriptorProto, DescriptorProtos.FileDescriptorProto.b, DescriptorProtos.j> i0() {
                if (this.f8992k == null) {
                    this.f8992k = new q0<>(this.f8991i, (this.f8988e & 4) == 4, K(), P());
                    this.f8991i = null;
                }
                return this.f8992k;
            }

            private void j0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    i0();
                    g0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return PluginProtos.f8982d.e(CodeGeneratorRequest.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public CodeGeneratorRequest build() {
                CodeGeneratorRequest codeGeneratorRequestB = b();
                if (codeGeneratorRequestB.isInitialized()) {
                    return codeGeneratorRequestB;
                }
                throw a.AbstractC0172a.D(codeGeneratorRequestB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public CodeGeneratorRequest b() {
                CodeGeneratorRequest codeGeneratorRequest = new CodeGeneratorRequest(this, (a) null);
                int i11 = this.f8988e;
                if ((i11 & 1) == 1) {
                    this.f8989f = this.f8989f.w();
                    this.f8988e &= -2;
                }
                codeGeneratorRequest.fileToGenerate_ = this.f8989f;
                int i12 = (i11 & 2) != 2 ? 0 : 1;
                codeGeneratorRequest.parameter_ = this.f8990g;
                q0<DescriptorProtos.FileDescriptorProto, DescriptorProtos.FileDescriptorProto.b, DescriptorProtos.j> q0Var = this.f8992k;
                if (q0Var == null) {
                    if ((this.f8988e & 4) == 4) {
                        this.f8991i = Collections.unmodifiableList(this.f8991i);
                        this.f8988e &= -5;
                    }
                    codeGeneratorRequest.protoFile_ = this.f8991i;
                } else {
                    codeGeneratorRequest.protoFile_ = q0Var.d();
                }
                if ((i11 & 8) == 8) {
                    i12 |= 2;
                }
                r0<Version, Version.b, b> r0Var = this.f8994p;
                if (r0Var == null) {
                    codeGeneratorRequest.compilerVersion_ = this.f8993o;
                } else {
                    codeGeneratorRequest.compilerVersion_ = (Version) r0Var.b();
                }
                codeGeneratorRequest.bitField0_ = i12;
                S();
                return codeGeneratorRequest;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            public Version f0() {
                r0<Version, Version.b, b> r0Var = this.f8994p;
                if (r0Var != null) {
                    return (Version) r0Var.d();
                }
                Version version = this.f8993o;
                return version == null ? Version.getDefaultInstance() : version;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return PluginProtos.f8981c;
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public CodeGeneratorRequest getDefaultInstanceForType() {
                return CodeGeneratorRequest.getDefaultInstance();
            }

            public b k0(Version version) {
                Version version2;
                r0<Version, Version.b, b> r0Var = this.f8994p;
                if (r0Var == null) {
                    if ((this.f8988e & 8) != 8 || (version2 = this.f8993o) == null || version2 == Version.getDefaultInstance()) {
                        this.f8993o = version;
                    } else {
                        this.f8993o = Version.newBuilder(this.f8993o).h0(version).b();
                    }
                    T();
                } else {
                    r0Var.e(version);
                }
                this.f8988e |= 8;
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorRequest.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequest> r1 = com.google.protobuf.compiler.PluginProtos.CodeGeneratorRequest.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequest r3 = (com.google.protobuf.compiler.PluginProtos.CodeGeneratorRequest) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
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
                    com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequest r4 = (com.google.protobuf.compiler.PluginProtos.CodeGeneratorRequest) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.compiler.PluginProtos.CodeGeneratorRequest.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequest$b");
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof CodeGeneratorRequest) {
                    return n0((CodeGeneratorRequest) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b n0(CodeGeneratorRequest codeGeneratorRequest) {
                if (codeGeneratorRequest == CodeGeneratorRequest.getDefaultInstance()) {
                    return this;
                }
                if (!codeGeneratorRequest.fileToGenerate_.isEmpty()) {
                    if (this.f8989f.isEmpty()) {
                        this.f8989f = codeGeneratorRequest.fileToGenerate_;
                        this.f8988e &= -2;
                    } else {
                        d0();
                        this.f8989f.addAll(codeGeneratorRequest.fileToGenerate_);
                    }
                    T();
                }
                if (codeGeneratorRequest.hasParameter()) {
                    this.f8988e |= 2;
                    this.f8990g = codeGeneratorRequest.parameter_;
                    T();
                }
                if (this.f8992k == null) {
                    if (!codeGeneratorRequest.protoFile_.isEmpty()) {
                        if (this.f8991i.isEmpty()) {
                            this.f8991i = codeGeneratorRequest.protoFile_;
                            this.f8988e &= -5;
                        } else {
                            e0();
                            this.f8991i.addAll(codeGeneratorRequest.protoFile_);
                        }
                        T();
                    }
                } else if (!codeGeneratorRequest.protoFile_.isEmpty()) {
                    if (this.f8992k.i()) {
                        this.f8992k.e();
                        this.f8992k = null;
                        this.f8991i = codeGeneratorRequest.protoFile_;
                        this.f8988e &= -5;
                        this.f8992k = GeneratedMessageV3.alwaysUseFieldBuilders ? i0() : null;
                    } else {
                        this.f8992k.b(codeGeneratorRequest.protoFile_);
                    }
                }
                if (codeGeneratorRequest.hasCompilerVersion()) {
                    k0(codeGeneratorRequest.getCompilerVersion());
                }
                Q(((GeneratedMessageV3) codeGeneratorRequest).unknownFields);
                T();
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

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(a aVar) {
                this();
            }

            private b() {
                this.f8989f = z.f9193d;
                this.f8990g = "";
                this.f8991i = Collections.emptyList();
                this.f8993o = null;
                j0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f8989f = z.f9193d;
                this.f8990g = "";
                this.f8991i = Collections.emptyList();
                this.f8993o = null;
                j0();
            }
        }

        /* synthetic */ CodeGeneratorRequest(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static CodeGeneratorRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return PluginProtos.f8981c;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static CodeGeneratorRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CodeGeneratorRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<CodeGeneratorRequest> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CodeGeneratorRequest)) {
                return super.equals(obj);
            }
            CodeGeneratorRequest codeGeneratorRequest = (CodeGeneratorRequest) obj;
            boolean z11 = (m72getFileToGenerateList().equals(codeGeneratorRequest.m72getFileToGenerateList())) && hasParameter() == codeGeneratorRequest.hasParameter();
            if (hasParameter()) {
                z11 = z11 && getParameter().equals(codeGeneratorRequest.getParameter());
            }
            boolean z12 = (z11 && getProtoFileList().equals(codeGeneratorRequest.getProtoFileList())) && hasCompilerVersion() == codeGeneratorRequest.hasCompilerVersion();
            if (hasCompilerVersion()) {
                z12 = z12 && getCompilerVersion().equals(codeGeneratorRequest.getCompilerVersion());
            }
            return z12 && this.unknownFields.equals(codeGeneratorRequest.unknownFields);
        }

        public Version getCompilerVersion() {
            Version version = this.compilerVersion_;
            return version == null ? Version.getDefaultInstance() : version;
        }

        public b getCompilerVersionOrBuilder() {
            Version version = this.compilerVersion_;
            return version == null ? Version.getDefaultInstance() : version;
        }

        public String getFileToGenerate(int i11) {
            return this.fileToGenerate_.get(i11);
        }

        public ByteString getFileToGenerateBytes(int i11) {
            return this.fileToGenerate_.L(i11);
        }

        public int getFileToGenerateCount() {
            return this.fileToGenerate_.size();
        }

        public String getParameter() {
            Object obj = this.parameter_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.parameter_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getParameterBytes() {
            Object obj = this.parameter_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.parameter_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<CodeGeneratorRequest> getParserForType() {
            return PARSER;
        }

        public DescriptorProtos.FileDescriptorProto getProtoFile(int i11) {
            return this.protoFile_.get(i11);
        }

        public int getProtoFileCount() {
            return this.protoFile_.size();
        }

        public List<DescriptorProtos.FileDescriptorProto> getProtoFileList() {
            return this.protoFile_;
        }

        public DescriptorProtos.j getProtoFileOrBuilder(int i11) {
            return this.protoFile_.get(i11);
        }

        public List<? extends DescriptorProtos.j> getProtoFileOrBuilderList() {
            return this.protoFile_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSizeNoTag = 0;
            for (int i12 = 0; i12 < this.fileToGenerate_.size(); i12++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.fileToGenerate_.getRaw(i12));
            }
            int size = iComputeStringSizeNoTag + 0 + (m72getFileToGenerateList().size() * 1);
            if ((this.bitField0_ & 1) == 1) {
                size += GeneratedMessageV3.computeStringSize(2, this.parameter_);
            }
            if ((this.bitField0_ & 2) == 2) {
                size += CodedOutputStream.E(3, getCompilerVersion());
            }
            for (int i13 = 0; i13 < this.protoFile_.size(); i13++) {
                size += CodedOutputStream.E(15, this.protoFile_.get(i13));
            }
            int serializedSize = size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasCompilerVersion() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasParameter() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getFileToGenerateCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + m72getFileToGenerateList().hashCode();
            }
            if (hasParameter()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getParameter().hashCode();
            }
            if (getProtoFileCount() > 0) {
                iHashCode = (((iHashCode * 37) + 15) * 53) + getProtoFileList().hashCode();
            }
            if (hasCompilerVersion()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getCompilerVersion().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return PluginProtos.f8982d.e(CodeGeneratorRequest.class, b.class);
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
            for (int i11 = 0; i11 < getProtoFileCount(); i11++) {
                if (!getProtoFile(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            for (int i11 = 0; i11 < this.fileToGenerate_.size(); i11++) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.fileToGenerate_.getRaw(i11));
            }
            if ((this.bitField0_ & 1) == 1) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.parameter_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.A0(3, getCompilerVersion());
            }
            for (int i12 = 0; i12 < this.protoFile_.size(); i12++) {
                codedOutputStream.A0(15, this.protoFile_.get(i12));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ CodeGeneratorRequest(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(CodeGeneratorRequest codeGeneratorRequest) {
            return DEFAULT_INSTANCE.toBuilder().n0(codeGeneratorRequest);
        }

        public static CodeGeneratorRequest parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        /* JADX INFO: renamed from: getFileToGenerateList, reason: merged with bridge method [inline-methods] */
        public p0 m72getFileToGenerateList() {
            return this.fileToGenerate_;
        }

        private CodeGeneratorRequest(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static CodeGeneratorRequest parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static CodeGeneratorRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public CodeGeneratorRequest getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).n0(this);
        }

        public static CodeGeneratorRequest parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private CodeGeneratorRequest() {
            this.memoizedIsInitialized = (byte) -1;
            this.fileToGenerate_ = z.f9193d;
            this.parameter_ = "";
            this.protoFile_ = Collections.emptyList();
        }

        public static CodeGeneratorRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static CodeGeneratorRequest parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static CodeGeneratorRequest parseFrom(InputStream inputStream) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CodeGeneratorRequest parseFrom(InputStream inputStream, s sVar) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        private CodeGeneratorRequest(k kVar, s sVar) throws InvalidProtocolBufferException {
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
                                if ((i11 & 1) != 1) {
                                    this.fileToGenerate_ = new z();
                                    i11 |= 1;
                                }
                                this.fileToGenerate_.d(byteStringP);
                            } else if (I == 18) {
                                ByteString byteStringP2 = kVar.p();
                                this.bitField0_ |= 1;
                                this.parameter_ = byteStringP2;
                            } else if (I == 26) {
                                Version.b builder = (this.bitField0_ & 2) == 2 ? this.compilerVersion_.toBuilder() : null;
                                Version version = (Version) kVar.y(Version.PARSER, sVar);
                                this.compilerVersion_ = version;
                                if (builder != null) {
                                    builder.h0(version);
                                    this.compilerVersion_ = builder.b();
                                }
                                this.bitField0_ |= 2;
                            } else if (I != 122) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                if ((i11 & 4) != 4) {
                                    this.protoFile_ = new ArrayList();
                                    i11 |= 4;
                                }
                                this.protoFile_.add((DescriptorProtos.FileDescriptorProto) kVar.y(DescriptorProtos.FileDescriptorProto.PARSER, sVar));
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(this);
                    }
                } finally {
                    if ((i11 & 1) == 1) {
                        this.fileToGenerate_ = this.fileToGenerate_.w();
                    }
                    if ((i11 & 4) == 4) {
                        this.protoFile_ = Collections.unmodifiableList(this.protoFile_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static CodeGeneratorRequest parseFrom(k kVar) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static CodeGeneratorRequest parseFrom(k kVar, s sVar) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class CodeGeneratorResponse extends GeneratedMessageV3 implements h0 {
        public static final int ERROR_FIELD_NUMBER = 1;
        public static final int FILE_FIELD_NUMBER = 15;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object error_;
        private List<File> file_;
        private byte memoizedIsInitialized;
        private static final CodeGeneratorResponse DEFAULT_INSTANCE = new CodeGeneratorResponse();

        @Deprecated
        public static final m0<CodeGeneratorResponse> PARSER = new a();

        public static final class File extends GeneratedMessageV3 implements c {
            public static final int CONTENT_FIELD_NUMBER = 15;
            public static final int INSERTION_POINT_FIELD_NUMBER = 2;
            public static final int NAME_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int bitField0_;
            private volatile Object content_;
            private volatile Object insertionPoint_;
            private byte memoizedIsInitialized;
            private volatile Object name_;
            private static final File DEFAULT_INSTANCE = new File();

            @Deprecated
            public static final m0<File> PARSER = new a();

            static class a extends com.google.protobuf.c<File> {
                a() {
                }

                @Override // com.google.protobuf.m0
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public File k(k kVar, s sVar) throws InvalidProtocolBufferException {
                    return new File(kVar, sVar, null);
                }
            }

            public static final class b extends GeneratedMessageV3.b<b> implements c {

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f8995e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private Object f8996f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private Object f8997g;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private Object f8998i;

                /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                    this(cVar);
                }

                private void e0() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b
                protected GeneratedMessageV3.e M() {
                    return PluginProtos.f8986h.e(File.class, b.class);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
                public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (b) super.c(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
                public File build() {
                    File fileB = b();
                    if (fileB.isInitialized()) {
                        return fileB;
                    }
                    throw a.AbstractC0172a.D(fileB);
                }

                @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
                /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
                public File b() {
                    File file = new File(this, (a) null);
                    int i11 = this.f8995e;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    file.name_ = this.f8996f;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    file.insertionPoint_ = this.f8997g;
                    if ((i11 & 4) == 4) {
                        i12 |= 4;
                    }
                    file.content_ = this.f8998i;
                    file.bitField0_ = i12;
                    S();
                    return file;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
                public b o() {
                    return (b) super.o();
                }

                @Override // com.google.protobuf.g0, com.google.protobuf.h0
                /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
                public File getDefaultInstanceForType() {
                    return File.getDefaultInstance();
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        com.google.protobuf.m0<com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$File> r1 = com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                        com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$File r3 = (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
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
                        com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$File r4 = (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) r4     // Catch: java.lang.Throwable -> Lf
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
                    throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$File$b");
                }

                @Override // com.google.protobuf.a.AbstractC0172a
                /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
                public b x(e0 e0Var) {
                    if (e0Var instanceof File) {
                        return h0((File) e0Var);
                    }
                    super.x(e0Var);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
                public Descriptors.b getDescriptorForType() {
                    return PluginProtos.f8985g;
                }

                public b h0(File file) {
                    if (file == File.getDefaultInstance()) {
                        return this;
                    }
                    if (file.hasName()) {
                        this.f8995e |= 1;
                        this.f8996f = file.name_;
                        T();
                    }
                    if (file.hasInsertionPoint()) {
                        this.f8995e |= 2;
                        this.f8997g = file.insertionPoint_;
                        T();
                    }
                    if (file.hasContent()) {
                        this.f8995e |= 4;
                        this.f8998i = file.content_;
                        T();
                    }
                    Q(((GeneratedMessageV3) file).unknownFields);
                    T();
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
                    return (b) super.a0(b1Var);
                }

                /* synthetic */ b(a aVar) {
                    this();
                }

                private b() {
                    this.f8996f = "";
                    this.f8997g = "";
                    this.f8998i = "";
                    e0();
                }

                private b(GeneratedMessageV3.c cVar) {
                    super(cVar);
                    this.f8996f = "";
                    this.f8997g = "";
                    this.f8998i = "";
                    e0();
                }
            }

            /* synthetic */ File(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
                this(kVar, sVar);
            }

            public static File getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.b getDescriptor() {
                return PluginProtos.f8985g;
            }

            public static b newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static File parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (File) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static File parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.j(byteBuffer);
            }

            public static m0<File> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof File)) {
                    return super.equals(obj);
                }
                File file = (File) obj;
                boolean z11 = hasName() == file.hasName();
                if (hasName()) {
                    z11 = z11 && getName().equals(file.getName());
                }
                boolean z12 = z11 && hasInsertionPoint() == file.hasInsertionPoint();
                if (hasInsertionPoint()) {
                    z12 = z12 && getInsertionPoint().equals(file.getInsertionPoint());
                }
                boolean z13 = z12 && hasContent() == file.hasContent();
                if (hasContent()) {
                    z13 = z13 && getContent().equals(file.getContent());
                }
                return z13 && this.unknownFields.equals(file.unknownFields);
            }

            public String getContent() {
                Object obj = this.content_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.content_ = stringUtf8;
                }
                return stringUtf8;
            }

            public ByteString getContentBytes() {
                Object obj = this.content_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.content_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public String getInsertionPoint() {
                Object obj = this.insertionPoint_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.insertionPoint_ = stringUtf8;
                }
                return stringUtf8;
            }

            public ByteString getInsertionPointBytes() {
                Object obj = this.insertionPoint_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.insertionPoint_ = byteStringCopyFromUtf8;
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

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public m0<File> getParserForType() {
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
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.insertionPoint_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(15, this.content_);
                }
                int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
            public final b1 getUnknownFields() {
                return this.unknownFields;
            }

            public boolean hasContent() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasInsertionPoint() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasName() {
                return (this.bitField0_ & 1) == 1;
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
                if (hasInsertionPoint()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getInsertionPoint().hashCode();
                }
                if (hasContent()) {
                    iHashCode = (((iHashCode * 37) + 15) * 53) + getContent().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
                return PluginProtos.f8986h.e(File.class, b.class);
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
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.insertionPoint_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    GeneratedMessageV3.writeString(codedOutputStream, 15, this.content_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            /* synthetic */ File(GeneratedMessageV3.b bVar, a aVar) {
                this(bVar);
            }

            public static b newBuilder(File file) {
                return DEFAULT_INSTANCE.toBuilder().h0(file);
            }

            public static File parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
                return PARSER.m(byteBuffer, sVar);
            }

            private File(GeneratedMessageV3.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static File parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
                return (File) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
            }

            public static File parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.c(byteString);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
            public File getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b toBuilder() {
                a aVar = null;
                return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).h0(this);
            }

            public static File parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
                return PARSER.b(byteString, sVar);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
            public b newBuilderForType() {
                return newBuilder();
            }

            private File() {
                this.memoizedIsInitialized = (byte) -1;
                this.name_ = "";
                this.insertionPoint_ = "";
                this.content_ = "";
            }

            public static File parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.a(bArr);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public b newBuilderForType(GeneratedMessageV3.c cVar) {
                return new b(cVar, null);
            }

            public static File parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
                return PARSER.n(bArr, sVar);
            }

            public static File parseFrom(InputStream inputStream) throws IOException {
                return (File) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static File parseFrom(InputStream inputStream, s sVar) throws IOException {
                return (File) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
            }

            private File(k kVar, s sVar) throws InvalidProtocolBufferException {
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
                                } else if (I == 18) {
                                    ByteString byteStringP2 = kVar.p();
                                    this.bitField0_ |= 2;
                                    this.insertionPoint_ = byteStringP2;
                                } else if (I != 122) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    ByteString byteStringP3 = kVar.p();
                                    this.bitField0_ |= 4;
                                    this.content_ = byteStringP3;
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

            public static File parseFrom(k kVar) throws IOException {
                return (File) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
            }

            public static File parseFrom(k kVar, s sVar) throws IOException {
                return (File) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
            }
        }

        static class a extends com.google.protobuf.c<CodeGeneratorResponse> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public CodeGeneratorResponse k(k kVar, s sVar) throws InvalidProtocolBufferException {
                return new CodeGeneratorResponse(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements h0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f8999e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f9000f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List<File> f9001g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private q0<File, File.b, c> f9002i;

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private void d0() {
                if ((this.f8999e & 2) != 2) {
                    this.f9001g = new ArrayList(this.f9001g);
                    this.f8999e |= 2;
                }
            }

            private q0<File, File.b, c> f0() {
                if (this.f9002i == null) {
                    this.f9002i = new q0<>(this.f9001g, (this.f8999e & 2) == 2, K(), P());
                    this.f9001g = null;
                }
                return this.f9002i;
            }

            private void g0() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f0();
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return PluginProtos.f8984f.e(CodeGeneratorResponse.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public CodeGeneratorResponse build() {
                CodeGeneratorResponse codeGeneratorResponseB = b();
                if (codeGeneratorResponseB.isInitialized()) {
                    return codeGeneratorResponseB;
                }
                throw a.AbstractC0172a.D(codeGeneratorResponseB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public CodeGeneratorResponse b() {
                CodeGeneratorResponse codeGeneratorResponse = new CodeGeneratorResponse(this, (a) null);
                int i11 = (this.f8999e & 1) != 1 ? 0 : 1;
                codeGeneratorResponse.error_ = this.f9000f;
                q0<File, File.b, c> q0Var = this.f9002i;
                if (q0Var == null) {
                    if ((this.f8999e & 2) == 2) {
                        this.f9001g = Collections.unmodifiableList(this.f9001g);
                        this.f8999e &= -3;
                    }
                    codeGeneratorResponse.file_ = this.f9001g;
                } else {
                    codeGeneratorResponse.file_ = q0Var.d();
                }
                codeGeneratorResponse.bitField0_ = i11;
                S();
                return codeGeneratorResponse;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public CodeGeneratorResponse getDefaultInstanceForType() {
                return CodeGeneratorResponse.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return PluginProtos.f8983e;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse> r1 = com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse r3 = (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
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
                    com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse r4 = (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$b");
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof CodeGeneratorResponse) {
                    return j0((CodeGeneratorResponse) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            public b j0(CodeGeneratorResponse codeGeneratorResponse) {
                if (codeGeneratorResponse == CodeGeneratorResponse.getDefaultInstance()) {
                    return this;
                }
                if (codeGeneratorResponse.hasError()) {
                    this.f8999e |= 1;
                    this.f9000f = codeGeneratorResponse.error_;
                    T();
                }
                if (this.f9002i == null) {
                    if (!codeGeneratorResponse.file_.isEmpty()) {
                        if (this.f9001g.isEmpty()) {
                            this.f9001g = codeGeneratorResponse.file_;
                            this.f8999e &= -3;
                        } else {
                            d0();
                            this.f9001g.addAll(codeGeneratorResponse.file_);
                        }
                        T();
                    }
                } else if (!codeGeneratorResponse.file_.isEmpty()) {
                    if (this.f9002i.i()) {
                        this.f9002i.e();
                        this.f9002i = null;
                        this.f9001g = codeGeneratorResponse.file_;
                        this.f8999e &= -3;
                        this.f9002i = GeneratedMessageV3.alwaysUseFieldBuilders ? f0() : null;
                    } else {
                        this.f9002i.b(codeGeneratorResponse.file_);
                    }
                }
                Q(((GeneratedMessageV3) codeGeneratorResponse).unknownFields);
                T();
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

            /* synthetic */ b(a aVar) {
                this();
            }

            private b() {
                this.f9000f = "";
                this.f9001g = Collections.emptyList();
                g0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f9000f = "";
                this.f9001g = Collections.emptyList();
                g0();
            }
        }

        public interface c extends h0 {
        }

        /* synthetic */ CodeGeneratorResponse(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static CodeGeneratorResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return PluginProtos.f8983e;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static CodeGeneratorResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CodeGeneratorResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<CodeGeneratorResponse> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CodeGeneratorResponse)) {
                return super.equals(obj);
            }
            CodeGeneratorResponse codeGeneratorResponse = (CodeGeneratorResponse) obj;
            boolean z11 = hasError() == codeGeneratorResponse.hasError();
            if (hasError()) {
                z11 = z11 && getError().equals(codeGeneratorResponse.getError());
            }
            return (z11 && getFileList().equals(codeGeneratorResponse.getFileList())) && this.unknownFields.equals(codeGeneratorResponse.unknownFields);
        }

        public String getError() {
            Object obj = this.error_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.error_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getErrorBytes() {
            Object obj = this.error_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.error_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public File getFile(int i11) {
            return this.file_.get(i11);
        }

        public int getFileCount() {
            return this.file_.size();
        }

        public List<File> getFileList() {
            return this.file_;
        }

        public c getFileOrBuilder(int i11) {
            return this.file_.get(i11);
        }

        public List<? extends c> getFileOrBuilderList() {
            return this.file_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<CodeGeneratorResponse> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iComputeStringSize = (this.bitField0_ & 1) == 1 ? GeneratedMessageV3.computeStringSize(1, this.error_) + 0 : 0;
            for (int i12 = 0; i12 < this.file_.size(); i12++) {
                iComputeStringSize += CodedOutputStream.E(15, this.file_.get(i12));
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasError() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasError()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getError().hashCode();
            }
            if (getFileCount() > 0) {
                iHashCode = (((iHashCode * 37) + 15) * 53) + getFileList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return PluginProtos.f8984f.e(CodeGeneratorResponse.class, b.class);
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
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.error_);
            }
            for (int i11 = 0; i11 < this.file_.size(); i11++) {
                codedOutputStream.A0(15, this.file_.get(i11));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ CodeGeneratorResponse(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(CodeGeneratorResponse codeGeneratorResponse) {
            return DEFAULT_INSTANCE.toBuilder().j0(codeGeneratorResponse);
        }

        public static CodeGeneratorResponse parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private CodeGeneratorResponse(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static CodeGeneratorResponse parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static CodeGeneratorResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public CodeGeneratorResponse getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).j0(this);
        }

        public static CodeGeneratorResponse parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private CodeGeneratorResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.error_ = "";
            this.file_ = Collections.emptyList();
        }

        public static CodeGeneratorResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static CodeGeneratorResponse parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static CodeGeneratorResponse parseFrom(InputStream inputStream) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private CodeGeneratorResponse(k kVar, s sVar) throws InvalidProtocolBufferException {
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
                                    ByteString byteStringP = kVar.p();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.error_ = byteStringP;
                                } else if (I != 122) {
                                    if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                    }
                                } else {
                                    if ((i11 & 2) != 2) {
                                        this.file_ = new ArrayList();
                                        i11 |= 2;
                                    }
                                    this.file_.add((File) kVar.y(File.PARSER, sVar));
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
                        this.file_ = Collections.unmodifiableList(this.file_);
                    }
                    this.unknownFields = bVarJ.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static CodeGeneratorResponse parseFrom(InputStream inputStream, s sVar) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        public static CodeGeneratorResponse parseFrom(k kVar) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static CodeGeneratorResponse parseFrom(k kVar, s sVar) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    public static final class Version extends GeneratedMessageV3 implements b {
        public static final int MAJOR_FIELD_NUMBER = 1;
        public static final int MINOR_FIELD_NUMBER = 2;
        public static final int PATCH_FIELD_NUMBER = 3;
        public static final int SUFFIX_FIELD_NUMBER = 4;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private int major_;
        private byte memoizedIsInitialized;
        private int minor_;
        private int patch_;
        private volatile Object suffix_;
        private static final Version DEFAULT_INSTANCE = new Version();

        @Deprecated
        public static final m0<Version> PARSER = new a();

        static class a extends c<Version> {
            a() {
            }

            @Override // com.google.protobuf.m0
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public Version k(k kVar, s sVar) throws InvalidProtocolBufferException {
                return new Version(kVar, sVar, null);
            }
        }

        public static final class b extends GeneratedMessageV3.b<b> implements b {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f9003e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f9004f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f9005g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f9006i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private Object f9007k;

            /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
                this(cVar);
            }

            private void e0() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.e M() {
                return PluginProtos.f8980b.e(Version.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (b) super.c(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public Version build() {
                Version versionB = b();
                if (versionB.isInitialized()) {
                    return versionB;
                }
                throw a.AbstractC0172a.D(versionB);
            }

            @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public Version b() {
                Version version = new Version(this, (a) null);
                int i11 = this.f9003e;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                version.major_ = this.f9004f;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                version.minor_ = this.f9005g;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                version.patch_ = this.f9006i;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                version.suffix_ = this.f9007k;
                version.bitField0_ = i12;
                S();
                return version;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public b o() {
                return (b) super.o();
            }

            @Override // com.google.protobuf.g0, com.google.protobuf.h0
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public Version getDefaultInstanceForType() {
                return Version.getDefaultInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public com.google.protobuf.compiler.PluginProtos.Version.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.m0<com.google.protobuf.compiler.PluginProtos$Version> r1 = com.google.protobuf.compiler.PluginProtos.Version.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
                    com.google.protobuf.compiler.PluginProtos$Version r3 = (com.google.protobuf.compiler.PluginProtos.Version) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.InvalidProtocolBufferException -> L11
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
                    com.google.protobuf.compiler.PluginProtos$Version r4 = (com.google.protobuf.compiler.PluginProtos.Version) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.compiler.PluginProtos.Version.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.compiler.PluginProtos$Version$b");
            }

            @Override // com.google.protobuf.a.AbstractC0172a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public b x(e0 e0Var) {
                if (e0Var instanceof Version) {
                    return h0((Version) e0Var);
                }
                super.x(e0Var);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
            public Descriptors.b getDescriptorForType() {
                return PluginProtos.f8979a;
            }

            public b h0(Version version) {
                if (version == Version.getDefaultInstance()) {
                    return this;
                }
                if (version.hasMajor()) {
                    k0(version.getMajor());
                }
                if (version.hasMinor()) {
                    l0(version.getMinor());
                }
                if (version.hasPatch()) {
                    m0(version.getPatch());
                }
                if (version.hasSuffix()) {
                    this.f9003e |= 8;
                    this.f9007k = version.suffix_;
                    T();
                }
                Q(((GeneratedMessageV3) version).unknownFields);
                T();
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

            public b k0(int i11) {
                this.f9003e |= 1;
                this.f9004f = i11;
                T();
                return this;
            }

            public b l0(int i11) {
                this.f9003e |= 2;
                this.f9005g = i11;
                T();
                return this;
            }

            public b m0(int i11) {
                this.f9003e |= 4;
                this.f9006i = i11;
                T();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
            /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
            public final b a0(b1 b1Var) {
                return (b) super.a0(b1Var);
            }

            /* synthetic */ b(a aVar) {
                this();
            }

            private b() {
                this.f9007k = "";
                e0();
            }

            private b(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f9007k = "";
                e0();
            }
        }

        /* synthetic */ Version(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
            this(kVar, sVar);
        }

        public static Version getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.b getDescriptor() {
            return PluginProtos.f8979a;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Version parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Version) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Version parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.j(byteBuffer);
        }

        public static m0<Version> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Version)) {
                return super.equals(obj);
            }
            Version version = (Version) obj;
            boolean z11 = hasMajor() == version.hasMajor();
            if (hasMajor()) {
                z11 = z11 && getMajor() == version.getMajor();
            }
            boolean z12 = z11 && hasMinor() == version.hasMinor();
            if (hasMinor()) {
                z12 = z12 && getMinor() == version.getMinor();
            }
            boolean z13 = z12 && hasPatch() == version.hasPatch();
            if (hasPatch()) {
                z13 = z13 && getPatch() == version.getPatch();
            }
            boolean z14 = z13 && hasSuffix() == version.hasSuffix();
            if (hasSuffix()) {
                z14 = z14 && getSuffix().equals(version.getSuffix());
            }
            return z14 && this.unknownFields.equals(version.unknownFields);
        }

        public int getMajor() {
            return this.major_;
        }

        public int getMinor() {
            return this.minor_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public m0<Version> getParserForType() {
            return PARSER;
        }

        public int getPatch() {
            return this.patch_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
        public int getSerializedSize() {
            int i11 = this.memoizedSize;
            if (i11 != -1) {
                return i11;
            }
            int iV = (this.bitField0_ & 1) == 1 ? 0 + CodedOutputStream.v(1, this.major_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iV += CodedOutputStream.v(2, this.minor_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iV += CodedOutputStream.v(3, this.patch_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iV += GeneratedMessageV3.computeStringSize(4, this.suffix_);
            }
            int serializedSize = iV + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public String getSuffix() {
            Object obj = this.suffix_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.suffix_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getSuffixBytes() {
            Object obj = this.suffix_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.suffix_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasMajor() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasMinor() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasPatch() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasSuffix() {
            return (this.bitField0_ & 8) == 8;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i11 = this.memoizedHashCode;
            if (i11 != 0) {
                return i11;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasMajor()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getMajor();
            }
            if (hasMinor()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMinor();
            }
            if (hasPatch()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getPatch();
            }
            if (hasSuffix()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getSuffix().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
            return PluginProtos.f8980b.e(Version.class, b.class);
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
                codedOutputStream.w0(1, this.major_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.w0(2, this.minor_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.w0(3, this.patch_);
            }
            if ((this.bitField0_ & 8) == 8) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.suffix_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        /* synthetic */ Version(GeneratedMessageV3.b bVar, a aVar) {
            this(bVar);
        }

        public static b newBuilder(Version version) {
            return DEFAULT_INSTANCE.toBuilder().h0(version);
        }

        public static Version parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
            return PARSER.m(byteBuffer, sVar);
        }

        private Version(GeneratedMessageV3.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Version parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
            return (Version) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
        }

        public static Version parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.c(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public Version getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b toBuilder() {
            a aVar = null;
            return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).h0(this);
        }

        public static Version parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
            return PARSER.b(byteString, sVar);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public b newBuilderForType() {
            return newBuilder();
        }

        private Version() {
            this.memoizedIsInitialized = (byte) -1;
            this.major_ = 0;
            this.minor_ = 0;
            this.patch_ = 0;
            this.suffix_ = "";
        }

        public static Version parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.a(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.c cVar) {
            return new b(cVar, null);
        }

        public static Version parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
            return PARSER.n(bArr, sVar);
        }

        public static Version parseFrom(InputStream inputStream) throws IOException {
            return (Version) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Version parseFrom(InputStream inputStream, s sVar) throws IOException {
            return (Version) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
        }

        private Version(k kVar, s sVar) throws InvalidProtocolBufferException {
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
                                this.major_ = kVar.w();
                            } else if (I == 16) {
                                this.bitField0_ |= 2;
                                this.minor_ = kVar.w();
                            } else if (I == 24) {
                                this.bitField0_ |= 4;
                                this.patch_ = kVar.w();
                            } else if (I != 34) {
                                if (!parseUnknownField(kVar, bVarJ, sVar, I)) {
                                }
                            } else {
                                ByteString byteStringP = kVar.p();
                                this.bitField0_ |= 8;
                                this.suffix_ = byteStringP;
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

        public static Version parseFrom(k kVar) throws IOException {
            return (Version) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
        }

        public static Version parseFrom(k kVar, s sVar) throws IOException {
            return (Version) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
        }
    }

    static class a implements Descriptors.FileDescriptor.a {
        a() {
        }

        @Override // com.google.protobuf.Descriptors.FileDescriptor.a
        public q a(Descriptors.FileDescriptor fileDescriptor) {
            Descriptors.FileDescriptor unused = PluginProtos.f8987i = fileDescriptor;
            return null;
        }
    }

    public interface b extends h0 {
    }

    static {
        Descriptors.FileDescriptor.r(new String[]{"\n%google/protobuf/compiler/plugin.proto\u0012\u0018google.protobuf.compiler\u001a google/protobuf/descriptor.proto\"F\n\u0007Version\u0012\r\n\u0005major\u0018\u0001 \u0001(\u0005\u0012\r\n\u0005minor\u0018\u0002 \u0001(\u0005\u0012\r\n\u0005patch\u0018\u0003 \u0001(\u0005\u0012\u000e\n\u0006suffix\u0018\u0004 \u0001(\t\"º\u0001\n\u0014CodeGeneratorRequest\u0012\u0018\n\u0010file_to_generate\u0018\u0001 \u0003(\t\u0012\u0011\n\tparameter\u0018\u0002 \u0001(\t\u00128\n\nproto_file\u0018\u000f \u0003(\u000b2$.google.protobuf.FileDescriptorProto\u0012;\n\u0010compiler_version\u0018\u0003 \u0001(\u000b2!.google.protobuf.compiler.Version\"ª\u0001\n\u0015CodeGeneratorResponse\u0012\r\n\u0005error\u0018\u0001 \u0001(\t\u0012B\n\u0004file\u0018\u000f \u0003(\u000b24.google.protobuf.compiler.CodeGeneratorResponse.File\u001a>\n\u0004File\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0017\n\u000finsertion_point\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007content\u0018\u000f \u0001(\tBg\n\u001ccom.google.protobuf.compilerB\fPluginProtosZ9github.com/golang/protobuf/protoc-gen-go/plugin;plugin_go"}, new Descriptors.FileDescriptor[]{DescriptorProtos.d0()}, new a());
        Descriptors.b bVar = j().k().get(0);
        f8979a = bVar;
        f8980b = new GeneratedMessageV3.e(bVar, new String[]{"Major", "Minor", "Patch", "Suffix"});
        Descriptors.b bVar2 = j().k().get(1);
        f8981c = bVar2;
        f8982d = new GeneratedMessageV3.e(bVar2, new String[]{"FileToGenerate", "Parameter", "ProtoFile", "CompilerVersion"});
        Descriptors.b bVar3 = j().k().get(2);
        f8983e = bVar3;
        f8984f = new GeneratedMessageV3.e(bVar3, new String[]{"Error", "File"});
        Descriptors.b bVar4 = bVar3.p().get(0);
        f8985g = bVar4;
        f8986h = new GeneratedMessageV3.e(bVar4, new String[]{"Name", "InsertionPoint", "Content"});
        DescriptorProtos.d0();
    }

    public static Descriptors.FileDescriptor j() {
        return f8987i;
    }
}
