package com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SdcardEncryptionStatusRowComponentView extends AbstractMvpFrameLayout<p001if.a, a> implements p001if.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gh.a f16317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f16318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CircularProgressView f16319g;

    public SdcardEncryptionStatusRowComponentView(Context context) {
        super(context);
    }

    private void setupView(View.OnClickListener onClickListener) {
        this.f16317e = new gh.a(findViewById(i.view_sdcard_encrypt));
        b.C0502b c0502bO = new b.C0502b().o(getContext().getString(p.kd_setting_sd_card_encryption));
        if (onClickListener != null) {
            c0502bO.p(onClickListener);
        }
        this.f16317e.a(c0502bO.n());
    }

    private void v(boolean z11) {
        this.f16319g.setVisibility(z11 ? 0 : 4);
        this.f16318f.setVisibility(z11 ? 4 : 0);
    }

    @Override // p001if.a
    public void e2(String str, boolean z11) {
        v(false);
        this.f16318f.setVisibility(0);
        this.f16318f.setText(z11 ? getContext().getString(p.text_enable) : getContext().getString(p.text_disable));
        if (TextUtils.isEmpty(str)) {
            str = getContext().getString(p.text_something_went_wrong);
        }
        Snackbar.make(this, str, -1).show();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a td() {
        return new b(zd0.a.t(x7.i.u()));
    }

    public void k(DeviceContext deviceContext) {
        v(true);
        ((a) this.f22612a).V6(deviceContext);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setupView(null);
        this.f16319g = (CircularProgressView) findViewById(i.progress_control_view);
        this.f16318f = (TextView) findViewById(i.text_control_value);
        setPresenter(td());
    }

    public void setOnRowClickListener(View.OnClickListener onClickListener) {
        setupView(onClickListener);
    }

    @Override // p001if.a
    public void z5(boolean z11) {
        v(false);
        this.f16318f.setVisibility(0);
        this.f16318f.setText(z11 ? getContext().getString(p.text_enable) : getContext().getString(p.text_disable));
    }

    public SdcardEncryptionStatusRowComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SdcardEncryptionStatusRowComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // p001if.a
    public void s5(boolean z11) {
    }
}
