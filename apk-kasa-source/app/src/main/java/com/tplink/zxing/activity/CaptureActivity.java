package com.tplink.zxing.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.zxing.activity.CaptureFragment;
import pe0.d;
import pe0.e;

/* JADX INFO: loaded from: classes4.dex */
public class CaptureActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    qe0.a f72019a = new b();

    class a implements CaptureFragment.b {
        a() {
        }

        @Override // com.tplink.zxing.activity.CaptureFragment.b
        public void a(Exception exc) {
            if (exc == null) {
                return;
            }
            Log.e("TAG", "callBack: ", exc);
        }
    }

    class b implements qe0.a {
        b() {
        }

        @Override // qe0.a
        public void a(Bitmap bitmap, String str) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt("result_type", 1);
            bundle.putString("result_string", str);
            intent.putExtras(bundle);
            CaptureActivity.this.setResult(-1, intent);
            CaptureActivity.this.finish();
        }

        @Override // qe0.a
        public void b() {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt("result_type", 2);
            bundle.putString("result_string", "");
            intent.putExtras(bundle);
            CaptureActivity.this.setResult(-1, intent);
            CaptureActivity.this.finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(e.camera);
        CaptureFragment captureFragment = new CaptureFragment();
        captureFragment.Vc(this.f72019a);
        getSupportFragmentManager().beginTransaction().replace(d.fl_zxing_container, captureFragment).commit();
        captureFragment.Wc(new a());
    }
}
