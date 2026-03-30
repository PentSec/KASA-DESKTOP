package com.tplink.libwidgetui.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplinkra.common.utils.TextUtils;
import w00.a;
import zc0.b;

/* JADX INFO: loaded from: classes6.dex */
public class WidgetClickActivity extends AppCompatActivity {
    private void eh(Activity activity) {
        boolean z11 = k.a() != 0;
        Bundle extras = getIntent().getExtras();
        int i11 = extras != null ? extras.getInt("WIDGET_LAUNCH_PAGE", -1) : -1;
        if ((i11 == 0) || !z11) {
            fh(activity);
            return;
        }
        switch (i11) {
            case 1:
                a.k(activity, extras);
                break;
            case 2:
                a.c(activity, extras.getString("troubleshooting_device_id_md5", ""));
                break;
            case 3:
                String string = extras.getString("EXTRA_KEY_DEVICE_ID", "");
                if (!TextUtils.a(string)) {
                    b10.a.f(activity, string);
                }
                break;
            case 4:
                String string2 = extras.getString("device_id_md5", "");
                if (!TextUtils.a(string2)) {
                    h10.a.a(this, string2);
                }
                break;
            case 5:
                String string3 = extras.getString("device_id_md5", "");
                if (!TextUtils.a(string3)) {
                    h10.a.c(activity, string3);
                }
                break;
            case 6:
                String string4 = extras.getString("device_id_md5", "");
                if (!TextUtils.a(string4)) {
                    h10.a.b(activity, string4);
                }
                break;
            case 7:
                String string5 = extras.getString("EXTRA_CLIP_DATA");
                String string6 = extras.getString("EXTRA_FILTER");
                if (!TextUtils.a(string5) && !TextUtils.a(string6)) {
                    b10.a.b(activity, string5, string6);
                }
                break;
            case 8:
                b10.a.d(this, extras.getString("EXTRA_KEY_DEVICE_ID"), extras.getString("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_STREAM_URL"), extras.getString("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_ID"), extras.getLong("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_VIDEO_DURATION", 0L));
                break;
            default:
                a.k(activity, extras);
                break;
        }
        finish();
    }

    private void fh(Context context) {
        a.l(context, getIntent().getExtras());
        finish();
        overridePendingTransition(0, 0);
    }

    private void gh() {
        if (getIntent() == null) {
            finish();
        } else {
            eh(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"ResourceAsColor"})
    protected void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(b.common_iot_main_blue);
        setContentView(frameLayout);
        gh();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
