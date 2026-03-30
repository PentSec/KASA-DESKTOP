package com.tplink.libbaseui.base.widget;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes6.dex */
public class TimeOffsetPickerDialog extends AppCompatDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InnerTimeOffsetPicker f64754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f64755b;

    public interface a {
        void I5(TimeOffsetPickerDialog timeOffsetPickerDialog, int i11);
    }

    public static TimeOffsetPickerDialog Jc(int i11, boolean z11, int i12) {
        TimeOffsetPickerDialog timeOffsetPickerDialog = new TimeOffsetPickerDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("time", i11);
        bundle.putBoolean("isAnHourPicker", z11);
        bundle.putInt("ARG_HOUR_NUM", i12);
        timeOffsetPickerDialog.setArguments(bundle);
        return timeOffsetPickerDialog;
    }

    public void Lc(a aVar) {
        this.f64755b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == rz.f.tv_cancel) {
            dismiss();
        } else if (id2 == rz.f.tv_done) {
            a aVar = this.f64755b;
            if (aVar != null) {
                aVar.I5(this, this.f64754a.getTimeOffset());
            }
            dismiss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i11;
        boolean z11;
        int i12;
        if (getArguments() != null) {
            i11 = getArguments().getInt("time");
            z11 = getArguments().getBoolean("isAnHourPicker");
            i12 = getArguments().getInt("ARG_HOUR_NUM");
        } else {
            i11 = 0;
            z11 = false;
            i12 = -1;
        }
        FragmentActivity activity = getActivity();
        int i13 = rz.j.BottomDialog;
        Dialog dialog = new Dialog(activity, i13);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(rz.g.dialog_common_time_offset_picker, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(false);
        viewInflate.findViewById(rz.f.tv_cancel).setOnClickListener(this);
        viewInflate.findViewById(rz.f.tv_done).setOnClickListener(this);
        InnerTimeOffsetPicker innerTimeOffsetPicker = (InnerTimeOffsetPicker) viewInflate.findViewById(rz.f.time_offset_picker);
        this.f64754a = innerTimeOffsetPicker;
        innerTimeOffsetPicker.setOffsetTime(i11, z11, i12);
        Window window = dialog.getWindow();
        if (window != null && window.getAttributes() != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        window.setGravity(80);
        window.setWindowAnimations(i13);
        return dialog;
    }
}
