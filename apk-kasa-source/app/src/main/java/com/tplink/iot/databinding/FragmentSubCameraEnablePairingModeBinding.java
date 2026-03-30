package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraEnablePairingModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f34911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f34912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f34913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34915g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34916i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f34917k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f34918o;

    protected FragmentSubCameraEnablePairingModeBinding(Object obj, View view, int i11, Button button, ImageView imageView, VariousImageViewLayout variousImageViewLayout, VariousImageViewLayout variousImageViewLayout2, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f34909a = button;
        this.f34910b = imageView;
        this.f34911c = variousImageViewLayout;
        this.f34912d = variousImageViewLayout2;
        this.f34913e = imageView2;
        this.f34914f = textView;
        this.f34915g = textView2;
        this.f34916i = textView3;
    }
}
