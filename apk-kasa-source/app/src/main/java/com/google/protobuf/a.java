package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.MessageReflection;
import com.google.protobuf.b;
import com.google.protobuf.b1;
import com.google.protobuf.e0;
import com.google.protobuf.w;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AbstractMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends com.google.protobuf.b implements e0 {
    protected int memoizedSize = -1;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessage.java */
    public static abstract class AbstractC0172a<BuilderType extends AbstractC0172a<BuilderType>> extends b.a implements e0.a {
        protected static UninitializedMessageException D(e0 e0Var) {
            return new UninitializedMessageException(MessageReflection.c(e0Var));
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType m(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            return (BuilderType) super.m(bArr, i11, i12);
        }

        @Override // com.google.protobuf.f0.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public BuilderType l(byte[] bArr, int i11, int i12, s sVar) throws InvalidProtocolBufferException {
            return (BuilderType) super.n(bArr, i11, i12, sVar);
        }

        /* JADX INFO: renamed from: C */
        public BuilderType Q(b1 b1Var) {
            a0(b1.k(getUnknownFields()).v(b1Var).build());
            return this;
        }

        @Override // 
        public BuilderType o() {
            throw new UnsupportedOperationException("clone() should be implemented in subclasses.");
        }

        void r() {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        void s() {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        public String toString() {
            return TextFormat.p(this);
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public BuilderType R(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
            return (BuilderType) super.g(byteString, sVar);
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public BuilderType h(k kVar) throws IOException {
            return (BuilderType) w(kVar, q.e());
        }

        @Override // com.google.protobuf.b.a
        public BuilderType w(k kVar, s sVar) throws IOException {
            int I;
            b1.b bVarK = getDescriptorForType().a().q() == Descriptors.FileDescriptor.Syntax.PROTO3 ? kVar.M() : kVar.L() ? null : b1.k(getUnknownFields());
            do {
                I = kVar.I();
                if (I == 0) {
                    break;
                }
            } while (MessageReflection.g(kVar, bVarK, sVar, getDescriptorForType(), new MessageReflection.b(this), I));
            if (bVarK != null) {
                a0(bVarK.build());
            }
            return this;
        }

        @Override // com.google.protobuf.e0.a
        public BuilderType x(e0 e0Var) {
            return (BuilderType) y(e0Var, e0Var.getAllFields());
        }

        BuilderType y(e0 e0Var, Map<Descriptors.FieldDescriptor, Object> map) {
            if (e0Var.getDescriptorForType() != getDescriptorForType()) {
                throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            }
            for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : map.entrySet()) {
                Descriptors.FieldDescriptor key = entry.getKey();
                if (key.Q()) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        c(key, it.next());
                    }
                } else if (key.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    e0 e0Var2 = (e0) getField(key);
                    if (e0Var2 == e0Var2.getDefaultInstanceForType()) {
                        e0(key, entry.getValue());
                    } else {
                        e0(key, e0Var2.newBuilderForType().x(e0Var2).x((e0) entry.getValue()).build());
                    }
                } else {
                    e0(key, entry.getValue());
                }
            }
            Q(e0Var.getUnknownFields());
            return this;
        }

        @Override // com.google.protobuf.f0.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public BuilderType p(byte[] bArr) throws InvalidProtocolBufferException {
            return (BuilderType) super.k(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: AbstractMessage.java */
    public interface b {
        void a();
    }

    private static boolean compareBytes(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : toByteString(obj).equals(toByteString(obj2));
    }

    static boolean compareFields(Map<Descriptors.FieldDescriptor, Object> map, Map<Descriptors.FieldDescriptor, Object> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Descriptors.FieldDescriptor fieldDescriptor : map.keySet()) {
            if (!map2.containsKey(fieldDescriptor)) {
                return false;
            }
            Object obj = map.get(fieldDescriptor);
            Object obj2 = map2.get(fieldDescriptor);
            if (fieldDescriptor.w() == Descriptors.FieldDescriptor.Type.BYTES) {
                if (fieldDescriptor.Q()) {
                    List list = (List) obj;
                    List list2 = (List) obj2;
                    if (list.size() != list2.size()) {
                        return false;
                    }
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!compareBytes(list.get(i11), list2.get(i11))) {
                            return false;
                        }
                    }
                } else if (!compareBytes(obj, obj2)) {
                    return false;
                }
            } else if (fieldDescriptor.z()) {
                if (!compareMapField(obj, obj2)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean compareMapField(Object obj, Object obj2) {
        return MapFieldLite.equals(convertMapEntryListToMap((List) obj), convertMapEntryListToMap((List) obj2));
    }

    private static Map convertMapEntryListToMap(List list) {
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        e0 e0Var = (e0) it.next();
        Descriptors.b descriptorForType = e0Var.getDescriptorForType();
        Descriptors.FieldDescriptor fieldDescriptorH = descriptorForType.h("key");
        Descriptors.FieldDescriptor fieldDescriptorH2 = descriptorForType.h("value");
        Object field = e0Var.getField(fieldDescriptorH2);
        if (field instanceof Descriptors.d) {
            field = Integer.valueOf(((Descriptors.d) field).getNumber());
        }
        map.put(e0Var.getField(fieldDescriptorH), field);
        while (it.hasNext()) {
            e0 e0Var2 = (e0) it.next();
            Object field2 = e0Var2.getField(fieldDescriptorH2);
            if (field2 instanceof Descriptors.d) {
                field2 = Integer.valueOf(((Descriptors.d) field2).getNumber());
            }
            map.put(e0Var2.getField(fieldDescriptorH), field2);
        }
        return map;
    }

    @Deprecated
    protected static int hashBoolean(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    @Deprecated
    protected static int hashEnum(w.a aVar) {
        return aVar.getNumber();
    }

    @Deprecated
    protected static int hashEnumList(List<? extends w.a> list) {
        Iterator<? extends w.a> it = list.iterator();
        int iHashEnum = 1;
        while (it.hasNext()) {
            iHashEnum = (iHashEnum * 31) + hashEnum(it.next());
        }
        return iHashEnum;
    }

    protected static int hashFields(int i11, Map<Descriptors.FieldDescriptor, Object> map) {
        int i12;
        int iG;
        for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : map.entrySet()) {
            Descriptors.FieldDescriptor key = entry.getKey();
            Object value = entry.getValue();
            int number = (i11 * 37) + key.getNumber();
            if (key.z()) {
                i12 = number * 53;
                iG = hashMapField(value);
            } else if (key.w() != Descriptors.FieldDescriptor.Type.ENUM) {
                i12 = number * 53;
                iG = value.hashCode();
            } else if (key.Q()) {
                i12 = number * 53;
                iG = w.h((List) value);
            } else {
                i12 = number * 53;
                iG = w.g((w.a) value);
            }
            i11 = i12 + iG;
        }
        return i11;
    }

    @Deprecated
    protected static int hashLong(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    private static int hashMapField(Object obj) {
        return MapFieldLite.calculateHashCodeForMap(convertMapEntryListToMap((List) obj));
    }

    private static ByteString toByteString(Object obj) {
        return obj instanceof byte[] ? ByteString.copyFrom((byte[]) obj) : (ByteString) obj;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (getDescriptorForType() != e0Var.getDescriptorForType()) {
            return false;
        }
        return compareFields(getAllFields(), e0Var.getAllFields()) && getUnknownFields().equals(e0Var.getUnknownFields());
    }

    public List<String> findInitializationErrors() {
        return MessageReflection.c(this);
    }

    public String getInitializationErrorString() {
        return MessageReflection.a(findInitializationErrors());
    }

    @Override // com.google.protobuf.b
    int getMemoizedSerializedSize() {
        return this.memoizedSize;
    }

    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.g gVar) {
        throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
    }

    @Override // com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        int iE = MessageReflection.e(this, getAllFields());
        this.memoizedSize = iE;
        return iE;
    }

    public boolean hasOneof(Descriptors.g gVar) {
        throw new UnsupportedOperationException("hasOneof() is not implemented.");
    }

    public int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashFields = (hashFields(779 + getDescriptorForType().hashCode(), getAllFields()) * 29) + getUnknownFields().hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.g0
    public boolean isInitialized() {
        return MessageReflection.f(this);
    }

    protected e0.a newBuilderForType(b bVar) {
        throw new UnsupportedOperationException("Nested builder is not supported for this type.");
    }

    @Override // com.google.protobuf.b
    UninitializedMessageException newUninitializedMessageException() {
        return AbstractC0172a.D(this);
    }

    @Override // com.google.protobuf.b
    void setMemoizedSerializedSize(int i11) {
        this.memoizedSize = i11;
    }

    public final String toString() {
        return TextFormat.p(this);
    }

    @Override // com.google.protobuf.f0
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        MessageReflection.k(this, getAllFields(), codedOutputStream, false);
    }
}
