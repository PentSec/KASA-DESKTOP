package com.tplink.hellotp.features.devicesettings.common.time.location;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.smarthome.model.TpTime;
import java.util.Date;
import lg.a;
import lg.b;
import lg.c;
import u7.p;
import vm.f;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTimeLocationView extends AbstractMvpFrameLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    f f16954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f16955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Context f16956g;

    public DeviceTimeLocationView(Context context) {
        super(context);
        k(context);
    }

    private void k(Context context) {
        if (isInEditMode()) {
            return;
        }
        this.f16954e = i.u().i().a();
        this.f16956g = context;
    }

    @Override // lg.b
    public void P8(Date date) {
        Context context;
        if (this.f16955f == null || (context = this.f16956g) == null) {
            return;
        }
        this.f16955f.setText(context.getString(p.location_and_time_last_sync_time, TpTime.f(date, context)));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a td() {
        return new c(this.f16954e, zd0.a.s(this.f16956g));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        getPresenter().x();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f16955f = (TextView) findViewById(u7.i.text_control_value);
    }

    public DeviceTimeLocationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k(context);
    }

    public DeviceTimeLocationView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        k(context);
    }
}
