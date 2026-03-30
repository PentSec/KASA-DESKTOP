package com.tplink.iot.view.ipcamera.setting;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityPrivacyModeBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.LensMaskViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes5.dex */
public class LensMaskActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LensMaskViewModel f53412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CloudTerraceControlViewModel f53413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ActivityPrivacyModeBinding f53414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f53415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f53416e;

    class a extends SimpleStreamNotificationCallback {
        a() {
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void onReceiveLensMaskInfo(String str, boolean z11) {
            LensMaskActivity.this.f53412a.A().c0().postValue(Boolean.valueOf(z11));
        }
    }

    private void initData() {
        this.f53415d = getIntent().getStringExtra("device_id_md5");
        LensMaskViewModel lensMaskViewModel = (LensMaskViewModel) ViewModelProviders.of(this).get(LensMaskViewModel.class);
        this.f53412a = lensMaskViewModel;
        lensMaskViewModel.Q(this);
        this.f53412a.P(this.f53415d);
        CloudTerraceControlViewModel cloudTerraceControlViewModel = (CloudTerraceControlViewModel) ViewModelProviders.of(this).get(CloudTerraceControlViewModel.class);
        this.f53413b = cloudTerraceControlViewModel;
        cloudTerraceControlViewModel.F0(this);
        this.f53413b.E0(this.f53415d);
    }

    private void initView() {
        ActivityPrivacyModeBinding activityPrivacyModeBinding = (ActivityPrivacyModeBinding) DataBindingUtil.setContentView(this, R.layout.activity_privacy_mode);
        this.f53414c = activityPrivacyModeBinding;
        activityPrivacyModeBinding.setLifecycleOwner(this);
        this.f53414c.e(this.f53412a);
        this.f53414c.d(this.f53415d);
        this.f53414c.f28882c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.setting.u5
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f54749a.sh(compoundButton, z11);
            }
        });
    }

    private void lh() {
        Observer<? super p20.a<String>> observer = new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.t5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54697a.mh((p20.a) obj);
            }
        };
        this.f53413b.B.observe(this, observer);
        this.f53412a.f59119p.observe(this, observer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(p20.a aVar) {
        if (aVar == null || aVar.b()) {
            return;
        }
        String str = (String) aVar.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(com.tplink.libtpmediaother.database.model.c cVar) {
        this.f53416e = vv.d.a(cVar.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(boolean z11, final String str) {
        if (!z11) {
            if (str.equals(vv.d.a(this.f53416e))) {
                qb0.a.d("PreviewLog", "LensMaskActivity setPreImageUrl-- url is null");
                z70.o.F(this.f53415d, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.z5
                    @Override // h80.b
                    public final void a(Object obj) {
                        ((com.tplink.libtpmediaother.database.model.c) obj).y(null);
                    }
                });
                return;
            }
            return;
        }
        qb0.a.d("PreviewLog", "LensMaskActivity setPreImageUrl-- url=" + str);
        z70.o.F(this.f53415d, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.y5
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.c) obj).y(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(boolean z11, Runnable runnable) {
        this.f53412a.y(Boolean.valueOf(z11), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(CompoundButton compoundButton, final boolean z11) {
        if (compoundButton.isPressed()) {
            if (this.f53413b.f0()) {
                this.f53414c.f28882c.setChecked(!z11);
                return;
            }
            final String string = Uri.parse("android.resource://" + com.tplink.libbaseui.base.core.h.b().a() + MqttTopic.TOPIC_LEVEL_SEPARATOR + R.mipmap.preview_privacy_mode_on).toString();
            z70.o.p(this.f53415d, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.v5
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54764a.nh((com.tplink.libtpmediaother.database.model.c) obj);
                }
            });
            final Runnable runnable = new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.w5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54793a.qh(z11, string);
                }
            };
            this.f53413b.S(true, new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.x5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54809a.rh(z11, runnable);
                }
            });
        }
    }

    private void th() {
        setTitle(R.string.setting_privacy_mode);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        th();
        lh();
        LiveMediaAPI.setStreamControlNotificationCallback(this.f53415d, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        LiveMediaAPI.stopDisplay(this.f53415d);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }
}
