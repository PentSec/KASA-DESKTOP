package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemSmartShortcutResortBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected SmartInfo f36741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected SmartActionViewModel f36742e;

    protected ItemSmartShortcutResortBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextView textView) {
        super(obj, view, i11);
        this.f36738a = imageView;
        this.f36739b = imageView2;
        this.f36740c = textView;
    }

    public abstract void d(@Nullable SmartActionViewModel smartActionViewModel);

    public abstract void e(@Nullable SmartInfo smartInfo);
}
