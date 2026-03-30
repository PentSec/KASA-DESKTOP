package com.tplink.iot.model.home;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import nt.k;

/* JADX INFO: loaded from: classes4.dex */
public class TitleHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f46588a;

    public TitleHolder(View view) {
        super(view);
        this.f46588a = (TextView) view.findViewById(R.id.tv_category_name);
    }

    public void k(k kVar) {
        if (kVar != null) {
            this.f46588a.setText(kVar.d());
        }
    }
}
