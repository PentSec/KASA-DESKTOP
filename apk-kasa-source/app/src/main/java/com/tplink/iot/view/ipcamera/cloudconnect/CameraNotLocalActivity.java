package com.tplink.iot.view.ipcamera.cloudconnect;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.databinding.ActivityPlaybackClipNotLocalBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;

/* JADX INFO: loaded from: classes5.dex */
public class CameraNotLocalActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f51713a;

    private void fh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f51713a = intent.getStringExtra("device_id_md5");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(View view) {
        finish();
    }

    public static void hh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CameraNotLocalActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        fh();
        ((ActivityPlaybackClipNotLocalBinding) DataBindingUtil.setContentView(this, R.layout.activity_playback_clip_not_local)).f28722a.setOnClickListener(new View.OnClickListener() { // from class: wv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f92300a.gh(view);
            }
        });
    }
}
