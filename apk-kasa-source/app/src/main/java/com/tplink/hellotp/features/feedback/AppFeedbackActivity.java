package com.tplink.hellotp.features.feedback;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tplink.hellotp.activity.TPActivity;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class AppFeedbackActivity extends TPActivity {
    private void oh() {
        getSupportFragmentManager().beginTransaction().add(i.content, AppFeedbackFragment.Od(), AppFeedbackFragment.f17726r).commit();
    }

    public static void ph(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) AppFeedbackActivity.class));
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
    }
}
