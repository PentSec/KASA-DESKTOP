package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class OpenNetworkViewHolder extends AbstractNetworkViewHolder<bl.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ImageView f19920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected TextView f19921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f19922c;

    public OpenNetworkViewHolder(View view) {
        super(view);
        this.f19920a = (ImageView) view.findViewById(i.iv_primary);
        this.f19921b = (TextView) view.findViewById(i.tv_primary);
        this.f19922c = (ImageView) view.findViewById(i.iv_arrow);
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.AbstractNetworkViewHolder
    public void k(bl.d dVar) {
        if (dVar.a() != 0) {
            this.f19920a.setImageResource(dVar.a());
            this.f19920a.setAlpha(1.0f);
        }
        if (dVar.c() != null) {
            if (dVar instanceof bl.c) {
                this.f19921b.setText((String) dVar.c());
            }
            this.f19921b.setAlpha(1.0f);
        }
        if (dVar.d() != 0) {
            this.f19922c.setImageResource(dVar.d());
        }
    }
}
