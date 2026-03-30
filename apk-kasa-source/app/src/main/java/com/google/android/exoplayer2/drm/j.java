package com.google.android.exoplayer2.drm;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.e;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.x0;
import com.google.common.primitives.Ints;
import com.tplinkra.iot.devices.lock.AbstractLock;
import java.util.Map;

/* JADX INFO: compiled from: DefaultDrmSessionManagerProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4529a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private x0.e f4530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private r f4531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private HttpDataSource.b f4532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private String f4533e;

    @RequiresApi(18)
    private r b(x0.e drmConfiguration) {
        HttpDataSource.b bVarC = this.f4532d;
        if (bVarC == null) {
            bVarC = new e.b().c(this.f4533e);
        }
        Uri uri = drmConfiguration.f6892b;
        d0 d0Var = new d0(uri == null ? null : uri.toString(), drmConfiguration.f6896f, bVarC);
        for (Map.Entry<String, String> entry : drmConfiguration.f6893c.entrySet()) {
            d0Var.e(entry.getKey(), entry.getValue());
        }
        DefaultDrmSessionManager defaultDrmSessionManagerA = new DefaultDrmSessionManager.b().e(drmConfiguration.f6891a, c0.f4515d).b(drmConfiguration.f6894d).c(drmConfiguration.f6895e).d(Ints.l(drmConfiguration.f6897g)).a(d0Var);
        defaultDrmSessionManagerA.C(0, drmConfiguration.a());
        return defaultDrmSessionManagerA;
    }

    @Override // com.google.android.exoplayer2.drm.t
    public r a(x0 mediaItem) {
        r rVar;
        com.google.android.exoplayer2.util.a.e(mediaItem.f6853b);
        x0.e eVar = mediaItem.f6853b.f6908c;
        if (eVar == null || s0.f6669a < 18) {
            return r.f4553a;
        }
        synchronized (this.f4529a) {
            if (!s0.c(eVar, this.f4530b)) {
                this.f4530b = eVar;
                this.f4531c = b(eVar);
            }
            rVar = (r) com.google.android.exoplayer2.util.a.e(this.f4531c);
        }
        return rVar;
    }
}
