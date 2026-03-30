package com.tplink.iot.devices.wifiswitch.widget;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import yf0.p;

/* JADX INFO: compiled from: BrightnessControllerView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class BrightnessControllerView$onMeasure$widthSize$1 extends FunctionReferenceImpl implements p<Integer, Integer, Integer> {
    public static final BrightnessControllerView$onMeasure$widthSize$1 INSTANCE = new BrightnessControllerView$onMeasure$widthSize$1();

    BrightnessControllerView$onMeasure$widthSize$1() {
        super(2, ag0.a.class, "min", "min(II)I", 1);
    }

    public final Integer invoke(int i11, int i12) {
        return Integer.valueOf(Math.min(i11, i12));
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Integer mo6invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }
}
