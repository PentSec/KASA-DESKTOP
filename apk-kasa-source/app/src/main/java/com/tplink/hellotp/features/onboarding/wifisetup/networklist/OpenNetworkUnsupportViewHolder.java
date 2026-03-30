package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class OpenNetworkUnsupportViewHolder extends AbstractNetworkViewHolder<bl.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ImageView f19918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected TextView f19919b;

    public OpenNetworkUnsupportViewHolder(View view) {
        super(view);
        this.f19918a = (ImageView) view.findViewById(i.iv_primary);
        this.f19919b = (TextView) view.findViewById(i.tv_primary);
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.AbstractNetworkViewHolder
    public void k(bl.d dVar) {
        if (dVar.a() != 0) {
            this.f19918a.setImageResource(dVar.a());
            this.f19918a.setAlpha(0.4f);
        }
        if (dVar.c() != null) {
            if (dVar instanceof bl.c) {
                this.f19919b.setText((String) dVar.c());
            }
            this.f19919b.setAlpha(0.4f);
        }
    }
}
