package com.tplink.iot.kasame;

import android.content.Intent;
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
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity;
import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategory;
import com.tplink.hellotp.features.kasaweb.KasaCareWebActivity;
import com.tplink.hellotp.features.promotions.KasaAppPromotionsWebActivity;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.debug.TapoDebugActivity;
import com.tplink.iot.kasahome.promotions.KasaPromotionViewModel;
import com.tplink.iot.kasalogin.KasaAccountActivity;
import com.tplink.iot.kasalogin.WelcomeLandingActivity;
import com.tplink.iot.kasame.labfunc.LabFuncActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceActivity;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.notification.NotificationActivity;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.f;
import com.tplink.iot.view.widget.WidgetGuideActivity;
import com.tplink.iot.viewmodel.MeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.TPCircleMaskView;
import r10.d;
import uo.q;
import w10.c;

/* JADX INFO: loaded from: classes4.dex */
public class KasaMeFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaPromotionViewModel f45965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f45966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPCircleMaskView f45967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f45968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f45969g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f45970i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MeViewModel f45971k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f45972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f45973p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f45974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f45975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f45976s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f45977v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f45978w;

    class a implements Observer<TCAccountBean> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (KasaMeFragment.this.f45968f.getLineCount() > 1) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) KasaMeFragment.this.f45969g.getLayoutParams();
                layoutParams.topMargin = 0;
                KasaMeFragment.this.f45969g.setLayoutParams(layoutParams);
            }
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            if (tCAccountBean == null) {
                return;
            }
            KasaMeFragment.this.kd(tCAccountBean);
            KasaMeFragment.this.f45968f.post(new Runnable() { // from class: com.tplink.iot.kasame.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45981a.b();
                }
            });
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                KasaMeFragment kasaMeFragment = KasaMeFragment.this;
                kasaMeFragment.pd(kasaMeFragment.f45970i, bool.booleanValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean gd(View view) {
        startActivity(new Intent(getActivity(), (Class<?>) TapoDebugActivity.class));
        return true;
    }

    private void initView() {
        this.f45968f = (TextView) this.f45966d.findViewById(R.id.tv_drawer_user_name);
        this.f45967e = (TPCircleMaskView) this.f45966d.findViewById(R.id.tcv_drawer_user_head);
        this.f45969g = (TextView) this.f45966d.findViewById(R.id.tv_drawer_user_account);
        RelativeLayout relativeLayout = (RelativeLayout) this.f45966d.findViewById(R.id.ll_head_info);
        TextView textView = (TextView) this.f45966d.findViewById(R.id.tv_drawer_about);
        TextView textView2 = (TextView) this.f45966d.findViewById(R.id.tv_drawer_help);
        TextView textView3 = (TextView) this.f45966d.findViewById(R.id.tv_drawer_widget_guide);
        TextView textView4 = (TextView) this.f45966d.findViewById(R.id.tv_drawer_notification);
        this.f45978w = this.f45966d.findViewById(R.id.tv_drawer_lab_func);
        this.f45970i = this.f45966d.findViewById(R.id.view_red_point);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.f45966d.findViewById(R.id.rl_drawer_firm_ware);
        this.f45972o = this.f45966d.findViewById(R.id.v_kasa_care);
        this.f45973p = this.f45966d.findViewById(R.id.rl_drawer_work_with_kasa);
        this.f45974q = this.f45966d.findViewById(R.id.tv_drawer_settings);
        this.f45975r = this.f45966d.findViewById(R.id.tv_drawer_discover_kasa);
        this.f45976s = this.f45966d.findViewById(R.id.discover_kasa_red_point);
        this.f45977v = this.f45966d.findViewById(R.id.lab_func_red_point);
        this.f45972o.setOnClickListener(this);
        this.f45973p.setOnClickListener(this);
        this.f45974q.setOnClickListener(this);
        this.f45975r.setOnClickListener(this);
        relativeLayout.setOnClickListener(this);
        textView.setOnClickListener(this);
        if (q10.a.y()) {
            textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: bt.a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return this.f1499a.gd(view);
                }
            });
        }
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        textView4.setOnClickListener(this);
        relativeLayout2.setOnClickListener(this);
        this.f45978w.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(Boolean bool) {
        rd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pd(View view, boolean z11) {
        view.setVisibility(z11 ? 0 : 8);
    }

    private void qd() {
        this.f45971k.v().observe(getViewLifecycleOwner(), new a());
        this.f45971k.w().observe(getViewLifecycleOwner(), new b());
        this.f45965c.r().observe(getViewLifecycleOwner(), new Observer() { // from class: bt.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f1500a.jd((Boolean) obj);
            }
        });
    }

    private void rd() {
        pd(this.f45976s, this.f45965c.s(getActivity()));
    }

    private void sd() {
        pd(this.f45977v, !c.Q() && c.e0());
    }

    private void td() {
        pd(this.f45978w, f.i());
    }

    public void kd(TCAccountBean tCAccountBean) {
        if (TextUtils.isEmpty(tCAccountBean.getNickName())) {
            this.f45968f.setText(y0.c(tCAccountBean.getEmail()));
        } else {
            this.f45968f.setText(tCAccountBean.getNickName());
        }
        this.f45969g.setText(tCAccountBean.getEmail());
        this.f45967e.setImageUrl(tCAccountBean.getAvatarUrl(), R.mipmap.default_profile);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 1000 && i12 == -1) {
            Intent intent2 = new Intent(getActivity(), (Class<?>) WelcomeLandingActivity.class);
            intent2.addFlags(67108864);
            TextView textView = this.f45969g;
            if (textView != null && !TextUtils.isEmpty(textView.getText()) && d.H0().F()) {
                intent2.putExtra("SignUpEmail", this.f45969g.getText());
            }
            startActivity(intent2);
            if (getActivity() != null) {
                getActivity().finish();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        switch (id2) {
            case R.id.ll_head_info /* 2131366108 */:
                startActivityForResult(new Intent(getActivity(), (Class<?>) KasaAccountActivity.class), 1000);
                break;
            case R.id.rl_drawer_firm_ware /* 2131367639 */:
                if (!this.f45971k.y()) {
                    FirmwareSlideActivity.Bh(getActivity(), "me");
                } else {
                    f0.F(getActivity(), R.string.home_firmware_no_devices);
                }
                break;
            case R.id.rl_drawer_work_with_kasa /* 2131367641 */:
                AddNewDeviceActivity.INSTANCE.c(getActivity(), AddDeviceCategory.WORKS_WITH_KASA);
                break;
            case R.id.tv_drawer_about /* 2131369222 */:
                KasaMeCommonActivity.rh(getActivity(), "FRAGMENT_ABOUT");
                q.a();
                break;
            case R.id.tv_drawer_widget_guide /* 2131369237 */:
                Pc(WidgetGuideActivity.class);
                q.C();
                break;
            case R.id.v_kasa_care /* 2131370345 */:
                KasaCareWebActivity.Eh(getActivity());
                q.p();
                break;
            default:
                switch (id2) {
                    case R.id.tv_drawer_device_share /* 2131369227 */:
                        Boolean value = this.f45971k.s().getValue();
                        if (value != null && value.booleanValue()) {
                            ShareDeviceActivity.Gh(getActivity(), true);
                        } else {
                            Pc(ShareDeviceActivity.class);
                        }
                        break;
                    case R.id.tv_drawer_discover_kasa /* 2131369228 */:
                        KasaAppPromotionsWebActivity.Fh(getActivity());
                        q.l();
                        this.f45965c.t();
                        break;
                    case R.id.tv_drawer_help /* 2131369229 */:
                        Pc(FeedbackActivity.class);
                        q.n();
                        break;
                    case R.id.tv_drawer_lab_func /* 2131369230 */:
                        Pc(LabFuncActivity.class);
                        break;
                    case R.id.tv_drawer_notification /* 2131369231 */:
                        startActivityForResult(new Intent(getActivity(), (Class<?>) NotificationActivity.class), 1001);
                        q.s();
                        break;
                    case R.id.tv_drawer_settings /* 2131369232 */:
                        KasaMeCommonActivity.rh(getActivity(), "FRAGMENT_SETTING");
                        q.v();
                        break;
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f45966d = layoutInflater.inflate(R.layout.fragment_me_kasa, viewGroup, false);
        this.f45971k = (MeViewModel) ViewModelProviders.of(this).get(MeViewModel.class);
        this.f45965c = (KasaPromotionViewModel) new ViewModelProvider(getActivity()).get(KasaPromotionViewModel.class);
        initView();
        qd();
        this.f45971k.r();
        return this.f45966d;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        rd();
        sd();
        td();
    }
}
