package com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libbaseui.base.view.bottomsheet.BottomScrollPickerFragment2;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.FadeOnOffState;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbFadeOnOffFragment extends AbstractMvpFragment<com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.b, com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.a> implements com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.b, pn.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f17069y = "SmartBulbFadeOnOffFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TPSwitchCompat f17071i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TPSwitchCompat f17072k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f17073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f17074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f17075q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f17076r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Integer f17077s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Integer f17078v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Integer f17079w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Integer f17080x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f17070z = SmartBulbFadeOnOffFragment.class.getSimpleName() + "_KEY_DEVICE_ID";
    private static final Integer A = 1;
    private static final Integer B = 30;
    private static final Integer H = 2;

    class a implements TPSwitchCompat.a {
        a() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            SmartBulbFadeOnOffFragment.this.f17073o.setVisibility(z11 ? 0 : 8);
        }
    }

    class b implements TPSwitchCompat.a {
        b() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            SmartBulbFadeOnOffFragment.this.f17074p.setVisibility(z11 ? 0 : 8);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartBulbFadeOnOffFragment.this.re(true);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartBulbFadeOnOffFragment.this.re(false);
        }
    }

    class e extends BottomScrollPickerFragment2.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f17085b;

        e(boolean z11) {
            this.f17085b = z11;
        }

        @Override // com.tplink.libbaseui.base.view.bottomsheet.BottomScrollPickerFragment2.c
        @Nullable
        public String d() {
            return SmartBulbFadeOnOffFragment.this.getString(p.text_short_for_second);
        }

        @Override // com.tplink.libbaseui.base.view.bottomsheet.BottomScrollPickerFragment2.c
        public int e() {
            return SmartBulbFadeOnOffFragment.H.intValue();
        }

        @Override // com.tplink.libbaseui.base.view.bottomsheet.BottomScrollPickerFragment2.c
        @NonNull
        public List<Integer> f() {
            return SmartBulbFadeOnOffFragment.this.me(this.f17085b);
        }

        @Override // com.tplink.libbaseui.base.view.bottomsheet.BottomScrollPickerFragment2.c
        public void g(int i11) {
            if (this.f17085b) {
                SmartBulbFadeOnOffFragment.this.f17079w = Integer.valueOf(i11);
                SmartBulbFadeOnOffFragment.this.f17075q.setText(SmartBulbFadeOnOffFragment.this.je(Integer.valueOf(i11)));
            } else {
                SmartBulbFadeOnOffFragment.this.f17080x = Integer.valueOf(i11);
                SmartBulbFadeOnOffFragment.this.f17076r.setText(SmartBulbFadeOnOffFragment.this.je(Integer.valueOf(i11)));
            }
        }
    }

    public SmartBulbFadeOnOffFragment() {
        Integer num = B;
        this.f17077s = num;
        this.f17078v = num;
        Integer num2 = H;
        this.f17079w = num2;
        this.f17080x = num2;
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), ln.b.f82009a, true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String je(Integer num) {
        return num.intValue() == 1 ? getString(p.time_second, num) : getString(p.time_seconds, num);
    }

    @Nullable
    private DeviceContext le() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17070z;
            if (arguments.containsKey(str)) {
                return this.f21517a.c().z(getArguments().getString(str));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Integer> me(boolean z11) {
        ArrayList arrayList = new ArrayList();
        int iIntValue = (z11 ? this.f17077s : this.f17078v).intValue();
        for (int iIntValue2 = A.intValue(); iIntValue2 <= iIntValue; iIntValue2++) {
            arrayList.add(Integer.valueOf(iIntValue2));
        }
        return arrayList;
    }

    public static SmartBulbFadeOnOffFragment ne(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString(f17070z, deviceContext.getDeviceId());
        SmartBulbFadeOnOffFragment smartBulbFadeOnOffFragment = new SmartBulbFadeOnOffFragment();
        smartBulbFadeOnOffFragment.setArguments(bundle);
        return smartBulbFadeOnOffFragment;
    }

    private void pe(View view) {
        this.f17071i = (TPSwitchCompat) view.findViewById(i.switch_light_on_gradually);
        this.f17072k = (TPSwitchCompat) view.findViewById(i.switch_light_off_gradually);
        this.f17073o = view.findViewById(i.rl_light_on_duration);
        this.f17074p = view.findViewById(i.rl_light_off_duration);
        this.f17075q = (TextView) view.findViewById(i.tv_light_on_duration);
        this.f17076r = (TextView) view.findViewById(i.tv_light_off_duration);
        this.f17071i.setOnSwitchCheckedChangeListener(new a());
        this.f17072k.setOnSwitchCheckedChangeListener(new b());
        this.f17073o.setOnClickListener(new c());
        this.f17074p.setOnClickListener(new d());
        this.f17075q.setText(je(this.f17079w));
        this.f17076r.setText(je(this.f17080x));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re(boolean z11) {
        BottomScrollPickerFragment2.Zc(new e(z11), z11 ? this.f17079w : this.f17080x).kd(getParentFragmentManager());
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.b
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.b
    public void c8(FadeOnOffState fadeOnOffState, FadeOnOffState fadeOnOffState2) {
        boolean z11;
        boolean z12 = false;
        f1(false);
        if (fadeOnOffState != null) {
            z11 = fadeOnOffState.getEnable() != null && fadeOnOffState.getEnable().booleanValue();
            this.f17079w = fadeOnOffState.getDuration() != null ? fadeOnOffState.getDuration() : H;
            this.f17077s = fadeOnOffState.getMaxDuration() != null ? fadeOnOffState.getMaxDuration() : B;
        } else {
            z11 = false;
        }
        if (fadeOnOffState2 != null) {
            if (fadeOnOffState2.getEnable() != null && fadeOnOffState2.getEnable().booleanValue()) {
                z12 = true;
            }
            this.f17080x = fadeOnOffState2.getDuration() != null ? fadeOnOffState2.getDuration() : H;
            this.f17078v = fadeOnOffState2.getMaxDuration() != null ? fadeOnOffState2.getMaxDuration() : B;
        }
        this.f17071i.setChecked(z11);
        this.f17072k.setChecked(z12);
        this.f17075q.setText(je(this.f17079w));
        this.f17076r.setText(je(this.f17080x));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: fe, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.a i1() {
        return new com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.c(zd0.a.s(getContext()), le());
    }

    @Override // pn.d
    public boolean onBackPressed() {
        FadeOnOffState fadeOnOffState = new FadeOnOffState();
        FadeOnOffState fadeOnOffState2 = new FadeOnOffState();
        fadeOnOffState.setEnable(Boolean.valueOf(this.f17071i.isChecked()));
        fadeOnOffState2.setEnable(Boolean.valueOf(this.f17072k.isChecked()));
        fadeOnOffState.setDuration(this.f17079w);
        fadeOnOffState2.setDuration(this.f17080x);
        getPresenter().d0(fadeOnOffState, fadeOnOffState2);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_kasa_bulb_fade_on_off, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f1(true);
        getPresenter().J();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        pe(view);
    }
}
