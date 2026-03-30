package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGHubFirmwareUpdateBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected f f35180c;

    protected FragmentSubGHubFirmwareUpdateBinding(Object obj, View view, int i11, ImageView imageView) {
        super(obj, view, i11);
        this.f35178a = imageView;
    }
}
