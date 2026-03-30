package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bl.d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractNetworkViewHolder<VM extends bl.d> extends RecyclerView.ViewHolder {
    public AbstractNetworkViewHolder(View view) {
        super(view);
    }

    abstract void k(VM vm2);
}
