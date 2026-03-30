package com.tplink.libbaseui.base.widget;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.libbaseui.base.widget.InnerTimePicker;

/* JADX INFO: loaded from: classes6.dex */
public class TimeScrollPickerDialog extends AppCompatDialogFragment implements View.OnClickListener, InnerTimePicker.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InnerTimePicker f64756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f64757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f64758c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f64761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64762g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f64759d = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f64763i = false;

    public interface a {
        void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11);
    }

    public static TimeScrollPickerDialog Jc(int i11, boolean z11, boolean z12, int i12) {
        TimeScrollPickerDialog timeScrollPickerDialog = new TimeScrollPickerDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("time", i11);
        bundle.putBoolean("is_next_day_mode", z11);
        bundle.putBoolean("is_start_time", z12);
        bundle.putInt("start_or_end_time", i12);
        timeScrollPickerDialog.setArguments(bundle);
        return timeScrollPickerDialog;
    }

    public static TimeScrollPickerDialog Lc(int i11, boolean z11, boolean z12, int i12, boolean z13) {
        TimeScrollPickerDialog timeScrollPickerDialog = new TimeScrollPickerDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("time", i11);
        bundle.putBoolean("is_next_day_mode", z11);
        bundle.putBoolean("is_start_time", z12);
        bundle.putInt("start_or_end_time", i12);
        bundle.putBoolean("enableStartTimeEqualEndTime", z13);
        timeScrollPickerDialog.setArguments(bundle);
        return timeScrollPickerDialog;
    }

    private void Rc(int i11) {
        if (com.tplink.libbaseui.base.core.m.i()) {
            this.f64758c.setVisibility(8);
            return;
        }
        if (this.f64759d) {
            if (!this.f64761f || this.f64762g < i11) {
                this.f64758c.setVisibility(8);
            } else {
                this.f64758c.setVisibility(0);
            }
        }
    }

    public void Pc(a aVar) {
        this.f64757b = aVar;
    }

    @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
    public void R1() {
        int minutesOfDay = this.f64756a.getMinutesOfDay();
        if (this.f64762g == minutesOfDay && !this.f64763i) {
            this.f64756a.c(minutesOfDay + 1);
        }
        Rc(this.f64756a.getMinutesOfDay());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == rz.f.tv_cancel) {
            dismiss();
            return;
        }
        if (id2 == rz.f.tv_done) {
            if (this.f64757b != null) {
                int minutesOfDay = this.f64756a.getMinutesOfDay();
                if (this.f64759d && minutesOfDay == this.f64762g && !this.f64763i && (minutesOfDay = minutesOfDay + 1) == 1440) {
                    minutesOfDay = 0;
                }
                this.f64757b.x7(this, minutesOfDay);
            }
            dismiss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (getArguments() != null) {
            this.f64760e = getArguments().getInt("time");
            this.f64759d = getArguments().getBoolean("is_next_day_mode", false);
            this.f64763i = getArguments().getBoolean("enableStartTimeEqualEndTime", false);
            if (this.f64759d) {
                this.f64761f = getArguments().getBoolean("is_start_time");
                this.f64762g = getArguments().getInt("start_or_end_time");
            }
        }
        FragmentActivity activity = getActivity();
        int i11 = rz.j.BottomDialog;
        Dialog dialog = new Dialog(activity, i11);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(rz.g.common_dialog_time_picker, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(false);
        viewInflate.findViewById(rz.f.tv_cancel).setOnClickListener(this);
        viewInflate.findViewById(rz.f.tv_done).setOnClickListener(this);
        this.f64756a = (InnerTimePicker) viewInflate.findViewById(rz.f.inner_time_picker);
        this.f64758c = (TextView) viewInflate.findViewById(rz.f.tv_next_day);
        this.f64756a.setOnTimePickerChangeListener(this);
        this.f64756a.setMinuteOfDay(this.f64760e);
        Rc(this.f64760e);
        Window window = dialog.getWindow();
        if (window != null && window.getAttributes() != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        window.setGravity(80);
        window.setWindowAnimations(i11);
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}
