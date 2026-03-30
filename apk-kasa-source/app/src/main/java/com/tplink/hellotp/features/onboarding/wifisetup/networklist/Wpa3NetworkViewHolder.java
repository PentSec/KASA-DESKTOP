package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.view.View;
import android.widget.TextView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class Wpa3NetworkViewHolder extends OpenNetworkViewHolder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f19931d;

    public Wpa3NetworkViewHolder(View view) {
        super(view);
        this.f19931d = (TextView) view.findViewById(i.tv_wpa3);
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.OpenNetworkViewHolder, com.tplink.hellotp.features.onboarding.wifisetup.networklist.AbstractNetworkViewHolder
    public void k(bl.d dVar) {
        super.k(dVar);
        this.f19931d.setAlpha(0.4f);
    }
}
