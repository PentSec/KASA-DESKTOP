package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.view.View;
import android.widget.ImageView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class RegularNetworkViewHolder extends OpenNetworkViewHolder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f19924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f19925e;

    public RegularNetworkViewHolder(View view) {
        super(view);
        this.f19924d = (ImageView) view.findViewById(i.iv_secondary);
        this.f19925e = (ImageView) view.findViewById(i.iv_arrow);
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.OpenNetworkViewHolder, com.tplink.hellotp.features.onboarding.wifisetup.networklist.AbstractNetworkViewHolder
    public void k(bl.d dVar) {
        super.k(dVar);
        if (dVar.e() != 0) {
            this.f19924d.setImageResource(dVar.e());
        }
        if (dVar.d() != 0) {
            this.f19925e.setImageResource(dVar.d());
        }
        this.f19920a.setAlpha(1.0f);
        this.f19921b.setAlpha(1.0f);
    }
}
