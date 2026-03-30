package com.tplink.iot.view.ipcamera.play;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.iot.databinding.ViewCloudTerraceControlSensitivityPanelBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CloudTerraceSensitivityDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f52195g = "CloudTerraceSensitivityDialogFragment";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ViewCloudTerraceControlSensitivityPanelBinding f52197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnTouchListener f52198c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f52201f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Integer> f52196a = new MutableLiveData<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52199d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52200e = -1;

    public interface a {
        int g();

        void h(int i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Uc(View view) {
        this.f52196a.setValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vc(View view) {
        this.f52196a.setValue(50);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wc(View view) {
        this.f52196a.setValue(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yc(SeekBar seekBar) {
        int progress = seekBar.getProgress();
        if (progress > 66 && !g80.i.c(this.f52196a, Integer.valueOf(progress))) {
            this.f52196a.setValue(100);
            return;
        }
        if (progress > 33 && !g80.i.c(this.f52196a, Integer.valueOf(progress))) {
            this.f52196a.setValue(50);
        } else {
            if (g80.i.c(this.f52196a, Integer.valueOf(progress))) {
                return;
            }
            this.f52196a.setValue(0);
        }
    }

    public static CloudTerraceSensitivityDialogFragment Zc() {
        return new CloudTerraceSensitivityDialogFragment();
    }

    public void Tc(View view, int i11, int i12) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f52200e = iArr[0] + i11 + view.getWidth();
        this.f52199d = iArr[1] + i12;
    }

    public void cd(View.OnTouchListener onTouchListener) {
        this.f52198c = onTouchListener;
        ViewCloudTerraceControlSensitivityPanelBinding viewCloudTerraceControlSensitivityPanelBinding = this.f52197b;
        if (viewCloudTerraceControlSensitivityPanelBinding != null) {
            viewCloudTerraceControlSensitivityPanelBinding.f38621a.setDispatchEventListener(onTouchListener);
        }
    }

    public void gd(a aVar) {
        this.f52201f = aVar;
        this.f52196a.setValue(Integer.valueOf(aVar.g()));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ViewCloudTerraceControlSensitivityPanelBinding viewCloudTerraceControlSensitivityPanelBinding = (ViewCloudTerraceControlSensitivityPanelBinding) DataBindingUtil.inflate(layoutInflater, R.layout.view_cloud_terrace_control_sensitivity_panel, viewGroup, true);
        this.f52197b = viewCloudTerraceControlSensitivityPanelBinding;
        if (viewCloudTerraceControlSensitivityPanelBinding == null) {
            return null;
        }
        viewCloudTerraceControlSensitivityPanelBinding.setLifecycleOwner(this);
        this.f52197b.d(this.f52196a);
        this.f52197b.f38624d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52647a.Uc(view);
            }
        });
        this.f52197b.f38625e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52656a.Vc(view);
            }
        });
        this.f52197b.f38623c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52665a.Wc(view);
            }
        });
        this.f52197b.e(new SeekBarBindingAdapter.OnStopTrackingTouch() { // from class: com.tplink.iot.view.ipcamera.play.l0
            @Override // androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch
            public final void onStopTrackingTouch(SeekBar seekBar) {
                this.f52674a.Yc(seekBar);
            }
        });
        View.OnTouchListener onTouchListener = this.f52198c;
        if (onTouchListener != null) {
            this.f52197b.f38621a.setDispatchEventListener(onTouchListener);
        }
        return this.f52197b.getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        window.setBackgroundDrawable(new ColorDrawable(-1));
        window.setDimAmount(0.0f);
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        WindowManager.LayoutParams attributes = window.getAttributes();
        int iA = wb0.a.a(getActivity(), 280.0f);
        attributes.width = iA;
        attributes.height = -2;
        attributes.gravity = BadgeDrawable.TOP_START;
        attributes.x = this.f52200e - iA;
        attributes.y = this.f52199d;
        window.setAttributes(attributes);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        a aVar = this.f52201f;
        if (aVar != null) {
            aVar.h(this.f52196a.getValue().intValue());
        }
    }
}
