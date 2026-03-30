package com.tplink.iot.view.ipcamera.play;

import android.annotation.SuppressLint;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.iot.databinding.DialogVolumeControlBinding;
import com.tplink.iot.databinding.DialogVolumeControlFullScreenBinding;
import com.tplink.kasa_android.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class VolumeControlDialogFragment extends CameraAudioDialogFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DialogVolumeControlBinding f52486r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DialogVolumeControlFullScreenBinding f52487s;

    public static VolumeControlDialogFragment pd(boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isFullScreen", z11);
        VolumeControlDialogFragment volumeControlDialogFragment = new VolumeControlDialogFragment();
        volumeControlDialogFragment.setArguments(bundle);
        return volumeControlDialogFragment;
    }

    @Override // com.tplink.iot.view.ipcamera.play.CameraAudioDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (this.f52132a) {
            this.f52487s.d(this.f52141o);
        } else {
            this.f52486r.d(this.f52141o);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        Objects.requireNonNull(arguments);
        boolean z11 = arguments.getBoolean("isFullScreen");
        this.f52132a = z11;
        if (z11) {
            DialogVolumeControlFullScreenBinding dialogVolumeControlFullScreenBinding = (DialogVolumeControlFullScreenBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_volume_control_full_screen, viewGroup, false);
            this.f52487s = dialogVolumeControlFullScreenBinding;
            kd(dialogVolumeControlFullScreenBinding.f31017a);
            this.f52487s.f31018b.setOnTouchListener(this.f52143q);
            this.f52487s.f31019c.setOnTouchListener(this.f52143q);
            if (n00.a.d(getContext())) {
                this.f52487s.f31018b.setRotation(180.0f);
                this.f52487s.f31019c.setRotation(180.0f);
            }
            return this.f52487s.getRoot();
        }
        DialogVolumeControlBinding dialogVolumeControlBinding = (DialogVolumeControlBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_volume_control, viewGroup, false);
        this.f52486r = dialogVolumeControlBinding;
        kd(dialogVolumeControlBinding.f31004a);
        this.f52486r.f31005b.setOnTouchListener(this.f52143q);
        this.f52486r.f31006c.setOnTouchListener(this.f52143q);
        if (n00.a.d(getContext())) {
            this.f52486r.f31005b.setRotation(180.0f);
            this.f52486r.f31006c.setRotation(180.0f);
        }
        return this.f52486r.getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        window.setBackgroundDrawable(new ColorDrawable(this.f52132a ? 0 : -1));
        window.setDimAmount(0.0f);
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.f52132a) {
            attributes.width = wb0.a.a(getActivity(), 234.0f);
            attributes.height = wb0.a.a(getActivity(), 124.0f);
        } else {
            attributes.width = wb0.a.a(getActivity(), 296.0f);
            attributes.height = wb0.a.a(getActivity(), 140.0f);
        }
        attributes.gravity = BadgeDrawable.TOP_START;
        attributes.x = this.f52139i - attributes.width;
        int i11 = this.f52138g;
        if (i11 == -1) {
            attributes.y = this.f52140k - attributes.height;
        } else {
            attributes.y = i11;
        }
        window.setAttributes(attributes);
    }
}
