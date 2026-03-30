package com.tplink.iot.view.ipcamera.play;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.iot.databinding.DialogMicrophoneControlBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class MicrophoneControlDialogFragment extends CameraAudioDialogFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DialogMicrophoneControlBinding f52240r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ObservableBoolean f52241s = new ObservableBoolean(true);

    public static MicrophoneControlDialogFragment pd(boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isFullScreen", z11);
        MicrophoneControlDialogFragment microphoneControlDialogFragment = new MicrophoneControlDialogFragment();
        microphoneControlDialogFragment.setArguments(bundle);
        return microphoneControlDialogFragment;
    }

    @Override // com.tplink.iot.view.ipcamera.play.CameraAudioDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f52240r.e(this.f52141o);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        DialogMicrophoneControlBinding dialogMicrophoneControlBinding = (DialogMicrophoneControlBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_microphone_control, viewGroup, false);
        this.f52240r = dialogMicrophoneControlBinding;
        dialogMicrophoneControlBinding.d(this.f52241s);
        getDialog().requestWindowFeature(1);
        kd(this.f52240r.f30925a);
        this.f52240r.f30927c.setOnTouchListener(this.f52143q);
        if (n00.a.d(getContext())) {
            this.f52240r.f30927c.setRotation(180.0f);
        }
        return this.f52240r.getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            Context context = window.getContext();
            window.setBackgroundDrawable(new ColorDrawable(Integer.MIN_VALUE));
            window.setDimAmount(0.0f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = BadgeDrawable.TOP_START;
            attributes.width = wb0.a.a(context, 240.0f);
            int iA = wb0.a.a(context, 72.0f);
            attributes.height = iA;
            attributes.x = this.f52139i - attributes.width;
            int i11 = this.f52138g;
            if (i11 == -1) {
                attributes.y = this.f52140k - iA;
            } else {
                attributes.y = i11;
            }
            window.setAttributes(attributes);
        }
    }
}
