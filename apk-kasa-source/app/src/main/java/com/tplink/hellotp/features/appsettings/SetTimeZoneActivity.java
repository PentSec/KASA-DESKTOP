package com.tplink.hellotp.features.appsettings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tplink.hellotp.activity.TPActivity;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SetTimeZoneActivity extends TPActivity {
    private void initView() throws IllegalAccessException, InstantiationException {
        jh(SetTimeZoneFragment.class);
    }

    public static void oh(Context context) {
        context.startActivity(new Intent(context, (Class<?>) SetTimeZoneActivity.class));
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws IllegalAccessException, InstantiationException {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        initView();
    }
}
