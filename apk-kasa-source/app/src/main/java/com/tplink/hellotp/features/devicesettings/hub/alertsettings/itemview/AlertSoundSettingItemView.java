package com.tplink.hellotp.features.devicesettings.hub.alertsettings.itemview;

import android.content.Context;
import android.util.AttributeSet;
import cg.a;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.view.itemview.KCSirenSettingItemView;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AlertSoundSettingItemView extends KCSirenSettingItemView {
    public AlertSoundSettingItemView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.view.itemview.KCSirenSettingItemView, com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a td() {
        i iVarU = i.u();
        return new pg.a(iVarU.g(), zd0.a.s(getContext()));
    }

    public AlertSoundSettingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AlertSoundSettingItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
