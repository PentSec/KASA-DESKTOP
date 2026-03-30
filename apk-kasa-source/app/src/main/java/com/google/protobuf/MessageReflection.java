package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.WireFormat;
import com.google.protobuf.b1;
import com.google.protobuf.e0;
import com.google.protobuf.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class MessageReflection {

    interface MergeTarget {

        public enum ContainerType {
            MESSAGE,
            EXTENSION_SET
        }

        MergeTarget a(Descriptors.FieldDescriptor fieldDescriptor, Object obj);

        q.b b(q qVar, Descriptors.b bVar, int i11);

        MergeTarget c(Descriptors.FieldDescriptor fieldDescriptor, Object obj);

        WireFormat.Utf8Validation d(Descriptors.FieldDescriptor fieldDescriptor);

        Object e(ByteString byteString, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException;

        Object f(k kVar, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException;

        ContainerType g();

        Object h(k kVar, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException;

        boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8859a;

        static {
            int[] iArr = new int[Descriptors.FieldDescriptor.Type.values().length];
            f8859a = iArr;
            try {
                iArr[Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8859a[Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8859a[Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static class b implements MergeTarget {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e0.a f8860a;

        public b(e0.a aVar) {
            this.f8860a = aVar;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public MergeTarget a(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            this.f8860a.e0(fieldDescriptor, obj);
            return this;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public q.b b(q qVar, Descriptors.b bVar, int i11) {
            return qVar.d(bVar, i11);
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public MergeTarget c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            this.f8860a.c(fieldDescriptor, obj);
            return this;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public WireFormat.Utf8Validation d(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.E()) {
                return WireFormat.Utf8Validation.STRICT;
            }
            fieldDescriptor.Q();
            return WireFormat.Utf8Validation.LOOSE;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public Object e(ByteString byteString, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException {
            e0 e0Var2;
            e0.a aVarNewBuilderForType = e0Var != null ? e0Var.newBuilderForType() : this.f8860a.q(fieldDescriptor);
            if (!fieldDescriptor.Q() && (e0Var2 = (e0) i(fieldDescriptor)) != null) {
                aVarNewBuilderForType.x(e0Var2);
            }
            aVarNewBuilderForType.R(byteString, sVar);
            return aVarNewBuilderForType.b();
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public Object f(k kVar, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException {
            e0 e0Var2;
            e0.a aVarNewBuilderForType = e0Var != null ? e0Var.newBuilderForType() : this.f8860a.q(fieldDescriptor);
            if (!fieldDescriptor.Q() && (e0Var2 = (e0) i(fieldDescriptor)) != null) {
                aVarNewBuilderForType.x(e0Var2);
            }
            kVar.z(aVarNewBuilderForType, sVar);
            return aVarNewBuilderForType.b();
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public MergeTarget.ContainerType g() {
            return MergeTarget.ContainerType.MESSAGE;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public Object h(k kVar, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException {
            e0 e0Var2;
            e0.a aVarNewBuilderForType = e0Var != null ? e0Var.newBuilderForType() : this.f8860a.q(fieldDescriptor);
            if (!fieldDescriptor.Q() && (e0Var2 = (e0) i(fieldDescriptor)) != null) {
                aVarNewBuilderForType.x(e0Var2);
            }
            kVar.v(fieldDescriptor.getNumber(), aVarNewBuilderForType, sVar);
            return aVarNewBuilderForType.b();
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.f8860a.hasField(fieldDescriptor);
        }

        public Object i(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.f8860a.getField(fieldDescriptor);
        }
    }

    static class c implements MergeTarget {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<Descriptors.FieldDescriptor> f8861a;

        c(v<Descriptors.FieldDescriptor> vVar) {
            this.f8861a = vVar;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public MergeTarget a(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            this.f8861a.B(fieldDescriptor, obj);
            return this;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public q.b b(q qVar, Descriptors.b bVar, int i11) {
            return qVar.d(bVar, i11);
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public MergeTarget c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            this.f8861a.a(fieldDescriptor, obj);
            return this;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public WireFormat.Utf8Validation d(Descriptors.FieldDescriptor fieldDescriptor) {
            return fieldDescriptor.E() ? WireFormat.Utf8Validation.STRICT : WireFormat.Utf8Validation.LOOSE;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public Object e(ByteString byteString, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException {
            e0 e0Var2;
            e0.a aVarNewBuilderForType = e0Var.newBuilderForType();
            if (!fieldDescriptor.Q() && (e0Var2 = (e0) i(fieldDescriptor)) != null) {
                aVarNewBuilderForType.x(e0Var2);
            }
            aVarNewBuilderForType.R(byteString, sVar);
            return aVarNewBuilderForType.b();
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public Object f(k kVar, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException {
            e0 e0Var2;
            e0.a aVarNewBuilderForType = e0Var.newBuilderForType();
            if (!fieldDescriptor.Q() && (e0Var2 = (e0) i(fieldDescriptor)) != null) {
                aVarNewBuilderForType.x(e0Var2);
            }
            kVar.z(aVarNewBuilderForType, sVar);
            return aVarNewBuilderForType.b();
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public MergeTarget.ContainerType g() {
            return MergeTarget.ContainerType.EXTENSION_SET;
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public Object h(k kVar, s sVar, Descriptors.FieldDescriptor fieldDescriptor, e0 e0Var) throws IOException {
            e0 e0Var2;
            e0.a aVarNewBuilderForType = e0Var.newBuilderForType();
            if (!fieldDescriptor.Q() && (e0Var2 = (e0) i(fieldDescriptor)) != null) {
                aVarNewBuilderForType.x(e0Var2);
            }
            kVar.v(fieldDescriptor.getNumber(), aVarNewBuilderForType, sVar);
            return aVarNewBuilderForType.b();
        }

        @Override // com.google.protobuf.MessageReflection.MergeTarget
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.f8861a.r(fieldDescriptor);
        }

        public Object i(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.f8861a.k(fieldDescriptor);
        }
    }

    static String a(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : list) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    private static void b(k kVar, q.b bVar, s sVar, MergeTarget mergeTarget) throws IOException {
        Descriptors.FieldDescriptor fieldDescriptor = bVar.f9125a;
        mergeTarget.a(fieldDescriptor, mergeTarget.f(kVar, sVar, fieldDescriptor, bVar.f9126b));
    }

    static List<String> c(h0 h0Var) {
        ArrayList arrayList = new ArrayList();
        d(h0Var, "", arrayList);
        return arrayList;
    }

    private static void d(h0 h0Var, String str, List<String> list) {
        for (Descriptors.FieldDescriptor fieldDescriptor : h0Var.getDescriptorForType().n()) {
            if (fieldDescriptor.D() && !h0Var.hasField(fieldDescriptor)) {
                list.add(str + fieldDescriptor.getName());
            }
        }
        for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : h0Var.getAllFields().entrySet()) {
            Descriptors.FieldDescriptor key = entry.getKey();
            Object value = entry.getValue();
            if (key.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (key.Q()) {
                    Iterator it = ((List) value).iterator();
                    int i11 = 0;
                    while (it.hasNext()) {
                        d((h0) it.next(), j(str, key, i11), list);
                        i11++;
                    }
                } else if (h0Var.hasField(key)) {
                    d((h0) value, j(str, key, -1), list);
                }
            }
        }
    }

    static int e(e0 e0Var, Map<Descriptors.FieldDescriptor, Object> map) {
        boolean messageSetWireFormat = e0Var.getDescriptorForType().r().getMessageSetWireFormat();
        int iD = 0;
        for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : map.entrySet()) {
            Descriptors.FieldDescriptor key = entry.getKey();
            Object value = entry.getValue();
            iD += (messageSetWireFormat && key.x() && key.w() == Descriptors.FieldDescriptor.Type.MESSAGE && !key.Q()) ? CodedOutputStream.D(key.getNumber(), (e0) value) : v.h(key, value);
        }
        b1 unknownFields = e0Var.getUnknownFields();
        return iD + (messageSetWireFormat ? unknownFields.i() : unknownFields.getSerializedSize());
    }

    static boolean f(h0 h0Var) {
        for (Descriptors.FieldDescriptor fieldDescriptor : h0Var.getDescriptorForType().n()) {
            if (fieldDescriptor.D() && !h0Var.hasField(fieldDescriptor)) {
                return false;
            }
        }
        for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : h0Var.getAllFields().entrySet()) {
            Descriptors.FieldDescriptor key = entry.getKey();
            if (key.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (key.Q()) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        if (!((e0) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (!((e0) entry.getValue()).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean g(com.google.protobuf.k r7, com.google.protobuf.b1.b r8, com.google.protobuf.s r9, com.google.protobuf.Descriptors.b r10, com.google.protobuf.MessageReflection.MergeTarget r11, int r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageReflection.g(com.google.protobuf.k, com.google.protobuf.b1$b, com.google.protobuf.s, com.google.protobuf.Descriptors$b, com.google.protobuf.MessageReflection$MergeTarget, int):boolean");
    }

    private static void h(ByteString byteString, q.b bVar, s sVar, MergeTarget mergeTarget) throws IOException {
        Descriptors.FieldDescriptor fieldDescriptor = bVar.f9125a;
        if (mergeTarget.hasField(fieldDescriptor) || s.b()) {
            mergeTarget.a(fieldDescriptor, mergeTarget.e(byteString, sVar, fieldDescriptor, bVar.f9126b));
        } else {
            mergeTarget.a(fieldDescriptor, new x(bVar.f9126b, sVar, byteString));
        }
    }

    private static void i(k kVar, b1.b bVar, s sVar, Descriptors.b bVar2, MergeTarget mergeTarget) throws IOException {
        int iJ = 0;
        ByteString byteStringP = null;
        q.b bVarB = null;
        while (true) {
            int I = kVar.I();
            if (I == 0) {
                break;
            }
            if (I == WireFormat.f8931c) {
                iJ = kVar.J();
                if (iJ != 0 && (sVar instanceof q)) {
                    bVarB = mergeTarget.b((q) sVar, bVar2, iJ);
                }
            } else if (I == WireFormat.f8932d) {
                if (iJ == 0 || bVarB == null || !s.b()) {
                    byteStringP = kVar.p();
                } else {
                    b(kVar, bVarB, sVar, mergeTarget);
                    byteStringP = null;
                }
            } else if (!kVar.N(I)) {
                break;
            }
        }
        kVar.a(WireFormat.f8930b);
        if (byteStringP == null || iJ == 0) {
            return;
        }
        if (bVarB != null) {
            h(byteStringP, bVarB, sVar, mergeTarget);
        } else if (bVar != null) {
            bVar.n(iJ, b1.c.s().e(byteStringP).g());
        }
    }

    private static String j(String str, Descriptors.FieldDescriptor fieldDescriptor, int i11) {
        StringBuilder sb2 = new StringBuilder(str);
        if (fieldDescriptor.x()) {
            sb2.append('(');
            sb2.append(fieldDescriptor.b());
            sb2.append(')');
        } else {
            sb2.append(fieldDescriptor.getName());
        }
        if (i11 != -1) {
            sb2.append('[');
            sb2.append(i11);
            sb2.append(']');
        }
        sb2.append('.');
        return sb2.toString();
    }

    static void k(e0 e0Var, Map<Descriptors.FieldDescriptor, Object> map, CodedOutputStream codedOutputStream, boolean z11) throws IOException {
        boolean messageSetWireFormat = e0Var.getDescriptorForType().r().getMessageSetWireFormat();
        if (z11) {
            TreeMap treeMap = new TreeMap(map);
            for (Descriptors.FieldDescriptor fieldDescriptor : e0Var.getDescriptorForType().n()) {
                if (fieldDescriptor.D() && !treeMap.containsKey(fieldDescriptor)) {
                    treeMap.put(fieldDescriptor, e0Var.getField(fieldDescriptor));
                }
            }
            map = treeMap;
        }
        for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : map.entrySet()) {
            Descriptors.FieldDescriptor key = entry.getKey();
            Object value = entry.getValue();
            if (messageSetWireFormat && key.x() && key.w() == Descriptors.FieldDescriptor.Type.MESSAGE && !key.Q()) {
                codedOutputStream.C0(key.getNumber(), (e0) value);
            } else {
                v.F(key, value, codedOutputStream);
            }
        }
        b1 unknownFields = e0Var.getUnknownFields();
        if (messageSetWireFormat) {
            unknownFields.r(codedOutputStream);
        } else {
            unknownFields.writeTo(codedOutputStream);
        }
    }
}
