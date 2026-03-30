package com.tplink.iot.model.home;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.model.home.DeviceInfoHolder;
import com.tplink.iot.widget.GroupIconDrawable;
import com.tplink.iot.widget.HomeBatteryView;
import com.tplink.iot.widget.RippleCardView;
import com.tplink.iot.widget.home.GroupSwitchView;
import com.tplink.iot.widget.home.HomeItemInfoView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameraapi.firmware.DoorbellRingRepository;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameraapi.repo.LensMaskRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraBasicInfo;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtapocameranetwork.model.RingNotificationStatus;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.hub.IoTHubDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import uo.j;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceInfoHolder extends RecyclerView.ViewHolder implements lp.b {
    private ImageView A;
    private CountdownRingView B;
    private PAGView H;
    private View I;
    private HomeBatteryView L;
    private GroupSwitchView M;
    private ImageView P;
    private ImageView Q;
    private ImageView W;
    private View X;
    private ImageView Y;
    private TextView Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f46543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animation f46544b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f46545b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f46546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f46547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f46548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f46549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f46550g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f46551i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private String f46552i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f46553k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f46554o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f46555p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f46556p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HomeItemInfoView f46557q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RelativeLayout f46558r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TPCheckboxCompat f46559s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RippleCardView f46560v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CardView f46561w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f46562x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f46563y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f46564z;

    class a implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALKasaDevice f46565a;

        a(ALKasaDevice aLKasaDevice) {
            this.f46565a = aLKasaDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            DeviceContextImpl deviceContext = this.f46565a.getDeviceContext();
            if (deviceContext != null) {
                deviceContext.setOnboardingStatus(OnboardingStatus.CONFIGURED);
            }
        }
    }

    class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nt.g f46567a;

        b(nt.g gVar) {
            this.f46567a = gVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return DeviceInfoHolder.this.Q(this.f46567a);
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nt.g f46569a;

        c(nt.g gVar) {
            this.f46569a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!DeviceInfoHolder.this.H()) {
                nt.g gVar = this.f46569a;
                if (gVar instanceof LocalDeviceBean) {
                    ((LocalDeviceBean) gVar).z(false);
                }
                DeviceInfoHolder.this.N(this.f46569a);
                return;
            }
            boolean z11 = !DeviceInfoHolder.this.f46559s.isChecked();
            DeviceInfoHolder.this.f46559s.setChecked(z11);
            if (z11) {
                DeviceInfoHolder.this.T(this.f46569a);
            } else {
                DeviceInfoHolder.this.S(this.f46569a);
            }
            DeviceInfoHolder.this.P();
        }
    }

    class d implements TPCheckboxCompat.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nt.g f46571a;

        d(nt.g gVar) {
            this.f46571a = gVar;
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                if (z11) {
                    DeviceInfoHolder.this.T(this.f46571a);
                } else {
                    DeviceInfoHolder.this.S(this.f46571a);
                }
            }
            DeviceInfoHolder.this.P();
        }
    }

    class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nt.g f46573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f46574b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DeviceInfoHolder.this.f46562x.setEnabled(true);
            }
        }

        e(nt.g gVar, int i11) {
            this.f46573a = gVar;
            this.f46574b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceInfoHolder.this.f46562x.setEnabled(false);
            nt.g gVar = this.f46573a;
            if (gVar instanceof LocalDeviceBean) {
                ((LocalDeviceBean) gVar).z(false);
            }
            DeviceInfoHolder.this.f46562x.setSelected(!DeviceInfoHolder.this.f46562x.isSelected());
            DeviceInfoHolder.this.f46560v.e(DeviceInfoHolder.this.f46562x.isSelected());
            h0.a(DeviceInfoHolder.this.f46543a, 100L);
            DeviceInfoHolder deviceInfoHolder = DeviceInfoHolder.this;
            deviceInfoHolder.R(this.f46574b, this.f46573a, deviceInfoHolder.f46562x.isSelected());
            DeviceInfoHolder.this.f46562x.postDelayed(new a(), 500L);
        }
    }

    class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f46577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nt.g f46578b;

        f(int i11, nt.g gVar) {
            this.f46577a = i11;
            this.f46578b = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h0.a(DeviceInfoHolder.this.f46543a, 100L);
            DeviceInfoHolder.this.R(this.f46577a, this.f46578b, true);
        }
    }

    class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f46580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nt.g f46581b;

        g(int i11, nt.g gVar) {
            this.f46580a = i11;
            this.f46581b = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h0.a(DeviceInfoHolder.this.f46543a, 100L);
            DeviceInfoHolder.this.R(this.f46580a, this.f46581b, false);
        }
    }

    class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nt.g f46583a;

        h(nt.g gVar) {
            this.f46583a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            tw.i.n(this.f46583a.e(), NotificationEvent.RING_EVENT_ANSWER);
        }
    }

    public DeviceInfoHolder(Context context, View view, Animation animation, boolean z11, boolean z12) {
        super(view);
        this.f46552i1 = null;
        this.f46543a = context;
        this.f46563y = view;
        this.f46544b = animation;
        this.f46556p0 = z11;
        this.f46545b1 = z12;
        this.f46547d = (TextView) view.findViewById(R.id.tv_device_name);
        this.f46548e = (TextView) view.findViewById(R.id.tv_home_location);
        this.f46549f = (ImageView) view.findViewById(R.id.iv_home_plug_icon);
        this.f46555p = (TextView) view.findViewById(R.id.iv_home_status);
        this.f46558r = (RelativeLayout) view.findViewById(R.id.rl_device_state);
        this.f46557q = (HomeItemInfoView) view.findViewById(R.id.home_item_info_view);
        this.f46559s = (TPCheckboxCompat) view.findViewById(R.id.cb_home_item);
        this.f46560v = (RippleCardView) view.findViewById(R.id.cv_home_item_card);
        this.f46561w = (CardView) view.findViewById(R.id.group_bg);
        this.f46562x = (ImageView) view.findViewById(R.id.home_item_switch_img);
        this.f46551i = (TextView) view.findViewById(R.id.iv_new_device);
        this.f46553k = (ImageView) view.findViewById(R.id.iv_remove);
        this.f46554o = (ImageView) view.findViewById(R.id.iv_warning);
        this.f46550g = (ImageView) view.findViewById(R.id.iv_device_loading);
        this.f46564z = (ImageView) view.findViewById(R.id.iv_device_show_icon);
        this.B = (CountdownRingView) view.findViewById(R.id.countdown_ring_view);
        this.H = (PAGView) view.findViewById(R.id.switch_pag_view);
        this.I = view.findViewById(R.id.bg_low_battery);
        this.A = (ImageView) view.findViewById(R.id.iv_low_battery_icon);
        this.L = (HomeBatteryView) view.findViewById(R.id.home_battery_view);
        this.Q = (ImageView) view.findViewById(R.id.iv_moved);
        this.W = (ImageView) view.findViewById(R.id.iv_flood_light);
        this.X = view.findViewById(R.id.bg_device_moved_alarm);
        this.Y = (ImageView) view.findViewById(R.id.iv_home_item_ring_call);
        this.Z = (TextView) view.findViewById(R.id.tv_connect_talk);
        this.M = (GroupSwitchView) view.findViewById(R.id.group_switch_view);
        this.P = (ImageView) view.findViewById(R.id.iv_part_offline);
        if (n0.c()) {
            this.f46562x.setImageResource(R.drawable.device_on_check_jp_selector);
        } else {
            this.f46562x.setImageResource(R.drawable.device_on_check_selector);
        }
    }

    @Nullable
    private TriggerLog A(@NonNull BaseALIoTDevice baseALIoTDevice) {
        ThingBaseRepository thingBaseRepositoryI = c30.b.i(baseALIoTDevice.getDeviceIdMD5());
        if (thingBaseRepositoryI instanceof AbstractSubThingRepository) {
            return ((AbstractSubThingRepository) thingBaseRepositoryI).F1().getValue();
        }
        return null;
    }

    private void A0(@NonNull BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice.isTapoPowerStrip()) {
            if (!z.a(baseALIoTDevice, EnumOverheatStatus.OVERHEATED)) {
                if (z.a(baseALIoTDevice, EnumOverheatStatus.COOL_DOWN)) {
                    this.f46557q.setTwoLineInfo(-1, null, -1, -1, this.f46543a.getString(R.string.card_tip_cool_down));
                    this.f46557q.getLine2TextView().setTextColor(baseALIoTDevice.isDeviceOn() ? this.f46543a.getResources().getColor(R.color.white) : this.f46543a.getResources().getColor(R.color.common_gray_black_color_transparent_70));
                    this.f46558r.setVisibility(0);
                    return;
                }
                return;
            }
            this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
            this.f46561w.setCardBackgroundColor(z());
            this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
            this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
            this.f46557q.setTwoLineInfo(2131236119, null, -1, -1, this.f46543a.getString(R.string.card_tip_overheated));
            this.f46557q.getLine2TextView().setTextColor(baseALIoTDevice.isDeviceOn() ? this.f46543a.getResources().getColor(R.color.white) : this.f46543a.getResources().getColor(R.color.common_gray_black_color_transparent_70));
            this.f46558r.setVisibility(H() ? 0 : 8);
            return;
        }
        if (baseALIoTDevice.isTapoDimmerPlug()) {
            String overheatStatus = ((IoTPlugDevice) baseALIoTDevice.getLocalIoTDevice()).getOverheatStatus();
            overheatStatus.hashCode();
            if (!overheatStatus.equals(EnumOverheatStatus.STR_OVERHEATED)) {
                if (overheatStatus.equals(EnumOverheatStatus.STR_COOL_DOWN)) {
                    this.f46557q.setTwoLineInfo(-1, null, -1, -1, this.f46543a.getString(R.string.card_tip_cool_down));
                    this.f46557q.getLine2TextView().setTextColor(baseALIoTDevice.isDeviceOn() ? this.f46543a.getResources().getColor(R.color.white) : this.f46543a.getResources().getColor(R.color.common_gray_black_color_transparent_70));
                    this.f46558r.setVisibility(0);
                    return;
                }
                return;
            }
            this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
            this.f46561w.setCardBackgroundColor(z());
            this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
            this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
            this.f46557q.setTwoLineInfo(2131236119, null, -1, -1, this.f46543a.getString(R.string.card_tip_overheated));
            this.f46557q.getLine2TextView().setTextColor(baseALIoTDevice.isDeviceOn() ? this.f46543a.getResources().getColor(R.color.white) : this.f46543a.getResources().getColor(R.color.common_gray_black_color_transparent_70));
            this.f46558r.setVisibility(H() ? 0 : 8);
        }
    }

    private boolean B(@NonNull BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice.isTapoSwitch()) {
            return ((SwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), SwitchRepository.class)).L3();
        }
        if (baseALIoTDevice.isTapoSensor()) {
            return ((SensorRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), SensorRepository.class)).c5();
        }
        return false;
    }

    private void B0(BaseALIoTDevice baseALIoTDevice) {
        TriggerLog triggerLogA;
        if (C()) {
            return;
        }
        boolean z11 = true;
        boolean z12 = (baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.TRIGGER_LOG);
        if (!baseALIoTDevice.isTapoSwitch() && !a0.A(baseALIoTDevice) && !rr.a.e(baseALIoTDevice)) {
            z11 = false;
        }
        if (!z12 || z11 || (triggerLogA = A(baseALIoTDevice)) == null || triggerLogA.getTimestamp() <= 0) {
            return;
        }
        this.f46557q.setTwoLineInfo(-1, a0.e(this.f46543a, triggerLogA), -1, -1, a0.f(this.f46543a, baseALIoTDevice, triggerLogA));
        this.f46558r.setVisibility(H() ? 0 : 8);
    }

    private boolean C() {
        return I(this.f46557q.getCenterLineTextView());
    }

    private boolean D() {
        return I(this.f46557q.getLine1TextView()) || I(this.f46557q.getLine2TextView()) || I(this.f46557q.getCenterLineTextView());
    }

    private void E() {
        this.B.setVisibility(4);
        this.B.p();
        this.B.setRemainPercent(0.0f);
    }

    private void F() {
        this.f46562x.setVisibility(4);
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H() {
        i iVar = this.f46546c;
        if (iVar != null) {
            return iVar.Y();
        }
        return false;
    }

    private boolean I(@Nullable TextView textView) {
        return (textView == null || textView.getVisibility() != 0 || TextUtils.isEmpty(textView.getText())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J(i iVar, nt.g gVar, View view) {
        if (iVar != null) {
            iVar.s1(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(long j11, AutoOffConfig autoOffConfig) throws Exception {
        this.B.n(j11, ((long) autoOffConfig.getDelayMin()) * 60000);
        this.B.setVisibility(H() ? 4 : 0);
    }

    private void L() {
        if (this.H.getComposition() == null || !"ringing_on.pag".equals(this.f46552i1)) {
            this.f46552i1 = "ringing_on.pag";
            this.H.setComposition(PAGFile.Load(this.f46543a.getAssets(), "ringing_on.pag"));
        }
    }

    private void M(BaseALIoTDevice baseALIoTDevice) {
        EnumIoTDeviceState lastDeviceStatus = baseALIoTDevice.getLastDeviceStatus();
        EnumIoTDeviceState deviceState = baseALIoTDevice.getDeviceState();
        long loadingStartTimestamp = baseALIoTDevice.getLoadingStartTimestamp();
        boolean zIsOnline = baseALIoTDevice.isOnline();
        EnumIoTDeviceState enumIoTDeviceState = EnumIoTDeviceState.LOADING;
        if (deviceState != enumIoTDeviceState) {
            if (lastDeviceStatus == enumIoTDeviceState && loadingStartTimestamp > 0) {
                xc0.c.u(baseALIoTDevice.getDeviceModel());
                j.a(baseALIoTDevice.getDeviceIdMD5(), System.currentTimeMillis() - loadingStartTimestamp, zIsOnline);
                baseALIoTDevice.setLoadingStartTimestamp(0L);
            }
            if (deviceState == lastDeviceStatus || lastDeviceStatus == enumIoTDeviceState) {
                return;
            }
            j.b(baseALIoTDevice.getDeviceIdMD5(), zIsOnline);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(nt.g gVar) {
        i iVar = this.f46546c;
        if (iVar != null) {
            iVar.L0(gVar);
        }
    }

    private void O(nt.g gVar) {
        i iVar = this.f46546c;
        if (iVar != null) {
            iVar.N(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        i iVar = this.f46546c;
        if (iVar != null) {
            iVar.X();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q(nt.g gVar) {
        if (H()) {
            return true;
        }
        T(gVar);
        O(gVar);
        k0(true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(int i11, nt.g gVar, boolean z11) {
        i iVar = this.f46546c;
        if (iVar != null) {
            iVar.n1(i11, gVar, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(nt.g gVar) {
        i iVar = this.f46546c;
        if (iVar != null) {
            iVar.o1(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(nt.g gVar) {
        i iVar = this.f46546c;
        if (iVar != null) {
            iVar.t1(gVar);
        }
    }

    private void U() {
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(this.f46543a.getResources().getDrawable(R.drawable.selector_home_long_click_off), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
        this.Q.setVisibility(0);
        this.f46557q.setCenterLineInfo(-1, this.f46543a.getString(R.string.doorbell_moved), -1);
        this.X.setVisibility(0);
        F();
    }

    private void V(@NonNull BaseALIoTDevice baseALIoTDevice) {
        this.B.setVisibility(4);
        if ((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.AUTO_OFF)) {
            LocalIoTBaseDevice localIoTDevice = ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice();
            if (localIoTDevice instanceof IoTPlugDevice) {
                IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) localIoTDevice;
                if (com.tplink.iot.devicefeature.autooff.f.e(ioTPlugDevice)) {
                    final long jB = com.tplink.iot.devicefeature.autooff.f.b(ioTPlugDevice);
                    PlugRepository plugRepository = (PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), PlugRepository.class);
                    Integer numS2 = plugRepository.s2();
                    if (numS2 == null) {
                        plugRepository.r2().o0(bf0.a.a()).G(new df0.g() { // from class: nt.c
                            @Override // df0.g
                            public final void accept(Object obj) throws Exception {
                                this.f83618a.K(jB, (AutoOffConfig) obj);
                            }
                        }).L0();
                    } else {
                        this.B.n(jB, ((long) numS2.intValue()) * 60000);
                        this.B.setVisibility(H() ? 4 : 0);
                    }
                }
            }
        }
    }

    private void W() {
        Z();
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46550g.clearAnimation();
        this.f46550g.setVisibility(4);
        this.f46560v.setCardElevation(0.0f);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.color_F9F9F9));
        this.f46561w.setCardBackgroundColor(z());
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_offline));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_offline));
        this.f46555p.setVisibility(H() ? 8 : 0);
        F();
        this.f46555p.setText(this.f46543a.getResources().getString(R.string.act_locked));
    }

    private void X(String str) {
        if (((DoorbellRingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, DoorbellRingRepository.class)).a0() == RingNotificationStatus.DOORBELL_RINGING) {
            this.Y.setVisibility(0);
        } else {
            this.Y.setVisibility(8);
        }
    }

    private void Y() {
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
        this.Q.setVisibility(8);
        this.X.setVisibility(8);
        this.W.setVisibility(8);
        F();
    }

    private void Z() {
        this.f46554o.setVisibility(8);
        this.H.setVisibility(8);
        this.H.stop();
        l0(false);
        this.L.setVisibility(8);
        this.f46557q.a();
        this.f46554o.setImageResource(2131236119);
        this.Q.setVisibility(8);
        this.X.setVisibility(8);
        this.W.setVisibility(8);
        this.Y.setVisibility(8);
    }

    private void a0() {
        Z();
        F();
        this.M.setVisibility(8);
        this.f46555p.setVisibility(8);
        this.f46560v.setCardElevation(com.tplink.iot.Utils.j.a(this.f46543a, 2.0f));
        if (H()) {
            this.f46550g.setVisibility(4);
            this.f46550g.clearAnimation();
        } else {
            this.f46550g.setVisibility(0);
            if (this.f46550g.getAnimation() == null) {
                this.f46550g.startAnimation(this.f46544b);
            }
        }
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46561w.setCardBackgroundColor(z());
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
    }

    private void b0() {
        Z();
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46550g.clearAnimation();
        this.f46550g.setVisibility(4);
        this.f46560v.setCardElevation(0.0f);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.color_F9F9F9));
        this.f46561w.setCardBackgroundColor(z());
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_offline));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_offline));
        this.f46555p.setVisibility(H() ? 8 : 0);
        F();
        this.M.setVisibility(8);
    }

    private void c0() {
        Z();
        if (n0.c()) {
            this.f46562x.setImageResource(R.drawable.device_on_check_jp_selector);
        } else {
            this.f46562x.setImageResource(R.drawable.device_on_check_selector);
        }
        this.f46562x.setVisibility(H() ? 4 : 0);
        this.B.setVisibility(H() ? 4 : 0);
        this.M.setVisibility(8);
        this.f46550g.clearAnimation();
        this.f46550g.setVisibility(4);
        this.f46555p.setVisibility(4);
        this.f46560v.setCardElevation(com.tplink.iot.Utils.j.a(this.f46543a, 2.0f));
    }

    private void d0(LocalDeviceBean localDeviceBean) {
        BaseALIoTDevice baseALIoTDeviceG;
        if (localDeviceBean == null || (baseALIoTDeviceG = localDeviceBean.g()) == null) {
            return;
        }
        boolean z11 = localDeviceBean.q() && this.f46556p0 && this.f46545b1;
        this.f46551i.setVisibility(z11 ? 0 : 8);
        this.f46547d.setText(q.h(this.f46543a, baseALIoTDeviceG.getDeviceType(), baseALIoTDeviceG.getDeviceName(), baseALIoTDeviceG.getDeviceModel()));
        q.s(this.f46543a, baseALIoTDeviceG, this.f46549f);
        this.f46548e.setText(q.e(this.f46543a, baseALIoTDeviceG));
        this.f46564z.setImageResource(R.mipmap.home_item_share_device);
        this.f46564z.setVisibility((z11 || !baseALIoTDeviceG.isUserRoleTypeDevice()) ? 8 : 0);
        this.P.setVisibility(8);
        this.f46555p.setText(R.string.home_item_offline);
        this.f46561w.setVisibility(8);
        this.f46557q.a();
        if (H() && this.f46545b1) {
            this.f46553k.setVisibility(0);
            this.f46551i.setVisibility(8);
            this.f46564z.setVisibility(8);
        } else {
            this.f46553k.setVisibility(8);
        }
        j0(baseALIoTDeviceG);
    }

    private void e0() {
        Z();
        this.f46562x.setVisibility(4);
        this.B.setVisibility(H() ? 4 : 0);
        this.M.setVisibility(H() ? 8 : 0);
        this.f46550g.clearAnimation();
        this.f46550g.setVisibility(4);
        this.f46555p.setVisibility(4);
        this.f46560v.setCardElevation(com.tplink.iot.Utils.j.a(this.f46543a, 2.0f));
    }

    private void f0(GroupBean groupBean) {
        this.f46559s.setVisibility(H() ? 0 : 4);
        E();
        if (groupBean.isOnline() || groupBean.isPartOffline()) {
            e0();
            if (groupBean.isDeviceOn()) {
                this.f46557q.setOneLineGroupStatus(groupBean);
            }
            m0();
            return;
        }
        if (groupBean.isOffLine() || groupBean.isEmpty()) {
            b0();
        } else {
            a0();
        }
    }

    private void g0(HomeGroupBean homeGroupBean) {
        GroupBean groupBeanH;
        if (homeGroupBean == null || (groupBeanH = homeGroupBean.h()) == null) {
            return;
        }
        this.f46558r.setVisibility(0);
        this.f46551i.setVisibility(8);
        this.f46547d.setText(t.d(this.f46543a, groupBeanH.getName()));
        this.f46549f.setImageDrawable(new GroupIconDrawable(this.f46543a, groupBeanH));
        this.f46548e.setText(t.b(groupBeanH));
        this.P.setVisibility(groupBeanH.isPartOffline() ? 0 : 8);
        this.f46564z.setVisibility(8);
        this.f46555p.setText(groupBeanH.isEmpty() ? R.string.no_devices : R.string.home_item_offline);
        this.f46561w.setVisibility(0);
        this.f46557q.a();
        f0(groupBeanH);
    }

    private void h0() {
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
        this.f46557q.setTwoLineInfo(-1, null, -1, -1, null);
        if (H()) {
            this.f46562x.setVisibility(4);
        } else {
            this.f46562x.setVisibility(0);
            this.f46562x.setImageResource(R.mipmap.ringing_off);
        }
        this.f46562x.setSelected(false);
        this.H.setVisibility(8);
        this.H.stop();
    }

    private void i0() {
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_on, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.common_iot_main_blue));
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46557q.setTwoLineInfo(-1, null, -1, -1, this.f46543a.getString(R.string.guard_mode_hub_ringing));
        this.f46557q.getLine2TextView().setTextColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46562x.setVisibility(4);
        this.f46562x.setSelected(true);
        L();
        if (H()) {
            this.H.setVisibility(8);
            this.H.stop();
        } else {
            this.H.setRepeatCount(0);
            this.H.setVisibility(0);
            this.H.play();
        }
    }

    @SuppressLint({"DefaultLocale"})
    private void j0(BaseALIoTDevice baseALIoTDevice) {
        boolean zIsCameraHubSirenOn = false;
        this.f46558r.setVisibility(0);
        this.f46559s.setVisibility(H() ? 0 : 4);
        M(baseALIoTDevice);
        if ((baseALIoTDevice instanceof ALCameraDevice) && ((ALCameraDevice) baseALIoTDevice).isCameraLocked()) {
            W();
            return;
        }
        if (!baseALIoTDevice.isOnline()) {
            if (!baseALIoTDevice.isDeviceOffLine()) {
                a0();
                return;
            }
            b0();
            v0(baseALIoTDevice);
            w0(baseALIoTDevice);
            return;
        }
        c0();
        if (baseALIoTDevice.isCamera() || baseALIoTDevice.isKasaHub()) {
            this.f46558r.setVisibility(H() ? 0 : 8);
            if (baseALIoTDevice instanceof ALKasaDevice) {
                Y();
                this.f46557q.setKasaCameraOrHub(baseALIoTDevice);
            } else if (baseALIoTDevice instanceof ALCameraDevice) {
                ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
                CameraBasicInfo cameraBasicInfo = aLCameraDevice.getCameraBasicInfo();
                if (aLCameraDevice.getCameraComponent() != null && aLCameraDevice.getCameraComponent().isSupportRing()) {
                    X(aLCameraDevice.getDeviceIdMD5());
                }
                if (cameraBasicInfo == null || cameraBasicInfo.getAntiTheftStatus() == null || cameraBasicInfo.getAntiTheftStatus().intValue() != 1) {
                    Y();
                } else {
                    U();
                }
                u0(baseALIoTDevice);
                if (org.apache.commons.lang.b.d(((LensMaskRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(baseALIoTDevice.getDeviceIdMD5(), LensMaskRepository.class)).c0().getValue())) {
                    this.f46557q.setTwoLineInfo(2131233691, null, -1, -1, this.f46543a.getString(R.string.setting_privacy_mode));
                }
            } else {
                Y();
            }
            u0(baseALIoTDevice);
            w0(baseALIoTDevice);
        } else if (baseALIoTDevice.isTapoProtocolHub()) {
            E();
            if (baseALIoTDevice.getLocalIoTDevice() instanceof IoTHubDevice) {
                zIsCameraHubSirenOn = ((IoTHubDevice) baseALIoTDevice.getLocalIoTDevice()).isInAlarm();
            } else if (baseALIoTDevice instanceof ALCameraDevice) {
                zIsCameraHubSirenOn = ((ALCameraDevice) baseALIoTDevice).isCameraHubSirenOn();
            }
            if (zIsCameraHubSirenOn) {
                i0();
            } else {
                h0();
            }
        } else if (baseALIoTDevice.isTapoSensor()) {
            p0();
            if (a0.A(baseALIoTDevice)) {
                t0(baseALIoTDevice);
            } else if (rr.a.e(baseALIoTDevice)) {
                this.f46558r.setVisibility(H() ? 0 : 8);
                q0(baseALIoTDevice);
            }
        } else if (baseALIoTDevice.isTapoProtocolEnergy()) {
            p0();
            if (tr.a.q(baseALIoTDevice)) {
                this.f46558r.setVisibility(H() ? 0 : 8);
                r0(baseALIoTDevice);
            }
        } else if (baseALIoTDevice.isRobot()) {
            o0();
        } else {
            if (baseALIoTDevice.isDeviceOn()) {
                if (baseALIoTDevice.isBulb()) {
                    this.f46557q.setOneLineInfoBulb(baseALIoTDevice);
                } else if (baseALIoTDevice.isKasa()) {
                    this.f46557q.setKasaDeviceOpen(baseALIoTDevice);
                } else if (baseALIoTDevice.isTapoPlug() || baseALIoTDevice.isTapoProtocolSwitch()) {
                    this.f46557q.setOneLineInfoPlugOrSwitch(baseALIoTDevice);
                }
                n0();
                V(baseALIoTDevice);
            } else {
                m0();
                z0(baseALIoTDevice);
            }
            A0(baseALIoTDevice);
        }
        x0(baseALIoTDevice);
        B0(baseALIoTDevice);
        y0(baseALIoTDevice);
    }

    private void k0(boolean z11) {
        i iVar = this.f46546c;
        if (iVar != null) {
            iVar.r1(z11);
            this.f46546c.q1(z11, this);
        }
    }

    private void l0(boolean z11) {
        this.A.setVisibility((!z11 || H()) ? 8 : 0);
        this.I.setVisibility(z11 ? 0 : 8);
    }

    private void m0() {
        this.f46553k.setImageResource(R.mipmap.home_remove_grey);
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46561w.setCardBackgroundColor(z());
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
        this.f46562x.setSelected(false);
        E();
    }

    private void n0() {
        this.f46553k.setImageResource(R.mipmap.home_remove_white);
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_on, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.common_iot_main_blue));
        this.f46561w.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.color_19BFF0));
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_on));
        this.f46562x.setSelected(true);
    }

    private void o0() {
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
        F();
    }

    private void p0() {
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
        F();
    }

    private void q0(BaseALIoTDevice baseALIoTDevice) {
        if (C() || baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) {
            return;
        }
        IoTSubDevice ioTSubDevice = (IoTSubDevice) baseALIoTDevice.getLocalIoTDevice();
        String str = rr.a.c(Float.valueOf(ioTSubDevice.getCurrentTemp())) + EnumTemperatureUnit.fromString(ioTSubDevice.getTempUnit()).getUnitText();
        SpannableString spannableString = new SpannableString(str + " | " + (ioTSubDevice.getCurrentHumidity() + "%"));
        spannableString.setSpan(new ForegroundColorSpan(this.f46543a.getResources().getColor(R.color.common_gray_black_color_transparent_20)), str.length(), str.length() + 2, 17);
        if (ioTSubDevice.getCurrentTempException() != 0.0f) {
            spannableString.setSpan(new ForegroundColorSpan(this.f46543a.getResources().getColor(R.color.common_iot_orange)), 0, str.length(), 17);
        }
        if (ioTSubDevice.getCurrentHumidityException() != 0) {
            spannableString.setSpan(new ForegroundColorSpan(this.f46543a.getResources().getColor(R.color.common_iot_orange)), str.length() + 3, spannableString.length(), 17);
        }
        boolean z11 = (ioTSubDevice.getCurrentTempException() == 0.0f && ioTSubDevice.getCurrentHumidityException() == 0) ? false : true;
        boolean zB = B(baseALIoTDevice);
        this.f46557q.setTwoLineInfo(z11 ? R.mipmap.part_offline : -1, spannableString, -1, zB ? 2131234048 : -1, zB ? this.f46543a.getString(R.string.switch_low_battery) : null);
        this.f46557q.getLine2TextView().setVisibility(zB ? 0 : 8);
    }

    @SuppressLint({"SetTextI18n"})
    private void r0(BaseALIoTDevice baseALIoTDevice) {
        if (this.f46557q.d(baseALIoTDevice)) {
            this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_on, null), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.common_iot_main_blue));
            this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.white));
            this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_on));
            return;
        }
        this.f46559s.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(this.f46543a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
    }

    private void s0(BaseALIoTDevice baseALIoTDevice) {
        this.f46560v.setBackgroundResource(R.drawable.shape_hub_home_card_alerting_bg);
        this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.white));
        this.f46557q.setTwoLineInfo(-1, this.f46543a.getString(R.string.water_leak_detected), -1, -1, a0.q(this.f46543a, baseALIoTDevice, ((IoTSubDevice) baseALIoTDevice.getLocalIoTDevice()).getTriggerTimestamp()));
        this.f46557q.setTwoLineInfoTextColor(R.color.white, R.color.white);
        this.f46554o.setImageResource(R.mipmap.warming_white);
        this.f46554o.setVisibility(0);
        this.f46553k.setImageResource(R.mipmap.home_remove_white);
        this.f46558r.setVisibility(H() ? 0 : 8);
    }

    private void t0(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice) {
            if (a0.B(baseALIoTDevice, EnumWaterLeakStatus.WATER_LEAK)) {
                if (C()) {
                    return;
                }
                s0(baseALIoTDevice);
            } else if (a0.B(baseALIoTDevice, EnumWaterLeakStatus.WATER_DRY)) {
                if (!C()) {
                    this.f46557q.setTwoLineInfo(-1, this.f46543a.getString(R.string.water_leak_solved), -1, -1, a0.q(this.f46543a, baseALIoTDevice, ((IoTSubDevice) baseALIoTDevice.getLocalIoTDevice()).getTriggerTimestamp()));
                    this.f46557q.setTwoLineInfoTextColor(R.color.common_iot_dark_black, R.color.common_iot_dark_black);
                }
                this.f46558r.setVisibility(H() ? 0 : 8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void u0(com.tplink.libbasenetwork.base.BaseALIoTDevice r11) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.model.home.DeviceInfoHolder.u0(com.tplink.libbasenetwork.base.BaseALIoTDevice):void");
    }

    private void v0(BaseALIoTDevice baseALIoTDevice) {
        this.L.setVisibility(8);
        if (baseALIoTDevice instanceof ALCameraDevice) {
            ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
            CameraBasicInfo cameraBasicInfo = aLCameraDevice.getCameraBasicInfo();
            if ((aLCameraDevice.getCameraComponent() != null && aLCameraDevice.getCameraComponent().isBatCamera()) && cameraBasicInfo != null && org.apache.commons.lang.b.d(cameraBasicInfo.getBatteryOverheated())) {
                this.L.setVisibility(0);
                this.L.setState(4);
                this.f46551i.setVisibility(8);
            }
        }
    }

    private void w0(BaseALIoTDevice baseALIoTDevice) {
        if ((baseALIoTDevice instanceof ALCameraDevice) && this.f46551i.getVisibility() != 0 && ((ALCameraDevice) baseALIoTDevice).isSupportFloodLight()) {
            this.W.setVisibility(0);
            this.W.setImageResource((baseALIoTDevice.isOnline() && ((FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(baseALIoTDevice.getDeviceIdMD5(), FloodLightSettingRepository.class)).w2()) ? R.mipmap.home_fl_on : R.mipmap.home_fl_off);
        }
    }

    private boolean x(nt.g gVar) {
        i iVar = this.f46546c;
        if (iVar != null) {
            return iVar.p1(gVar);
        }
        return false;
    }

    private void x0(BaseALIoTDevice baseALIoTDevice) {
        FirmwareDownloadState firmwareDownloadStateY;
        if (baseALIoTDevice.isUserRoleTypeDevice()) {
            return;
        }
        if (((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.FIRMWARE)) && (firmwareDownloadStateY = y(baseALIoTDevice)) != null && FirmwareErrorStatusUtils.b(firmwareDownloadStateY)) {
            this.f46554o.setVisibility(H() ? 8 : 0);
            this.f46557q.setCenterLineInfo(-1, this.f46543a.getString(R.string.fw_home_update_failed_please_restart_hint), -1);
            if (baseALIoTDevice.isTapoSensor()) {
                this.f46558r.setVisibility(H() ? 0 : 8);
            }
        }
    }

    @Nullable
    private FirmwareDownloadState y(@NonNull BaseALIoTDevice baseALIoTDevice) {
        ThingBaseRepository thingBaseRepositoryI = c30.b.i(baseALIoTDevice.getDeviceIdMD5());
        if (thingBaseRepositoryI instanceof AbstractSubThingRepository) {
            return ((AbstractSubThingRepository) thingBaseRepositoryI).A1().getValue();
        }
        return null;
    }

    private void y0(@NonNull BaseALIoTDevice baseALIoTDevice) {
        boolean z11 = true;
        if ((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.BATTERY_DETECT)) {
            if (!B(baseALIoTDevice)) {
                l0(false);
                return;
            }
            l0(true);
            this.f46551i.setVisibility(8);
            if (!tr.a.q(baseALIoTDevice) && !rr.a.e(baseALIoTDevice)) {
                z11 = false;
            }
            if (z11 || C()) {
                return;
            }
            if (baseALIoTDevice.isTapoSwitch()) {
                this.f46557q.setTwoLineInfo(-1, null, -1, -1, this.f46543a.getString(R.string.switch_low_battery));
                this.f46557q.getLine2TextView().setTextColor(baseALIoTDevice.isDeviceOn() ? this.f46543a.getResources().getColor(R.color.white) : this.f46543a.getResources().getColor(R.color.common_iot_light_black));
            } else {
                if (!baseALIoTDevice.isTapoSensor() || D()) {
                    return;
                }
                this.f46557q.setTwoLineInfo(-1, null, -1, -1, this.f46543a.getString(R.string.switch_low_battery));
                this.f46557q.getLine2TextView().setTextColor(this.f46543a.getResources().getColor(R.color.common_iot_light_black));
            }
        }
    }

    private int z() {
        return this.f46543a.getResources().getColor(R.color.color_d9d9d9);
    }

    private void z0(@NonNull BaseALIoTDevice baseALIoTDevice) {
        boolean z11 = (baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.POWER_PROTECTION);
        if (baseALIoTDevice.isTapoPlug() && z11) {
            if (!y.a(baseALIoTDevice, EnumPowerProtectionStatus.OVERLOADED)) {
                this.f46557q.a();
                return;
            }
            this.f46560v.setCardBackgroundColor(this.f46543a.getResources().getColor(R.color.white));
            this.f46561w.setCardBackgroundColor(z());
            this.f46547d.setTextColor(this.f46543a.getResources().getColor(R.color.color_333333));
            this.f46548e.setTextColor(this.f46543a.getResources().getColor(R.color.color_home_location_off));
            this.f46557q.setTwoLineInfo(2131236119, null, -1, -1, this.f46543a.getString(R.string.home_card_overload));
            this.f46558r.setVisibility(0);
        }
    }

    public void G(final nt.g gVar, int i11, final i iVar) {
        this.f46546c = iVar;
        this.f46553k.setImageResource(R.mipmap.home_remove_grey);
        if (H()) {
            this.f46553k.setVisibility(0);
        } else {
            this.f46553k.setVisibility(8);
        }
        if (gVar instanceof LocalDeviceBean) {
            LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
            d0(localDeviceBean);
            this.f46562x.setEnabled(true);
            if (localDeviceBean.p()) {
                ALKasaDevice aLKasaDevice = (ALKasaDevice) localDeviceBean.g();
                if (td0.b.w(aLKasaDevice.getDeviceContext()) && !td0.b.A(aLKasaDevice.getDeviceContext())) {
                    ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(aLKasaDevice.getDeviceIdMD5(), KasaProviderRepository.class)).H0().R0(jf0.a.c()).G(new a(aLKasaDevice)).L0();
                }
            }
        } else if (!(gVar instanceof HomeGroupBean)) {
            return;
        } else {
            g0((HomeGroupBean) gVar);
        }
        if (this.f46556p0) {
            this.f46563y.setOnLongClickListener(new b(gVar));
        } else {
            this.f46563y.setOnLongClickListener(null);
        }
        this.f46563y.setOnClickListener(new c(gVar));
        this.f46559s.setOnCheckedChangeListener(new d(gVar));
        this.f46559s.setChecked(x(gVar));
        e eVar = new e(gVar, i11);
        this.f46562x.setOnClickListener(eVar);
        this.H.setOnClickListener(eVar);
        this.M.setOnButtonClickListener(new f(i11, gVar));
        this.M.setOffButtonClickListener(new g(i11, gVar));
        this.f46553k.setOnClickListener(new View.OnClickListener() { // from class: nt.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceInfoHolder.J(iVar, gVar, view);
            }
        });
        this.Y.setOnClickListener(new h(gVar));
    }

    @Override // lp.b
    public void a() {
        this.f46563y.setScaleX(1.1f);
        this.f46563y.setScaleY(1.1f);
    }

    @Override // lp.b
    public void d() {
        this.f46563y.setScaleX(1.0f);
        this.f46563y.setScaleY(1.0f);
    }

    public interface i {
        void L0(nt.g gVar);

        void N(nt.g gVar);

        void X();

        boolean Y();

        void n1(int i11, nt.g gVar, boolean z11);

        void o1(nt.g gVar);

        boolean p1(nt.g gVar);

        void r1(boolean z11);

        void s1(nt.g gVar);

        void t1(nt.g gVar);

        default void q1(boolean z11, @Nullable RecyclerView.ViewHolder viewHolder) {
        }
    }
}
