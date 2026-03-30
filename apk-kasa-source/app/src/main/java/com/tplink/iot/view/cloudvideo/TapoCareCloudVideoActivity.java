package com.tplink.iot.view.cloudvideo;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.iot.dailysummary.view.DailySummaryActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: loaded from: classes5.dex */
public class TapoCareCloudVideoActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f49619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Toolbar f49620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckBox f49621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConstraintLayout f49622d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fh(View view) {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.video_summary) {
            return;
        }
        DailySummaryActivity.INSTANCE.a(this, TPIoTClientManager.Y0(this.f49619a).getCameraDevice());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f49619a = getIntent().getStringExtra("device_id_md5");
        setContentView(R.layout.activity_tapo_care_cloud_video);
        this.f49621c = (CheckBox) findViewById(R.id.cloud_video_switch);
        this.f49622d = (ConstraintLayout) findViewById(R.id.video_summary);
        Toolbar toolbar = (Toolbar) findViewById(R.id.mtb);
        this.f49620b = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: yu.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f93480a.fh(view);
            }
        });
        this.f49621c.setOnClickListener(this);
        this.f49622d.setOnClickListener(this);
    }
}
