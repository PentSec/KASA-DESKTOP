package com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem;

import android.content.Context;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.kennyc.bottomsheet.a;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.List;
import u7.h;
import u7.p;
import u7.q;

/* JADX INFO: compiled from: CameraMoreOptionsBottomSheet.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements h5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f11907e = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.kennyc.bottomsheet.a f11908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f11909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11911d;

    /* JADX INFO: compiled from: CameraMoreOptionsBottomSheet.java */
    public interface a {
        void a();

        void b();

        void c();

        void d();
    }

    public c(Context context, a aVar, boolean z11, boolean z12) {
        this.f11909b = aVar;
        this.f11910c = z11;
        this.f11911d = z12;
        this.f11908a = e(context);
    }

    private List<MenuItem> d(Context context) {
        ArrayList arrayList = new ArrayList();
        j5.b bVar = new j5.b(context, 1, context.getString(p.activity_download), h.ic_download);
        j5.b bVar2 = new j5.b(context, 2, context.getString(p.button_remove), h.ic_remove);
        j5.b bVar3 = new j5.b(context, 3, context.getString(p.activity_share), h.ic_share);
        arrayList.add(bVar);
        if (this.f11911d) {
            arrayList.add(bVar3);
        }
        if (this.f11910c) {
            arrayList.add(bVar2);
        }
        return arrayList;
    }

    private com.kennyc.bottomsheet.a e(Context context) {
        return new a.e(context, q.AppBottomSheet).d(d(context)).b(this).a();
    }

    @Override // h5.a
    public void a(@NonNull com.kennyc.bottomsheet.a aVar, MenuItem menuItem) {
        if (this.f11909b == null) {
            return;
        }
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            this.f11909b.b();
        } else if (itemId == 2) {
            this.f11909b.c();
        } else {
            if (itemId != 3) {
                return;
            }
            this.f11909b.d();
        }
    }

    @Override // h5.a
    public void c(@NonNull com.kennyc.bottomsheet.a aVar, int i11) {
        a aVar2 = this.f11909b;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    public void f() {
        try {
            this.f11908a.show();
        } catch (Exception e11) {
            r.c(f11907e, "Show FilterOptionBottomSheet failed", e11);
        }
    }

    @Override // h5.a
    public void b(@NonNull com.kennyc.bottomsheet.a aVar) {
    }
}
