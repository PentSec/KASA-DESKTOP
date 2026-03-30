package com.tplink.hellotp.features.device.detail.light.picker.compositepicker.color;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.features.device.detail.light.picker.components.autowhite.AutoWhitePickerView;
import com.tplink.hellotp.features.device.detail.light.picker.components.rgblight.RgbLightComponentView;
import com.tplink.hellotp.features.device.detail.light.picker.components.whitelight.WhiteLightComponentView;
import com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.g;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ColorLightPickerFragment extends TPFragment {
    public static final String L = "ColorLightPickerFragment";
    private static final String M;
    private static final String P;
    private CompoundButton.OnCheckedChangeListener A = new b();
    private i B = new c();
    private View.OnClickListener H = new d();
    private wc.a I = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewFlipper f14135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ViewFlipper f14136g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f14137i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RadioButtonPlus f14138k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RadioButtonPlus f14139o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CheckBox f14140p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CheckableImageView f14141q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WhiteLightComponentView f14142r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RgbLightComponentView f14143s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AutoWhitePickerView f14144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private DeviceContext f14145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private cd.b f14146x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f14147y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AlertStyleDialogFragment f14148z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ColorLightPickerFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements CompoundButton.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int iC = ColorLightPickerFragment.this.f14137i.c();
            if (iC == u7.i.white_tab) {
                ColorLightPickerFragment.this.f14135f.setDisplayedChild(0);
                if (ColorLightPickerFragment.this.f14140p.isChecked()) {
                    ColorLightPickerFragment.this.f14136g.setDisplayedChild(1);
                } else {
                    ColorLightPickerFragment.this.f14136g.setDisplayedChild(0);
                }
            } else if (iC == u7.i.rgb_tab) {
                ColorLightPickerFragment.this.f14135f.setDisplayedChild(1);
            } else {
                ColorLightPickerFragment.this.f14135f.setDisplayedChild(0);
                ColorLightPickerFragment.this.f14136g.setDisplayedChild(0);
            }
            ColorLightPickerFragment.this.ne();
            ColorLightPickerFragment.this.pe();
        }
    }

    class c implements i {
        c() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            ColorLightPickerFragment.this.f14143s.P(z11);
            ColorLightPickerFragment.this.f14142r.S(z11);
        }
    }

    class d implements View.OnClickListener {

        class a extends com.tplink.hellotp.util.c {
            a(com.tplink.hellotp.util.b bVar) {
                super(bVar);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                super.d(iOTResponse);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                super.f(iOTResponse);
                r.b(ColorLightPickerFragment.L, Log.getStackTraceString(iOTResponse.getException()));
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                r.b(ColorLightPickerFragment.L, "onFailed to set circadian mode");
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void h(IOTResponse iOTResponse) {
                if (td0.c.q(iOTResponse)) {
                    return;
                }
                if (ColorLightPickerFragment.this.f14137i.c() == u7.i.rgb_tab) {
                    ColorLightPickerFragment.this.f14135f.setDisplayedChild(1);
                } else {
                    ColorLightPickerFragment.this.f14135f.setDisplayedChild(0);
                }
                ColorLightPickerFragment.this.f14136g.setDisplayedChild(0);
            }
        }

        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!vm.i.c(((TPFragment) ColorLightPickerFragment.this).f21517a.i().a().g())) {
                ColorLightPickerFragment.this.Ke();
                ColorLightPickerFragment.this.f14140p.setChecked(false);
                return;
            }
            if (ColorLightPickerFragment.this.f14140p.isChecked()) {
                ColorLightPickerFragment.this.f14135f.setDisplayedChild(0);
                ColorLightPickerFragment.this.f14136g.setDisplayedChild(1);
                ColorLightPickerFragment.this.f14137i.e(ColorLightPickerFragment.this.f14138k);
            } else if (ColorLightPickerFragment.this.f14137i.c() == u7.i.rgb_tab) {
                ColorLightPickerFragment.this.f14135f.setDisplayedChild(1);
            } else {
                ColorLightPickerFragment.this.f14135f.setDisplayedChild(0);
                ColorLightPickerFragment.this.f14136g.setDisplayedChild(0);
            }
            boolean zIsChecked = ColorLightPickerFragment.this.f14140p.isChecked();
            ColorLightPickerFragment.this.f14141q.setEnabled(!zIsChecked);
            ColorLightPickerFragment.this.f14144v.f(zIsChecked, ColorLightPickerFragment.this.f14145w, new a(new b.C0358b().g(ColorLightPickerFragment.this.f14145w).j(td0.c.o(zd0.a.s(ColorLightPickerFragment.this.getActivity()))).i(Boolean.TRUE).f()));
        }
    }

    class e implements wc.a {
        e() {
        }

        @Override // wc.a
        public void a(IOTResponse iOTResponse) {
            ColorLightPickerFragment.this.Le();
        }

        @Override // wc.a
        public void b(LightState lightState, boolean z11) {
            if (ColorLightPickerFragment.this.f14140p.isChecked()) {
                ColorLightPickerFragment.this.f14140p.setChecked(false);
                if (ColorLightPickerFragment.this.f14137i.c() == u7.i.rgb_tab) {
                    ColorLightPickerFragment.this.f14135f.setDisplayedChild(1);
                } else {
                    ColorLightPickerFragment.this.f14135f.setDisplayedChild(0);
                }
            }
            ColorLightPickerFragment.this.f14141q.setEnabled(true);
            if (z11) {
                LightState lightStateFe = ColorLightPickerFragment.this.Fe();
                if (lightStateFe != null) {
                    lightState.setBrightness(lightStateFe.getBrightness());
                }
                ColorLightPickerFragment.this.f14146x.d(ColorLightPickerFragment.this.f14145w, lightState);
            }
        }
    }

    class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    static {
        String simpleName = ColorLightPickerFragment.class.getSimpleName();
        M = simpleName + "_TAG_SYNC_LOCATION_DIALOG";
        P = simpleName + "_EXTRA_KEY_DEVICE_ID";
    }

    private boolean De(LightState lightState) {
        return lightState != null && (Utils.J(lightState.getSaturation(), -1) > 0 || Utils.J(lightState.getHue(), -1) > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public LightState Fe() {
        LightDeviceState lightDeviceState;
        DeviceContext deviceContext = this.f14145w;
        if (deviceContext == null || (lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class)) == null) {
            return null;
        }
        return lightDeviceState.getLightState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ke() {
        FragmentManager fragmentManager = getFragmentManager();
        String str = M;
        if (((SyncLocationDialogFragment) fragmentManager.findFragmentByTag(str)) == null) {
            SyncLocationDialogFragment.cd(getString(p.location_required_title), getString(p.location_required_text_circadian)).jd(getActivity(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Le() {
        if (this.f14148z == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getActivity());
            String string = getResources().getString(p.alert_device_unreachable_title);
            String string2 = getResources().getString(p.alert_device_unreachable_message);
            builderTc.setPositiveButton(p.button_ok_uppercase, new f());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            this.f14148z = alertStyleDialogFragmentGd;
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (this.f14148z.isVisible() || this.f14148z.isAdded()) {
            return;
        }
        this.f14148z.sd(getActivity(), AbstractSmartBulbDetailFragment.class.getSimpleName());
    }

    private void X() {
        this.f14142r.O(this.f14145w);
        this.f14143s.M(this.f14145w);
        ne();
        pe();
    }

    private void me(LightState lightState) {
        if (xe(lightState)) {
            this.f14135f.setDisplayedChild(0);
            this.f14136g.setDisplayedChild(1);
            this.f14140p.setChecked(true);
            this.f14137i.e(this.f14138k);
        } else if (De(lightState)) {
            this.f14135f.setDisplayedChild(1);
            this.f14137i.e(this.f14139o);
        } else {
            this.f14135f.setDisplayedChild(0);
            this.f14136g.setDisplayedChild(0);
            this.f14137i.e(this.f14138k);
        }
        boolean zIsChecked = this.f14141q.isChecked();
        this.f14142r.S(zIsChecked);
        this.f14143s.P(zIsChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ne() {
        this.f14141q.setEnabled(!this.f14140p.isChecked());
        if (this.f14135f.getDisplayedChild() == 1) {
            this.f14141q.setImageResource(h.rgb_spectrum_toggle_button);
            this.f14141q.b(this.f14143s.K());
        } else {
            this.f14141q.setImageResource(h.white_spectrum_toggle_button);
            this.f14141q.b(this.f14142r.N());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pe() {
        if (this.f14135f.getDisplayedChild() == 1) {
            this.f14147y.setText(p.picker_color_title);
        } else {
            this.f14147y.setText(p.picker_white_title);
        }
    }

    private void re() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = P;
            if (arguments.containsKey(str)) {
                this.f14145w = this.f21517a.c().z(arguments.getString(str));
            }
        }
    }

    public static ColorLightPickerFragment ve(String str) {
        ColorLightPickerFragment colorLightPickerFragment = new ColorLightPickerFragment();
        Bundle bundle = new Bundle();
        bundle.putString(P, str);
        colorLightPickerFragment.setArguments(bundle);
        return colorLightPickerFragment;
    }

    private boolean xe(LightState lightState) {
        return (lightState == null || lightState.getMode() == null || lightState.getMode() != LightMode.CIRCADIAN) ? false : true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        Fragment fragmentFindFragmentByTag;
        if (i12 != -1 || i11 != SyncLocationDialogFragment.f12206p || getFragmentManager() == null || (fragmentFindFragmentByTag = getFragmentManager().findFragmentByTag(M)) == null) {
            return;
        }
        fragmentFindFragmentByTag.onActivityResult(i11, i12, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        pn.b.u().n(this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_color_picker, viewGroup, false);
        this.f14146x = (cd.b) this.f21517a.h().get(cd.b.class);
        re();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        pn.b.u().s(this);
    }

    public void onEventMainThread(pn.c cVar) {
        onActivityResult(cVar.b(), cVar.c(), cVar.a());
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Toolbar toolbar = (Toolbar) view.findViewById(u7.i.toolbar);
        toolbar.setNavigationOnClickListener(new a());
        this.f14147y = (TextView) toolbar.findViewById(u7.i.toolbar_title);
        ViewFlipper viewFlipper = (ViewFlipper) view.findViewById(u7.i.mode_switcher);
        this.f14135f = viewFlipper;
        this.f14136g = (ViewFlipper) viewFlipper.findViewById(u7.i.white_mode_switcher);
        int i11 = u7.i.white_tab;
        this.f14138k = (RadioButtonPlus) view.findViewById(i11);
        int i12 = u7.i.rgb_tab;
        this.f14139o = (RadioButtonPlus) view.findViewById(i12);
        CheckBox checkBox = (CheckBox) view.findViewById(u7.i.auto_white_button);
        this.f14140p = checkBox;
        checkBox.setOnClickListener(this.H);
        CheckableImageView checkableImageView = (CheckableImageView) view.findViewById(u7.i.spectrum_picker_icon);
        this.f14141q = checkableImageView;
        checkableImageView.setOnCheckedChangeListener(this.B);
        WhiteLightComponentView whiteLightComponentView = (WhiteLightComponentView) view.findViewById(u7.i.whiteLightComponentView);
        this.f14142r = whiteLightComponentView;
        whiteLightComponentView.setSelectionListener(this.I);
        this.f14142r.O(this.f14145w);
        this.f14142r.E();
        RgbLightComponentView rgbLightComponentView = (RgbLightComponentView) view.findViewById(u7.i.rgbLightComponentView);
        this.f14143s = rgbLightComponentView;
        rgbLightComponentView.setSelectionListener(this.I);
        this.f14143s.M(this.f14145w);
        this.f14143s.E();
        this.f14144v = (AutoWhitePickerView) view.findViewById(u7.i.auto_white);
        g gVar = new g(view, i11, i12);
        this.f14137i = gVar;
        gVar.d(this.A);
        me(Fe());
    }
}
