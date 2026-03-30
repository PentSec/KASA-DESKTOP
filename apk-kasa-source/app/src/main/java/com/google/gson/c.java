package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GsonBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f8103h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Excluder f8096a = Excluder.f8115g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LongSerializationPolicy f8097b = LongSerializationPolicy.DEFAULT;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FieldNamingStrategy f8098c = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Type, d<?>> f8099d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<o> f8100e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<o> f8101f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8102g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8104i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8105j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8106k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8107l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8108m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8109n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f8110o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f8111p = false;

    private void a(String str, int i11, int i12, List<o> list) {
        DefaultDateTypeAdapter defaultDateTypeAdapter;
        DefaultDateTypeAdapter defaultDateTypeAdapter2;
        DefaultDateTypeAdapter defaultDateTypeAdapter3;
        if (str != null && !"".equals(str.trim())) {
            defaultDateTypeAdapter = new DefaultDateTypeAdapter(Date.class, str);
            defaultDateTypeAdapter2 = new DefaultDateTypeAdapter(Timestamp.class, str);
            defaultDateTypeAdapter3 = new DefaultDateTypeAdapter(java.sql.Date.class, str);
        } else {
            if (i11 == 2 || i12 == 2) {
                return;
            }
            DefaultDateTypeAdapter defaultDateTypeAdapter4 = new DefaultDateTypeAdapter(Date.class, i11, i12);
            DefaultDateTypeAdapter defaultDateTypeAdapter5 = new DefaultDateTypeAdapter(Timestamp.class, i11, i12);
            DefaultDateTypeAdapter defaultDateTypeAdapter6 = new DefaultDateTypeAdapter(java.sql.Date.class, i11, i12);
            defaultDateTypeAdapter = defaultDateTypeAdapter4;
            defaultDateTypeAdapter2 = defaultDateTypeAdapter5;
            defaultDateTypeAdapter3 = defaultDateTypeAdapter6;
        }
        list.add(TypeAdapters.b(Date.class, defaultDateTypeAdapter));
        list.add(TypeAdapters.b(Timestamp.class, defaultDateTypeAdapter2));
        list.add(TypeAdapters.b(java.sql.Date.class, defaultDateTypeAdapter3));
    }

    public Gson b() {
        List<o> arrayList = new ArrayList<>(this.f8100e.size() + this.f8101f.size() + 3);
        arrayList.addAll(this.f8100e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f8101f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.f8103h, this.f8104i, this.f8105j, arrayList);
        return new Gson(this.f8096a, this.f8098c, this.f8099d, this.f8102g, this.f8106k, this.f8110o, this.f8108m, this.f8109n, this.f8111p, this.f8107l, this.f8097b, this.f8103h, this.f8104i, this.f8105j, this.f8100e, this.f8101f, arrayList);
    }

    public c c() {
        this.f8108m = false;
        return this;
    }

    public c d(Type type, Object obj) {
        boolean z11 = obj instanceof n;
        com.google.gson.internal.a.a(z11 || (obj instanceof g) || (obj instanceof d) || (obj instanceof TypeAdapter));
        if (obj instanceof d) {
            this.f8099d.put(type, (d) obj);
        }
        if (z11 || (obj instanceof g)) {
            this.f8100e.add(TreeTypeAdapter.b(com.google.gson.reflect.a.get(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f8100e.add(TypeAdapters.a(com.google.gson.reflect.a.get(type), (TypeAdapter) obj));
        }
        return this;
    }

    public c e(o oVar) {
        this.f8100e.add(oVar);
        return this;
    }

    public c f(String str) {
        this.f8103h = str;
        return this;
    }

    public c g(a... aVarArr) {
        for (a aVar : aVarArr) {
            this.f8096a = this.f8096a.u(aVar, true, true);
        }
        return this;
    }

    public c h() {
        this.f8109n = true;
        return this;
    }
}
