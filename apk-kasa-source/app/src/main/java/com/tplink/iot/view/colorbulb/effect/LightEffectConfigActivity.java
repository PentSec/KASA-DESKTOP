package com.tplink.iot.view.colorbulb.effect;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.viewmodel.iotbulb.LightEffectViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.colorbulb.ColorLightEffectView;
import com.tplink.iot.widget.dialog.LightEffectShiftStyleDialog;
import com.tplink.iot.widget.dialog.LightEffectTimeDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.LightEffectRuleBean;
import com.tplink.libtpnetwork.enumerate.RuleLightEffectChangeMode;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes5.dex */
public class LightEffectConfigActivity extends BaseActivity implements View.OnClickListener, LightEffectTimeDialog.a, LightEffectShiftStyleDialog.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ItemSettingLayout f49779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemSettingLayout f49780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSettingLayout f49781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f49782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorLightEffectView f49783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LightEffectShiftStyleDialog f49784f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BrightnessSeekBar f49786i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f49787k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LightEffectViewModel f49788o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f49791r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LightEffectRuleBean f49792s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LightEffectTimeDialog f49785g = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f49789p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RuleLightEffectChangeMode f49790q = RuleLightEffectChangeMode.MODE_DIRECT;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f49793a;

        a(int i11) {
            this.f49793a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            LightEffectConfigActivity.this.f49786i.c(this.f49793a);
        }
    }

    private LightEffectRuleBean ih() {
        LightEffectRuleBean lightEffectRuleBean = new LightEffectRuleBean();
        lightEffectRuleBean.setSceneName(this.f49791r);
        RuleLightEffectChangeMode ruleLightEffectChangeMode = this.f49790q;
        RuleLightEffectChangeMode ruleLightEffectChangeMode2 = RuleLightEffectChangeMode.MODE_DIRECT;
        lightEffectRuleBean.setChangeMode(ruleLightEffectChangeMode == ruleLightEffectChangeMode2 ? ruleLightEffectChangeMode2.getName() : RuleLightEffectChangeMode.MODE_BLN.getName());
        lightEffectRuleBean.setChangeTime(this.f49789p * 1000);
        int progress = this.f49786i.getProgress();
        List<LightStateBean> colorStatusList = this.f49783e.getColorStatusList();
        Iterator<LightStateBean> it = colorStatusList.iterator();
        while (it.hasNext()) {
            it.next().setBrightness(progress);
        }
        lightEffectRuleBean.setStatusList(colorStatusList);
        lightEffectRuleBean.setId(this.f49787k);
        return lightEffectRuleBean;
    }

    private void jh() {
        this.f49788o.f58589a.observe(this, new Observer() { // from class: bv.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f1519a.lh((Boolean) obj);
            }
        });
        this.f49788o.f58590b.observe(this, new Observer() { // from class: bv.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f1520a.mh((Boolean) obj);
            }
        });
        this.f49788o.f58591c.observe(this, new Observer() { // from class: bv.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f1521a.nh((Boolean) obj);
            }
        });
    }

    private void kh() {
        this.f49782d = (ImageView) findViewById(R.id.scene_icon);
        this.f49779a = (ItemSettingLayout) findViewById(R.id.item_name);
        this.f49780b = (ItemSettingLayout) findViewById(R.id.item_shift_style);
        this.f49781c = (ItemSettingLayout) findViewById(R.id.item_speed);
        ColorLightEffectView colorLightEffectView = (ColorLightEffectView) findViewById(R.id.light_effect_view);
        this.f49783e = colorLightEffectView;
        colorLightEffectView.setFragmentManager(getSupportFragmentManager());
        this.f49786i = (BrightnessSeekBar) findViewById(R.id.brightness_seek_bar);
        this.f49779a.setOnClickListener(this);
        this.f49780b.setOnClickListener(this);
        this.f49781c.setOnClickListener(this);
        LightEffectRuleBean lightEffectRuleBean = this.f49792s;
        if (lightEffectRuleBean != null) {
            this.f49791r = lightEffectRuleBean.getSceneName();
            if (this.f49792s.getChangeMode() != null) {
                this.f49790q = RuleLightEffectChangeMode.fromString(this.f49792s.getChangeMode());
            }
            this.f49780b.setItemInfo(getString(this.f49790q == RuleLightEffectChangeMode.MODE_DIRECT ? R.string.scene_shift_type_direct : R.string.scene_shift_type_breath));
            this.f49779a.setItemInfo(this.f49788o.y(this.f49791r, this.f49790q));
            long changeTime = this.f49792s.getChangeTime() / 1000;
            this.f49789p = changeTime;
            this.f49781c.setItemInfo(String.format("%d%s", Long.valueOf(changeTime), getString(R.string.plug_time_unit_sec)));
            List<LightStateBean> statusList = this.f49792s.getStatusList();
            this.f49783e.setLightEffectList(statusList);
            if (statusList == null || statusList.isEmpty()) {
                return;
            }
            this.f49786i.post(new a(statusList.get(0).getBrightness()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(Boolean bool) {
        if (b.d(bool)) {
            f0.w(this);
        } else {
            f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Boolean bool) {
        if (b.d(bool)) {
            f0.A(this, R.string.operation_failed_try_again);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(Boolean bool) {
        if (b.d(bool)) {
            f0.j();
            finish();
        }
    }

    public static void oh(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) LightEffectConfigActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("rule_id", str2);
        activity.startActivity(intent);
    }

    private void ph(int i11) {
        LightEffectShiftStyleDialog lightEffectShiftStyleDialog = this.f49784f;
        if (lightEffectShiftStyleDialog == null || !lightEffectShiftStyleDialog.isVisible()) {
            LightEffectShiftStyleDialog lightEffectShiftStyleDialogJc = LightEffectShiftStyleDialog.Jc(i11);
            this.f49784f = lightEffectShiftStyleDialogJc;
            lightEffectShiftStyleDialogJc.Lc(this);
            this.f49784f.show(getSupportFragmentManager(), (String) null);
        }
    }

    private void qh(long j11) {
        LightEffectTimeDialog lightEffectTimeDialog = this.f49785g;
        if (lightEffectTimeDialog == null || !lightEffectTimeDialog.isVisible()) {
            LightEffectTimeDialog lightEffectTimeDialogJc = LightEffectTimeDialog.Jc(j11);
            this.f49785g = lightEffectTimeDialogJc;
            lightEffectTimeDialogJc.Lc(this);
            this.f49785g.show(getSupportFragmentManager(), (String) null);
        }
    }

    @Override // com.tplink.iot.widget.dialog.LightEffectTimeDialog.a
    public void S6(int i11) {
        this.f49789p = i11;
        this.f49781c.setItemInfo(this.f49789p + getString(R.string.plug_time_unit_sec));
    }

    @Override // com.tplink.iot.widget.dialog.LightEffectShiftStyleDialog.a
    public void nf(int i11) {
        this.f49790q = i11 == 0 ? RuleLightEffectChangeMode.MODE_DIRECT : RuleLightEffectChangeMode.MODE_BLN;
        this.f49780b.setItemInfo(getString(i11 == 0 ? R.string.scene_shift_type_direct : R.string.scene_shift_type_breath));
        this.f49779a.setItemInfo(this.f49788o.y(this.f49791r, this.f49790q));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && intent != null && i11 == 102) {
            String stringExtra = intent.getStringExtra(AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.f49791r = stringExtra;
            this.f49779a.setItemInfo(stringExtra);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.item_name) {
            LightEffectNameEditActivity.eh(this, this.f49791r, 102);
        } else if (id2 == R.id.item_shift_style) {
            ph(this.f49790q == RuleLightEffectChangeMode.MODE_DIRECT ? 0 : 1);
        } else {
            if (id2 != R.id.item_speed) {
                return;
            }
            qh(this.f49789p);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_light_effect_config);
        this.f49788o = (LightEffectViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, getIntent().getStringExtra("device_id_md5"))).get(LightEffectViewModel.class);
        String stringExtra = getIntent().getStringExtra("rule_id");
        this.f49787k = stringExtra;
        this.f49792s = this.f49788o.z(stringExtra);
        setToolbarTitle(R.string.scene_edit);
        kh();
        jh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            this.f49788o.v(ih());
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
