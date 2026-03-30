package com.tplink.hellotp.features.devicesettings.camera.powersavemode.overlay;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.p;
import vf.c;

/* JADX INFO: loaded from: classes3.dex */
public class PowerSaveModeEnabledOverlayView extends AbstractMvpConstraintLayout<vf.b, vf.a> implements vf.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    DeviceContext f16552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f16553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f16554f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PowerSaveModeEnabledOverlayView.this.getPresenter() != null) {
                PowerSaveModeEnabledOverlayView.this.getPresenter().k8(PowerSaveModeEnabledOverlayView.this.f16552d);
            }
        }
    }

    public interface b {
        void D();
    }

    public PowerSaveModeEnabledOverlayView(Context context) {
        super(context);
    }

    private String B(int i11) {
        Resources resources = getResources();
        return resources == null ? "" : resources.getString(i11);
    }

    private String E(int i11, Object... objArr) {
        Resources resources = getResources();
        return resources == null ? "" : resources.getString(i11, objArr);
    }

    private void G() {
        this.f16553e = (TextView) findViewById(i.description_text);
        String strB = B(p.power_save_mode_setting_title);
        this.f16553e.setText(y(Typeface.createFromAsset(getResources().getAssets(), "Roboto/Roboto-Medium.ttf"), E(p.power_save_mode_over_lay_description, strB), strB));
    }

    private void K() {
        findViewById(i.turn_off_button).setOnClickListener(new a());
    }

    public static SpannableStringBuilder y(Typeface typeface, String str, String str2) {
        if (typeface == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder("");
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return spannableStringBuilder;
        }
        spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typeface), iIndexOf, str2.length() + iIndexOf, 34);
        return spannableStringBuilder;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public vf.a td() {
        return new c(zd0.a.s(getContext()));
    }

    @Override // vf.b
    public void D() {
        b bVar = this.f16554f;
        if (bVar != null) {
            bVar.D();
        }
    }

    @Override // vf.b
    public void a(String str) {
        TextView textView = this.f16553e;
        if (textView != null) {
            Snackbar.make(textView, str, 0).show();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        G();
        K();
    }

    public void setDeviceContext(DeviceContext deviceContext) {
        this.f16552d = deviceContext;
    }

    public void setDisablePowerSaveModeListener(b bVar) {
        this.f16554f = bVar;
    }

    public PowerSaveModeEnabledOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PowerSaveModeEnabledOverlayView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
