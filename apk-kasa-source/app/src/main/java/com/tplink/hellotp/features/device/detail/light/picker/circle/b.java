package com.tplink.hellotp.features.device.detail.light.picker.circle;

import com.tplink.hellotp.features.device.detail.light.picker.circle.a;

/* JADX INFO: compiled from: WhiteLightConfiguration.java */
/* JADX INFO: loaded from: classes3.dex */
class b implements a.b<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f14011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer[] f14012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer[] f14013c;

    public b(int[] iArr, Integer[] numArr) {
        this.f14011a = iArr;
        this.f14012b = numArr;
        c();
    }

    private void c() {
        this.f14013c = new Integer[]{numArr[0], numArr[numArr.length - 1]};
        Integer[] numArr = this.f14012b;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.circle.a.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer[] a() {
        return this.f14013c;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.circle.a.b
    public int[] getGradientColors() {
        return this.f14011a;
    }
}
