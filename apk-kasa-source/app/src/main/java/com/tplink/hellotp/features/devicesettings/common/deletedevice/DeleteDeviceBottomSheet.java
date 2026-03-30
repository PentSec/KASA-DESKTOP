package com.tplink.hellotp.features.devicesettings.common.deletedevice;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeleteDeviceBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f16805b = "DeleteDeviceBottomSheet";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f16806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f16807d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f16808a;

    static {
        String simpleName = DeleteDeviceBottomSheet.class.getSimpleName();
        f16806c = simpleName + ".EXTRA_KEY_TITLE_ID";
        f16807d = simpleName + ".EXTRA_KEY_MESSAGE_ID";
    }

    public static DeleteDeviceBottomSheet Jc(Bundle bundle) {
        DeleteDeviceBottomSheet deleteDeviceBottomSheet = new DeleteDeviceBottomSheet();
        deleteDeviceBottomSheet.setArguments(bundle);
        return deleteDeviceBottomSheet;
    }

    public void Lc(View.OnClickListener onClickListener) {
        this.f16808a = onClickListener;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @SuppressLint({"RestrictedApi"})
    public void setupDialog(Dialog dialog, int i11) {
        super.setupDialog(dialog, i11);
        View viewInflate = View.inflate(getContext(), j.layout_remove_device_bottom_sheet, null);
        dialog.setContentView(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(i.tv_sheet_title);
        TextView textView2 = (TextView) viewInflate.findViewById(i.tv_sheet_message);
        if (getArguments() != null) {
            if (!getArguments().containsKey(f16806c) || TextUtils.isEmpty(getArguments().getString(f16806c))) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(getArguments().getString(f16806c));
            }
            if (!getArguments().containsKey(f16807d) || TextUtils.isEmpty(getArguments().getString(f16807d))) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(getArguments().getString(f16807d));
            }
        }
        View viewFindViewById = viewInflate.findViewById(i.menu_delete);
        View.OnClickListener onClickListener = this.f16808a;
        if (onClickListener != null) {
            viewFindViewById.setOnClickListener(onClickListener);
        }
    }
}
