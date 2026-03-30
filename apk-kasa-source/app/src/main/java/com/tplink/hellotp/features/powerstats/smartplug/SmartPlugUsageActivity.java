package com.tplink.hellotp.features.powerstats.smartplug;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.activity.TPActivity;
import me.relex.circleindicator.CircleIndicator;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugUsageActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewPager f20230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CircleIndicator f20231g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private UsageInfoPagerAdapter f20232i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f20233k;

    private void oh() {
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_KEY_DEVICE_ID")) {
            return;
        }
        this.f20233k = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
    }

    private void ph() {
        if (this.f20233k == null) {
            return;
        }
        this.f20230f = (ViewPager) findViewById(i.view_pager);
        this.f20231g = (CircleIndicator) findViewById(i.page_indicator);
        UsageInfoPagerAdapter usageInfoPagerAdapter = new UsageInfoPagerAdapter(getSupportFragmentManager(), this.f20233k);
        this.f20232i = usageInfoPagerAdapter;
        usageInfoPagerAdapter.registerDataSetObserver(this.f20231g.getDataSetObserver());
        this.f20230f.setAdapter(this.f20232i);
        this.f20231g.setViewPager(this.f20230f);
    }

    public static void qh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) SmartPlugUsageActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", str);
        activity.startActivity(intent);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_smart_plug_usage);
        oh();
        ph();
    }
}
