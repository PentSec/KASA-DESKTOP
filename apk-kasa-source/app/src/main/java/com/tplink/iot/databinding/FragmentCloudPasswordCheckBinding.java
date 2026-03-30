package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.edittext.MaterialEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCloudPasswordCheckBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialEditText f32410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f32411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f32412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected PasswordSettingViewModel f32414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32415g;

    protected FragmentCloudPasswordCheckBinding(Object obj, View view, int i11, TextView textView, MaterialEditText materialEditText, Button button, Toolbar toolbar, TextView textView2) {
        super(obj, view, i11);
        this.f32409a = textView;
        this.f32410b = materialEditText;
        this.f32411c = button;
        this.f32412d = toolbar;
        this.f32413e = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PasswordSettingViewModel passwordSettingViewModel);
}
