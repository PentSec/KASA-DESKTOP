package com.tplink.iot.view.me;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.view.about.AboutActivity;
import com.tplink.iot.view.account.AccountActivity;
import com.tplink.iot.view.cloudvideo.CloudVideoDeviceListActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceActivity;
import com.tplink.iot.view.feedback.DeviceTypeListActivity;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.home.message.NotificationSettingActivity;
import com.tplink.iot.view.ipcamera.memories.MemoriesActivity;
import com.tplink.iot.view.ipcamera.preview.CameraPreferenceActivity;
import com.tplink.iot.view.kasaDataMigration.KasaDataMigrationWebActivity;
import com.tplink.iot.view.lab.TapoLabActivity;
import com.tplink.iot.view.login.LoginActivity;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.view.voice.VoiceControlActivity;
import com.tplink.iot.view.widget.WidgetGuideActivity;
import com.tplink.iot.viewmodel.MeViewModel;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.core.i;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.utils.l;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpcontrols.TPCircleMaskView;
import java.util.List;
import uo.q;
import uo.z;

/* JADX INFO: loaded from: classes5.dex */
public class MeFragment extends BaseFragment implements View.OnClickListener, r.a {
    private CloudVideoViewModel A;
    private KasaDataMigrationViewModel B;
    private boolean H = false;
    private boolean I = false;
    private boolean L = false;
    private boolean M = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f55473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPCircleMaskView f55474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f55475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f55476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f55477g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f55478i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f55479k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f55480o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f55481p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f55482q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f55483r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f55484s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f55485v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f55486w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f55487x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f55488y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MeViewModel f55489z;

    class a implements Observer<TCAccountBean> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (MeFragment.this.f55475e.getLineCount() > 1) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) MeFragment.this.f55476f.getLayoutParams();
                layoutParams.topMargin = 0;
                MeFragment.this.f55476f.setLayoutParams(layoutParams);
            }
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            if (tCAccountBean == null) {
                return;
            }
            MeFragment.this.de(tCAccountBean);
            MeFragment.this.f55475e.post(new Runnable() { // from class: com.tplink.iot.view.me.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55498a.b();
                }
            });
        }
    }

    class b implements Observer<List<OrderInfo>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<OrderInfo> list) {
            if (list == null) {
                MeFragment.this.f55482q.setVisibility(8);
                MeFragment.this.H = false;
            } else {
                MeFragment.this.H = list.size() != 0;
                OrderInfo orderInfoI1 = MeFragment.this.A.i1(list);
                MeFragment meFragment = MeFragment.this;
                meFragment.L = meFragment.A.X0(list);
                if (n00.a.d(AppContext.f64084c)) {
                    MeFragment.this.f55482q.setGravity(5);
                }
                if (orderInfoI1 != null) {
                    MeFragment.this.f55482q.setVisibility(0);
                    MeFragment.this.f55482q.setText(MeFragment.this.getString(R.string.cloud_storage_service_expires_on, y.y(orderInfoI1.getEndTime())));
                } else if (MeFragment.this.L) {
                    MeFragment.this.f55482q.setVisibility(8);
                } else {
                    MeFragment.this.Dd();
                }
            }
            MeFragment.this.ne();
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                MeFragment.this.le(bool.booleanValue());
            }
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                MeFragment.this.fe(bool.booleanValue());
            }
        }
    }

    class e implements Observer<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            MeFragment.this.je(bool != null && bool.booleanValue());
        }
    }

    class f implements Observer<Integer> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (!l.a() || num == null) {
                MeFragment.this.f55485v.setVisibility(8);
            } else if (l.b()) {
                MeFragment.this.f55485v.setVisibility(8);
            } else {
                MeFragment.this.f55485v.setVisibility(0);
            }
        }
    }

    class g implements Observer<List<ALKasaDevice>> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<ALKasaDevice> list) {
            MeFragment.this.M = (list == null || list.isEmpty()) ? false : true;
            MeFragment.this.Cd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dd() {
        if (this.I || this.L) {
            return;
        }
        this.f55482q.setVisibility(0);
        this.f55482q.setText(getString(R.string.tapo_care_upgrade_now));
    }

    private void Ed() {
        KasaDataMigrationViewModel kasaDataMigrationViewModel = this.B;
        if (kasaDataMigrationViewModel != null) {
            kasaDataMigrationViewModel.C();
        }
    }

    private void Gd(Activity activity) {
        BillingActivity.fh(activity, v.D());
    }

    private boolean Ld() {
        return yz.b.b();
    }

    private boolean Od() {
        return yz.b.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sd(Boolean bool) {
        this.f55480o.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wd(Boolean bool) {
        this.I = bool.booleanValue();
        ne();
        Dd();
    }

    private void ce() {
        TextView textView = this.f55479k;
        if (textView != null) {
            textView.setText(h0.b() ? R.string.common_on : R.string.common_off);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe(boolean z11) {
        this.f55484s.setVisibility(z11 ? 0 : 8);
    }

    private void initView() {
        this.f55475e = (TextView) this.f55473c.findViewById(R.id.tv_drawer_user_name);
        this.f55474d = (TPCircleMaskView) this.f55473c.findViewById(R.id.tcv_drawer_user_head);
        this.f55476f = (TextView) this.f55473c.findViewById(R.id.tv_drawer_user_account);
        RelativeLayout relativeLayout = (RelativeLayout) this.f55473c.findViewById(R.id.ll_head_info);
        TextView textView = (TextView) this.f55473c.findViewById(R.id.tv_drawer_about);
        TextView textView2 = (TextView) this.f55473c.findViewById(R.id.tv_drawer_help);
        TextView textView3 = (TextView) this.f55473c.findViewById(R.id.tv_drawer_widget_guide);
        TextView textView4 = (TextView) this.f55473c.findViewById(R.id.tv_drawer_voice);
        this.f55481p = (TextView) this.f55473c.findViewById(R.id.tv_drawer_tapo_lab);
        this.f55484s = this.f55473c.findViewById(R.id.item_drawer_preference);
        this.f55485v = this.f55473c.findViewById(R.id.item_migrate_kasa_data_guide);
        this.f55478i = (TextView) this.f55473c.findViewById(R.id.tv_drawer_device_share);
        this.f55477g = (TextView) this.f55473c.findViewById(R.id.tv_drawer_camera_memory);
        this.f55480o = (TextView) this.f55473c.findViewById(R.id.tv_drawer_cloud_video);
        TextView textView5 = (TextView) this.f55473c.findViewById(R.id.tv_drawer_notification);
        this.f55483r = this.f55473c.findViewById(R.id.view_red_point);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.f55473c.findViewById(R.id.rl_drawer_firm_ware);
        this.f55487x = this.f55473c.findViewById(R.id.rl_drawer_cloud_service);
        this.f55482q = (TextView) this.f55473c.findViewById(R.id.tv_drawer_cloud_service_expire_on);
        this.f55488y = this.f55473c.findViewById(R.id.item_promotion_code);
        this.f55479k = (TextView) this.f55473c.findViewById(R.id.tv_vibrate_status);
        this.f55473c.findViewById(R.id.rl_drawer_vibrate).setOnClickListener(this);
        relativeLayout.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        textView4.setOnClickListener(this);
        this.f55484s.setOnClickListener(this);
        this.f55485v.setOnClickListener(this);
        this.f55478i.setOnClickListener(this);
        this.f55477g.setOnClickListener(this);
        textView5.setOnClickListener(this);
        relativeLayout2.setOnClickListener(this);
        this.f55473c.findViewById(R.id.item_tapo_care).setOnClickListener(this);
        this.f55488y.setOnClickListener(this);
        this.f55480o.setOnClickListener(this);
        this.f55481p.setOnClickListener(this);
        ce();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void je(boolean z11) {
        this.f55478i.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, getResources().getDrawable(z11 ? 2131232803 : R.mipmap.drawer_device_sharing), (Drawable) null, (Drawable) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le(boolean z11) {
        this.f55483r.setVisibility(z11 ? 0 : 8);
    }

    private void me() {
        this.f55489z.v().observe(this, new a());
        this.A.d1().observe(this, new b());
        this.f55489z.w().observe(this, new c());
        this.f55489z.u().observe(this, new d());
        this.f55489z.s().observe(this, new e());
        this.A.K0().observe(this, new Observer() { // from class: zw.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f94011a.Sd((Boolean) obj);
            }
        });
        if (l.b()) {
            k80.a.f80702k.S().observe(this, new Observer() { // from class: zw.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f94012a.Wd((Boolean) obj);
                }
            });
        }
        this.B.F().observe(this, new f());
        this.f55489z.t().observe(getViewLifecycleOwner(), new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ne() {
        boolean zOd = Od();
        boolean zLd = Ld();
        MeViewModel meViewModel = this.f55489z;
        if (meViewModel != null) {
            meViewModel.z(zOd);
        }
        View view = this.f55487x;
        if (view != null) {
            view.setVisibility(zOd ? 0 : 8);
        }
        View view2 = this.f55488y;
        if (view2 != null) {
            view2.setVisibility(zLd ? 0 : 8);
        }
    }

    public void de(TCAccountBean tCAccountBean) {
        if (TextUtils.isEmpty(tCAccountBean.getNickName())) {
            this.f55475e.setText(y0.c(tCAccountBean.getEmail()));
        } else {
            this.f55475e.setText(tCAccountBean.getNickName());
        }
        this.f55476f.setText(tCAccountBean.getEmail());
        this.f55486w = tCAccountBean.getAccountId();
        this.f55474d.setImageUrl(tCAccountBean.getAvatarUrl(), R.mipmap.default_profile);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != 1000 || i12 != -1) {
            if (i11 == 1345) {
                this.A.e1();
                return;
            } else if (i11 == 1002) {
                ce();
                return;
            } else {
                super.onActivityResult(i11, i12, intent);
                return;
            }
        }
        Intent intent2 = new Intent(getActivity(), (Class<?>) LoginActivity.class);
        intent2.addFlags(67108864);
        TextView textView = this.f55476f;
        if (textView != null && !TextUtils.isEmpty(textView.getText()) && r10.d.H0().F()) {
            intent2.putExtra("SignUpEmail", this.f55476f.getText());
        }
        startActivity(intent2);
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.item_drawer_preference /* 2131364725 */:
                Pc(CameraPreferenceActivity.class);
                q.f();
                break;
            case R.id.item_migrate_kasa_data_guide /* 2131364780 */:
                KasaDataMigrationWebActivity.uh(getActivity(), getResources().getString(R.string.migrate_kasa_to_tapo), i.c(), true);
                break;
            case R.id.item_promotion_code /* 2131364813 */:
                BillingActivity.fh(getActivity(), v.f());
                break;
            case R.id.item_tapo_care /* 2131364877 */:
                z.w();
                Gd(getActivity());
                break;
            case R.id.ll_head_info /* 2131366108 */:
                startActivityForResult(new Intent(getActivity(), (Class<?>) AccountActivity.class), 1000);
                break;
            case R.id.rl_drawer_firm_ware /* 2131367639 */:
                if (!this.f55489z.y()) {
                    FirmwareSlideActivity.Bh(getActivity(), "me");
                } else {
                    f0.F(getActivity(), R.string.home_firmware_no_devices);
                }
                break;
            case R.id.rl_drawer_vibrate /* 2131367640 */:
                startActivityForResult(new Intent(getActivity(), (Class<?>) VibrateSettingActivity.class), 1002);
                break;
            case R.id.tv_drawer_about /* 2131369222 */:
                Pc(AboutActivity.class);
                q.a();
                break;
            case R.id.tv_drawer_camera_memory /* 2131369223 */:
                startActivity(new Intent(getActivity(), (Class<?>) MemoriesActivity.class));
                q.d();
                break;
            case R.id.tv_drawer_cloud_video /* 2131369226 */:
                getActivity().startActivity(new Intent(getActivity(), (Class<?>) CloudVideoDeviceListActivity.class));
                z.k();
                break;
            case R.id.tv_drawer_device_share /* 2131369227 */:
                Boolean value = this.f55489z.s().getValue();
                if (value != null && value.booleanValue()) {
                    ShareDeviceActivity.Gh(getActivity(), true);
                } else {
                    Pc(ShareDeviceActivity.class);
                }
                break;
            case R.id.tv_drawer_help /* 2131369229 */:
                Pc(DeviceTypeListActivity.class);
                break;
            case R.id.tv_drawer_notification /* 2131369231 */:
                Pc(NotificationSettingActivity.class);
                q.s();
                break;
            case R.id.tv_drawer_tapo_lab /* 2131369233 */:
                getActivity().startActivity(new Intent(getActivity(), (Class<?>) TapoLabActivity.class));
                break;
            case R.id.tv_drawer_voice /* 2131369236 */:
                Pc(VoiceControlActivity.class);
                q.B();
                break;
            case R.id.tv_drawer_widget_guide /* 2131369237 */:
                Pc(WidgetGuideActivity.class);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f55473c = layoutInflater.inflate(R.layout.fragment_me, viewGroup, false);
        this.f55489z = (MeViewModel) ViewModelProviders.of(this).get(MeViewModel.class);
        this.A = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.B = (KasaDataMigrationViewModel) ViewModelProviders.of(this).get(KasaDataMigrationViewModel.class);
        r.a().c(this);
        initView();
        me();
        this.f55489z.r();
        e70.e.t().d("tapo_pageid_me");
        e70.e.t().i("tapo_pageid_me");
        return this.f55473c;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        r.a().d(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        ne();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ne();
        Ed();
    }

    @Override // com.tplink.libbaseui.base.utils.r.a
    public void z8() {
        this.A.e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
    }
}
