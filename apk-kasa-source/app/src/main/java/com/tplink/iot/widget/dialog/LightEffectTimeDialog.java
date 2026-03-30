package com.tplink.iot.widget.dialog;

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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libbaseui.base.widget.v;

/* JADX INFO: loaded from: classes6.dex */
public class LightEffectTimeDialog extends AppCompatDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f63316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63317b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f63318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NumberPickerView f63319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f63320e;

    public interface a {
        void S6(int i11);
    }

    public static LightEffectTimeDialog Jc(long j11) {
        LightEffectTimeDialog lightEffectTimeDialog = new LightEffectTimeDialog();
        Bundle bundle = new Bundle();
        bundle.putLong("tag_current_time", j11);
        lightEffectTimeDialog.setArguments(bundle);
        return lightEffectTimeDialog;
    }

    public void Lc(a aVar) {
        this.f63318c = aVar;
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
            if (this.f63318c != null && (numberPickerView = this.f63319d) != null) {
                this.f63318c.S6(numberPickerView.getValue() + 1);
            }
            dismiss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            float f11 = arguments.getLong("tag_current_time", 2L);
            this.f63316a = f11;
            if (f11 >= 1.0f && f11 <= 3.0f) {
                this.f63317b = (int) ((f11 - 1.0f) % 3.0f);
            }
        }
        Dialog dialog = new Dialog(getActivity(), R.style.BottomDialog);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_light_effect_choose_time, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        this.f63319d = (NumberPickerView) viewInflate.findViewById(R.id.time_picker);
        this.f63320e = (TextView) viewInflate.findViewById(R.id.tv_dialog_light_effect_choose_time_unit);
        viewInflate.findViewById(R.id.tv_cancel).setOnClickListener(this);
        viewInflate.findViewById(R.id.tv_done).setOnClickListener(this);
        this.f63319d.S(v.g());
        this.f63319d.setValue(this.f63317b);
        this.f63320e.setText(getContext().getString(R.string.plug_time_unit_sec));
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
