package com.tplink.hellotp.features.activitycenterold.list.filterpicker;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tplink.hellotp.activity.TPActivity;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import java.util.Arrays;
import java.util.List;
import u7.i;
import u7.j;
import z9.b;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityCenterFilterPickerActivity extends TPActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f11558g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f11559i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.activitycenterold.list.filterpicker.a f11560f = new a();

    class a implements com.tplink.hellotp.features.activitycenterold.list.filterpicker.a {
        a() {
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.a
        public void a(List<z9.a> list) {
            Intent intent = new Intent();
            intent.putExtra(ActivityCenterFilterPickerActivity.f11559i, Utils.A0(list));
            ActivityCenterFilterPickerActivity.this.setResult(-1, intent);
            ActivityCenterFilterPickerActivity.this.finish();
        }
    }

    static {
        String simpleName = ActivityCenterFilterPickerActivity.class.getSimpleName();
        f11558g = pn.a.a();
        f11559i = simpleName + "_EXTRA_SEARCH_CONTEXTS";
    }

    public static Intent ph(Context context) {
        return new Intent(context, (Class<?>) ActivityCenterFilterPickerActivity.class);
    }

    public static Intent qh(Context context, List<z9.a> list) {
        Intent intentPh = ph(context);
        intentPh.putExtra(f11559i, Utils.A0(list));
        return intentPh;
    }

    private void rh() {
        getSupportFragmentManager().beginTransaction().add(i.content, sh(getIntent()) == null ? ActivityCenterFilterPickerFragment.Cd(this.f11560f) : ActivityCenterFilterPickerFragment.Dd(sh(getIntent()), this.f11560f), ActivityCenterFilterPickerFragment.f11562q).commit();
    }

    public static List<z9.a> sh(Intent intent) {
        z9.a[] aVarArr;
        String stringExtra = intent.getStringExtra(f11559i);
        if (TextUtils.a(stringExtra) || (aVarArr = (z9.a[]) Utils.C(stringExtra, b[].class)) == null) {
            return null;
        }
        return Arrays.asList(aVarArr);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        rh();
    }
}
