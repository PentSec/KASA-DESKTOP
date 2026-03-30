package com.mchange.v2.resourcepool;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ResourcePoolEventSupport.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f10222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Set f10223b = new HashSet();

    public d(c cVar) {
        this.f10222a = cVar;
    }

    public synchronized void a(Object obj, int i11, int i12, int i13) {
        if (!this.f10223b.isEmpty()) {
            ResourcePoolEvent resourcePoolEvent = new ResourcePoolEvent(this.f10222a, obj, false, i11, i12, i13);
            Iterator it = this.f10223b.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d(resourcePoolEvent);
            }
        }
    }

    public synchronized void b(Object obj, int i11, int i12, int i13) {
        if (!this.f10223b.isEmpty()) {
            ResourcePoolEvent resourcePoolEvent = new ResourcePoolEvent(this.f10222a, obj, false, i11, i12, i13);
            Iterator it = this.f10223b.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(resourcePoolEvent);
            }
        }
    }

    public synchronized void c(Object obj, int i11, int i12, int i13) {
        if (!this.f10223b.isEmpty()) {
            ResourcePoolEvent resourcePoolEvent = new ResourcePoolEvent(this.f10222a, obj, true, i11, i12, i13);
            Iterator it = this.f10223b.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(resourcePoolEvent);
            }
        }
    }

    public synchronized void d(Object obj, boolean z11, int i11, int i12, int i13) {
        if (!this.f10223b.isEmpty()) {
            ResourcePoolEvent resourcePoolEvent = new ResourcePoolEvent(this.f10222a, obj, z11, i11, i12, i13);
            Iterator it = this.f10223b.iterator();
            while (it.hasNext()) {
                ((f) it.next()).e(resourcePoolEvent);
            }
        }
    }
}
