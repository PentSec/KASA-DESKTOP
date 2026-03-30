package com.tplink.iot.musicphonerhythm.activitys;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes4.dex */
public class MusicPhoneRhythmActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f46676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f46677b;

    public static void eh(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) MusicPhoneRhythmActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("USER_DEVICE_IP", str2);
        activity.startActivity(intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_music_rhythm_empty_activity);
        if (getIntent() == null) {
            return;
        }
        this.f46676a = getIntent().getStringExtra("device_id_md5");
        this.f46677b = getIntent().getStringExtra("USER_DEVICE_IP");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        MusicPhoneRhythmFragment musicPhoneRhythmFragment = new MusicPhoneRhythmFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("device_id_md5", this.f46676a);
        bundle2.putString("USER_DEVICE_IP", this.f46677b);
        musicPhoneRhythmFragment.setArguments(bundle2);
        fragmentTransactionBeginTransaction.add(R.id.container_layout, musicPhoneRhythmFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
