package com.tplink.hellotp.features.devicesettings.camera.powersavemode.settingsitem;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import u7.i;
import u7.p;
import wf.b;
import wf.c;

/* JADX INFO: loaded from: classes3.dex */
public class KCPowerSaveModeSettingItemView extends AbstractMvpLinearLayout<b, wf.a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f16556e;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16557a;

        static {
            int[] iArr = new int[PowerSaveModeType.values().length];
            f16557a = iArr;
            try {
                iArr[PowerSaveModeType.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16557a[PowerSaveModeType.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16557a[PowerSaveModeType.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public KCPowerSaveModeSettingItemView(Context context) {
        super(context);
    }

    private int k(PowerSaveModeType powerSaveModeType) {
        int i11 = a.f16557a[powerSaveModeType.ordinal()];
        if (i11 == 1) {
            return p.power_save_mode_setting_always;
        }
        if (i11 == 2) {
            return p.power_save_mode_setting_never;
        }
        if (i11 != 3) {
            return -1;
        }
        return p.power_save_mode_setting_automatically_abbreviation;
    }

    @Override // wf.b
    public void I2(PowerSaveModeType powerSaveModeType) {
        int iK;
        TextView textView;
        if (powerSaveModeType == null || (iK = k(powerSaveModeType)) == -1 || (textView = this.f16556e) == null) {
            return;
        }
        textView.setVisibility(0);
        this.f16556e.setText(iK);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public wf.a td() {
        return new c(zd0.a.s(getContext()));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(td());
        this.f16556e = (TextView) findViewById(i.text_control_value);
    }

    public void p(DeviceContext deviceContext) {
        if (getPresenter() != null) {
            getPresenter().F7(deviceContext);
        }
    }

    public KCPowerSaveModeSettingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KCPowerSaveModeSettingItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
