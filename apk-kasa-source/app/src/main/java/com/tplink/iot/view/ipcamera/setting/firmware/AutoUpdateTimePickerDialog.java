package com.tplink.iot.view.ipcamera.setting.firmware;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libbaseui.base.widget.v;

/* JADX INFO: loaded from: classes5.dex */
public class AutoUpdateTimePickerDialog extends AppCompatDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f54224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54225b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54226c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f54227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NumberPickerView f54228e;

    public interface a {
        void J2(int i11);
    }

    public static AutoUpdateTimePickerDialog Jc(int i11, boolean z11) {
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog = new AutoUpdateTimePickerDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("tag_current_time", i11);
        bundle.putBoolean("tag_24_hour_format", z11);
        autoUpdateTimePickerDialog.setArguments(bundle);
        return autoUpdateTimePickerDialog;
    }

    public void Lc(a aVar) {
        this.f54227d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NumberPickerView numberPickerView;
        int id2 = view.getId();
        if (id2 == R.id.tv_cancel) {
            dismiss();
        } else {
            if (id2 != R.id.tv_done) {
                return;
            }
            if (this.f54227d != null && (numberPickerView = this.f54228e) != null) {
                this.f54227d.J2(numberPickerView.getValue());
            }
            dismiss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            float f11 = arguments.getInt("tag_current_time", 180);
            this.f54224a = f11;
            this.f54225b = (int) ((f11 / 60.0f) % 24.0f);
            this.f54226c = arguments.getBoolean("tag_24_hour_format", false);
        }
        Dialog dialog = new Dialog(getActivity(), R.style.BottomDialog);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_firmware_auto_update_time_picker, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        this.f54228e = (NumberPickerView) viewInflate.findViewById(R.id.time_picker);
        viewInflate.findViewById(R.id.tv_cancel).setOnClickListener(this);
        viewInflate.findViewById(R.id.tv_done).setOnClickListener(this);
        this.f54228e.S(this.f54226c ? v.f() : v.e());
        this.f54228e.setValue(this.f54225b);
        Window window = dialog.getWindow();
        if (window != null && window.getAttributes() != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        window.setGravity(80);
        window.setWindowAnimations(R.style.AnimationBottomStyle);
        return dialog;
    }
}
