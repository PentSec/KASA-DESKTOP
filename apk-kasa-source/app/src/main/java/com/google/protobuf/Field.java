package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Option;
import com.google.protobuf.a;
import com.google.protobuf.b1;
import com.google.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Field extends GeneratedMessageV3 implements u {
    public static final int CARDINALITY_FIELD_NUMBER = 2;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 11;
    public static final int JSON_NAME_FIELD_NUMBER = 10;
    public static final int KIND_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 4;
    public static final int NUMBER_FIELD_NUMBER = 3;
    public static final int ONEOF_INDEX_FIELD_NUMBER = 7;
    public static final int OPTIONS_FIELD_NUMBER = 9;
    public static final int PACKED_FIELD_NUMBER = 8;
    public static final int TYPE_URL_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int cardinality_;
    private volatile Object defaultValue_;
    private volatile Object jsonName_;
    private int kind_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private int number_;
    private int oneofIndex_;
    private List<Option> options_;
    private boolean packed_;
    private volatile Object typeUrl_;
    private static final Field DEFAULT_INSTANCE = new Field();
    private static final m0<Field> PARSER = new a();

    public enum Cardinality implements o0 {
        CARDINALITY_UNKNOWN(0),
        CARDINALITY_OPTIONAL(1),
        CARDINALITY_REQUIRED(2),
        CARDINALITY_REPEATED(3),
        UNRECOGNIZED(-1);

        public static final int CARDINALITY_OPTIONAL_VALUE = 1;
        public static final int CARDINALITY_REPEATED_VALUE = 3;
        public static final int CARDINALITY_REQUIRED_VALUE = 2;
        public static final int CARDINALITY_UNKNOWN_VALUE = 0;
        private final int value;
        private static final w.b<Cardinality> internalValueMap = new a();
        private static final Cardinality[] VALUES = values();

        static class a implements w.b<Cardinality> {
            a() {
            }
        }

        Cardinality(int i11) {
            this.value = i11;
        }

        public static Cardinality forNumber(int i11) {
            if (i11 == 0) {
                return CARDINALITY_UNKNOWN;
            }
            if (i11 == 1) {
                return CARDINALITY_OPTIONAL;
            }
            if (i11 == 2) {
                return CARDINALITY_REQUIRED;
            }
            if (i11 != 3) {
                return null;
            }
            return CARDINALITY_REPEATED;
        }

        public static final Descriptors.c getDescriptor() {
            return Field.getDescriptor().k().get(1);
        }

        public static w.b<Cardinality> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.c getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.w.a
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.d getValueDescriptor() {
            return getDescriptor().i().get(ordinal());
        }

        @Deprecated
        public static Cardinality valueOf(int i11) {
            return forNumber(i11);
        }

        public static Cardinality valueOf(Descriptors.d dVar) {
            if (dVar.g() == getDescriptor()) {
                if (dVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[dVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public enum Kind implements o0 {
        TYPE_UNKNOWN(0),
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
        TYPE_SINT64(18),
        UNRECOGNIZED(-1);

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
        public static final int TYPE_UNKNOWN_VALUE = 0;
        private final int value;
        private static final w.b<Kind> internalValueMap = new a();
        private static final Kind[] VALUES = values();

        static class a implements w.b<Kind> {
            a() {
            }
        }

        Kind(int i11) {
            this.value = i11;
        }

        public static Kind forNumber(int i11) {
            switch (i11) {
                case 0:
                    return TYPE_UNKNOWN;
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
            return Field.getDescriptor().k().get(0);
        }

        public static w.b<Kind> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.c getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.w.a
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.d getValueDescriptor() {
            return getDescriptor().i().get(ordinal());
        }

        @Deprecated
        public static Kind valueOf(int i11) {
            return forNumber(i11);
        }

        public static Kind valueOf(Descriptors.d dVar) {
            if (dVar.g() == getDescriptor()) {
                if (dVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[dVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    static class a extends c<Field> {
        a() {
        }

        @Override // com.google.protobuf.m0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Field k(k kVar, s sVar) throws InvalidProtocolBufferException {
            return new Field(kVar, sVar, null);
        }
    }

    public static final class b extends GeneratedMessageV3.b<b> implements u {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8735e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f8736f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8737g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f8738i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Object f8739k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Object f8740o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f8741p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f8742q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List<Option> f8743r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private q0<Option, Option.b, l0> f8744s;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Object f8745v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Object f8746w;

        /* synthetic */ b(a aVar) {
            this();
        }

        private void d0() {
            if ((this.f8735e & 128) != 128) {
                this.f8743r = new ArrayList(this.f8743r);
                this.f8735e |= 128;
            }
        }

        private q0<Option, Option.b, l0> f0() {
            if (this.f8744s == null) {
                this.f8744s = new q0<>(this.f8743r, (this.f8735e & 128) == 128, K(), P());
                this.f8743r = null;
            }
            return this.f8744s;
        }

        private void g0() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                f0();
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.e M() {
            return a1.f8938d.e(Field.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public b c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.c(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Field build() {
            Field fieldB = b();
            if (fieldB.isInitialized()) {
                return fieldB;
            }
            throw a.AbstractC0172a.D(fieldB);
        }

        @Override // com.google.protobuf.f0.a, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public Field b() {
            Field field = new Field(this, (a) null);
            field.kind_ = this.f8736f;
            field.cardinality_ = this.f8737g;
            field.number_ = this.f8738i;
            field.name_ = this.f8739k;
            field.typeUrl_ = this.f8740o;
            field.oneofIndex_ = this.f8741p;
            field.packed_ = this.f8742q;
            q0<Option, Option.b, l0> q0Var = this.f8744s;
            if (q0Var == null) {
                if ((this.f8735e & 128) == 128) {
                    this.f8743r = Collections.unmodifiableList(this.f8743r);
                    this.f8735e &= -129;
                }
                field.options_ = this.f8743r;
            } else {
                field.options_ = q0Var.d();
            }
            field.jsonName_ = this.f8745v;
            field.defaultValue_ = this.f8746w;
            field.bitField0_ = 0;
            S();
            return field;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public b o() {
            return (b) super.o();
        }

        @Override // com.google.protobuf.g0, com.google.protobuf.h0
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public Field getDefaultInstanceForType() {
            return Field.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a, com.google.protobuf.h0
        public Descriptors.b getDescriptorForType() {
            return a1.f8937c;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.protobuf.Field.b w(com.google.protobuf.k r3, com.google.protobuf.s r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.m0 r1 = com.google.protobuf.Field.access$1400()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.k(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
                com.google.protobuf.Field r3 = (com.google.protobuf.Field) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.InvalidProtocolBufferException -> L13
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
                com.google.protobuf.Field r4 = (com.google.protobuf.Field) r4     // Catch: java.lang.Throwable -> L11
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Field.b.w(com.google.protobuf.k, com.google.protobuf.s):com.google.protobuf.Field$b");
        }

        public b i0(Field field) {
            if (field == Field.getDefaultInstance()) {
                return this;
            }
            if (field.kind_ != 0) {
                n0(field.getKindValue());
            }
            if (field.cardinality_ != 0) {
                l0(field.getCardinalityValue());
            }
            if (field.getNumber() != 0) {
                o0(field.getNumber());
            }
            if (!field.getName().isEmpty()) {
                this.f8739k = field.name_;
                T();
            }
            if (!field.getTypeUrl().isEmpty()) {
                this.f8740o = field.typeUrl_;
                T();
            }
            if (field.getOneofIndex() != 0) {
                p0(field.getOneofIndex());
            }
            if (field.getPacked()) {
                q0(field.getPacked());
            }
            if (this.f8744s == null) {
                if (!field.options_.isEmpty()) {
                    if (this.f8743r.isEmpty()) {
                        this.f8743r = field.options_;
                        this.f8735e &= -129;
                    } else {
                        d0();
                        this.f8743r.addAll(field.options_);
                    }
                    T();
                }
            } else if (!field.options_.isEmpty()) {
                if (this.f8744s.i()) {
                    this.f8744s.e();
                    this.f8744s = null;
                    this.f8743r = field.options_;
                    this.f8735e &= -129;
                    this.f8744s = GeneratedMessageV3.alwaysUseFieldBuilders ? f0() : null;
                } else {
                    this.f8744s.b(field.options_);
                }
            }
            if (!field.getJsonName().isEmpty()) {
                this.f8745v = field.jsonName_;
                T();
            }
            if (!field.getDefaultValue().isEmpty()) {
                this.f8746w = field.defaultValue_;
                T();
            }
            Q(field.unknownFields);
            T();
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public b x(e0 e0Var) {
            if (e0Var instanceof Field) {
                return i0((Field) e0Var);
            }
            super.x(e0Var);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public final b Q(b1 b1Var) {
            return (b) super.Q(b1Var);
        }

        public b l0(int i11) {
            this.f8737g = i11;
            T();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public b e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (b) super.e0(fieldDescriptor, obj);
        }

        public b n0(int i11) {
            this.f8736f = i11;
            T();
            return this;
        }

        public b o0(int i11) {
            this.f8738i = i11;
            T();
            return this;
        }

        public b p0(int i11) {
            this.f8741p = i11;
            T();
            return this;
        }

        public b q0(boolean z11) {
            this.f8742q = z11;
            T();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public final b a0(b1 b1Var) {
            return (b) super.X(b1Var);
        }

        /* synthetic */ b(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private b() {
            this.f8736f = 0;
            this.f8737g = 0;
            this.f8739k = "";
            this.f8740o = "";
            this.f8743r = Collections.emptyList();
            this.f8745v = "";
            this.f8746w = "";
            g0();
        }

        private b(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f8736f = 0;
            this.f8737g = 0;
            this.f8739k = "";
            this.f8740o = "";
            this.f8743r = Collections.emptyList();
            this.f8745v = "";
            this.f8746w = "";
            g0();
        }
    }

    /* synthetic */ Field(k kVar, s sVar, a aVar) throws InvalidProtocolBufferException {
        this(kVar, sVar);
    }

    public static Field getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.b getDescriptor() {
        return a1.f8937c;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Field parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Field) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Field parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.j(byteBuffer);
    }

    public static m0<Field> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Field)) {
            return super.equals(obj);
        }
        Field field = (Field) obj;
        return ((((((((((this.kind_ == field.kind_) && this.cardinality_ == field.cardinality_) && getNumber() == field.getNumber()) && getName().equals(field.getName())) && getTypeUrl().equals(field.getTypeUrl())) && getOneofIndex() == field.getOneofIndex()) && getPacked() == field.getPacked()) && getOptionsList().equals(field.getOptionsList())) && getJsonName().equals(field.getJsonName())) && getDefaultValue().equals(field.getDefaultValue())) && this.unknownFields.equals(field.unknownFields);
    }

    public Cardinality getCardinality() {
        Cardinality cardinalityValueOf = Cardinality.valueOf(this.cardinality_);
        return cardinalityValueOf == null ? Cardinality.UNRECOGNIZED : cardinalityValueOf;
    }

    public int getCardinalityValue() {
        return this.cardinality_;
    }

    public String getDefaultValue() {
        Object obj = this.defaultValue_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.defaultValue_ = stringUtf8;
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

    public String getJsonName() {
        Object obj = this.jsonName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.jsonName_ = stringUtf8;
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

    public Kind getKind() {
        Kind kindValueOf = Kind.valueOf(this.kind_);
        return kindValueOf == null ? Kind.UNRECOGNIZED : kindValueOf;
    }

    public int getKindValue() {
        return this.kind_;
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

    public int getOneofIndex() {
        return this.oneofIndex_;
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

    public boolean getPacked() {
        return this.packed_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public m0<Field> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        int iL = this.kind_ != Kind.TYPE_UNKNOWN.getNumber() ? CodedOutputStream.l(1, this.kind_) + 0 : 0;
        if (this.cardinality_ != Cardinality.CARDINALITY_UNKNOWN.getNumber()) {
            iL += CodedOutputStream.l(2, this.cardinality_);
        }
        int i12 = this.number_;
        if (i12 != 0) {
            iL += CodedOutputStream.v(3, i12);
        }
        if (!getNameBytes().isEmpty()) {
            iL += GeneratedMessageV3.computeStringSize(4, this.name_);
        }
        if (!getTypeUrlBytes().isEmpty()) {
            iL += GeneratedMessageV3.computeStringSize(6, this.typeUrl_);
        }
        int i13 = this.oneofIndex_;
        if (i13 != 0) {
            iL += CodedOutputStream.v(7, i13);
        }
        boolean z11 = this.packed_;
        if (z11) {
            iL += CodedOutputStream.e(8, z11);
        }
        for (int i14 = 0; i14 < this.options_.size(); i14++) {
            iL += CodedOutputStream.E(9, this.options_.get(i14));
        }
        if (!getJsonNameBytes().isEmpty()) {
            iL += GeneratedMessageV3.computeStringSize(10, this.jsonName_);
        }
        if (!getDefaultValueBytes().isEmpty()) {
            iL += GeneratedMessageV3.computeStringSize(11, this.defaultValue_);
        }
        int serializedSize = iL + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public String getTypeUrl() {
        Object obj = this.typeUrl_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.typeUrl_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getTypeUrlBytes() {
        Object obj = this.typeUrl_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.typeUrl_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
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
        int iHashCode = ((((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.kind_) * 37) + 2) * 53) + this.cardinality_) * 37) + 3) * 53) + getNumber()) * 37) + 4) * 53) + getName().hashCode()) * 37) + 6) * 53) + getTypeUrl().hashCode()) * 37) + 7) * 53) + getOneofIndex()) * 37) + 8) * 53) + w.d(getPacked());
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 9) * 53) + getOptionsList().hashCode();
        }
        int iHashCode2 = (((((((((iHashCode * 37) + 10) * 53) + getJsonName().hashCode()) * 37) + 11) * 53) + getDefaultValue().hashCode()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.e internalGetFieldAccessorTable() {
        return a1.f8938d.e(Field.class, b.class);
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
        if (this.kind_ != Kind.TYPE_UNKNOWN.getNumber()) {
            codedOutputStream.m0(1, this.kind_);
        }
        if (this.cardinality_ != Cardinality.CARDINALITY_UNKNOWN.getNumber()) {
            codedOutputStream.m0(2, this.cardinality_);
        }
        int i11 = this.number_;
        if (i11 != 0) {
            codedOutputStream.w0(3, i11);
        }
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.name_);
        }
        if (!getTypeUrlBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 6, this.typeUrl_);
        }
        int i12 = this.oneofIndex_;
        if (i12 != 0) {
            codedOutputStream.w0(7, i12);
        }
        boolean z11 = this.packed_;
        if (z11) {
            codedOutputStream.e0(8, z11);
        }
        for (int i13 = 0; i13 < this.options_.size(); i13++) {
            codedOutputStream.A0(9, this.options_.get(i13));
        }
        if (!getJsonNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 10, this.jsonName_);
        }
        if (!getDefaultValueBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 11, this.defaultValue_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Field(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static b newBuilder(Field field) {
        return DEFAULT_INSTANCE.toBuilder().i0(field);
    }

    public static Field parseFrom(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
        return PARSER.m(byteBuffer, sVar);
    }

    private Field(GeneratedMessageV3.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Field parseDelimitedFrom(InputStream inputStream, s sVar) throws IOException {
        return (Field) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, sVar);
    }

    public static Field parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.c(byteString);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
    public Field getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new b(aVar) : new b(aVar).i0(this);
    }

    public static Field parseFrom(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        return PARSER.b(byteString, sVar);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
    public b newBuilderForType() {
        return newBuilder();
    }

    private Field() {
        this.memoizedIsInitialized = (byte) -1;
        this.kind_ = 0;
        this.cardinality_ = 0;
        this.number_ = 0;
        this.name_ = "";
        this.typeUrl_ = "";
        this.oneofIndex_ = 0;
        this.packed_ = false;
        this.options_ = Collections.emptyList();
        this.jsonName_ = "";
        this.defaultValue_ = "";
    }

    public static Field parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.GeneratedMessageV3
    public b newBuilderForType(GeneratedMessageV3.c cVar) {
        return new b(cVar, null);
    }

    public static Field parseFrom(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
        return PARSER.n(bArr, sVar);
    }

    public static Field parseFrom(InputStream inputStream) throws IOException {
        return (Field) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Field parseFrom(InputStream inputStream, s sVar) throws IOException {
        return (Field) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, sVar);
    }

    public static Field parseFrom(k kVar) throws IOException {
        return (Field) GeneratedMessageV3.parseWithIOException(PARSER, kVar);
    }

    public static Field parseFrom(k kVar, s sVar) throws IOException {
        return (Field) GeneratedMessageV3.parseWithIOException(PARSER, kVar, sVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v3 */
    private Field(k kVar, s sVar) throws InvalidProtocolBufferException {
        this();
        sVar.getClass();
        b1.b bVarJ = b1.j();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            char c11 = 128;
            ?? unknownFieldProto3 = 128;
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
                            case 8:
                                this.kind_ = kVar.r();
                                break;
                            case 16:
                                this.cardinality_ = kVar.r();
                                break;
                            case 24:
                                this.number_ = kVar.w();
                                break;
                            case 34:
                                this.name_ = kVar.H();
                                break;
                            case 50:
                                this.typeUrl_ = kVar.H();
                                break;
                            case 56:
                                this.oneofIndex_ = kVar.w();
                                break;
                            case 64:
                                this.packed_ = kVar.o();
                                break;
                            case 74:
                                int i12 = (i11 == true ? 1 : 0) & 128;
                                i11 = i11;
                                if (i12 != 128) {
                                    this.options_ = new ArrayList();
                                    i11 = (i11 == true ? 1 : 0) | 128;
                                }
                                this.options_.add((Option) kVar.y(Option.parser(), sVar));
                                break;
                            case 82:
                                this.jsonName_ = kVar.H();
                                break;
                            case 90:
                                this.defaultValue_ = kVar.H();
                                break;
                            default:
                                unknownFieldProto3 = parseUnknownFieldProto3(kVar, bVarJ, sVar, I);
                                if (unknownFieldProto3 == 0) {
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
                if (((i11 == true ? 1 : 0) & 128) == unknownFieldProto3) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = bVarJ.build();
                makeExtensionsImmutable();
            }
        }
    }
}
