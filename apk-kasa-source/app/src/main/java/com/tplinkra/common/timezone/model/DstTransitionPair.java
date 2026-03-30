package com.tplinkra.common.timezone.model;

/* JADX INFO: loaded from: classes7.dex */
public class DstTransitionPair {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DstTransition f72497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DstTransition f72498b;

    public DstTransition getEnd() {
        return this.f72498b;
    }

    public DstTransition getStart() {
        return this.f72497a;
    }

    public void setEnd(DstTransition dstTransition) {
        this.f72498b = dstTransition;
    }

    public void setStart(DstTransition dstTransition) {
        this.f72497a = dstTransition;
    }
}
