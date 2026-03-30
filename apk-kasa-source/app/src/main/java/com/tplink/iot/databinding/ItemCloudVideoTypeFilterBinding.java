package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemCloudVideoTypeFilterBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CheckBox f36266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36268c;

    protected ItemCloudVideoTypeFilterBinding(Object obj, View view, int i11, CheckBox checkBox, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f36266a = checkBox;
        this.f36267b = imageView;
        this.f36268c = textView;
    }

    @NonNull
    public static ItemCloudVideoTypeFilterBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemCloudVideoTypeFilterBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemCloudVideoTypeFilterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_cloud_video_type_filter, viewGroup, z11, obj);
    }
}
