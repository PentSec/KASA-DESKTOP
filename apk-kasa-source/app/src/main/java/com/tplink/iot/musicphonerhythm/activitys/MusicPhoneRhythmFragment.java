package com.tplink.iot.musicphonerhythm.activitys;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.musicphonerhythm.adapter.MusicRhythmCardListViewAdapter;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmCryptoResult;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmGlobalConfigBean;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmLightFlowModeParams;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmModeConfigParams;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmModeResult;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmPowerModeParams;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmSupportModeResult;
import com.tplink.iot.musicphonerhythm.enumerate.Sensitivity;
import com.tplink.iot.musicphonerhythm.enumerate.SpeedGap;
import com.tplink.iot.musicphonerhythm.viewmodel.MusciRhythmViewModel;
import com.tplink.iot.musicphonerhythm.views.MusicRhymeColorSettingDialog;
import com.tplink.iot.musicphonerhythm.views.MusicRhymeFlowingBeamSettingDialog;
import com.tplink.iot.musicphonerhythm.views.MusicRhymeFreqSensitivitySettingDialog;
import com.tplink.iot.musicphonerhythm.views.MusicRhymeLightStrengthSettingDialog;
import com.tplink.iot.musicphonerhythm.views.MusicRhymePowerModeSettingDialog;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;
import vt.b;

/* JADX INFO: loaded from: classes4.dex */
public class MusicPhoneRhythmFragment extends BaseFragment implements EasyPermissions.PermissionCallbacks, vt.d, MusicRhymeColorSettingDialog.b, MusicRhymeLightStrengthSettingDialog.a, MusicRhymePowerModeSettingDialog.c, MusicRhymeFlowingBeamSettingDialog.b, MusicRhymeFreqSensitivitySettingDialog.a {
    private MusicRhythmSupportModeResult Q;
    private NetWorkStateReceiver V1;
    private MusicRhythmModeResult W;
    private MusicRhythmModeConfigParams X;
    private MusicRhythmPowerModeParams Y;
    private MusicRhythmLightFlowModeParams Z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f46681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f46682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private tt.a f46683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MusciRhythmViewModel f46684g;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private o1.a f46687i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f46688k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f46689o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f46690p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private h f46691p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f46693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f46694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f46695s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f46696v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    RecyclerView f46697v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LinearLayout f46698w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Context f46699x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    MusicRhythmCardListViewAdapter f46700x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MusicPhoneRhythmActivity f46701y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private ExecutorService f46702y1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f46680c = MusicPhoneRhythmFragment.class.getName();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f46685i = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f46703z = true;
    private volatile boolean A = false;
    private int B = 0;
    private int H = 2;
    private int I = 2;
    private Sensitivity L = Sensitivity.NORMAL_SENSITIVE;
    private SpeedGap M = SpeedGap.NORMAL_SPEED;
    private MusicRhythmGlobalConfigBean P = vt.b.b();

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f46678b1 = 2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    int f46686i1 = 0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    ArrayList<String> f46692p1 = new ArrayList<>();
    private IoTLightStripDevice M1 = new IoTLightStripDevice();

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private String f46679b2 = null;

    public class NetWorkStateReceiver extends BroadcastReceiver {
        public NetWorkStateReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.wifi.STATE_CHANGE")) {
                NetworkInfo.State state = ((NetworkInfo) intent.getParcelableExtra("networkInfo")).getState();
                qb0.a.c("NetWorkStateReceiver=", state);
                if (state != NetworkInfo.State.CONNECTED) {
                    if (state == NetworkInfo.State.DISCONNECTED) {
                        MusicPhoneRhythmFragment.this.Le(false, false);
                        vt.b.l(MusicPhoneRhythmFragment.this.f46701y);
                        return;
                    }
                    return;
                }
                String strR = j.r();
                qb0.a.d("NetWorkStateReceiver connectingToSsid=", strR);
                if (MusicPhoneRhythmFragment.this.f46679b2 == null) {
                    MusicPhoneRhythmFragment.this.f46679b2 = strR;
                } else {
                    if (MusicPhoneRhythmFragment.this.f46679b2.equals(strR)) {
                        return;
                    }
                    MusicPhoneRhythmFragment.this.Le(false, false);
                    vt.b.l(MusicPhoneRhythmFragment.this.f46701y);
                }
            }
        }
    }

    class a implements Observer<IoTLightStripDevice> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(IoTLightStripDevice ioTLightStripDevice) {
            if (ioTLightStripDevice != null) {
                MusicPhoneRhythmFragment.this.M1 = ioTLightStripDevice;
                EnumIoTComponent enumIoTComponent = EnumIoTComponent.MUSIC_RHYTHM;
                if (ioTLightStripDevice.getComponentVersion(enumIoTComponent) == 1) {
                    return;
                }
                if (ioTLightStripDevice.getComponentVersion(enumIoTComponent) == 2) {
                    if (ioTLightStripDevice.isMusicRhythmEnable() == null || ioTLightStripDevice.isMusicRhythmEnable().booleanValue() || !MusicPhoneRhythmFragment.this.A) {
                        return;
                    }
                    MusicPhoneRhythmFragment.this.Le(false, false);
                    vt.b.k(MusicPhoneRhythmFragment.this.f46701y);
                    return;
                }
                if (ioTLightStripDevice.getComponentVersion(enumIoTComponent) != 3 || ioTLightStripDevice.isMusicRhythmEnable() == null || ioTLightStripDevice.isMusicRhythmEnable().booleanValue() || !MusicPhoneRhythmFragment.this.A) {
                    return;
                }
                MusicPhoneRhythmFragment.this.Le(false, false);
                vt.b.k(MusicPhoneRhythmFragment.this.f46701y);
            }
        }
    }

    class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
            if (recyclerView.getChildCount() > 0) {
                try {
                    int viewAdapterPosition = ((RecyclerView.LayoutParams) recyclerView.getChildAt(0).getLayoutParams()).getViewAdapterPosition();
                    Log.e("=====currentPosition", "===" + viewAdapterPosition);
                    MusicPhoneRhythmFragment musicPhoneRhythmFragment = MusicPhoneRhythmFragment.this;
                    if (musicPhoneRhythmFragment.f46686i1 != viewAdapterPosition) {
                        musicPhoneRhythmFragment.Le(false, false);
                        MusicPhoneRhythmFragment.this.f46696v.setText(MusicPhoneRhythmFragment.this.Sd(viewAdapterPosition));
                        if (MusicPhoneRhythmFragment.this.Od(viewAdapterPosition).equals(vt.b.a().get(0))) {
                            MusicPhoneRhythmFragment.this.f46695s.setVisibility(8);
                        } else if (MusicPhoneRhythmFragment.this.Od(viewAdapterPosition).equals(vt.b.a().get(1))) {
                            MusicPhoneRhythmFragment.this.f46695s.setVisibility(0);
                            MusicPhoneRhythmFragment.this.f46703z = true;
                        } else if (MusicPhoneRhythmFragment.this.Od(viewAdapterPosition).equals(vt.b.a().get(2))) {
                            MusicPhoneRhythmFragment.this.f46695s.setVisibility(0);
                            MusicPhoneRhythmFragment.this.f46703z = false;
                        }
                        MusicPhoneRhythmFragment musicPhoneRhythmFragment2 = MusicPhoneRhythmFragment.this;
                        musicPhoneRhythmFragment2.f46686i1 = viewAdapterPosition;
                        musicPhoneRhythmFragment2.W.setMode(MusicPhoneRhythmFragment.this.f46692p1.get(viewAdapterPosition));
                        MusicPhoneRhythmFragment.this.f46684g.L(MusicPhoneRhythmFragment.this.W);
                    }
                } catch (Exception e11) {
                    qb0.a.f(MusicPhoneRhythmFragment.this.f46680c, e11.getLocalizedMessage());
                }
            }
        }
    }

    class c implements b.p {
        c() {
        }

        @Override // vt.b.p
        public void a() {
            MusicPhoneRhythmFragment.this.Le(false, true);
        }
    }

    class d implements df0.g<Boolean> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            f0.j();
            MusicPhoneRhythmFragment.this.f46701y.finish();
        }
    }

    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            f0.j();
            MusicPhoneRhythmFragment.this.f46701y.finish();
        }
    }

    class f implements b.p {
        f() {
        }

        @Override // vt.b.p
        public void a() {
            MusicPhoneRhythmFragment.this.Le(false, true);
        }
    }

    class g implements df0.g<o1.a> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(o1.a aVar) throws Exception {
            if (aVar == null) {
                return;
            }
            qb0.a.d("ReactiveNetwork=", "connectivity!!!");
            if (MusicPhoneRhythmFragment.this.f46687i2 == null || (MusicPhoneRhythmFragment.this.f46687i2.i() == 0 && aVar.i() == 0)) {
                MusicPhoneRhythmFragment.this.f46687i2 = aVar;
                return;
            }
            MusicPhoneRhythmFragment.this.f46687i2 = aVar;
            qb0.a.d("ReactiveNetwork=", "change!!!");
            MusicPhoneRhythmFragment.this.Le(false, false);
            vt.b.l(MusicPhoneRhythmFragment.this.f46701y);
        }
    }

    public interface h {
        void a(int i11);

        void b(int i11);

        void c(int i11);

        void d(int i11);
    }

    @SuppressLint({"CheckResult"})
    private void De() {
        f0.y(getActivity(), getString(R.string.common_waiting));
        this.f46684g.N();
    }

    private void Fe(int i11, boolean z11) {
        View viewFindViewByPosition;
        RecyclerView recyclerView = this.f46697v1;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewFindViewByPosition = this.f46697v1.getLayoutManager().findViewByPosition(i11)) == null || this.f46697v1.getChildViewHolder(viewFindViewByPosition) == null) {
            return;
        }
        if (z11) {
            ((MusicRhythmCardListViewAdapter.ViewHolder) this.f46697v1.getChildViewHolder(viewFindViewByPosition)).f46714a.q();
        } else {
            ((MusicRhythmCardListViewAdapter.ViewHolder) this.f46697v1.getChildViewHolder(viewFindViewByPosition)).f46714a.p();
        }
    }

    private void Ke() {
        ImageView imageView = this.f46689o;
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.icon_pause);
            h0.d(this.f46699x, 300L);
        }
        String ip2 = TextUtils.isEmpty(this.M1.getIp()) ? this.f46682e : this.M1.getIp();
        tt.a aVar = this.f46683f;
        if (aVar != null) {
            aVar.j();
        }
        this.f46683f = new tt.a(this.f46684g.A().getKey(), this.f46684g.A().getIv(), ip2, this.f46684g.A().getPort(), this, this.P, this.M1.getComponentVersion(EnumIoTComponent.MUSIC_RHYTHM), this.f46701y.getAssets(), this.f46678b1);
        this.A = true;
        this.f46702y1.execute(this.f46683f);
        Fe(this.f46686i1, true);
    }

    private boolean Ld() {
        return EasyPermissions.a(this.f46699x, "android.permission.RECORD_AUDIO");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void Le(boolean z11, boolean z12) {
        ImageView imageView = this.f46689o;
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.icon_start);
        }
        if (z11) {
            h0.d(this.f46699x, 300L);
        }
        tt.a aVar = this.f46683f;
        if (aVar != null) {
            aVar.j();
        }
        this.A = false;
        Fe(this.f46686i1, false);
        if (!z12) {
            this.f46684g.P().L0();
        } else {
            f0.y(getActivity(), getString(R.string.common_waiting));
            this.f46684g.P().N0(new d(), new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Od(int i11) {
        return this.f46692p1.get(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Sd(int i11) {
        String str = this.f46692p1.get(i11);
        str.hashCode();
        switch (str) {
            case "single_lamp":
                return getString(R.string.music_rhythm_chameleon_control);
            case "light_flow":
                return getString(R.string.music_rhythm_flowing_beam);
            case "power_mode":
                return getString(R.string.music_rhythm_powerful_pulse);
            default:
                return getResources().getString(R.string.home_network_unstable);
        }
    }

    private void Wd() {
        this.f46688k.findViewById(R.id.music_rhythm_iv_back).setOnClickListener(new vt.c(this));
        ImageView imageView = (ImageView) this.f46688k.findViewById(R.id.music_rhythm_iv_play);
        this.f46689o = imageView;
        imageView.setOnClickListener(new vt.c(this));
        this.f46688k.findViewById(R.id.single_color_mode_parent).setOnClickListener(new vt.c(this));
        this.f46688k.findViewById(R.id.percent_freq_sensitivity_control).setOnClickListener(new vt.c(this));
        ImageView imageView2 = (ImageView) this.f46688k.findViewById(R.id.percent_light_strength_control);
        this.f46690p = imageView2;
        imageView2.setOnClickListener(new vt.c(this));
        ImageView imageView3 = (ImageView) this.f46688k.findViewById(R.id.music_rhythm_phone_receive);
        this.f46693q = imageView3;
        imageView3.setOnClickListener(new vt.c(this));
        ImageView imageView4 = (ImageView) this.f46688k.findViewById(R.id.music_rhythm_spotify_receive);
        this.f46694r = imageView4;
        imageView4.setOnClickListener(new vt.c(this));
        ImageView imageView5 = (ImageView) this.f46688k.findViewById(R.id.mode_show_edit_dialog);
        this.f46695s = imageView5;
        imageView5.setOnClickListener(new vt.c(this));
        this.f46696v = (TextView) this.f46688k.findViewById(R.id.tv_mode_name);
        this.f46698w = (LinearLayout) this.f46688k.findViewById(R.id.select_icon_view);
    }

    @SuppressLint({"CheckResult"})
    private void ce() {
        if (getActivity() == null) {
            return;
        }
        o1.d.a(AppContext.f64084c).R0(jf0.a.c()).N(o1.b.b(NetworkInfo.State.CONNECTED)).N(o1.b.c(0, 1)).o0(bf0.a.a()).M0(new g());
    }

    private void de() {
        this.f46684g.H().observe(getViewLifecycleOwner(), new Observer() { // from class: rt.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f88440a.le((MusicRhythmGlobalConfigBean) obj);
            }
        });
        this.f46684g.B().observe(getViewLifecycleOwner(), new Observer() { // from class: rt.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f88441a.me((MusicRhythmCryptoResult) obj);
            }
        });
        this.f46684g.F().observe(getViewLifecycleOwner(), new Observer() { // from class: rt.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f88442a.ne((Boolean) obj);
            }
        });
        this.f46684g.G().observe(getViewLifecycleOwner(), new Observer() { // from class: rt.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f88443a.pe((MusicRhythmSupportModeResult) obj);
            }
        });
        this.f46684g.E().observe(getViewLifecycleOwner(), new Observer() { // from class: rt.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f88444a.re((MusicRhythmModeResult) obj);
            }
        });
        this.f46684g.y().observe(getViewLifecycleOwner(), new a());
    }

    private void fe() {
        this.f46700x1 = new MusicRhythmCardListViewAdapter(this.f46699x, vt.b.a());
        this.f46697v1 = (RecyclerView) this.f46688k.findViewById(R.id.music_rhythm_recycleview);
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        this.f46697v1.setOnFlingListener(null);
        pagerSnapHelper.attachToRecyclerView(this.f46697v1);
        this.f46697v1.setAdapter(this.f46700x1);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        this.f46697v1.setLayoutManager(linearLayoutManager);
        this.f46696v.setText(getString(R.string.music_rhythm_chameleon_control));
    }

    private void je(ArrayList<String> arrayList) {
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (vt.b.a().contains(arrayList.get(i11))) {
                this.f46692p1.add(arrayList.get(i11));
                ImageView imageView = new ImageView(this.f46699x);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i11 == 0) {
                    layoutParams.setMargins(0, 0, 8, 0);
                } else {
                    layoutParams.setMargins(8, 0, 8, 0);
                }
                this.f46698w.addView(imageView, layoutParams);
            }
        }
        this.f46700x1.o(this.f46692p1);
        this.f46684g.D();
        this.f46684g.C();
        this.f46697v1.clearOnScrollListeners();
        this.f46697v1.addOnScrollListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void le(MusicRhythmGlobalConfigBean musicRhythmGlobalConfigBean) {
        this.P = musicRhythmGlobalConfigBean;
        int baseBrightness = musicRhythmGlobalConfigBean.getBaseBrightness();
        if (baseBrightness <= 0 || baseBrightness >= 100) {
            baseBrightness = 100;
        }
        this.P.setBaseBrightness(baseBrightness);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void me(MusicRhythmCryptoResult musicRhythmCryptoResult) {
        if (musicRhythmCryptoResult == null || musicRhythmCryptoResult.getKey() == null) {
            f0.C(getActivity(), this.f46699x.getString(R.string.common_operation_failed));
        } else {
            f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ne(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            f0.C(getActivity(), this.f46699x.getString(R.string.common_operation_failed));
            return;
        }
        f0.j();
        if (Ld()) {
            Ke();
        } else {
            ve();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pe(MusicRhythmSupportModeResult musicRhythmSupportModeResult) {
        this.Q = musicRhythmSupportModeResult;
        if (musicRhythmSupportModeResult.getMode() == null) {
            f0.C(getActivity(), this.f46699x.getString(R.string.common_operation_failed));
            return;
        }
        f0.j();
        je(this.Q.getMode());
        this.f46685i = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void re(MusicRhythmModeResult musicRhythmModeResult) {
        this.W = musicRhythmModeResult;
        if (musicRhythmModeResult.getMode() == null) {
            f0.C(getActivity(), this.f46699x.getString(R.string.common_operation_failed));
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f46697v1.getLayoutManager();
        int iIndexOf = this.f46692p1.indexOf(this.W.getMode());
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPosition(iIndexOf);
        }
        this.f46696v.setText(Sd(iIndexOf));
        if (this.W.getMode().equals(vt.b.a().get(0))) {
            this.f46695s.setVisibility(8);
        }
        if (this.A) {
            Fe(this.f46686i1, true);
        }
    }

    private void ve() {
        EasyPermissions.h(this, getString(R.string.permission_mic_requested), 0, "android.permission.RECORD_AUDIO");
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeColorSettingDialog.b
    public void B3(int i11) {
        qb0.a.d(this.f46680c, "saveColor=" + i11);
        if (i11 == 0) {
            this.P.setSingleColorEnable(false);
            h hVar = this.f46691p0;
            if (hVar != null) {
                hVar.a(0);
            }
        } else {
            this.P.setSingleColorEnable(true);
            h hVar2 = this.f46691p0;
            if (hVar2 != null) {
                hVar2.a(i11);
            }
            float[] fArr = new float[3];
            Color.colorToHSV(i11, fArr);
            int i12 = (int) fArr[0];
            int i13 = (int) (fArr[1] * 100.0f);
            qb0.a.d(this.f46680c, "sampleColor color=" + i11);
            qb0.a.d(this.f46680c, "hue=" + i12);
            qb0.a.d(this.f46680c, "sat=" + i13);
            this.P.setHue(i12);
            this.P.setSaturation(i13);
        }
        this.f46684g.K(this.P);
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeLightStrengthSettingDialog.a
    public void D2(int i11) {
        this.P.setBaseBrightness(i11);
        h hVar = this.f46691p0;
        if (hVar != null) {
            hVar.c(i11);
            this.f46691p0.b(i11 / 10);
        }
        this.f46684g.K(this.P);
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeFlowingBeamSettingDialog.b
    public void Da(int i11) {
        this.I = i11;
        this.M = vt.b.g(i11);
        this.Z.setStartPoint(1);
        this.Z.setInterval(this.M.getValue()[0]);
        this.Z.setOffTime(this.M.getValue()[1]);
        this.X.setMode("light_flow");
        this.X.setConfig(this.Z);
        this.f46684g.M(this.X);
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymePowerModeSettingDialog.c
    public void F9(int i11, int i12) {
        qb0.a.d("onSavePowerMode=", "" + i11);
        this.H = i12;
        this.L = vt.b.f(i12);
        h hVar = this.f46691p0;
        if (hVar != null) {
            hVar.b(i12);
        }
        this.Y.setStartPoint(i11);
        this.Y.setSensitivity(this.L.getValue()[0]);
        this.X.setMode("power_mode");
        this.X.setConfig(this.Y);
        this.f46684g.M(this.X);
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeFreqSensitivitySettingDialog.a
    public void O5(int i11) {
        this.f46678b1 = i11;
        h hVar = this.f46691p0;
        if (hVar != null) {
            hVar.d(i11);
        }
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        if (i11 == 0) {
            De();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.f46701y = (MusicPhoneRhythmActivity) context;
        this.f46699x = context;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (this.A) {
            vt.b.i(this.f46701y, new c());
            return true;
        }
        this.f46701y.finish();
        return true;
    }

    @Override // vt.d
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.mode_show_edit_dialog /* 2131366514 */:
                if (!this.f46703z) {
                    MusicRhymePowerModeSettingDialog musicRhymePowerModeSettingDialogVc = MusicRhymePowerModeSettingDialog.Vc(this.B, this.H);
                    musicRhymePowerModeSettingDialogVc.show(getChildFragmentManager(), MusicRhymePowerModeSettingDialog.f46806o);
                    musicRhymePowerModeSettingDialogVc.Wc(this);
                } else {
                    MusicRhymeFlowingBeamSettingDialog musicRhymeFlowingBeamSettingDialogUc = MusicRhymeFlowingBeamSettingDialog.Uc(this.I);
                    musicRhymeFlowingBeamSettingDialogUc.show(getChildFragmentManager(), MusicRhymeFlowingBeamSettingDialog.f46788g);
                    musicRhymeFlowingBeamSettingDialogUc.Vc(this);
                }
                break;
            case R.id.music_rhythm_iv_back /* 2131366596 */:
                if (!this.A) {
                    this.f46701y.finish();
                } else {
                    vt.b.i(this.f46701y, new f());
                }
                break;
            case R.id.music_rhythm_iv_play /* 2131366598 */:
                if (this.A) {
                    Le(true, false);
                    break;
                } else {
                    IoTLightStripDevice ioTLightStripDevice = this.M1;
                    if (ioTLightStripDevice != null && ioTLightStripDevice.getComponentVersion(EnumIoTComponent.MUSIC_RHYTHM) == 1) {
                        if (!Ld()) {
                            ve();
                        } else {
                            De();
                        }
                        break;
                    } else {
                        IoTLightStripDevice ioTLightStripDevice2 = this.M1;
                        if (ioTLightStripDevice2 != null && ioTLightStripDevice2.getComponentVersion(EnumIoTComponent.MUSIC_RHYTHM) == 2) {
                            if (this.M1.isMusicRhythmEnable().booleanValue()) {
                                vt.b.m(getActivity());
                            } else if (!Ld()) {
                                ve();
                            } else {
                                De();
                            }
                            break;
                        } else {
                            IoTLightStripDevice ioTLightStripDevice3 = this.M1;
                            if (ioTLightStripDevice3 != null && ioTLightStripDevice3.getComponentVersion(EnumIoTComponent.MUSIC_RHYTHM) == 3) {
                                if (this.M1.isMusicRhythmEnable().booleanValue()) {
                                    vt.b.m(getActivity());
                                } else if (!Ld()) {
                                    ve();
                                } else {
                                    De();
                                }
                                break;
                            }
                        }
                    }
                }
                break;
            case R.id.percent_freq_sensitivity_control /* 2131366980 */:
                MusicRhymeFreqSensitivitySettingDialog musicRhymeFreqSensitivitySettingDialogPc = MusicRhymeFreqSensitivitySettingDialog.Pc(this.f46678b1);
                musicRhymeFreqSensitivitySettingDialogPc.show(getChildFragmentManager(), MusicRhymeFreqSensitivitySettingDialog.f46793g);
                musicRhymeFreqSensitivitySettingDialogPc.Tc(this);
                break;
            case R.id.percent_light_strength_control /* 2131366981 */:
                MusicRhymeLightStrengthSettingDialog musicRhymeLightStrengthSettingDialogPc = MusicRhymeLightStrengthSettingDialog.Pc(this.P.getBaseBrightness());
                musicRhymeLightStrengthSettingDialogPc.show(getChildFragmentManager(), MusicRhymeLightStrengthSettingDialog.f46800f);
                musicRhymeLightStrengthSettingDialogPc.Rc(this);
                break;
            case R.id.single_color_mode_parent /* 2131368079 */:
                MusicRhymeColorSettingDialog musicRhymeColorSettingDialogWc = MusicRhymeColorSettingDialog.Wc(this.P);
                musicRhymeColorSettingDialogWc.show(getChildFragmentManager(), MusicRhymeColorSettingDialog.f46773p);
                musicRhymeColorSettingDialogWc.Yc(this);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f46688k = layoutInflater.inflate(R.layout.layout_activity_music_phone_rhythm, viewGroup, false);
        j.P(getActivity(), this.f46688k.findViewById(R.id.music_rhythm_toolbar));
        return this.f46688k;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f46685i = false;
        this.f46702y1.shutdownNow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f46701y.unregisterReceiver(this.V1);
        this.f46684g.Q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        EasyPermissions.d(i11, strArr, iArr, this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (r10.d.H0().f0()) {
            vt.b.j(getChildFragmentManager());
            r10.d.H0().L1(false);
        }
        qb0.a.d("onResume=", "idMd5= " + this.f46681d);
        if (this.V1 == null) {
            this.V1 = new NetWorkStateReceiver();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        k10.a.a(this.f46701y, this.V1, intentFilter);
        this.f46684g.O();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f46685i) {
            return;
        }
        f0.y(getActivity(), getString(R.string.common_waiting));
        this.f46684g.I();
        this.f46684g.z();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Wd();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f46681d = arguments.getString("device_id_md5");
            String string = arguments.getString("USER_DEVICE_IP");
            this.f46682e = string;
            qb0.a.d("MusicUserIp=", string);
            if (this.f46681d == null) {
                this.f46701y.finish();
                return;
            }
        }
        this.f46684g = (MusciRhythmViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.f46681d)).get(MusciRhythmViewModel.class);
        this.f46702y1 = Executors.newSingleThreadExecutor();
        de();
        ce();
        fe();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void pa(int i11, List<String> list) {
        new AppSettingsDialog.b(this).d(R.string.permission_setting_ask_again).c(R.string.action_yes).b(R.string.action_no).e(i11 == 0 ? 1 : -1).a().d();
    }

    public void xe(h hVar) {
        this.f46691p0 = hVar;
    }
}
