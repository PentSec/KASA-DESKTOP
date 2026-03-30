package com.tplink.iot.widget.dialog;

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
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes6.dex */
public class LightEffectShiftStyleDialog extends AppCompatDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f63312d = {AppContext.f64084c.getString(R.string.scene_shift_type_direct), AppContext.f64084c.getString(R.string.scene_shift_type_breath)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f63313a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f63314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NumberPickerView f63315c;

    public interface a {
        void nf(int i11);
    }

    public static LightEffectShiftStyleDialog Jc(int i11) {
        LightEffectShiftStyleDialog lightEffectShiftStyleDialog = new LightEffectShiftStyleDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("tag_current_type", i11);
        lightEffectShiftStyleDialog.setArguments(bundle);
        return lightEffectShiftStyleDialog;
    }

    public void Lc(a aVar) {
        this.f63314b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NumberPickerView numberPickerView;
        int id2 = view.getId();
        if (id2 == R.id.tv_cancel) {
            dismiss();
            return;
        }
        if (id2 != R.id.tv_done) {
            return;
        }
        a aVar = this.f63314b;
        if (aVar != null && (numberPickerView = this.f63315c) != null) {
            aVar.nf(numberPickerView.getValue());
        }
        dismiss();
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i11 = arguments.getInt("tag_current_type", 0);
            this.f63313a = i11;
            this.f63313a = i11 % 2;
        }
        Dialog dialog = new Dialog(getActivity(), R.style.BottomDialog);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_light_effect_choose_shift_style, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        this.f63315c = (NumberPickerView) viewInflate.findViewById(R.id.time_picker);
        viewInflate.findViewById(R.id.tv_cancel).setOnClickListener(this);
        viewInflate.findViewById(R.id.tv_done).setOnClickListener(this);
        this.f63315c.S(f63312d);
        this.f63315c.setValue(this.f63313a);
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
