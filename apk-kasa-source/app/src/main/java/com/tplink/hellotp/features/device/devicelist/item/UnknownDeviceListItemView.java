package com.tplink.hellotp.features.device.devicelist.item;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;

/* JADX INFO: loaded from: classes3.dex */
public class UnknownDeviceListItemView extends AbstractDeviceListItemView<c, b<c>, DeviceListItemViewModel> {
    public UnknownDeviceListItemView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: d */
    public b<c> td() {
        return new a();
    }

    public UnknownDeviceListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public UnknownDeviceListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    class a implements b<c> {
        a() {
        }

        @Override // p4.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public void D1(c cVar) {
        }

        @Override // p4.a
        public void s4(boolean z11) {
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
    }
}
