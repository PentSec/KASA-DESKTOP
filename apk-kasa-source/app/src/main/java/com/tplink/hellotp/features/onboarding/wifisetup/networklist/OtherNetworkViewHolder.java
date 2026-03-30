package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.view.View;
import android.widget.ImageView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class OtherNetworkViewHolder extends OpenNetworkViewHolder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f19923d;

    public OtherNetworkViewHolder(View view) {
        super(view);
        this.f19923d = (ImageView) view.findViewById(i.iv_arrow);
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.OpenNetworkViewHolder, com.tplink.hellotp.features.onboarding.wifisetup.networklist.AbstractNetworkViewHolder
    public void k(bl.d dVar) {
        super.k(dVar);
        if (dVar.c() != null) {
            this.f19921b.setText(((Integer) dVar.c()).intValue());
        }
        if (dVar.d() != 0) {
            this.f19923d.setImageResource(dVar.d());
        }
        this.f19920a.setImageResource(dVar.a());
        this.f19920a.setAlpha(1.0f);
        this.f19921b.setAlpha(1.0f);
    }
}
