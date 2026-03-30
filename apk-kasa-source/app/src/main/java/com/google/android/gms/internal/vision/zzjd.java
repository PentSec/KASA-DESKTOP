package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjd implements Iterator {
    private int pos;
    private final /* synthetic */ zzjb zzaaq;
    private Iterator zzaar;

    private zzjd(zzjb zzjbVar) {
        this.zzaaq = zzjbVar;
        this.pos = zzjbVar.zzaal.size();
    }

    private final Iterator zzid() {
        if (this.zzaar == null) {
            this.zzaar = this.zzaaq.zzaao.entrySet().iterator();
        }
        return this.zzaar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11 = this.pos;
        return (i11 > 0 && i11 <= this.zzaaq.zzaal.size()) || zzid().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (zzid().hasNext()) {
            return (Map.Entry) zzid().next();
        }
        List list = this.zzaaq.zzaal;
        int i11 = this.pos - 1;
        this.pos = i11;
        return (Map.Entry) list.get(i11);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* synthetic */ zzjd(zzjb zzjbVar, zzja zzjaVar) {
        this(zzjbVar);
    }
}
