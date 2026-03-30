package com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class GlobalSirenComponentView extends AbstractMvpFrameLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SwitchWithProgressView f16798e;

    public GlobalSirenComponentView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.b
    public void B0(boolean z11) {
        if (z11) {
            this.f16798e.b();
        } else {
            this.f16798e.a();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.b
    public void G9(boolean z11) {
        this.f16798e.setEnableState(z11, true);
    }

    public void X() {
        B0(true);
        getPresenter().r8();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a td() {
        return new c(zd0.a.s(getContext()), (i8.a) i.u().h().get(i8.a.class));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f16798e = (SwitchWithProgressView) findViewById(u7.i.switch_with_progress_view);
        setPresenter(td());
    }

    public void setGlobalSirenEnabled(boolean z11) {
        B0(true);
        getPresenter().H6(z11);
    }

    public GlobalSirenComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GlobalSirenComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
