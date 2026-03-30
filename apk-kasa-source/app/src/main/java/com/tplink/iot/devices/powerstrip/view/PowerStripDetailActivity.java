package com.tplink.iot.devices.powerstrip.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.adapter.iotplug.PowerStripDetailAdapter;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBinding;
import com.tplink.iot.databinding.LayoutPowerStripDetailBottomExtBinding;
import com.tplink.iot.databinding.LayoutPowerStripDetailContentExtBinding;
import com.tplink.iot.devicecommon.view.IoTDetailBaseActivity;
import com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlActivity;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripDetailViewModel;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.view.feature.AwayModeActivity;
import com.tplink.iot.view.feature.ScheduleListActivity;
import com.tplink.iot.view.feature.TimerActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBgAnimView;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.text.t;
import lr.DetailBgOnStatus;

/* JADX INFO: compiled from: PowerStripDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 B2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001CB\u0007¢\u0006\u0004\b@\u0010AJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u00072\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0014J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016J\u0010\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001fH\u0016J\u0012\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010%\u001a\u00020\u0007H\u0014R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010'R\u0016\u00104\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00103R\u0016\u00107\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0011\u0010;\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0011\u0010?\u001a\u00020<8F¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006D"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/PowerStripDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Lcom/tplink/iot/databinding/LayoutPowerStripDetailContentExtBinding;", "Lcom/tplink/iot/databinding/LayoutPowerStripDetailBottomExtBinding;", "Lcom/tplink/iot/devices/powerstrip/viewmodel/PowerStripDetailViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "ni", "", "isBulb", "pi", "isBulbOn", "oi", "", "powerStripDevices", "wi", "initData", "initView", "Jh", "subscribeToViewModel", "", "nh", "lh", "", "ph", "qh", "device", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "oh", "Landroid/view/View;", "v", "onClick", "onResume", "p", "I", "currentPosition", "Lcom/tplink/iot/adapter/iotplug/PowerStripDetailAdapter;", "q", "Lcom/tplink/iot/adapter/iotplug/PowerStripDetailAdapter;", "adapter", "", "r", "Ljava/util/List;", "childDeviceList", "s", "startPosition", "Z", "firstPageSelected", "w", "Ljava/lang/String;", "currentChildDeviceIdMD5", "Lcom/tplink/libbaseui/base/widget/businessview/ThingNextEventView;", "qi", "()Lcom/tplink/libbaseui/base/widget/businessview/ThingNextEventView;", "bottomThingNextEventView", "Lcom/tplink/libbaseui/base/widget/colorbulb/light/LightBgAnimView;", "ri", "()Lcom/tplink/libbaseui/base/widget/colorbulb/light/LightBgAnimView;", "bulbBgAnimView", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerStripDetailActivity extends IoTDetailBaseActivity<LayoutPowerStripDetailContentExtBinding, LayoutPowerStripDetailBottomExtBinding, PowerStripDetailViewModel> {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private PowerStripDetailAdapter adapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> childDeviceList;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int startPosition;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean firstPageSelected;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String currentChildDeviceIdMD5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f40730x = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerStripDetailActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/PowerStripDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "parentDeviceIdMD5", "", "position", "Lpf0/j;", "a", "EXTRA_POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) PowerStripDetailActivity.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra("ExtraPosition", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public PowerStripDetailActivity() {
        super(PowerStripDetailViewModel.class);
        this.childDeviceList = new ArrayList();
        this.startPosition = z.f23542a;
        this.firstPageSelected = true;
        this.currentChildDeviceIdMD5 = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ LayoutPowerStripDetailBottomExtBinding gi(PowerStripDetailActivity powerStripDetailActivity) {
        return powerStripDetailActivity.wh();
    }

    public static final /* synthetic */ LayoutPowerStripDetailContentExtBinding hi(PowerStripDetailActivity powerStripDetailActivity) {
        return powerStripDetailActivity.xh();
    }

    public static final /* synthetic */ PowerStripDetailViewModel ii(PowerStripDetailActivity powerStripDetailActivity) {
        return powerStripDetailActivity.yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ni(BaseALIoTDevice baseALIoTDevice) {
        if (!baseALIoTDevice.isPlug()) {
            oi(baseALIoTDevice.isDeviceOn());
            uh().f25741r.setVisibility(8);
            uh().f25729a.setVisibility(0);
        } else {
            uh().f25729a.setVisibility(8);
            uh().f25741r.setVisibility(0);
            uh().f25741r.setBackgroundResource(baseALIoTDevice.isDeviceOn() ? R.mipmap.plug_detail_bg_on : R.mipmap.plug_detail_bg_off);
            oi(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oi(boolean z11) {
        if (z11) {
            ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBindingUh = uh();
            activityBaseIotDeviceDetailBindingUh.f25740q.setImageResource(2131233293);
            activityBaseIotDeviceDetailBindingUh.f25743v.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.ic_setting_black));
            activityBaseIotDeviceDetailBindingUh.B.setTextColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
            activityBaseIotDeviceDetailBindingUh.f25747z.setTextColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
            activityBaseIotDeviceDetailBindingUh.f25747z.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_black, null), (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBindingUh2 = uh();
        activityBaseIotDeviceDetailBindingUh2.f25740q.setImageResource(2131234076);
        activityBaseIotDeviceDetailBindingUh2.f25743v.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.ic_setting_white));
        activityBaseIotDeviceDetailBindingUh2.B.setTextColor(ContextCompat.getColor(this, R.color.white));
        activityBaseIotDeviceDetailBindingUh2.f25747z.setTextColor(ContextCompat.getColor(this, R.color.white));
        activityBaseIotDeviceDetailBindingUh2.f25747z.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_gray, null), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pi(boolean z11) {
        so.b.a(this.childDeviceList.get(this.currentPosition), EnumIoTComponent.AUTO_LIGHT_CONTROL);
        LayoutPowerStripDetailBottomExtBinding layoutPowerStripDetailBottomExtBindingWh = wh();
        layoutPowerStripDetailBottomExtBindingWh.f37702b.setImageResource(z11 ? R.mipmap.icon_effects : R.mipmap.plug_ic_away);
        layoutPowerStripDetailBottomExtBindingWh.f37709k.setText(z11 ? R.string.auto_control : R.string.plug_mode_away);
    }

    public static final void si(Context context, String str, int i11) {
        INSTANCE.a(context, str, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ti(PowerStripDetailActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.yh().R0(this$0.currentChildDeviceIdMD5, z11);
            uo.i.G(this$0.currentChildDeviceIdMD5, z11);
            if (z11) {
                return;
            }
            this$0.Nh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ui(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wi(List<? extends BaseALIoTDevice> list) {
        List<? extends BaseALIoTDevice> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            PowerStripDetailAdapter powerStripDetailAdapter = this.adapter;
            if (powerStripDetailAdapter != null) {
                powerStripDetailAdapter.m(r.i());
            }
            xh().f37718a.setDotsNum(0);
            return;
        }
        xh().f37718a.setDotsNum(list.size());
        xh().f37718a.c(this.currentPosition);
        PowerStripDetailAdapter powerStripDetailAdapter2 = this.adapter;
        if (powerStripDetailAdapter2 != null) {
            powerStripDetailAdapter2.m(list);
        }
        if (this.firstPageSelected) {
            this.firstPageSelected = false;
            xh().f37719b.setCurrentItem(this.startPosition - 1, false);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    protected void Jh() {
        vh().f25751d.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.powerstrip.view.e
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                PowerStripDetailActivity.ti(this.f40770a, compoundButton, z11, z12);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.startPosition = intent != null ? intent.getIntExtra("ExtraPosition", z.f23542a) : z.f23542a;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initView() {
        String deviceModel;
        super.initView();
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(getMDeviceIdMD5());
        if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isUserRoleTypeDevice()) {
            yh().b1(this.startPosition);
        }
        this.adapter = new PowerStripDetailAdapter(this);
        xh().f37719b.setAdapter(this.adapter);
        xh().f37719b.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity.initView.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i11) {
                super.onPageScrollStateChanged(i11);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int i11, float f11, int i12) {
                super.onPageScrolled(i11, f11, i12);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (i11 >= 0 && i11 < PowerStripDetailActivity.this.childDeviceList.size()) {
                    PowerStripDetailActivity.hi(PowerStripDetailActivity.this).f37718a.c(i11);
                    PowerStripDetailActivity.this.pi(i11 == PowerStripDetailActivity.this.childDeviceList.size() - 1 && ((BaseALIoTDevice) PowerStripDetailActivity.this.childDeviceList.get(i11)).isBulb());
                    PowerStripDetailActivity powerStripDetailActivity = PowerStripDetailActivity.this;
                    powerStripDetailActivity.ni((BaseALIoTDevice) powerStripDetailActivity.childDeviceList.get(i11));
                    PowerStripDetailActivity.this.currentPosition = i11;
                    PowerStripDetailActivity powerStripDetailActivity2 = PowerStripDetailActivity.this;
                    String deviceIdMD5 = ((BaseALIoTDevice) powerStripDetailActivity2.childDeviceList.get(i11)).getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "childDeviceList[position].deviceIdMD5");
                    powerStripDetailActivity2.currentChildDeviceIdMD5 = deviceIdMD5;
                    PowerStripDetailActivity.ii(PowerStripDetailActivity.this).T0().setValue(PowerStripDetailActivity.this.childDeviceList.get(i11));
                    super.onPageSelected(i11);
                }
            }
        });
        BaseALIoTDevice baseALIoTDeviceW02 = TPIoTClientManager.W0(getMDeviceIdMD5());
        if ((baseALIoTDeviceW02 == null || (deviceModel = baseALIoTDeviceW02.getDeviceModel()) == null || !t.C(deviceModel, "P300", false, 2, null)) ? false : true) {
            wh().f37701a.setVisibility(0);
            wh().f37708i.setVisibility(0);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int lh() {
        return R.layout.layout_power_strip_detail_bottom_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int mh() {
        return findViewById(R.id.ll_rules).getMeasuredHeight() + findViewById(R.id.ll_rules2).getMeasuredHeight();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int nh() {
        return R.layout.layout_power_strip_detail_content_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public Class<? extends AppCompatActivity> oh() {
        return PowerStripSettingsActivity.class;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = false;
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_schedule) || (numValueOf != null && numValueOf.intValue() == R.id.tv_schedule)) {
            ScheduleListActivity.nh(this, this.currentChildDeviceIdMD5, false);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_away) || (numValueOf != null && numValueOf.intValue() == R.id.tv_away)) {
            if (this.childDeviceList.get(this.currentPosition).isBulb() && so.b.a(this.childDeviceList.get(this.currentPosition), EnumIoTComponent.AUTO_LIGHT_CONTROL)) {
                gotoActivityByDeviceIdMD5(AutoLightControlActivity.class, this.currentChildDeviceIdMD5);
                return;
            } else {
                gotoActivityByDeviceIdMD5(AwayModeActivity.class, this.currentChildDeviceIdMD5);
                return;
            }
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_timer) || (numValueOf != null && numValueOf.intValue() == R.id.tv_timer)) {
            z11 = true;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(TimerActivity.class, this.currentChildDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_device_share) {
            ShareDeviceUserListActivity.uh(this, this.currentChildDeviceIdMD5);
            uo.i.T();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            PowerStripSettingsActivity.INSTANCE.a(this, getMDeviceIdMD5(), yh().getStartPosition());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.childDeviceList.isEmpty()) {
            yh().T0().setValue(CollectionsKt___CollectionsKt.O(this.childDeviceList, this.currentPosition));
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String ph() {
        String string = getString(R.string.plug_param);
        kotlin.jvm.internal.j.g(string, "getString(R.string.plug_param)");
        return string;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String qh() {
        String string = getString(R.string.iot_plugs);
        kotlin.jvm.internal.j.g(string, "getString(R.string.iot_plugs)");
        return string;
    }

    public final ThingNextEventView qi() {
        ThingNextEventView thingNextEventView = wh().f37707g;
        kotlin.jvm.internal.j.g(thingNextEventView, "mBottomExtBinding.thingNextEventView");
        return thingNextEventView;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public EnumFeedbackCategory rh(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        return EnumFeedbackCategory.PLUG;
    }

    public final LightBgAnimView ri() {
        LightBgAnimView lightBgAnimView = uh().f25729a;
        kotlin.jvm.internal.j.g(lightBgAnimView, "mBinding.bulbBgAnimView");
        return lightBgAnimView;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<DetailBgOnStatus> mutableLiveDataA1 = yh().a1();
        final yf0.l<DetailBgOnStatus, pf0.j> lVar = new yf0.l<DetailBgOnStatus, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DetailBgOnStatus detailBgOnStatus) {
                invoke2(detailBgOnStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DetailBgOnStatus detailBgOnStatus) {
                if (detailBgOnStatus == null) {
                    return;
                }
                if (PowerStripDetailActivity.ii(PowerStripDetailActivity.this).getIsUserRoleTypeDevice() || detailBgOnStatus.getPosition() == PowerStripDetailActivity.this.currentPosition + 1) {
                    if (!detailBgOnStatus.getOn()) {
                        PowerStripDetailActivity.this.uh().f25741r.setBackgroundResource(R.mipmap.plug_detail_bg_off);
                    } else if (detailBgOnStatus.getIsAnim()) {
                        com.tplink.libbaseui.base.utils.k.a(PowerStripDetailActivity.this.uh().f25741r.getContext(), PowerStripDetailActivity.this.uh().f25741r, R.mipmap.plug_detail_bg_off, R.mipmap.plug_detail_bg_on, 800);
                    } else {
                        PowerStripDetailActivity.this.uh().f25741r.setBackgroundResource(R.mipmap.plug_detail_bg_on);
                    }
                }
            }
        };
        mutableLiveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivity.Qh(lVar, obj);
            }
        });
        MutableLiveData<DetailBgOnStatus> mutableLiveDataZ0 = yh().Z0();
        final yf0.l<DetailBgOnStatus, pf0.j> lVar2 = new yf0.l<DetailBgOnStatus, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DetailBgOnStatus detailBgOnStatus) {
                invoke2(detailBgOnStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DetailBgOnStatus detailBgOnStatus) {
                if (detailBgOnStatus == null) {
                    return;
                }
                if (PowerStripDetailActivity.ii(PowerStripDetailActivity.this).getIsUserRoleTypeDevice() || detailBgOnStatus.getPosition() == PowerStripDetailActivity.this.currentPosition + 1) {
                    PowerStripDetailActivity.this.oi(detailBgOnStatus.getOn());
                }
            }
        };
        mutableLiveDataZ0.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        LiveData<List<BaseALIoTDevice>> liveDataS0 = yh().S0();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar3 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> baseALIoTDevices) {
                List<? extends BaseALIoTDevice> list = baseALIoTDevices;
                if (!(list == null || list.isEmpty())) {
                    PowerStripDetailActivity.this.childDeviceList.clear();
                    if (PowerStripDetailActivity.ii(PowerStripDetailActivity.this).getIsUserRoleTypeDevice()) {
                        Iterator<? extends BaseALIoTDevice> it = baseALIoTDevices.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            BaseALIoTDevice next = it.next();
                            Object localIoTDevice = next.getLocalIoTDevice();
                            if (localIoTDevice instanceof IoTPowerStripDevice) {
                                Integer position = ((IoTPowerStripDevice) localIoTDevice).getPosition();
                                int i11 = PowerStripDetailActivity.this.startPosition;
                                if (position != null && position.intValue() == i11) {
                                    PowerStripDetailActivity.this.childDeviceList.add(next);
                                    break;
                                }
                            }
                        }
                    } else {
                        List list2 = PowerStripDetailActivity.this.childDeviceList;
                        kotlin.jvm.internal.j.g(baseALIoTDevices, "baseALIoTDevices");
                        list2.addAll(list);
                    }
                } else {
                    PowerStripDetailActivity.this.childDeviceList.clear();
                }
                PowerStripDetailActivity powerStripDetailActivity = PowerStripDetailActivity.this;
                powerStripDetailActivity.wi(powerStripDetailActivity.childDeviceList);
            }
        };
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivity.Rh(lVar3, obj);
            }
        });
        ThingUsageView thingUsageView = wh().f37708i;
        kotlin.jvm.internal.j.g(thingUsageView, "mBottomExtBinding.thingUsageView");
        if (thingUsageView.getVisibility() == 0) {
            MutableLiveData<ThingUsage> mutableLiveDataV0 = yh().V0();
            final yf0.l<ThingUsage, pf0.j> lVar4 = new yf0.l<ThingUsage, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity.subscribeToViewModel.4
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(ThingUsage thingUsage) {
                    invoke2(thingUsage);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ThingUsage thingUsage) {
                    PowerStripDetailActivity.gi(PowerStripDetailActivity.this).f37708i.o(thingUsage);
                }
            };
            mutableLiveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.i
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PowerStripDetailActivity.ui(lVar4, obj);
                }
            });
        }
        MutableLiveData<Boolean> mutableLiveDataX0 = yh().X0();
        final yf0.l<Boolean, pf0.j> lVar5 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    PowerStripDetailActivity powerStripDetailActivity = PowerStripDetailActivity.this;
                    boolean zBooleanValue = bool.booleanValue();
                    TextView textView = powerStripDetailActivity.uh().f25747z;
                    kotlin.jvm.internal.j.g(textView, "mBinding.tvLocation");
                    textView.setVisibility(zBooleanValue && !TextUtils.isEmpty(PowerStripDetailActivity.ii(powerStripDetailActivity).Z().getValue()) ? 0 : 8);
                }
            }
        };
        mutableLiveDataX0.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivity.vi(lVar5, obj);
            }
        });
    }
}
