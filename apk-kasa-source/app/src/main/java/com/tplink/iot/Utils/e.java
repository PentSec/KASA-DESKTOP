package com.tplink.iot.Utils;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.e;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.login.RetrieveAccountByEmailActivity;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;

/* JADX INFO: compiled from: AccountDialogUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: compiled from: AccountDialogUtils.java */
    class a implements TPMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f23181c;

        a(String str, String str2, Activity activity) {
            this.f23179a = str;
            this.f23180b = str2;
            this.f23181c = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c(Activity activity, TPMaterialDialogV2 tPMaterialDialogV2) {
            WssAmazonInstrWebActivity.jh(activity, "https://www.tp-link.com/support/contact-technical-support/");
            if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
                return;
            }
            tPMaterialDialogV2.dismiss();
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
        public void a(final TPMaterialDialogV2 tPMaterialDialogV2, View view) {
            TextView textView = (TextView) view.findViewById(R.id.dialog_message_tv);
            String str = this.f23179a;
            String str2 = this.f23180b;
            int color = ContextCompat.getColor(this.f23181c, R.color.common_iot_purple);
            final Activity activity = this.f23181c;
            w0.g(textView, str, str2, color, new w0.i() { // from class: com.tplink.iot.Utils.d
                @Override // com.tplink.iot.Utils.w0.i
                public final void d() {
                    e.a.c(activity, tPMaterialDialogV2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Activity activity, String str, View view) {
        Intent intent = new Intent(activity, (Class<?>) RetrieveAccountByEmailActivity.class);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ResetAccountMail", str);
        }
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(AlertDialog alertDialog, View view) {
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(AlertDialog alertDialog, View view) {
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public static void g(final Activity activity, int i11, final String str) {
        if (activity == null) {
            return;
        }
        new TPLongMaterialDialogV2.Builder(activity).g(activity.getString(R.string.account_login_error_lock_tips, Integer.valueOf(i11))).l(R.string.forget_password_question_mark, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.Utils.c
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                e.d(activity, str, view);
            }
        }).i(R.string.common_ok, R.color.common_iot_main_blue, null).d(0, 8).setCancelable(false).c(false).create().show();
    }

    public static void h(Activity activity, TPLongMaterialDialogV2.c cVar, TPLongMaterialDialogV2.c cVar2) {
        w10.c.l0();
        new TPLongMaterialDialogV2.Builder(activity).setTitle(R.string.unusual_sign_in_activity_title).setMessage(R.string.unusual_sign_in_activity_desc).l(R.string.turn_on_mfa, R.color.common_iot_purple, cVar).i(R.string.rate_positive_dialog_negative_btn_text, R.color.common_iot_light_black, cVar2).d(0, 8).c(false).setCancelable(false).create().show();
    }

    public static void i(Activity activity, int i11, int i12, int i13) {
        if (activity == null) {
            return;
        }
        new TPMaterialDialogV3.Builder(activity).s(activity.getString(R.string.account_login_error_remaining_count, Integer.valueOf(i11))).i(activity.getString(R.string.account_login_error_remaining_lock_tips, Integer.valueOf(i12), Integer.valueOf(i13))).c(false).setCancelable(false).n(R.string.common_ok, R.color.common_iot_main_blue, null).create().show();
    }

    public static void j(Activity activity, TPLongMaterialDialogV2.c cVar) {
        new TPLongMaterialDialogV2.Builder(activity).q(activity.getString(R.string.home_turn_on_mfa_dialog_title)).l(R.string.common_ok, R.color.common_iot_main_blue, cVar).d(8, 0).setCancelable(false).c(false).create().show();
    }

    public static void k(Activity activity) {
        if (activity == null) {
            return;
        }
        String string = activity.getString(R.string.account_tech_support);
        new TPMaterialDialogV2.Builder(activity).setView(R.layout.layout_dialog_custom_message).x(new a(activity.getString(R.string.account_send_email_reach_limit, string), string, activity)).g(8, 8).c(false).setCancelable(false).o(R.string.common_ok, R.color.common_iot_main_blue, null).create().show();
    }

    public static void l(Activity activity, int i11) {
        if (activity == null) {
            return;
        }
        if (i11 == 0) {
            i11 = 30;
        }
        new TPLongMaterialDialogV2.Builder(activity).g(activity.getString(R.string.too_many_login_attempt, Integer.valueOf(i11))).l(R.string.common_ok, R.color.common_iot_main_blue, null).d(0, 8).setCancelable(false).c(false).create().show();
    }

    public static void m(Activity activity) {
        if (activity == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.TPDialog);
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.dialog_two_step_verification_layout, (ViewGroup) null);
        final AlertDialog alertDialogCreate = builder.setView(viewInflate).setCancelable(false).create();
        viewInflate.findViewById(R.id.img_back).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.e(alertDialogCreate, view);
            }
        });
        viewInflate.findViewById(R.id.btn_got_it).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.f(alertDialogCreate, view);
            }
        });
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.getDecorView().setPadding(0, og0.b.a(activity, 50.0d), 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.horizontalMargin = 0.0f;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.AnimationBottomStyle);
        }
        alertDialogCreate.show();
    }
}
