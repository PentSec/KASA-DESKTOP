package com.tplink.iot.Utils.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import com.bumptech.glide.c;
import java.io.InputStream;
import m0.a;
import wo.b;
import x60.d;
import x60.e;

/* JADX INFO: loaded from: classes3.dex */
public class TapoGlideModule extends a {
    @Override // m0.c
    public void a(@NonNull Context context, @NonNull c cVar, @NonNull Registry registry) {
        super.a(context, cVar, registry);
        registry.a(wo.c.class, InputStream.class, new b.a());
        registry.a(d.class, InputStream.class, new e.a());
    }

    @Override // m0.a
    public boolean c() {
        return false;
    }
}
