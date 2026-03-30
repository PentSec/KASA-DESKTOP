package com.tplink.hellotp.features.device.detail.light.picker.components.autowhite;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.mvp.AbstractMvpRelativeLayout;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.devices.DeviceContext;
import yc.a;
import yc.b;
import yc.c;

/* JADX INFO: loaded from: classes3.dex */
public class AutoWhitePickerView extends AbstractMvpRelativeLayout<c, b> implements c {
    public AutoWhitePickerView(Context context) {
        super(context);
    }

    @Override // yc.c
    public void b(String str) {
        if (getContext() != null) {
            Toast.makeText(getContext(), str, 0).show();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpRelativeLayout, q4.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b i1() {
        return new a(zd0.a.s(getContext()));
    }

    public void f(boolean z11, DeviceContext deviceContext, @Nullable AndroidResponseHandler androidResponseHandler) {
        if (getPresenter() != null) {
            getPresenter().l6(deviceContext, z11, androidResponseHandler);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        if (z11) {
            setAlpha(1.0f);
        } else {
            setAlpha(0.2f);
        }
    }

    public AutoWhitePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AutoWhitePickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
