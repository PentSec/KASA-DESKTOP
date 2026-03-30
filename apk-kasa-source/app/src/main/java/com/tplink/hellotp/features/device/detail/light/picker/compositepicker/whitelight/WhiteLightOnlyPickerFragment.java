package com.tplink.hellotp.features.device.detail.light.picker.compositepicker.whitelight;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.ViewSwitcher;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.features.device.detail.light.picker.components.autowhite.AutoWhitePickerView;
import com.tplink.hellotp.features.device.detail.light.picker.components.whitelight.WhiteLightComponentView;
import com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class WhiteLightOnlyPickerFragment extends TPFragment {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f14174x = "WhiteLightOnlyPickerFragment";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f14175y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f14176z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CheckBox f14177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ViewSwitcher f14178g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AutoWhitePickerView f14179i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WhiteLightComponentView f14180k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CheckableImageView f14181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContext f14182p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private cd.b f14183q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AlertStyleDialogFragment f14184r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f14185s = new b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private i f14186v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private wc.a f14187w = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WhiteLightOnlyPickerFragment.this.getActivity().onBackPressed();
        }
    }

    class c implements i {
        c() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            WhiteLightOnlyPickerFragment.this.f14180k.S(z11);
        }
    }

    class d implements wc.a {
        d() {
        }

        @Override // wc.a
        public void a(IOTResponse iOTResponse) {
            WhiteLightOnlyPickerFragment.this.re();
        }

        @Override // wc.a
        public void b(LightState lightState, boolean z11) {
            WhiteLightOnlyPickerFragment.this.f14181o.setEnabled(true);
            if (z11) {
                LightState lightStateLa = WhiteLightOnlyPickerFragment.this.la();
                if (lightStateLa != null) {
                    lightState.setBrightness(lightStateLa.getBrightness());
                }
                WhiteLightOnlyPickerFragment.this.f14183q.d(WhiteLightOnlyPickerFragment.this.f14182p, lightState);
            }
        }
    }

    class e implements DialogInterface.OnClickListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    static {
        String simpleName = WhiteLightOnlyPickerFragment.class.getSimpleName();
        f14175y = simpleName + "_TAG_SYNC_LOCATION_DIALOG";
        f14176z = simpleName + "_EXTRA_KEY_DEVICE_ID";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce(int i11) {
        if (this.f14178g.getDisplayedChild() != i11) {
            this.f14178g.showNext();
        }
    }

    private void de() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f14176z;
            if (arguments.containsKey(str)) {
                this.f14182p = this.f21517a.c().z(arguments.getString(str));
            }
        }
    }

    public static WhiteLightOnlyPickerFragment fe(String str) {
        WhiteLightOnlyPickerFragment whiteLightOnlyPickerFragment = new WhiteLightOnlyPickerFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f14176z, str);
        whiteLightOnlyPickerFragment.setArguments(bundle);
        return whiteLightOnlyPickerFragment;
    }

    private void je(View view) {
        ViewStub viewStub = (ViewStub) view.findViewById(u7.i.view_stub);
        viewStub.setLayoutResource(nb.b.a(this.f14182p).a(this.f14182p, "SUPPORTS_EFFICIENT_WHITE_LIGHT_ONLY") ? j.view_white_light_efficient_component : j.view_white_light_component);
        viewStub.inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public LightState la() {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f14182p, LightDeviceState.class);
        if (lightDeviceState != null) {
            return lightDeviceState.getLightState();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le() {
        if (la() != null) {
            ve();
        }
        xe();
        this.f14181o.setEnabled(!this.f14177f.isChecked());
        this.f14181o.b(this.f14180k.N());
    }

    private void me() {
        this.f14181o.setImageResource(nb.b.a(this.f14182p).a(this.f14182p, "SUPPORTS_EFFICIENT_WHITE_LIGHT_ONLY") ? h.white_efficient_spectrum_toggle_button : h.white_spectrum_toggle_button);
    }

    private void ne() {
        if (getView() == null) {
            return;
        }
        ((Toolbar) getView().findViewById(u7.i.toolbar)).setNavigationOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pe() {
        if (getActivity() == null || getActivity().getSupportFragmentManager() == null) {
            return;
        }
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        String str = f14175y;
        if (((SyncLocationDialogFragment) supportFragmentManager.findFragmentByTag(str)) == null) {
            SyncLocationDialogFragment.cd(getString(p.location_required_title), getString(p.location_required_text_circadian)).jd(getActivity(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        if (this.f14184r == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getActivity());
            String string = getResources().getString(p.alert_device_unreachable_title);
            String string2 = getResources().getString(p.alert_device_unreachable_message);
            builderTc.setPositiveButton(p.button_ok_uppercase, new e());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            this.f14184r = alertStyleDialogFragmentGd;
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (this.f14184r.isVisible() || this.f14184r.isAdded()) {
            return;
        }
        this.f14184r.sd(getActivity(), AbstractSmartBulbDetailFragment.class.getSimpleName());
    }

    private void ve() {
        int displayedChild = this.f14178g.getDisplayedChild();
        if (la() == null || LightMode.CIRCADIAN != la().getMode()) {
            this.f14177f.setChecked(false);
            if (1 == displayedChild) {
                this.f14178g.showNext();
                return;
            }
            return;
        }
        this.f14177f.setChecked(true);
        if (1 != displayedChild) {
            this.f14178g.showNext();
        }
    }

    private void xe() {
        this.f14180k.O(this.f14182p);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        Fragment fragmentFindFragmentByTag;
        if (i12 != -1 || i11 != SyncLocationDialogFragment.f12206p || getFragmentManager() == null || (fragmentFindFragmentByTag = getFragmentManager().findFragmentByTag(f14175y)) == null) {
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
        de();
        this.f14183q = (cd.b) this.f21517a.h().get(cd.b.class);
        View viewInflate = layoutInflater.inflate(j.fragment_white_light_only_picker, viewGroup, false);
        je(viewInflate);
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
        le();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ne();
        CheckableImageView checkableImageView = (CheckableImageView) view.findViewById(u7.i.spectrum_picker_icon);
        this.f14181o = checkableImageView;
        checkableImageView.setOnCheckedChangeListener(this.f14186v);
        me();
        CheckBox checkBox = (CheckBox) view.findViewById(u7.i.auto_white_button);
        this.f14177f = checkBox;
        checkBox.setOnClickListener(this.f14185s);
        this.f14178g = (ViewSwitcher) view.findViewById(u7.i.picker_switcher);
        this.f14179i = (AutoWhitePickerView) view.findViewById(u7.i.auto_white);
        WhiteLightComponentView whiteLightComponentView = (WhiteLightComponentView) view.findViewById(u7.i.whiteLightComponentView);
        this.f14180k = whiteLightComponentView;
        whiteLightComponentView.setSelectionListener(this.f14187w);
        this.f14180k.O(this.f14182p);
        this.f14180k.E();
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!vm.i.c(((TPFragment) WhiteLightOnlyPickerFragment.this).f21517a.i().a().g())) {
                WhiteLightOnlyPickerFragment.this.pe();
                WhiteLightOnlyPickerFragment.this.f14177f.setChecked(false);
                return;
            }
            boolean zIsChecked = WhiteLightOnlyPickerFragment.this.f14177f.isChecked();
            if (zIsChecked) {
                WhiteLightOnlyPickerFragment.this.ce(1);
            } else {
                WhiteLightOnlyPickerFragment.this.ce(0);
            }
            WhiteLightOnlyPickerFragment.this.f14179i.f(zIsChecked, WhiteLightOnlyPickerFragment.this.f14182p, new a(new b.C0358b().g(WhiteLightOnlyPickerFragment.this.f14182p).j(td0.c.o(zd0.a.s(WhiteLightOnlyPickerFragment.this.getActivity()))).i(Boolean.TRUE).f()));
        }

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
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void h(IOTResponse iOTResponse) {
                WhiteLightOnlyPickerFragment.this.le();
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
            }
        }
    }
}
