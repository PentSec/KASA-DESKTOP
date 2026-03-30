package com.tplink.hellotp.fragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class TroubleShootingDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f21523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f21524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f21525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f21526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f21527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f21528f;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f21529a;

        /* JADX INFO: renamed from: com.tplink.hellotp.fragment.TroubleShootingDialog$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0351a implements View.OnClickListener {
            ViewOnClickListenerC0351a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f21529a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_unable_connect);
            if (!TextUtils.isEmpty(TroubleShootingDialog.this.f21525c)) {
                ((TextView) findViewById(i.first_tip_title)).setText(TroubleShootingDialog.this.f21525c);
            }
            if (!TextUtils.isEmpty(TroubleShootingDialog.this.f21526d)) {
                ((TextView) findViewById(i.first_tip_desc)).setText(TroubleShootingDialog.this.f21526d);
            }
            if (!TextUtils.isEmpty(TroubleShootingDialog.this.f21527e)) {
                ((TextView) findViewById(i.second_tip_title)).setText(TroubleShootingDialog.this.f21527e);
            }
            if (!TextUtils.isEmpty(TroubleShootingDialog.this.f21528f)) {
                ((TextView) findViewById(i.second_tip_desc)).setText(TroubleShootingDialog.this.f21528f);
            }
            if (!TextUtils.isEmpty(TroubleShootingDialog.this.f21523a)) {
                ((TextView) findViewById(i.tv_dialog_title)).setText(TroubleShootingDialog.this.f21523a);
            }
            Button button = (Button) findViewById(i.button_try_again);
            if (!TextUtils.isEmpty(TroubleShootingDialog.this.f21524b)) {
                button.setText(TroubleShootingDialog.this.f21524b);
            }
            button.setOnClickListener(new ViewOnClickListenerC0351a());
            findViewById(i.dialog_exit_image_view).setVisibility(4);
            findViewById(i.tv_try_tips).setVisibility(8);
            findViewById(i.button_manually_connect).setVisibility(4);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: Jc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        if (getArguments().containsKey("TroubleShootingDialog.ARGS_SCREEN_TITLE")) {
            this.f21523a = getArguments().getString("TroubleShootingDialog.ARGS_SCREEN_TITLE");
        }
        if (getArguments().containsKey("TroubleShootingDialog.ARGS_BUTTON_TEXT")) {
            this.f21524b = getArguments().getString("TroubleShootingDialog.ARGS_BUTTON_TEXT");
        }
        if (getArguments().containsKey("TroubleShootingDialog.ARGS_TIP_TITLE_1")) {
            this.f21525c = getArguments().getString("TroubleShootingDialog.ARGS_TIP_TITLE_1");
        }
        if (getArguments().containsKey("TroubleShootingDialog.ARGS_TIP_MESSAGE_1")) {
            this.f21526d = getArguments().getString("TroubleShootingDialog.ARGS_TIP_MESSAGE_1");
        }
        if (getArguments().containsKey("TroubleShootingDialog.ARGS_TIP_TITLE_2")) {
            this.f21527e = getArguments().getString("TroubleShootingDialog.ARGS_TIP_TITLE_2");
        }
        if (getArguments().containsKey("TroubleShootingDialog.ARGS_TIP_MESSAGE_2")) {
            this.f21528f = getArguments().getString("TroubleShootingDialog.ARGS_TIP_MESSAGE_2");
        }
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }
}
