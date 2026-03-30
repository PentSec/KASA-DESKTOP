package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.login.RegionListNewAdapter;
import yy.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRegionListContentBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Bindable
    protected a f36502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected RegionListNewAdapter.c f36503b;

    protected ItemRegionListContentBinding(Object obj, View view, int i11) {
        super(obj, view, i11);
    }

    public abstract void d(@Nullable RegionListNewAdapter.c cVar);

    public abstract void e(@Nullable a aVar);
}
