package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessage;
import com.google.protobuf.MessageReflection;
import com.google.protobuf.WireFormat;
import com.google.protobuf.a;
import com.google.protobuf.b1;
import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.w;
import com.google.protobuf.x;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GeneratedMessageV3 extends com.google.protobuf.a implements Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected b1 unknownFields;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.b f8776a;

        a(a.b bVar) {
            this.f8776a = bVar;
        }

        @Override // com.google.protobuf.a.b
        public void a() {
            this.f8776a.a();
        }
    }

    public static abstract class b<BuilderType extends b<BuilderType>> extends a.AbstractC0172a<BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f8778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b<BuilderType>.a f8779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b1 f8781d;

        private class a implements c {
            private a() {
            }

            @Override // com.google.protobuf.a.b
            public void a() {
                b.this.T();
            }

            /* synthetic */ a(b bVar, a aVar) {
                this();
            }
        }

        protected b() {
            this(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<Descriptors.FieldDescriptor, Object> H() {
            TreeMap treeMap = new TreeMap();
            List<Descriptors.FieldDescriptor> listN = M().f8784a.n();
            int iG = 0;
            while (iG < listN.size()) {
                Descriptors.FieldDescriptor fieldDescriptorJ = listN.get(iG);
                Descriptors.g gVarK = fieldDescriptorJ.k();
                if (gVarK != null) {
                    iG += gVarK.g() - 1;
                    if (L(gVarK)) {
                        fieldDescriptorJ = J(gVarK);
                        treeMap.put(fieldDescriptorJ, getField(fieldDescriptorJ));
                    }
                } else if (fieldDescriptorJ.Q()) {
                    List list = (List) getField(fieldDescriptorJ);
                    if (!list.isEmpty()) {
                        treeMap.put(fieldDescriptorJ, list);
                    }
                } else if (hasField(fieldDescriptorJ)) {
                    treeMap.put(fieldDescriptorJ, getField(fieldDescriptorJ));
                }
                iG++;
            }
            return treeMap;
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: F */
        public BuilderType c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            M().f(fieldDescriptor).d(this, obj);
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        /* JADX INFO: renamed from: G */
        public BuilderType o() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.x(b());
            return buildertype;
        }

        public Descriptors.FieldDescriptor J(Descriptors.g gVar) {
            return M().g(gVar).a(this);
        }

        protected c K() {
            if (this.f8779b == null) {
                this.f8779b = new a(this, null);
            }
            return this.f8779b;
        }

        public boolean L(Descriptors.g gVar) {
            return M().g(gVar).c(this);
        }

        protected abstract e M();

        protected MapField N(int i11) {
            throw new RuntimeException("No map fields found in " + getClass().getName());
        }

        protected MapField O(int i11) {
            throw new RuntimeException("No map fields found in " + getClass().getName());
        }

        protected boolean P() {
            return this.f8780c;
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        public BuilderType Q(b1 b1Var) {
            return (BuilderType) a0(b1.k(this.f8781d).v(b1Var).build());
        }

        protected void S() {
            if (this.f8778a != null) {
                s();
            }
        }

        protected final void T() {
            c cVar;
            if (!this.f8780c || (cVar = this.f8778a) == null) {
                return;
            }
            cVar.a();
            this.f8780c = false;
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: U */
        public BuilderType e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            M().f(fieldDescriptor).c(this, obj);
            return this;
        }

        @Override // com.google.protobuf.e0.a
        /* JADX INFO: renamed from: V */
        public BuilderType a0(b1 b1Var) {
            this.f8781d = b1Var;
            T();
            return this;
        }

        protected BuilderType X(b1 b1Var) {
            if (k.e()) {
                return this;
            }
            this.f8781d = b1Var;
            T();
            return this;
        }

        @Override // com.google.protobuf.h0
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            return Collections.unmodifiableMap(H());
        }

        public Descriptors.b getDescriptorForType() {
            return M().f8784a;
        }

        @Override // com.google.protobuf.h0
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            Object objI = M().f(fieldDescriptor).i(this);
            return fieldDescriptor.Q() ? Collections.unmodifiableList((List) objI) : objI;
        }

        @Override // com.google.protobuf.h0
        public final b1 getUnknownFields() {
            return this.f8781d;
        }

        @Override // com.google.protobuf.h0
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            return M().f(fieldDescriptor).f(this);
        }

        @Override // com.google.protobuf.e0.a
        public e0.a q(Descriptors.FieldDescriptor fieldDescriptor) {
            return M().f(fieldDescriptor).g();
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        void r() {
            this.f8778a = null;
        }

        @Override // com.google.protobuf.a.AbstractC0172a
        protected void s() {
            this.f8780c = true;
        }

        protected b(c cVar) {
            this.f8781d = b1.f();
            this.f8778a = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface c extends a.b {
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Descriptors.b f8784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a[] f8785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f8786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c[] f8787d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile boolean f8788e = false;

        private interface a {
            Object a(GeneratedMessageV3 generatedMessageV3);

            int b(GeneratedMessageV3 generatedMessageV3);

            void c(b bVar, Object obj);

            void d(b bVar, Object obj);

            boolean e(GeneratedMessageV3 generatedMessageV3);

            boolean f(b bVar);

            e0.a g();

            Object h(GeneratedMessageV3 generatedMessageV3);

            Object i(b bVar);

            Object j(GeneratedMessageV3 generatedMessageV3, int i11);
        }

        private static class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Descriptors.FieldDescriptor f8789a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final e0 f8790b;

            b(Descriptors.FieldDescriptor fieldDescriptor, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2) {
                this.f8789a = fieldDescriptor;
                this.f8790b = n((GeneratedMessageV3) GeneratedMessageV3.invokeOrDie(GeneratedMessageV3.getMethodOrDie(cls, "getDefaultInstance", new Class[0]), null, new Object[0])).j();
            }

            private e0 l(e0 e0Var) {
                if (e0Var == null) {
                    return null;
                }
                return this.f8790b.getClass().isInstance(e0Var) ? e0Var : this.f8790b.toBuilder().x(e0Var).build();
            }

            private MapField<?, ?> m(b bVar) {
                return bVar.N(this.f8789a.getNumber());
            }

            private MapField<?, ?> n(GeneratedMessageV3 generatedMessageV3) {
                return generatedMessageV3.internalGetMapField(this.f8789a.getNumber());
            }

            private MapField<?, ?> o(b bVar) {
                return bVar.O(this.f8789a.getNumber());
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object a(GeneratedMessageV3 generatedMessageV3) {
                return h(generatedMessageV3);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public int b(GeneratedMessageV3 generatedMessageV3) {
                return n(generatedMessageV3).h().size();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public void c(b bVar, Object obj) {
                k(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    d(bVar, it.next());
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public void d(b bVar, Object obj) {
                o(bVar).k().add(l((e0) obj));
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public boolean e(GeneratedMessageV3 generatedMessageV3) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public boolean f(b bVar) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public e0.a g() {
                return this.f8790b.newBuilderForType();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object h(GeneratedMessageV3 generatedMessageV3) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < b(generatedMessageV3); i11++) {
                    arrayList.add(j(generatedMessageV3, i11));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object i(b bVar) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < q(bVar); i11++) {
                    arrayList.add(p(bVar, i11));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object j(GeneratedMessageV3 generatedMessageV3, int i11) {
                return n(generatedMessageV3).h().get(i11);
            }

            public void k(b bVar) {
                o(bVar).k().clear();
            }

            public Object p(b bVar, int i11) {
                return m(bVar).h().get(i11);
            }

            public int q(b bVar) {
                return m(bVar).h().size();
            }
        }

        private static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Descriptors.b f8791a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final java.lang.reflect.Method f8792b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final java.lang.reflect.Method f8793c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final java.lang.reflect.Method f8794d;

            c(Descriptors.b bVar, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2) {
                this.f8791a = bVar;
                this.f8792b = GeneratedMessageV3.getMethodOrDie(cls, "get" + str + "Case", new Class[0]);
                this.f8793c = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str + "Case", new Class[0]);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("clear");
                sb2.append(str);
                this.f8794d = GeneratedMessageV3.getMethodOrDie(cls2, sb2.toString(), new Class[0]);
            }

            public Descriptors.FieldDescriptor a(b bVar) {
                int number = ((w.a) GeneratedMessageV3.invokeOrDie(this.f8793c, bVar, new Object[0])).getNumber();
                if (number > 0) {
                    return this.f8791a.i(number);
                }
                return null;
            }

            public Descriptors.FieldDescriptor b(GeneratedMessageV3 generatedMessageV3) {
                int number = ((w.a) GeneratedMessageV3.invokeOrDie(this.f8792b, generatedMessageV3, new Object[0])).getNumber();
                if (number > 0) {
                    return this.f8791a.i(number);
                }
                return null;
            }

            public boolean c(b bVar) {
                return ((w.a) GeneratedMessageV3.invokeOrDie(this.f8793c, bVar, new Object[0])).getNumber() != 0;
            }

            public boolean d(GeneratedMessageV3 generatedMessageV3) {
                return ((w.a) GeneratedMessageV3.invokeOrDie(this.f8792b, generatedMessageV3, new Object[0])).getNumber() != 0;
            }
        }

        private static final class d extends C0170e {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private Descriptors.c f8795k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private final java.lang.reflect.Method f8796l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private final java.lang.reflect.Method f8797m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private boolean f8798n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private java.lang.reflect.Method f8799o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private java.lang.reflect.Method f8800p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private java.lang.reflect.Method f8801q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private java.lang.reflect.Method f8802r;

            d(Descriptors.FieldDescriptor fieldDescriptor, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2) {
                super(fieldDescriptor, str, cls, cls2);
                this.f8795k = fieldDescriptor.p();
                this.f8796l = GeneratedMessageV3.getMethodOrDie(this.f8803a, "valueOf", Descriptors.d.class);
                this.f8797m = GeneratedMessageV3.getMethodOrDie(this.f8803a, "getValueDescriptor", new Class[0]);
                boolean zU = fieldDescriptor.a().u();
                this.f8798n = zU;
                if (zU) {
                    Class cls3 = Integer.TYPE;
                    this.f8799o = GeneratedMessageV3.getMethodOrDie(cls, "get" + str + "Value", cls3);
                    this.f8800p = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str + "Value", cls3);
                    this.f8801q = GeneratedMessageV3.getMethodOrDie(cls2, "set" + str + "Value", cls3, cls3);
                    this.f8802r = GeneratedMessageV3.getMethodOrDie(cls2, "add" + str + "Value", cls3);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.C0170e, com.google.protobuf.GeneratedMessageV3.e.a
            public void d(b bVar, Object obj) {
                if (this.f8798n) {
                    GeneratedMessageV3.invokeOrDie(this.f8802r, bVar, Integer.valueOf(((Descriptors.d) obj).getNumber()));
                } else {
                    super.d(bVar, GeneratedMessageV3.invokeOrDie(this.f8796l, null, obj));
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.C0170e, com.google.protobuf.GeneratedMessageV3.e.a
            public Object h(GeneratedMessageV3 generatedMessageV3) {
                ArrayList arrayList = new ArrayList();
                int iB = b(generatedMessageV3);
                for (int i11 = 0; i11 < iB; i11++) {
                    arrayList.add(j(generatedMessageV3, i11));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.C0170e, com.google.protobuf.GeneratedMessageV3.e.a
            public Object i(b bVar) {
                ArrayList arrayList = new ArrayList();
                int iM = m(bVar);
                for (int i11 = 0; i11 < iM; i11++) {
                    arrayList.add(l(bVar, i11));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.C0170e, com.google.protobuf.GeneratedMessageV3.e.a
            public Object j(GeneratedMessageV3 generatedMessageV3, int i11) {
                return this.f8798n ? this.f8795k.h(((Integer) GeneratedMessageV3.invokeOrDie(this.f8799o, generatedMessageV3, Integer.valueOf(i11))).intValue()) : GeneratedMessageV3.invokeOrDie(this.f8797m, super.j(generatedMessageV3, i11), new Object[0]);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.C0170e
            public Object l(b bVar, int i11) {
                return this.f8798n ? this.f8795k.h(((Integer) GeneratedMessageV3.invokeOrDie(this.f8800p, bVar, Integer.valueOf(i11))).intValue()) : GeneratedMessageV3.invokeOrDie(this.f8797m, super.l(bVar, i11), new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.GeneratedMessageV3$e$e, reason: collision with other inner class name */
        private static class C0170e implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected final Class f8803a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected final java.lang.reflect.Method f8804b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            protected final java.lang.reflect.Method f8805c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            protected final java.lang.reflect.Method f8806d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            protected final java.lang.reflect.Method f8807e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            protected final java.lang.reflect.Method f8808f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            protected final java.lang.reflect.Method f8809g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            protected final java.lang.reflect.Method f8810h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            protected final java.lang.reflect.Method f8811i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            protected final java.lang.reflect.Method f8812j;

            C0170e(Descriptors.FieldDescriptor fieldDescriptor, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2) {
                this.f8804b = GeneratedMessageV3.getMethodOrDie(cls, "get" + str + "List", new Class[0]);
                this.f8805c = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str + "List", new Class[0]);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("get");
                sb2.append(str);
                String string = sb2.toString();
                Class cls3 = Integer.TYPE;
                java.lang.reflect.Method methodOrDie = GeneratedMessageV3.getMethodOrDie(cls, string, cls3);
                this.f8806d = methodOrDie;
                this.f8807e = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str, cls3);
                Class<?> returnType = methodOrDie.getReturnType();
                this.f8803a = returnType;
                this.f8808f = GeneratedMessageV3.getMethodOrDie(cls2, "set" + str, cls3, returnType);
                this.f8809g = GeneratedMessageV3.getMethodOrDie(cls2, "add" + str, returnType);
                this.f8810h = GeneratedMessageV3.getMethodOrDie(cls, "get" + str + "Count", new Class[0]);
                this.f8811i = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str + "Count", new Class[0]);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("clear");
                sb3.append(str);
                this.f8812j = GeneratedMessageV3.getMethodOrDie(cls2, sb3.toString(), new Class[0]);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object a(GeneratedMessageV3 generatedMessageV3) {
                return h(generatedMessageV3);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public int b(GeneratedMessageV3 generatedMessageV3) {
                return ((Integer) GeneratedMessageV3.invokeOrDie(this.f8810h, generatedMessageV3, new Object[0])).intValue();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public void c(b bVar, Object obj) {
                k(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    d(bVar, it.next());
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public void d(b bVar, Object obj) {
                GeneratedMessageV3.invokeOrDie(this.f8809g, bVar, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public boolean e(GeneratedMessageV3 generatedMessageV3) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public boolean f(b bVar) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public e0.a g() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object h(GeneratedMessageV3 generatedMessageV3) {
                return GeneratedMessageV3.invokeOrDie(this.f8804b, generatedMessageV3, new Object[0]);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object i(b bVar) {
                return GeneratedMessageV3.invokeOrDie(this.f8805c, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object j(GeneratedMessageV3 generatedMessageV3, int i11) {
                return GeneratedMessageV3.invokeOrDie(this.f8806d, generatedMessageV3, Integer.valueOf(i11));
            }

            public void k(b bVar) {
                GeneratedMessageV3.invokeOrDie(this.f8812j, bVar, new Object[0]);
            }

            public Object l(b bVar, int i11) {
                return GeneratedMessageV3.invokeOrDie(this.f8807e, bVar, Integer.valueOf(i11));
            }

            public int m(b bVar) {
                return ((Integer) GeneratedMessageV3.invokeOrDie(this.f8811i, bVar, new Object[0])).intValue();
            }
        }

        private static final class f extends C0170e {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private final java.lang.reflect.Method f8813k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private final java.lang.reflect.Method f8814l;

            f(Descriptors.FieldDescriptor fieldDescriptor, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2) {
                super(fieldDescriptor, str, cls, cls2);
                this.f8813k = GeneratedMessageV3.getMethodOrDie(this.f8803a, "newBuilder", new Class[0]);
                this.f8814l = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str + "Builder", Integer.TYPE);
            }

            private Object n(Object obj) {
                return this.f8803a.isInstance(obj) ? obj : ((e0.a) GeneratedMessageV3.invokeOrDie(this.f8813k, null, new Object[0])).x((e0) obj).build();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.C0170e, com.google.protobuf.GeneratedMessageV3.e.a
            public void d(b bVar, Object obj) {
                super.d(bVar, n(obj));
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.C0170e, com.google.protobuf.GeneratedMessageV3.e.a
            public e0.a g() {
                return (e0.a) GeneratedMessageV3.invokeOrDie(this.f8813k, null, new Object[0]);
            }
        }

        private static final class g extends h {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private Descriptors.c f8815m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private java.lang.reflect.Method f8816n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private java.lang.reflect.Method f8817o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private boolean f8818p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private java.lang.reflect.Method f8819q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private java.lang.reflect.Method f8820r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private java.lang.reflect.Method f8821s;

            g(Descriptors.FieldDescriptor fieldDescriptor, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f8815m = fieldDescriptor.p();
                this.f8816n = GeneratedMessageV3.getMethodOrDie(this.f8822a, "valueOf", Descriptors.d.class);
                this.f8817o = GeneratedMessageV3.getMethodOrDie(this.f8822a, "getValueDescriptor", new Class[0]);
                boolean zU = fieldDescriptor.a().u();
                this.f8818p = zU;
                if (zU) {
                    this.f8819q = GeneratedMessageV3.getMethodOrDie(cls, "get" + str + "Value", new Class[0]);
                    this.f8820r = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str + "Value", new Class[0]);
                    this.f8821s = GeneratedMessageV3.getMethodOrDie(cls2, "set" + str + "Value", Integer.TYPE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.h, com.google.protobuf.GeneratedMessageV3.e.a
            public void c(b bVar, Object obj) {
                if (this.f8818p) {
                    GeneratedMessageV3.invokeOrDie(this.f8821s, bVar, Integer.valueOf(((Descriptors.d) obj).getNumber()));
                } else {
                    super.c(bVar, GeneratedMessageV3.invokeOrDie(this.f8816n, null, obj));
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.h, com.google.protobuf.GeneratedMessageV3.e.a
            public Object h(GeneratedMessageV3 generatedMessageV3) {
                if (!this.f8818p) {
                    return GeneratedMessageV3.invokeOrDie(this.f8817o, super.h(generatedMessageV3), new Object[0]);
                }
                return this.f8815m.h(((Integer) GeneratedMessageV3.invokeOrDie(this.f8819q, generatedMessageV3, new Object[0])).intValue());
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.h, com.google.protobuf.GeneratedMessageV3.e.a
            public Object i(b bVar) {
                if (!this.f8818p) {
                    return GeneratedMessageV3.invokeOrDie(this.f8817o, super.i(bVar), new Object[0]);
                }
                return this.f8815m.h(((Integer) GeneratedMessageV3.invokeOrDie(this.f8820r, bVar, new Object[0])).intValue());
            }
        }

        private static class h implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected final Class<?> f8822a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected final java.lang.reflect.Method f8823b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            protected final java.lang.reflect.Method f8824c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            protected final java.lang.reflect.Method f8825d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            protected final java.lang.reflect.Method f8826e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            protected final java.lang.reflect.Method f8827f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            protected final java.lang.reflect.Method f8828g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            protected final java.lang.reflect.Method f8829h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            protected final java.lang.reflect.Method f8830i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            protected final Descriptors.FieldDescriptor f8831j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            protected final boolean f8832k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            protected final boolean f8833l;

            h(Descriptors.FieldDescriptor fieldDescriptor, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2, String str2) {
                java.lang.reflect.Method methodOrDie;
                java.lang.reflect.Method methodOrDie2;
                java.lang.reflect.Method methodOrDie3;
                this.f8831j = fieldDescriptor;
                boolean z11 = fieldDescriptor.k() != null;
                this.f8832k = z11;
                boolean z12 = e.h(fieldDescriptor.a()) || (!z11 && fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE);
                this.f8833l = z12;
                java.lang.reflect.Method methodOrDie4 = GeneratedMessageV3.getMethodOrDie(cls, "get" + str, new Class[0]);
                this.f8823b = methodOrDie4;
                this.f8824c = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str, new Class[0]);
                Class<?> returnType = methodOrDie4.getReturnType();
                this.f8822a = returnType;
                this.f8825d = GeneratedMessageV3.getMethodOrDie(cls2, "set" + str, returnType);
                java.lang.reflect.Method methodOrDie5 = null;
                if (z12) {
                    methodOrDie = GeneratedMessageV3.getMethodOrDie(cls, "has" + str, new Class[0]);
                } else {
                    methodOrDie = null;
                }
                this.f8826e = methodOrDie;
                if (z12) {
                    methodOrDie2 = GeneratedMessageV3.getMethodOrDie(cls2, "has" + str, new Class[0]);
                } else {
                    methodOrDie2 = null;
                }
                this.f8827f = methodOrDie2;
                this.f8828g = GeneratedMessageV3.getMethodOrDie(cls2, "clear" + str, new Class[0]);
                if (z11) {
                    methodOrDie3 = GeneratedMessageV3.getMethodOrDie(cls, "get" + str2 + "Case", new Class[0]);
                } else {
                    methodOrDie3 = null;
                }
                this.f8829h = methodOrDie3;
                if (z11) {
                    methodOrDie5 = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str2 + "Case", new Class[0]);
                }
                this.f8830i = methodOrDie5;
            }

            private int k(b bVar) {
                return ((w.a) GeneratedMessageV3.invokeOrDie(this.f8830i, bVar, new Object[0])).getNumber();
            }

            private int l(GeneratedMessageV3 generatedMessageV3) {
                return ((w.a) GeneratedMessageV3.invokeOrDie(this.f8829h, generatedMessageV3, new Object[0])).getNumber();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object a(GeneratedMessageV3 generatedMessageV3) {
                return h(generatedMessageV3);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public int b(GeneratedMessageV3 generatedMessageV3) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public void c(b bVar, Object obj) {
                GeneratedMessageV3.invokeOrDie(this.f8825d, bVar, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public void d(b bVar, Object obj) {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public boolean e(GeneratedMessageV3 generatedMessageV3) {
                return !this.f8833l ? this.f8832k ? l(generatedMessageV3) == this.f8831j.getNumber() : !h(generatedMessageV3).equals(this.f8831j.n()) : ((Boolean) GeneratedMessageV3.invokeOrDie(this.f8826e, generatedMessageV3, new Object[0])).booleanValue();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public boolean f(b bVar) {
                return !this.f8833l ? this.f8832k ? k(bVar) == this.f8831j.getNumber() : !i(bVar).equals(this.f8831j.n()) : ((Boolean) GeneratedMessageV3.invokeOrDie(this.f8827f, bVar, new Object[0])).booleanValue();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public e0.a g() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object h(GeneratedMessageV3 generatedMessageV3) {
                return GeneratedMessageV3.invokeOrDie(this.f8823b, generatedMessageV3, new Object[0]);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object i(b bVar) {
                return GeneratedMessageV3.invokeOrDie(this.f8824c, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.a
            public Object j(GeneratedMessageV3 generatedMessageV3, int i11) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }
        }

        private static final class i extends h {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private final java.lang.reflect.Method f8834m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private final java.lang.reflect.Method f8835n;

            i(Descriptors.FieldDescriptor fieldDescriptor, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f8834m = GeneratedMessageV3.getMethodOrDie(this.f8822a, "newBuilder", new Class[0]);
                this.f8835n = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str + "Builder", new Class[0]);
            }

            private Object m(Object obj) {
                return this.f8822a.isInstance(obj) ? obj : ((e0.a) GeneratedMessageV3.invokeOrDie(this.f8834m, null, new Object[0])).x((e0) obj).b();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.h, com.google.protobuf.GeneratedMessageV3.e.a
            public void c(b bVar, Object obj) {
                super.c(bVar, m(obj));
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.h, com.google.protobuf.GeneratedMessageV3.e.a
            public e0.a g() {
                return (e0.a) GeneratedMessageV3.invokeOrDie(this.f8834m, null, new Object[0]);
            }
        }

        private static final class j extends h {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private final java.lang.reflect.Method f8836m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private final java.lang.reflect.Method f8837n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private final java.lang.reflect.Method f8838o;

            j(Descriptors.FieldDescriptor fieldDescriptor, String str, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f8836m = GeneratedMessageV3.getMethodOrDie(cls, "get" + str + "Bytes", new Class[0]);
                this.f8837n = GeneratedMessageV3.getMethodOrDie(cls2, "get" + str + "Bytes", new Class[0]);
                this.f8838o = GeneratedMessageV3.getMethodOrDie(cls2, "set" + str + "Bytes", ByteString.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.h, com.google.protobuf.GeneratedMessageV3.e.a
            public Object a(GeneratedMessageV3 generatedMessageV3) {
                return GeneratedMessageV3.invokeOrDie(this.f8836m, generatedMessageV3, new Object[0]);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.e.h, com.google.protobuf.GeneratedMessageV3.e.a
            public void c(b bVar, Object obj) {
                if (obj instanceof ByteString) {
                    GeneratedMessageV3.invokeOrDie(this.f8838o, bVar, obj);
                } else {
                    super.c(bVar, obj);
                }
            }
        }

        public e(Descriptors.b bVar, String[] strArr) {
            this.f8784a = bVar;
            this.f8786c = strArr;
            this.f8785b = new a[bVar.n().size()];
            this.f8787d = new c[bVar.q().size()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a f(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.l() != this.f8784a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
            if (fieldDescriptor.x()) {
                throw new IllegalArgumentException("This type does not have extensions.");
            }
            return this.f8785b[fieldDescriptor.r()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c g(Descriptors.g gVar) {
            if (gVar.f() == this.f8784a) {
                return this.f8787d[gVar.h()];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean h(Descriptors.FileDescriptor fileDescriptor) {
            return fileDescriptor.q() == Descriptors.FileDescriptor.Syntax.PROTO2;
        }

        public e e(Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2) {
            if (this.f8788e) {
                return this;
            }
            synchronized (this) {
                if (this.f8788e) {
                    return this;
                }
                int length = this.f8785b.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    Descriptors.FieldDescriptor fieldDescriptor = this.f8784a.n().get(i11);
                    String str = fieldDescriptor.k() != null ? this.f8786c[fieldDescriptor.k().h() + length] : null;
                    if (fieldDescriptor.Q()) {
                        if (fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                            if (fieldDescriptor.z()) {
                                this.f8785b[i11] = new b(fieldDescriptor, this.f8786c[i11], cls, cls2);
                            } else {
                                this.f8785b[i11] = new f(fieldDescriptor, this.f8786c[i11], cls, cls2);
                            }
                        } else if (fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                            this.f8785b[i11] = new d(fieldDescriptor, this.f8786c[i11], cls, cls2);
                        } else {
                            this.f8785b[i11] = new C0170e(fieldDescriptor, this.f8786c[i11], cls, cls2);
                        }
                    } else if (fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                        this.f8785b[i11] = new i(fieldDescriptor, this.f8786c[i11], cls, cls2, str);
                    } else if (fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                        this.f8785b[i11] = new g(fieldDescriptor, this.f8786c[i11], cls, cls2, str);
                    } else if (fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.STRING) {
                        this.f8785b[i11] = new j(fieldDescriptor, this.f8786c[i11], cls, cls2, str);
                    } else {
                        this.f8785b[i11] = new h(fieldDescriptor, this.f8786c[i11], cls, cls2, str);
                    }
                    i11++;
                }
                int length2 = this.f8787d.length;
                for (int i12 = 0; i12 < length2; i12++) {
                    this.f8787d[i12] = new c(this.f8784a, this.f8786c[i12 + length], cls, cls2);
                }
                this.f8788e = true;
                this.f8786c = null;
                return this;
            }
        }
    }

    protected GeneratedMessageV3() {
        this.unknownFields = b1.f();
    }

    protected static boolean canUseUnsafe() {
        return d1.o() && d1.p();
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
            com.google.protobuf.GeneratedMessageV3$e r1 = r6.internalGetFieldAccessorTable()
            com.google.protobuf.Descriptors$b r1 = com.google.protobuf.GeneratedMessageV3.e.a(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.GeneratedMessageV3.getAllFieldsMutable(boolean):java.util.Map");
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

    private static <V> void maybeSerializeBooleanEntryTo(CodedOutputStream codedOutputStream, Map<Boolean, V> map, c0<Boolean, V> c0Var, int i11, boolean z11) throws IOException {
        if (map.containsKey(Boolean.valueOf(z11))) {
            codedOutputStream.A0(i11, c0Var.newBuilderForType().N(Boolean.valueOf(z11)).P(map.get(Boolean.valueOf(z11))).build());
        }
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

    protected static <V> void serializeBooleanMapTo(CodedOutputStream codedOutputStream, MapField<Boolean, V> mapField, c0<Boolean, V> c0Var, int i11) throws IOException {
        Map<Boolean, V> mapI = mapField.i();
        if (!codedOutputStream.Y()) {
            serializeMapTo(codedOutputStream, mapI, c0Var, i11);
        } else {
            maybeSerializeBooleanEntryTo(codedOutputStream, mapI, c0Var, i11, false);
            maybeSerializeBooleanEntryTo(codedOutputStream, mapI, c0Var, i11, true);
        }
    }

    protected static <V> void serializeIntegerMapTo(CodedOutputStream codedOutputStream, MapField<Integer, V> mapField, c0<Integer, V> c0Var, int i11) throws IOException {
        Map<Integer, V> mapI = mapField.i();
        if (!codedOutputStream.Y()) {
            serializeMapTo(codedOutputStream, mapI, c0Var, i11);
            return;
        }
        int size = mapI.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = mapI.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            iArr[i12] = it.next().intValue();
            i12++;
        }
        Arrays.sort(iArr);
        for (int i13 = 0; i13 < size; i13++) {
            int i14 = iArr[i13];
            codedOutputStream.A0(i11, c0Var.newBuilderForType().N(Integer.valueOf(i14)).P(mapI.get(Integer.valueOf(i14))).build());
        }
    }

    protected static <V> void serializeLongMapTo(CodedOutputStream codedOutputStream, MapField<Long, V> mapField, c0<Long, V> c0Var, int i11) throws IOException {
        Map<Long, V> mapI = mapField.i();
        if (!codedOutputStream.Y()) {
            serializeMapTo(codedOutputStream, mapI, c0Var, i11);
            return;
        }
        int size = mapI.size();
        long[] jArr = new long[size];
        Iterator<Long> it = mapI.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            jArr[i12] = it.next().longValue();
            i12++;
        }
        Arrays.sort(jArr);
        for (int i13 = 0; i13 < size; i13++) {
            long j11 = jArr[i13];
            codedOutputStream.A0(i11, c0Var.newBuilderForType().N(Long.valueOf(j11)).P(mapI.get(Long.valueOf(j11))).build());
        }
    }

    private static <K, V> void serializeMapTo(CodedOutputStream codedOutputStream, Map<K, V> map, c0<K, V> c0Var, int i11) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            codedOutputStream.A0(i11, c0Var.newBuilderForType().N(entry.getKey()).P(entry.getValue()).build());
        }
    }

    protected static <V> void serializeStringMapTo(CodedOutputStream codedOutputStream, MapField<String, V> mapField, c0<String, V> c0Var, int i11) throws IOException {
        Map<String, V> mapI = mapField.i();
        if (!codedOutputStream.Y()) {
            serializeMapTo(codedOutputStream, mapI, c0Var, i11);
            return;
        }
        String[] strArr = (String[]) mapI.keySet().toArray(new String[mapI.size()]);
        Arrays.sort(strArr);
        for (String str : strArr) {
            codedOutputStream.A0(i11, c0Var.newBuilderForType().N(str).P(mapI.get(str)).build());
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
        return internalGetFieldAccessorTable().f8784a;
    }

    @Override // com.google.protobuf.h0
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        return internalGetFieldAccessorTable().f(fieldDescriptor).h(this);
    }

    Object getFieldRaw(Descriptors.FieldDescriptor fieldDescriptor) {
        return internalGetFieldAccessorTable().f(fieldDescriptor).a(this);
    }

    @Override // com.google.protobuf.a
    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.g gVar) {
        return internalGetFieldAccessorTable().g(gVar).b(this);
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public m0<? extends GeneratedMessageV3> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i11) {
        return internalGetFieldAccessorTable().f(fieldDescriptor).j(this, i11);
    }

    public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        return internalGetFieldAccessorTable().f(fieldDescriptor).b(this);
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

    public b1 getUnknownFields() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.google.protobuf.h0
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        return internalGetFieldAccessorTable().f(fieldDescriptor).e(this);
    }

    @Override // com.google.protobuf.a
    public boolean hasOneof(Descriptors.g gVar) {
        return internalGetFieldAccessorTable().g(gVar).d(this);
    }

    protected abstract e internalGetFieldAccessorTable();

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

    protected abstract e0.a newBuilderForType(c cVar);

    @Override // com.google.protobuf.a
    protected e0.a newBuilderForType(a.b bVar) {
        return newBuilderForType((c) new a(bVar));
    }

    @Override // com.google.protobuf.f0, com.google.protobuf.e0
    public abstract /* synthetic */ f0.a newBuilderForType();

    protected boolean parseUnknownField(k kVar, b1.b bVar, s sVar, int i11) throws IOException {
        return kVar.L() ? kVar.N(i11) : bVar.o(i11, kVar);
    }

    protected boolean parseUnknownFieldProto3(k kVar, b1.b bVar, s sVar, int i11) throws IOException {
        return kVar.M() ? kVar.N(i11) : bVar.o(i11, kVar);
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

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage> extends GeneratedMessageV3 implements h0 {
        private static final long serialVersionUID = 1;
        private final v<Descriptors.FieldDescriptor> extensions;

        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<Descriptors.FieldDescriptor, Object>> f8772a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry<Descriptors.FieldDescriptor, Object> f8773b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f8774c;

            /* synthetic */ a(ExtendableMessage extendableMessage, boolean z11, a aVar) {
                this(z11);
            }

            public void a(int i11, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<Descriptors.FieldDescriptor, Object> entry = this.f8773b;
                    if (entry == null || entry.getKey().getNumber() >= i11) {
                        return;
                    }
                    Descriptors.FieldDescriptor key = this.f8773b.getKey();
                    if (!this.f8774c || key.y() != WireFormat.JavaType.MESSAGE || key.Q()) {
                        v.F(key, this.f8773b.getValue(), codedOutputStream);
                    } else if (this.f8773b instanceof x.b) {
                        codedOutputStream.D0(key.getNumber(), ((x.b) this.f8773b).a().f());
                    } else {
                        codedOutputStream.C0(key.getNumber(), (e0) this.f8773b.getValue());
                    }
                    if (this.f8772a.hasNext()) {
                        this.f8773b = this.f8772a.next();
                    } else {
                        this.f8773b = null;
                    }
                }
            }

            private a(boolean z11) {
                Iterator<Map.Entry<Descriptors.FieldDescriptor, Object>> itV = ExtendableMessage.this.extensions.v();
                this.f8772a = itV;
                if (itV.hasNext()) {
                    this.f8773b = itV.next();
                }
                this.f8774c = z11;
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(getExtensionFields());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(getExtensionFields());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public abstract /* synthetic */ e0 getDefaultInstanceForType();

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.g0, com.google.protobuf.h0
        public abstract /* synthetic */ f0 getDefaultInstanceForType();

        public final <Type> Type getExtension(p<MessageType, Type> pVar) {
            Extension<MessageType, ?> extensionCheckNotLite = GeneratedMessageV3.checkNotLite(pVar);
            verifyExtensionContainingType(extensionCheckNotLite);
            Descriptors.FieldDescriptor fieldDescriptorD = extensionCheckNotLite.d();
            Object objK = this.extensions.k(fieldDescriptorD);
            return objK == null ? fieldDescriptorD.Q() ? (Type) Collections.emptyList() : fieldDescriptorD.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? (Type) extensionCheckNotLite.a() : (Type) extensionCheckNotLite.c(fieldDescriptorD.n()) : (Type) extensionCheckNotLite.c(objK);
        }

        public final <Type> int getExtensionCount(p<MessageType, List<Type>> pVar) {
            Extension<MessageType, ?> extensionCheckNotLite = GeneratedMessageV3.checkNotLite(pVar);
            verifyExtensionContainingType(extensionCheckNotLite);
            return this.extensions.o(extensionCheckNotLite.d());
        }

        protected Map<Descriptors.FieldDescriptor, Object> getExtensionFields() {
            return this.extensions.j();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.x()) {
                return super.getField(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            Object objK = this.extensions.k(fieldDescriptor);
            return objK == null ? fieldDescriptor.Q() ? Collections.emptyList() : fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? m.h(fieldDescriptor.u()) : fieldDescriptor.n() : objK;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i11) {
            if (!fieldDescriptor.x()) {
                return super.getRepeatedField(fieldDescriptor, i11);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.n(fieldDescriptor, i11);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.x()) {
                return super.getRepeatedFieldCount(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.o(fieldDescriptor);
        }

        public final <Type> boolean hasExtension(p<MessageType, Type> pVar) {
            Extension<MessageType, ?> extensionCheckNotLite = GeneratedMessageV3.checkNotLite(pVar);
            verifyExtensionContainingType(extensionCheckNotLite);
            return this.extensions.r(extensionCheckNotLite.d());
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.h0
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.x()) {
                return super.hasField(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.r(fieldDescriptor);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.a, com.google.protobuf.g0
        public boolean isInitialized() {
            return super.isInitialized() && extensionsAreInitialized();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected void makeExtensionsImmutable() {
            this.extensions.w();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public abstract /* synthetic */ e0.a newBuilderForType();

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public abstract /* synthetic */ f0.a newBuilderForType();

        protected ExtendableMessage<MessageType>.a newExtensionWriter() {
            return new a(this, false, null);
        }

        protected ExtendableMessage<MessageType>.a newMessageSetExtensionWriter() {
            return new a(this, true, null);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected boolean parseUnknownField(k kVar, b1.b bVar, s sVar, int i11) throws IOException {
            if (kVar.L()) {
                bVar = null;
            }
            return MessageReflection.g(kVar, bVar, sVar, getDescriptorForType(), new MessageReflection.c(this.extensions), i11);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected boolean parseUnknownFieldProto3(k kVar, b1.b bVar, s sVar, int i11) throws IOException {
            if (kVar.M()) {
                bVar = null;
            }
            return MessageReflection.g(kVar, bVar, sVar, getDescriptorForType(), new MessageReflection.c(this.extensions), i11);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public abstract /* synthetic */ e0.a toBuilder();

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.f0, com.google.protobuf.e0
        public abstract /* synthetic */ f0.a toBuilder();

        protected ExtendableMessage(d<MessageType, ?> dVar) {
            super(dVar);
            this.extensions = dVar.b0();
        }

        public final <Type> boolean hasExtension(Extension<MessageType, Type> extension) {
            return hasExtension((p) extension);
        }

        public final <Type> int getExtensionCount(Extension<MessageType, List<Type>> extension) {
            return getExtensionCount((p) extension);
        }

        public final <Type> boolean hasExtension(GeneratedMessage.l<MessageType, Type> lVar) {
            return hasExtension((p) lVar);
        }

        public final <Type> int getExtensionCount(GeneratedMessage.l<MessageType, List<Type>> lVar) {
            return getExtensionCount((p) lVar);
        }

        public final <Type> Type getExtension(p<MessageType, List<Type>> pVar, int i11) {
            Extension<MessageType, ?> extensionCheckNotLite = GeneratedMessageV3.checkNotLite(pVar);
            verifyExtensionContainingType(extensionCheckNotLite);
            return (Type) extensionCheckNotLite.e(this.extensions.n(extensionCheckNotLite.d(), i11));
        }

        public final <Type> Type getExtension(Extension<MessageType, Type> extension) {
            return (Type) getExtension((p) extension);
        }

        public final <Type> Type getExtension(GeneratedMessage.l<MessageType, Type> lVar) {
            return (Type) getExtension((p) lVar);
        }

        public final <Type> Type getExtension(Extension<MessageType, List<Type>> extension, int i11) {
            return (Type) getExtension((p) extension, i11);
        }

        public final <Type> Type getExtension(GeneratedMessage.l<MessageType, List<Type>> lVar, int i11) {
            return (Type) getExtension((p) lVar, i11);
        }
    }

    public static abstract class d<MessageType extends ExtendableMessage, BuilderType extends d<MessageType, BuilderType>> extends b<BuilderType> implements h0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v<Descriptors.FieldDescriptor> f8783e;

        protected d() {
            this.f8783e = v.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public v<Descriptors.FieldDescriptor> b0() {
            this.f8783e.w();
            return this.f8783e;
        }

        private void c0() {
            if (this.f8783e.s()) {
                this.f8783e = this.f8783e.clone();
            }
        }

        private void f0(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.l() != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        /* JADX INFO: renamed from: Z */
        public BuilderType c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            if (!fieldDescriptor.x()) {
                return (BuilderType) super.c(fieldDescriptor, obj);
            }
            f0(fieldDescriptor);
            c0();
            this.f8783e.a(fieldDescriptor, obj);
            T();
            return this;
        }

        protected final void d0(ExtendableMessage extendableMessage) {
            c0();
            this.f8783e.x(extendableMessage.extensions);
            T();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.e0.a
        public BuilderType e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            if (!fieldDescriptor.x()) {
                return (BuilderType) super.e0(fieldDescriptor, obj);
            }
            f0(fieldDescriptor);
            c0();
            this.f8783e.B(fieldDescriptor, obj);
            T();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.h0
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            Map mapH = H();
            mapH.putAll(this.f8783e.j());
            return Collections.unmodifiableMap(mapH);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.h0
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.x()) {
                return super.getField(fieldDescriptor);
            }
            f0(fieldDescriptor);
            Object objK = this.f8783e.k(fieldDescriptor);
            return objK == null ? fieldDescriptor.t() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? m.h(fieldDescriptor.u()) : fieldDescriptor.n() : objK;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.b, com.google.protobuf.h0
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.x()) {
                return super.hasField(fieldDescriptor);
            }
            f0(fieldDescriptor);
            return this.f8783e.r(fieldDescriptor);
        }

        protected d(c cVar) {
            super(cVar);
            this.f8783e = v.i();
        }
    }

    protected GeneratedMessageV3(b<?> bVar) {
        this.unknownFields = bVar.getUnknownFields();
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

    protected static <M extends e0> M parseWithIOException(m0<M> m0Var, k kVar) throws IOException {
        try {
            return m0Var.d(kVar);
        } catch (InvalidProtocolBufferException e11) {
            throw e11.unwrapIOException();
        }
    }

    protected static <M extends e0> M parseWithIOException(m0<M> m0Var, k kVar, s sVar) throws IOException {
        try {
            return m0Var.f(kVar, sVar);
        } catch (InvalidProtocolBufferException e11) {
            throw e11.unwrapIOException();
        }
    }

    protected void makeExtensionsImmutable() {
    }
}
