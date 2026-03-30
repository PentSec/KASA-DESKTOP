package com.tplink.hellotp.appreset;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class AppResetPromptActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f10610f = "AppResetPromptActivity";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f10611g = AppResetPromptActivity.class.getSimpleName() + "_TAG_DIALOG";

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            y7.a.a(AppResetPromptActivity.this.getApplicationContext());
            dialogInterface.dismiss();
            AppResetPromptActivity.this.finish();
        }
    }

    private void oh() {
        if (getSupportFragmentManager() == null) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String str = f10611g;
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str);
        if (alertStyleDialogFragmentGd == null) {
            String string = getString(p.user_account_deleted_title);
            String string2 = getString(p.user_account_deleted_message);
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(this);
            builderTc.setPositiveButton(p.button_ok_uppercase, new a());
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(this, str);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r.a(f10610f, "onCreate()");
        oh();
    }
}
