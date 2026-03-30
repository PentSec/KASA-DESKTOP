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
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes6.dex */
public class CommonBottomItemsPickerDialog extends AppCompatDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f63300a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f63301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f63302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NumberPickerView f63303d;

    public interface a {
        void a(String str, int i11);
    }

    public static CommonBottomItemsPickerDialog Jc(String[] strArr, int i11) {
        CommonBottomItemsPickerDialog commonBottomItemsPickerDialog = new CommonBottomItemsPickerDialog();
        Bundle bundle = new Bundle();
        bundle.putStringArray("key_data_list", strArr);
        bundle.putInt("key_default_index", i11);
        commonBottomItemsPickerDialog.setArguments(bundle);
        return commonBottomItemsPickerDialog;
    }

    public void Lc(a aVar) {
        this.f63302c = aVar;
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
            if (this.f63302c != null && (numberPickerView = this.f63303d) != null) {
                this.f63302c.a(numberPickerView.getContentByCurrValue(), this.f63303d.getValue());
            }
            dismiss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f63301b = arguments.getStringArray("key_data_list");
            this.f63300a = arguments.getInt("key_default_index", 0);
        }
        Dialog dialog = new Dialog(getActivity(), R.style.BottomDialog);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_common_int_items_picker, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        this.f63303d = (NumberPickerView) viewInflate.findViewById(R.id.time_picker);
        viewInflate.findViewById(R.id.tv_done).setOnClickListener(this);
        viewInflate.findViewById(R.id.tv_cancel).setOnClickListener(this);
        this.f63303d.S(this.f63301b);
        this.f63303d.setValue(this.f63300a);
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
