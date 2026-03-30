package com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuidePagerViewModel;
import com.tplink.hellotp.util.r;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import f00.g;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartModeGuideActivity extends TPActivity implements com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f13776k = "SmartModeGuideActivity";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f13777o = pn.a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<SmartModeGuidePagerViewModel> f13778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13779g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13780i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartModeGuideActivity.this.K2();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartModeGuideActivity.this.K2();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartModeGuideActivity.this.K2();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartModeGuideActivity.this.K2();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartModeGuideActivity.this.K2();
            g.y(EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.getDeviceType());
        }
    }

    private void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(f13776k).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f13776k, r.d(e11));
        }
    }

    private DeviceContext getDeviceContext() {
        if (getIntent() == null) {
            return null;
        }
        return this.f10589a.c().z(getIntent().getStringExtra("KEY_DEVICE_ID"));
    }

    private boolean oh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof pn.d)) {
            return false;
        }
        return ((pn.d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean ph() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    private String qh() {
        DeviceContext deviceContext = getDeviceContext();
        return (deviceContext == null || oc.a.D(deviceContext)) ? "lottie/smartmode/smart_mode_operation_card.svg" : "lottie/smartmode/smart_mode_operation_card_ks200.svg";
    }

    private void rh() {
        ArrayList arrayList = new ArrayList();
        this.f13778f = arrayList;
        arrayList.add(new SmartModeGuidePagerViewModel.a().o(j.fragment_layout_smart_mode_guide_time_picker).q("lottie/smartmode/smart_mode_guide_time_picker.svg").l(p.add_time).k(new d()).j());
        this.f13778f.add(new SmartModeGuidePagerViewModel.a().o(j.fragment_layout_smart_mode_guide_with_animation).q("lottie/smartmode/smart_mode_time_text.svg").m("lottie/smartmode/smart_mode_time_picker_drag_end.json").p("lottie/smartmode/smart_mode_time_picker_drag_arc.json").l(p.button_next).k(new e()).j());
    }

    private void sh() {
        ArrayList arrayList = new ArrayList();
        this.f13778f = arrayList;
        arrayList.add(new SmartModeGuidePagerViewModel.a().n("SmartModeGuideInitPageFragment").j());
        this.f13778f.add(new SmartModeGuidePagerViewModel.a().n(ChooseDeviceLocationFragment.f13747k).j());
        this.f13778f.add(new SmartModeGuidePagerViewModel.a().o(j.fragment_layout_smart_mode_guide_time_picker).q("lottie/smartmode/smart_mode_guide_time_picker.svg").l(p.add_time).k(new a()).j());
        this.f13778f.add(new SmartModeGuidePagerViewModel.a().o(j.fragment_layout_smart_mode_guide_with_animation).q("lottie/smartmode/smart_mode_time_text.svg").m("lottie/smartmode/smart_mode_time_picker_drag_end.json").p("lottie/smartmode/smart_mode_time_picker_drag_arc.json").l(p.button_next).k(new b()).j());
        this.f13778f.add(new SmartModeGuidePagerViewModel.a().o(j.fragment_layout_guide_smart_mode_guide_operation_card).q(qh()).l(p.button_ok).k(new c()).j());
    }

    private Fragment th(String str) {
        if (ChooseDeviceLocationFragment.f13747k.equals(str)) {
            return new ChooseDeviceLocationFragment();
        }
        if ("SmartModeGuideInitPageFragment".equals(str)) {
            return new SmartModeGuideInitPageFragment();
        }
        return null;
    }

    private void uh(int i11) {
        Fragment fragmentTh = !TextUtils.isEmpty(this.f13778f.get(i11).getFragmentClassName()) ? th(this.f13778f.get(i11).getFragmentClassName()) : !TextUtils.isEmpty(this.f13778f.get(i11).getFirstAnimationPath()) ? SmartModeCustomAnimationViewPagerFragment.Sd(this.f13778f.get(i11)) : SmartModeGuideStaticFragment.ud(this.f13778f.get(i11));
        if (!TextUtils.isEmpty(this.f13778f.get(i11).getFragmentClassName())) {
            L2(fragmentTh, this.f13778f.get(i11).getFragmentClassName());
            return;
        }
        L2(fragmentTh, SmartModeGuideStaticFragment.f13800i + i11);
    }

    public static void vh(Activity activity, DeviceContext deviceContext) {
        Intent intent = new Intent(activity, (Class<?>) SmartModeGuideActivity.class);
        if (deviceContext != null) {
            intent.putExtra("KEY_DEVICE_ID", deviceContext.getDeviceId());
        }
        activity.startActivityForResult(intent, f13777o);
    }

    public static void wh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) SmartModeGuideActivity.class);
        intent.putExtra("KEY_FROM_TYPE", str);
        activity.startActivityForResult(intent, f13777o);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.b
    public String D5() {
        return (getDeviceContext() == null || getDeviceContext().getModel() == null || !getDeviceContext().getModel().equalsIgnoreCase(DeviceRegistry.SmartPlug.KS200M)) ? "lottie/smartmode/smart_mode_guide.json" : "lottie/smartmode/ks200m_smart_mode_guide.json";
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.b
    public void K2() {
        int i11 = this.f13779g;
        if (i11 < 0 || i11 >= this.f13778f.size()) {
            Intent intent = new Intent();
            intent.putExtra("KEY_SELECTED_MODE_POS", this.f13780i);
            setResult(-1, intent);
            finish();
            return;
        }
        if (this.f13779g != this.f13778f.size() - 1) {
            int i12 = this.f13779g + 1;
            this.f13779g = i12;
            uh(i12);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("KEY_SELECTED_MODE_POS", this.f13780i);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.b
    public void k8(int i11) {
        this.f13780i = i11;
        int i12 = this.f13779g + 1;
        this.f13779g = i12;
        uh(i12);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f13779g--;
        if (oh()) {
            return;
        }
        if (ph()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        if (getIntent() == null || !"TYPE_FROM_KE100".equals(getIntent().getStringExtra("KEY_FROM_TYPE"))) {
            sh();
            uh(0);
        } else {
            rh();
            uh(0);
            g.z(EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.getDeviceType());
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        zd0.a.r().L0();
    }
}
