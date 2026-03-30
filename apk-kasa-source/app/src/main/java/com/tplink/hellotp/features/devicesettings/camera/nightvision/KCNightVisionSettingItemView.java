package com.tplink.hellotp.features.devicesettings.camera.nightvision;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.DayNightMode;
import nf.d;
import nf.e;
import nf.f;
import td0.b;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCNightVisionSettingItemView extends AbstractMvpLinearLayout<e, d> implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f16416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DayNightMode f16417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f16418g;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16419a;

        static {
            int[] iArr = new int[DayNightMode.values().length];
            f16419a = iArr;
            try {
                iArr[DayNightMode.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16419a[DayNightMode.DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16419a[DayNightMode.NIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public KCNightVisionSettingItemView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public d i1() {
        return new f(zd0.a.s(getContext()));
    }

    public DayNightMode getMode() {
        return this.f16417f;
    }

    @Override // nf.e
    public void j0(DayNightMode dayNightMode) {
        this.f16417f = dayNightMode;
        this.f16416e.setVisibility(0);
        int i11 = a.f16419a[dayNightMode.ordinal()];
        if (i11 == 1) {
            this.f16416e.setText(getContext().getString(p.setting_auto));
        } else if (i11 == 2) {
            this.f16416e.setText(getContext().getString(p.kc_vision_mode_day));
        } else {
            if (i11 != 3) {
                return;
            }
            this.f16416e.setText(getContext().getString(p.kc_vision_mode_night));
        }
    }

    public void k(DeviceContext deviceContext) {
        if (b.Z(deviceContext)) {
            this.f16418g.setText(p.day_night_mode);
        }
        if (getPresenter() != null) {
            getPresenter().u0(deviceContext);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(i1());
        this.f16418g = (TextView) findViewById(i.text_control_name);
        if (this.f16416e == null) {
            this.f16416e = (TextView) findViewById(i.text_control_value);
        }
    }

    public KCNightVisionSettingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KCNightVisionSettingItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
