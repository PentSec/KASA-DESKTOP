package com.tplink.hellotp.features.device.detail.base.classa;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.y;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.slot.impl.SlotInfo;
import java.util.List;
import me.relex.circleindicator.CircleIndicator;
import sb.b;
import sb.c;
import u7.i;
import u7.j;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasaplug/plugClassADetail")
public class ClassADeviceDetailActivity extends AbstractDetailActivity<b, sb.a> implements b, View.OnClickListener {
    private static final String H = "ClassADeviceDetailActivity";
    private String A;
    private ViewPager.OnPageChangeListener B = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f12748r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f12749s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f12750v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ViewPager f12751w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CircleIndicator f12752x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ClassADevicePagerAdapter f12753y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<DeviceContext> f12754z;

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh(int i11) {
        List<DeviceContext> list;
        if (this.f12748r == null || (list = this.f12754z) == null || i11 >= list.size()) {
            return;
        }
        this.f12748r.setText(this.f12754z.get(i11).getDeviceAlias());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh(int i11) {
        if (this.f12749s != null && td0.b.y(this.f12735k)) {
            String strA = c.a(this, this.f12735k, i11);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            this.f12749s.setText(strA);
        }
    }

    private void Fh() {
        DeviceContext deviceContext = this.f12735k;
        if (deviceContext == null || td0.b.Q(deviceContext)) {
            return;
        }
        String strJ = td0.b.j(this.f12735k);
        if (TextUtils.isEmpty(strJ)) {
            r.g(H, "Neither parent or child device context!");
            return;
        }
        this.A = this.f12735k.getDeviceId();
        DeviceContext deviceContextZ = this.f10589a.c().z(strJ);
        if (deviceContextZ != null) {
            this.f12735k = deviceContextZ;
        } else {
            r.g(H, "Cannot find parent device context!");
            finish();
        }
    }

    private void Gh(DeviceContext deviceContext) {
        if (deviceContext != null && td0.b.Q(deviceContext)) {
            List<DeviceContext> listX = this.f10589a.c().x(deviceContext);
            this.f12754z = listX;
            if (listX.isEmpty()) {
                qb0.a.d(H, "childDevices is empty");
                finish();
            }
        }
    }

    private void Hh() {
        Gh(this.f12735k);
        this.f12753y.b(this.f12754z);
        int currentItem = this.f12751w.getCurrentItem();
        this.f12753y.notifyDataSetChanged();
        if (currentItem != this.f12751w.getCurrentItem()) {
            this.f12751w.setCurrentItem(currentItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih() {
        zd0.c cVarI = zd0.c.i();
        zd0.a.s(this).u0(false);
        cVarI.k(null);
        cVarI.n(null);
        cVarI.p(null);
        cVarI.o(null);
    }

    private void Jh() {
        if (TextUtils.isEmpty(this.A) || this.f12754z == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= this.f12754z.size()) {
                break;
            }
            if (this.A.equalsIgnoreCase(this.f12754z.get(i11).getDeviceId())) {
                this.f12751w.setCurrentItem(i11);
                break;
            }
            i11++;
        }
        this.A = null;
    }

    private void Kh() {
        this.f12752x.setViewPager(this.f12751w);
    }

    private void Lh() {
        ClassADevicePagerAdapter classADevicePagerAdapter = new ClassADevicePagerAdapter(getSupportFragmentManager(), this.f12735k, this.f12754z);
        this.f12753y = classADevicePagerAdapter;
        classADevicePagerAdapter.registerDataSetObserver(this.f12752x.getDataSetObserver());
        this.f12751w.setAdapter(this.f12753y);
        this.f12751w.addOnPageChangeListener(this.B);
    }

    public static void Mh(Activity activity, DeviceContext deviceContext) {
        Intent intent = new Intent(activity, (Class<?>) ClassADeviceDetailActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        activity.startActivity(intent);
    }

    private void X() {
        Hh();
        int currentItem = this.f12751w.getCurrentItem();
        Dh(currentItem);
        Eh(currentItem);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: Ch, reason: merged with bridge method [inline-methods] */
    public sb.a i1() {
        return new com.tplink.hellotp.features.device.detail.base.classa.a(zd0.a.r(), this.f10589a.c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.image_nav_action_icon) {
            DeviceSettingActivity.Ah(this, this.f12735k, q.AppTheme2);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity, com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        Fh();
        setContentView(j.activity_classa_device_details);
        y.e(this, true);
        y.a(this, i.title_bar_view);
        vh();
        ((sb.a) getPresenter()).R4(this.f12735k);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(false);
        super.onDestroy();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        X();
        Jh();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity
    protected void vh() {
        this.f12748r = (TextView) findViewById(i.text_title);
        this.f12749s = (TextView) findViewById(i.text_subtitle_view);
        View viewFindViewById = findViewById(i.image_nav_action_icon);
        this.f12750v = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f12751w = (ViewPager) findViewById(i.view_pager);
        this.f12752x = (CircleIndicator) findViewById(i.page_indicator);
        Lh();
        Kh();
    }

    @Override // sb.b
    public void w5(List<SlotInfo> list) {
        X();
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            ClassADeviceDetailActivity.this.Ih();
            ClassADeviceDetailActivity.this.Dh(i11);
            ClassADeviceDetailActivity.this.Eh(i11);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
