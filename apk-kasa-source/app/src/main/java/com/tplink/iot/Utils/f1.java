package com.tplink.iot.Utils;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.TextView;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: TapoCareDialogUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class f1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Activity activity, String str, Dialog dialog, View view) {
        BillingDialogActivity.fh(activity, str);
        dialog.dismiss();
    }

    public static void e(final Activity activity, final String str) {
        if (activity == null) {
            return;
        }
        final Dialog dialog = new Dialog(activity, R.style.ActionSheetDialogStyleNoAnimation);
        View viewInflate = View.inflate(activity, R.layout.dialog_common_subscribe_tip, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.dialog_btn1);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.dialog_btn2);
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(false);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f1.c(activity, str, dialog, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }
}
