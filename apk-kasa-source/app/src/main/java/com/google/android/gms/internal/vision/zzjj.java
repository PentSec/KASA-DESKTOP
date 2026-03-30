package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjj implements Iterator {
    private int pos;
    private final /* synthetic */ zzjb zzaaq;
    private Iterator zzaar;
    private boolean zzaav;

    private zzjj(zzjb zzjbVar) {
        this.zzaaq = zzjbVar;
        this.pos = -1;
    }

    private final Iterator zzid() {
        if (this.zzaar == null) {
            this.zzaar = this.zzaaq.zzaam.entrySet().iterator();
        }
        return this.zzaar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.pos + 1 < this.zzaaq.zzaal.size() || (!this.zzaaq.zzaam.isEmpty() && zzid().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.zzaav = true;
        int i11 = this.pos + 1;
        this.pos = i11;
        return i11 < this.zzaaq.zzaal.size() ? (Map.Entry) this.zzaaq.zzaal.get(this.pos) : (Map.Entry) zzid().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzaav) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzaav = false;
        this.zzaaq.zzib();
        if (this.pos >= this.zzaaq.zzaal.size()) {
            zzid().remove();
            return;
        }
        zzjb zzjbVar = this.zzaaq;
        int i11 = this.pos;
        this.pos = i11 - 1;
        zzjbVar.zzbw(i11);
    }

    /* synthetic */ zzjj(zzjb zzjbVar, zzja zzjaVar) {
        this(zzjbVar);
    }
}
