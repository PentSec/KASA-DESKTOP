package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.databinding.FragmentEditMaxPowerBinding;
import com.tplink.iot.viewmodel.iotplug.PowerProtectionViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.MaxPowerResult;

/* JADX INFO: loaded from: classes4.dex */
public class EditMaxPowerDialog extends BaseBottomSheetDialog<FragmentEditMaxPowerBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f45213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    PowerProtectionViewModel f45214e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f45218k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f45210a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f45211b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f45212c = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f45215f = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f45216g = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f45217i = 1;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            EditMaxPowerDialog.this.pd();
        }
    }

    public interface c {
        void a(int i11);
    }

    public static EditMaxPowerDialog Ad(String str, int i11) {
        EditMaxPowerDialog editMaxPowerDialog = new EditMaxPowerDialog();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        bundle.putInt("THRESHOLD", i11);
        editMaxPowerDialog.setArguments(bundle);
        return editMaxPowerDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ResourceAsColor"})
    public void Cd(boolean z11) {
        Resources resources;
        int i11;
        ((FragmentEditMaxPowerBinding) this.mBinding).f32720a.setEnabled(z11);
        ((FragmentEditMaxPowerBinding) this.mBinding).f32720a.setTextColor(getResources().getColor(z11 ? R.color.white : R.color.color_B4B4B4));
        Button button = ((FragmentEditMaxPowerBinding) this.mBinding).f32720a;
        if (z11) {
            resources = getResources();
            i11 = R.color.color_00CCB4;
        } else {
            resources = getResources();
            i11 = R.color.mode_setting_tv_offline_bg;
        }
        button.setBackgroundColor(resources.getColor(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed(boolean z11) {
        ((FragmentEditMaxPowerBinding) this.mBinding).f32725f.setEnabled(z11);
        ((FragmentEditMaxPowerBinding) this.mBinding).f32725f.setAlpha(z11 ? 1.0f : 0.5f);
    }

    private void Gd() {
        this.f45214e.r().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f45345a.yd((MaxPowerResult) obj);
            }
        });
    }

    private void Ld() {
        this.f45218k.a(Integer.parseInt(((FragmentEditMaxPowerBinding) this.mBinding).f32721b.getText().toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pd() {
        Rect rect = new Rect();
        ((FragmentEditMaxPowerBinding) this.mBinding).getRoot().getWindowVisibleDisplayFrame(rect);
        float f11 = this.f45212c;
        if (f11 != 0.0f) {
            if (rect.bottom == this.f45210a) {
                ((FragmentEditMaxPowerBinding) this.mBinding).f32720a.setTranslationY(0.0f);
                return;
            } else {
                ((FragmentEditMaxPowerBinding) this.mBinding).f32720a.setTranslationY(0.0f - f11);
                return;
            }
        }
        float f12 = this.f45210a;
        if (f12 == 0.0f) {
            this.f45210a = rect.bottom;
            return;
        }
        int i11 = rect.bottom;
        if (f12 == i11 || this.f45211b != 0.0f) {
            return;
        }
        float f13 = i11;
        this.f45211b = f13;
        if (f12 < f13) {
            this.f45212c = f13;
            this.f45211b = f12;
            this.f45210a = f13;
        }
        float fAbs = Math.abs(this.f45210a - this.f45211b);
        this.f45212c = fAbs;
        ((FragmentEditMaxPowerBinding) this.mBinding).f32720a.setTranslationY(0.0f - fAbs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean qd(int i11) {
        return i11 >= 1 && i11 <= this.f45216g;
    }

    private void rd() {
        Ed(false);
        Cd(false);
        ((FragmentEditMaxPowerBinding) this.mBinding).f32721b.m();
        ((FragmentEditMaxPowerBinding) this.mBinding).f32721b.f(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(View view) {
        Ld();
        dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(View view) {
        Ld();
        dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(MaxPowerResult maxPowerResult) {
        this.f45216g = (maxPowerResult.getMaxPower() / 10) * 10;
    }

    public EditMaxPowerDialog Dd(c cVar) {
        this.f45218k = cVar;
        return this;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.fragment_edit_max_power;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    @NonNull
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topSpacedPixels(wb0.a.a(requireContext(), 44.0f)).cancelable(false).skipCollapsed(true).fullscreen(false).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    @SuppressLint({"CheckResult"})
    public void initView() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string != null) {
            this.f45214e = (PowerProtectionViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, string)).get(PowerProtectionViewModel.class);
        }
        ((FragmentEditMaxPowerBinding) this.mBinding).f32722c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f45336a.sd(view);
            }
        });
        Gd();
        ((FragmentEditMaxPowerBinding) this.mBinding).f32721b.setText(String.valueOf(this.f45217i));
        rd();
        ((FragmentEditMaxPowerBinding) this.mBinding).getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new a());
        ((FragmentEditMaxPowerBinding) this.mBinding).f32720a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f45339a.td(view);
            }
        });
        ((FragmentEditMaxPowerBinding) this.mBinding).f32725f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f45342a.ud(view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f45217i = getArguments().getInt("THRESHOLD", 1);
        }
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z11 = false;
            int i11 = editable.toString().equals("") ? 0 : Integer.parseInt(editable.toString());
            if (EditMaxPowerDialog.this.qd(i11)) {
                ((FragmentEditMaxPowerBinding) ((BaseBottomSheetDialog) EditMaxPowerDialog.this).mBinding).f32723d.setErrorEnabled(false);
                ((FragmentEditMaxPowerBinding) ((BaseBottomSheetDialog) EditMaxPowerDialog.this).mBinding).f32721b.setLineColor(R.color.common_iot_main_blue);
            } else {
                ((FragmentEditMaxPowerBinding) ((BaseBottomSheetDialog) EditMaxPowerDialog.this).mBinding).f32723d.setError(EditMaxPowerDialog.this.getString(R.string.threshold_input_tip, 1, Integer.valueOf(EditMaxPowerDialog.this.f45216g)));
                ((FragmentEditMaxPowerBinding) ((BaseBottomSheetDialog) EditMaxPowerDialog.this).mBinding).f32721b.setLineColor(R.color.red);
            }
            EditMaxPowerDialog.this.Ed(!TextUtils.isEmpty(editable) && EditMaxPowerDialog.this.qd(i11));
            EditMaxPowerDialog editMaxPowerDialog = EditMaxPowerDialog.this;
            if (!TextUtils.isEmpty(editable) && EditMaxPowerDialog.this.qd(i11)) {
                z11 = true;
            }
            editMaxPowerDialog.Cd(z11);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            EditMaxPowerDialog.this.f45213d = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
