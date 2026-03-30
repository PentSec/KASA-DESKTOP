package com.mchange.v2.resourcepool;

import java.util.EventObject;

/* JADX INFO: loaded from: classes3.dex */
public class ResourcePoolEvent extends EventObject {
    int available_size;
    boolean checked_out_resource;
    int pool_size;
    int removed_but_unreturned_size;
    Object resc;

    public ResourcePoolEvent(c cVar, Object obj, boolean z11, int i11, int i12, int i13) {
        super(cVar);
        this.resc = obj;
        this.checked_out_resource = z11;
        this.pool_size = i11;
        this.available_size = i12;
        this.removed_but_unreturned_size = i13;
    }

    public int getAvailableSize() {
        return this.available_size;
    }

    public int getPoolSize() {
        return this.pool_size;
    }

    public int getRemovedButUnreturnedSize() {
        return this.removed_but_unreturned_size;
    }

    public Object getResource() {
        return this.resc;
    }

    public boolean isCheckedOutResource() {
        return this.checked_out_resource;
    }
}
