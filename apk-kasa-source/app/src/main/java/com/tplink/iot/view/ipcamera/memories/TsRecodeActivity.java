package com.tplink.iot.view.ipcamera.memories;

import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.iot.view.ipcamera.memories.TsRecodeActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpvideodownloadhelper.TsToMp4Converter;
import java.io.File;
import java.io.IOException;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class TsRecodeActivity extends BaseActivity {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh() {
        Toast.makeText(this, "File not found!", 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j oh() {
        runOnUiThread(new Runnable() { // from class: xv.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f92908a.nh();
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph() {
        Toast.makeText(this, "Transcode successfully!", 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j qh() {
        runOnUiThread(new Runnable() { // from class: xv.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f92933a.ph();
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j rh(String str, Long l11) {
        Toast.makeText(this, "snapFile " + str + " snapLength " + l11, 1).show();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh() {
        Toast.makeText(this, "Fail!", 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j th(IOException iOException) {
        runOnUiThread(new Runnable() { // from class: xv.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f92932a.sh();
            }
        });
        iOException.printStackTrace();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j uh() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(String str, String str2, View view) throws IOException {
        new TsToMp4Converter().b(new File(str), new File(str2), 10, new yf0.a() { // from class: xv.t
            @Override // yf0.a
            public final Object invoke() {
                return this.f92928a.oh();
            }
        }, new yf0.a() { // from class: xv.u
            @Override // yf0.a
            public final Object invoke() {
                return this.f92929a.qh();
            }
        }, new p() { // from class: xv.v
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo6invoke(Object obj, Object obj2) {
                return this.f92930a.rh((String) obj, (Long) obj2);
            }
        }, new l() { // from class: xv.w
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return this.f92931a.th((IOException) obj);
            }
        }, new yf0.a() { // from class: xv.x
            @Override // yf0.a
            public final Object invoke() {
                return TsRecodeActivity.uh();
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_ts_recode);
        final String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download/segment-mp3.ts";
        final String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download/result.mp4";
        findViewById(R.id.transcoder_start_tv).setOnClickListener(new View.OnClickListener() { // from class: xv.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                this.f92925a.vh(str, str2, view);
            }
        });
    }
}
