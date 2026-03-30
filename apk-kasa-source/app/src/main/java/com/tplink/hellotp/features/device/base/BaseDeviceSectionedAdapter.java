package com.tplink.hellotp.features.device.base;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class BaseDeviceSectionedAdapter extends SimpleSectionedRecyclerViewAdapter {
    public BaseDeviceSectionedAdapter(Context context, int i11, RecyclerView.Adapter adapter) {
        super(context, i11, i.header, adapter);
    }
}
