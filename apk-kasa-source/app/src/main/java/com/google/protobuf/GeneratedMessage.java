package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Extension;
import com.google.protobuf.MessageReflection;
import com.google.protobuf.a;
import com.google.protobuf.b1;
import com.google.protobuf.e0;
import com.google.protobuf.f0;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GeneratedMessage extends com.google.protobuf.a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8750a = 0;
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected b1 unknownFields;

    class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.b f8755a;

        a(a.b bVar) {
            this.f8755a = bVar;
        }

        @Override // com.google.protobuf.a.b
        public void a() {
            this.f8755a.a();
        }
    }

    static class b extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f8757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8758c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e0 e0Var, int i11) {
            super(null);
            this.f8757b = e0Var;
            this.f8758c = i11;
        }

        @Override // com.google.protobuf.GeneratedMessage.h
        public Descriptors.FieldDescriptor b() {
            return this.f8757b.getDescriptorForType().l().get(this.f8758c);
        }
    }

    static class c extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f8759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f8760c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e0 e0Var, String str) {
            super(null);
            this.f8759b = e0Var;
            this.f8760c = str;
        }

        @Override // com.google.protobuf.GeneratedMessage.h
        protected Descriptors.FieldDescriptor b() {
            return this.f8759b.getDescriptorForType().h(this.f8760c);
        }
    }

    static class d extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f8761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f8762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f8763d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Class cls, String str, String str2) {
            super(null);
            this.f8761b = cls;
            this.f8762c = str;
            this.f8763d = str2;
        }

        @Override // com.google.protobuf.GeneratedMessage.h
        protected Descriptors.FieldDescriptor b() {
            try {
                return ((Descriptors.FileDescriptor) this.f8761b.getClassLoader().loadClass(this.f8762c).getField("descriptor").get(null)).h(this.f8763d);
            } catch (Exception e11) {
                throw new RuntimeException("Cannot load descriptors: " + this.f8762c + " is not a valid descriptor class name", e11);
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8764a;

        static {
            int[] iArr = new int[Descriptors.FieldDescriptor.JavaType.values().length];
            f8764a = iArr;
            try {
                iArr[Descriptors.FieldDescriptor.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8764a[Descriptors.FieldDescriptor.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class f<BuilderType extends f<BuilderType>> extends a.AbstractC0172a<BuilderType> {
    }

    protected interface g extends a.b {
    }

    private static abstract class h implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Descriptors.FieldDescriptor f8765a;

        private h() {
        }

        @Override // com.google.protobuf.GeneratedMessage.j
        public Descriptors.FieldDescriptor a() {
            if (this.f8765a == null) {
                synchronized (this) {
                    if (this.f8765a == null) {
                        this.f8765a = b();
                    }
                }
            }
            return this.f8765a;
        }

        protected abstract Descriptors.FieldDescriptor b();

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    public static abstract class i<MessageType extends ExtendableMessage, BuilderType extends i<MessageType, BuilderType>> extends f<BuilderType> implements h0 {
        static /* synthetic */ v E(i iVar) {
            throw null;
        }
    }

    interface j {
        Descriptors.FieldDescriptor a();
    }

    public static final class k {

        private interface a {
        }

        private static class b {
        }

        static /* synthetic */ Descriptors.b a(k kVar) {
            throw null;
        }

        static /* synthetic */ b b(k kVar, Descriptors.g gVar) {
            throw null;
        }

        static /* synthetic */ a c(k kVar, Descriptors.FieldDescriptor fieldDescriptor) {
            throw null;
        }
    }

    public static class l<ContainingType extends e0, Type> extends Extension<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private j f8766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f8767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f8768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final java.lang.reflect.Method f8769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final java.lang.reflect.Method f8770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Extension.ExtensionType f8771f;

        l(j jVar, Class cls, e0 e0Var, Extension.ExtensionType extensionType) {
            if (e0.class.isAssignableFrom(cls) && !cls.isInstance(e0Var)) {
                throw new IllegalArgumentException("Bad messageDefaultInstance for " + cls.getName());
            }
            this.f8766a = jVar;
            this.f8767b = cls;
            this.f8768c = e0Var;
            if (o0.class.isAssignableFrom(cls)) {
                this.f8769d = GeneratedMessage.getMethodOrDie(cls, "valueOf", Descriptors.d.class);
                this.f8770e = GeneratedMessage.getMethodOrDie(cls, "getValueDescriptor", new Class[0]);
            } else {
                this.f8769d = null;
                this.f8770e = null;
            }
            this.f8771f = extensionType;
        }

        @Override // com.google.protobuf.Extension
        protected Object c(Object obj) {
            Descriptors.FieldDescriptor fieldDescriptorD = d();
            if (!fieldDescriptorD.Q()) {
                return e(obj);
            }
            if (fieldDescriptorD.t() != Descriptors.FieldDescriptor.JavaType.MESSAGE && fieldDescriptorD.t() != Descriptors.FieldDescriptor.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next()));
            }
            return arrayList;
        }

        @Override // com.google.protobuf.Extension
        public Descriptors.FieldDescriptor d() {
            j jVar = this.f8766a;
            if (jVar != null) {
                return jVar.a();
            }
            throw new IllegalStateException("getDescriptor() called before internalInit()");
        }

        @Override // com.google.protobuf.Extension
        protected Object e(Object obj) {
            int i11 = e.f8764a[d().t().ordinal()];
            return i11 != 1 ? i11 != 2 ? obj : GeneratedMessage.invokeOrDie(this.f8769d, null, (Descriptors.d) obj) : this.f8767b.isInstance(obj) ? obj : this.f8768c.newBuilderForType().x((e0) obj).build();
        }

        @Override // com.google.protobuf.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public e0 a() {
            return this.f8768c;
        }
    }

    protected GeneratedMessage() {
        this.unknownFields = b1.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends ExtendableMessage<MessageType>, T> Extension<MessageType, T> checkNotLite(p<MessageType, T> pVar) {
        if (pVar.b()) {
            throw new IllegalArgumentException("Expected non-lite extension.");
        }
        return (Extension) pVar;
    }

    protected static int computeStringSize(int i11, Object obj) {
        return obj instanceof String ? CodedOutputStream.N(i11, (String) obj) : CodedOutputStream.h(i11, (ByteString) obj);
    }

    protected static int computeStringSizeNoTag(Object obj) {
        return obj instanceof String ? CodedOutputStream.O((String) obj) : CodedOutputStream.i((ByteString) obj);
    }

    static void enableAlwaysUseFieldBuildersForTesting() {
        alwaysUseFieldBuilders = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Map<com.google.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFieldsMutable(boolean r7) {
        /*
            r6 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r6.internalGetFieldAccessorTable()
            r1 = 0
            com.google.protobuf.Descriptors$b r1 = com.google.protobuf.GeneratedMessage.k.a(r1)
            java.util.List r1 = r1.n()
            r2 = 0
        L12:
            int r3 = r1.size()
            if (r2 >= r3) goto L70
            java.lang.Object r3 = r1.get(r2)
            com.google.protobuf.Descriptors$FieldDescriptor r3 = (com.google.protobuf.Descriptors.FieldDescriptor) r3
            com.google.protobuf.Descriptors$g r4 = r3.k()
            if (r4 == 0) goto L37
            int r3 = r4.g()
            int r3 = r3 + (-1)
            int r2 = r2 + r3
            boolean r3 = r6.hasOneof(r4)
            if (r3 != 0) goto L32
            goto L6d
        L32:
            com.google.protobuf.Descriptors$FieldDescriptor r3 = r6.getOneofFieldDescriptor(r4)
            goto L54
        L37:
            boolean r4 = r3.Q()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r6.getField(r3)
            java.util.List r4 = (java.util.List) r4
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L6d
            r0.put(r3, r4)
            goto L6d
        L4d:
            boolean r4 = r6.hasField(r3)
            if (r4 != 0) goto L54
            goto L6d
        L54:
            if (r7 == 0) goto L66
            com.google.protobuf.Descriptors$FieldDescriptor$JavaType r4 = r3.t()
            com.google.protobuf.Descriptors$FieldDescriptor$JavaType r5 = com.google.protobuf.Descriptors.FieldDescriptor.JavaType.STRING
            if (r4 != r5) goto L66
            java.lang.Object r4 = r6.getFieldRaw(r3)
            r0.put(r3, r4)
            goto L6d
        L66:
            java.lang.Object r4 = r6.getField(r3)
            r0.put(r3, r4)
        L6d:
            int r2 = r2 + 1
            goto L12
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.GeneratedMessage.getAllFieldsMutable(boolean):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object invokeOrDie(java.lang.reflect.Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e11);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <ContainingType extends e0, Type> l<ContainingType, Type> newFileScopedGeneratedExtension(Class cls, e0 e0Var) {
        return new l<>(null, cls, e0Var, Extension.ExtensionType.IMMUTABLE);
    }

    public static <ContainingType extends e0, Type> l<ContainingType, Type> newMessageScopedGeneratedExtension(e0 e0Var, int i11, Class cls, e0 e0Var2) {
        return new l<>(new b(e0Var, i11), cls, e0Var2, Extension.ExtensionType.IMMUTABLE);
    }

    protected static <M extends e0> M parseDelimitedWithIOException(m0<M> m0Var, InputStream inputStream) throws IOException {
        try {
            return m0Var.l(inputStream);
        } catch (InvalidProtocolBufferException e11) {
            throw e11.unwrapIOException();
        }
    }

    protected static <M extends e0> M parseWithIOException(m0<M> m0Var, InputStream inputStream) throws IOException {
        try {
            return m0Var.g(inputStream);
        } catch (InvalidProtocolBufferException e11) {
            throw e11.unwrapIOException();
        }
    }

    protected static void writeString(CodedOutputStream codedOutputStream, int i11, Object obj) throws IOException {
        if (obj instanceof String) {
            codedOutputStream.J0(i11, (String) obj);
        } else {
            codedOutputStream.i0(i11, (ByteString) obj);
        }
    }

    protected static void writeStringNoTag(CodedOutputStream codedOutputStream, Object obj) throws IOException {
        if (obj instanceof String) {
            codedOutputStream.K0((String) obj);
        } else {
            codedOutputStream.j0((ByteString) obj);
        }
    }

    @Override // com.google.protobuf.h0
    public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        return Collections.unmodifiableMap(getAllFieldsMutable(false));
    }

    Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
        return Collections.unmodifiableMap(getAllFieldsMutable(true));
    }

    @Override // com.google.protobuf.g0, com.google.protobuf.h0
    public abstract /* synthetic */ e0 getDefaultInstanceForType();

    @Override // com.google.protobuf.g0, com.google.protobuf.h0
    public abstract /* synthetic */ f0 getDefaultInstanceForType();

    @Override // com.google.protobuf.h0
    public Descriptors.b getDescriptorForType() {
        internalGetFieldAccessorTable();
        return k.a(null);
    }

    @Override // com.google.protobuf.h0
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        internalGetFieldAccessorTable();
        k.c(null, fieldDescriptor);
        throw null;
    }

    Object getFieldRaw(Descriptors.FieldDescriptor fieldDescriptor) {
        internalGetFieldAccessorTable();
        k.c(null, fieldDescriptor);
        throw null;
    }

    @Override // com.google.protobuf.a
    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.g gVar) {
        internalGetFieldAccessorTable();
        k.b(null, gVar);
        throw null;
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public m0<? extends GeneratedMessage> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i11) {
        internalGetFieldAccessorTable();
        k.c(null, fieldDescriptor);
        throw null;
    }

    public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        internalGetFieldAccessorTable();
        k.c(null, fieldDescriptor);
        throw null;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.f0
    public int getSerializedSize() {
        int i11 = this.memoizedSize;
        if (i11 != -1) {
            return i11;
        }
        int iE = MessageReflection.e(this, getAllFieldsRaw());
        this.memoizedSize = iE;
        return iE;
    }

    @Override // com.google.protobuf.h0
    public b1 getUnknownFields() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.google.protobuf.h0
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        internalGetFieldAccessorTable();
        k.c(null, fieldDescriptor);
        throw null;
    }

    @Override // com.google.protobuf.a
    public boolean hasOneof(Descriptors.g gVar) {
        internalGetFieldAccessorTable();
        k.b(null, gVar);
        throw null;
    }

    protected abstract k internalGetFieldAccessorTable();

    protected MapField internalGetMapField(int i11) {
        throw new RuntimeException("No map fields found in " + getClass().getName());
    }

    @Override // com.google.protobuf.a, com.google.protobuf.g0
    public boolean isInitialized() {
        for (Descriptors.FieldDescriptor fieldDescriptor : getDescriptorForType().n()) {
            if (fieldDescriptor.D() && !hasField(fieldDescriptor)) {
                return false;
            }
            if (fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (fieldDescriptor.Q()) {
                    Iterator it = ((List) getField(fieldDescriptor)).iterator();
                    while (it.hasNext()) {
                        if (!((e0) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(fieldDescriptor) && !((e0) getField(fieldDescriptor)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public abstract /* synthetic */ e0.a newBuilderForType();

    protected abstract e0.a newBuilderForType(g gVar);

    @Override // com.google.protobuf.a
    protected e0.a newBuilderForType(a.b bVar) {
        return newBuilderForType((g) new a(bVar));
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public abstract /* synthetic */ f0.a newBuilderForType();

    protected boolean parseUnknownField(com.google.protobuf.k kVar, b1.b bVar, s sVar, int i11) throws IOException {
        return bVar.o(i11, kVar);
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public abstract /* synthetic */ e0.a toBuilder();

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public abstract /* synthetic */ f0.a toBuilder();

    protected Object writeReplace() throws ObjectStreamException {
        return new GeneratedMessageLite$SerializedForm(this);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.f0
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        MessageReflection.k(this, getAllFieldsRaw(), codedOutputStream, false);
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage> extends GeneratedMessage implements h0 {
        private static final long serialVersionUID = 1;
        private final v<Descriptors.FieldDescriptor> extensions;

        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<Descriptors.FieldDescriptor, Object>> f8751a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry<Descriptors.FieldDescriptor, Object> f8752b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f8753c;

            /* synthetic */ a(ExtendableMessage extendableMessage, boolean z11, a aVar) {
                this(z11);
            }

            private a(boolean z11) {
                Iterator<Map.Entry<Descriptors.FieldDescriptor, Object>> itV = ExtendableMessage.this.extensions.v();
                this.f8751a = itV;
                if (itV.hasNext()) {
                    this.f8752b = itV.next();
                }
                this.f8753c = z11;
            }
        }

        protected ExtendableMessage() {
            this.extensions = v.z();
        }

        private void verifyContainingType(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.l() != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        private void verifyExtensionContainingType(Extension<MessageType, ?> extension) {
            if (extension.d().l() == getDescriptorForType()) {
                return;
            }
            throw new IllegalArgumentException("Extension is for type \"" + extension.d().l().b() + "\" which does not match message type \"" + getDescriptorForType().b() + "\".");
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.t();
        }

        protected int extensionsSerializedSize() {
            return this.extensions.p();
        }

        protected int extensionsSerializedSizeAsMessageSet() {
            return this.extensions.l();
        }

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.h0
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(getExtensionFields());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.GeneratedMessage
        public Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(getExtensionFields());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.g0, com.google.protobuf.h0
        public abstract /* synthetic */ e0 getDefaultInstanceForType();

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.g0, com.google.protobuf.h0
        public abstract /* synthetic */ f0 getDefaultInstanceForType();

        public final <Type> Type getExtension(p<MessageType, Type> pVar) {
            Extension<MessageType, ?> extensionCheckNotLite = GeneratedMessage.checkNotLite(pVar);
            verifyExtensionContainingType(extensionCheckNotLite);
            Descriptors.FieldDescriptor fieldDescriptorD = extensionCheckNotLite.d();
            Object objK = this.extensions.k(fieldDescriptorD);
            return objK == null ? fieldDescriptorD.Q() ? (Type) Collections.emptyList() : fieldDescriptorD.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? (Type) extensionCheckNotLite.a() : (Type) extensionCheckNotLite.c(fieldDescriptorD.n()) : (Type) extensionCheckNotLite.c(objK);
        }

        public final <Type> int getExtensionCount(p<MessageType, List<Type>> pVar) {
            Extension<MessageType, ?> extensionCheckNotLite = GeneratedMessage.checkNotLite(pVar);
            verifyExtensionContainingType(extensionCheckNotLite);
            return this.extensions.o(extensionCheckNotLite.d());
        }

        protected Map<Descriptors.FieldDescriptor, Object> getExtensionFields() {
            return this.extensions.j();
        }

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.h0
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.x()) {
                return super.getField(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            Object objK = this.extensions.k(fieldDescriptor);
            return objK == null ? fieldDescriptor.Q() ? Collections.emptyList() : fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? m.h(fieldDescriptor.u()) : fieldDescriptor.n() : objK;
        }

        @Override // com.google.protobuf.GeneratedMessage
        public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i11) {
            if (!fieldDescriptor.x()) {
                return super.getRepeatedField(fieldDescriptor, i11);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.n(fieldDescriptor, i11);
        }

        @Override // com.google.protobuf.GeneratedMessage
        public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.x()) {
                return super.getRepeatedFieldCount(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.o(fieldDescriptor);
        }

        public final <Type> boolean hasExtension(p<MessageType, Type> pVar) {
            Extension<MessageType, ?> extensionCheckNotLite = GeneratedMessage.checkNotLite(pVar);
            verifyExtensionContainingType(extensionCheckNotLite);
            return this.extensions.r(extensionCheckNotLite.d());
        }

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.h0
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.x()) {
                return super.hasField(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.r(fieldDescriptor);
        }

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.a, com.google.protobuf.g0
        public boolean isInitialized() {
            return super.isInitialized() && extensionsAreInitialized();
        }

        @Override // com.google.protobuf.GeneratedMessage
        protected void makeExtensionsImmutable() {
            this.extensions.w();
        }

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.f0, com.google.protobuf.e0
        public abstract /* synthetic */ e0.a newBuilderForType();

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.f0, com.google.protobuf.e0
        public abstract /* synthetic */ f0.a newBuilderForType();

        protected ExtendableMessage<MessageType>.a newExtensionWriter() {
            return new a(this, false, null);
        }

        protected ExtendableMessage<MessageType>.a newMessageSetExtensionWriter() {
            return new a(this, true, null);
        }

        @Override // com.google.protobuf.GeneratedMessage
        protected boolean parseUnknownField(com.google.protobuf.k kVar, b1.b bVar, s sVar, int i11) throws IOException {
            return MessageReflection.g(kVar, bVar, sVar, getDescriptorForType(), new MessageReflection.c(this.extensions), i11);
        }

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.f0, com.google.protobuf.e0
        public abstract /* synthetic */ e0.a toBuilder();

        @Override // com.google.protobuf.GeneratedMessage, com.google.protobuf.f0, com.google.protobuf.e0
        public abstract /* synthetic */ f0.a toBuilder();

        protected ExtendableMessage(i<MessageType, ?> iVar) {
            super(iVar);
            this.extensions = i.E(iVar);
        }

        public final <Type> boolean hasExtension(Extension<MessageType, Type> extension) {
            return hasExtension((p) extension);
        }

        public final <Type> int getExtensionCount(Extension<MessageType, List<Type>> extension) {
            return getExtensionCount((p) extension);
        }

        public final <Type> boolean hasExtension(l<MessageType, Type> lVar) {
            return hasExtension((p) lVar);
        }

        public final <Type> int getExtensionCount(l<MessageType, List<Type>> lVar) {
            return getExtensionCount((p) lVar);
        }

        public final <Type> Type getExtension(p<MessageType, List<Type>> pVar, int i11) {
            Extension<MessageType, ?> extensionCheckNotLite = GeneratedMessage.checkNotLite(pVar);
            verifyExtensionContainingType(extensionCheckNotLite);
            return (Type) extensionCheckNotLite.e(this.extensions.n(extensionCheckNotLite.d(), i11));
        }

        public final <Type> Type getExtension(Extension<MessageType, Type> extension) {
            return (Type) getExtension((p) extension);
        }

        public final <Type> Type getExtension(l<MessageType, Type> lVar) {
            return (Type) getExtension((p) lVar);
        }

        public final <Type> Type getExtension(Extension<MessageType, List<Type>> extension, int i11) {
            return (Type) getExtension((p) extension, i11);
        }

        public final <Type> Type getExtension(l<MessageType, List<Type>> lVar, int i11) {
            return (Type) getExtension((p) lVar, i11);
        }
    }

    public static <ContainingType extends e0, Type> l<ContainingType, Type> newFileScopedGeneratedExtension(Class cls, e0 e0Var, String str, String str2) {
        return new l<>(new d(cls, str, str2), cls, e0Var, Extension.ExtensionType.MUTABLE);
    }

    public static <ContainingType extends e0, Type> l<ContainingType, Type> newMessageScopedGeneratedExtension(e0 e0Var, String str, Class cls, e0 e0Var2) {
        return new l<>(new c(e0Var, str), cls, e0Var2, Extension.ExtensionType.MUTABLE);
    }

    protected GeneratedMessage(f<?> fVar) {
        throw null;
    }

    protected static <M extends e0> M parseDelimitedWithIOException(m0<M> m0Var, InputStream inputStream, s sVar) throws IOException {
        try {
            return m0Var.e(inputStream, sVar);
        } catch (InvalidProtocolBufferException e11) {
            throw e11.unwrapIOException();
        }
    }

    protected static <M extends e0> M parseWithIOException(m0<M> m0Var, InputStream inputStream, s sVar) throws IOException {
        try {
            return m0Var.i(inputStream, sVar);
        } catch (InvalidProtocolBufferException e11) {
            throw e11.unwrapIOException();
        }
    }

    protected static <M extends e0> M parseWithIOException(m0<M> m0Var, com.google.protobuf.k kVar) throws IOException {
        try {
            return m0Var.d(kVar);
        } catch (InvalidProtocolBufferException e11) {
            throw e11.unwrapIOException();
        }
    }

    protected static <M extends e0> M parseWithIOException(m0<M> m0Var, com.google.protobuf.k kVar, s sVar) throws IOException {
        try {
            return m0Var.f(kVar, sVar);
        } catch (InvalidProtocolBufferException e11) {
            throw e11.unwrapIOException();
        }
    }

    protected void makeExtensionsImmutable() {
    }
}
