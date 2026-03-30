package com.tplink.libtpgoogleassistant.ui.authflip;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import o60.b;

/* JADX INFO: loaded from: classes6.dex */
public class AppFlipAuthTestActivity extends AppCompatActivity {

    class a implements r60.a {
        a() {
        }

        @Override // r60.a
        public void a(String str) {
            if (TextUtils.isEmpty(str)) {
                Intent intent = new Intent();
                intent.putExtra("ERROR_TYPE", 1);
                intent.putExtra("ERROR_CODE", 1);
                intent.putExtra("ERROR_DESCRIPTION", "Invalid Request");
                AppFlipAuthTestActivity.this.setResult(-2, intent);
            } else {
                Intent intent2 = new Intent();
                intent2.putExtra("AUTHORIZATION_CODE", str);
                AppFlipAuthTestActivity.this.setResult(-1, intent2);
            }
            AppFlipAuthTestActivity.this.finish();
        }
    }

    private void fh(r60.a aVar) {
        aVar.a("authCodeXXXXXX");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(View view) {
        fh(new a());
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(b.activity_app_flip_auth_test);
        if (u60.a.c(getApplicationContext(), getCallingActivity(), getIntent())) {
            findViewById(o60.a.btn).setOnClickListener(new View.OnClickListener() { // from class: t60.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89965a.gh(view);
                }
            });
        } else {
            finish();
        }
    }
}
