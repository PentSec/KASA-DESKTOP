package com.tplink.hellotp.features.device.devicedeleter;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDeviceRemovePromptFragment extends TPFragment {
    public static final String L = "SmartDeviceRemovePromptFragment";
    private static final String M = SmartDeviceRemovePromptFragment.class.getSimpleName() + "_TAG_ERROR_DIALOG";
    private String B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f14848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f14849g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AlertStyleDialogFragment f14850i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ButtonWithProgress f14851k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextViewPlus f14852o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextViewPlus f14853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextViewPlus f14854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextViewPlus f14855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextViewPlus f14856s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextViewPlus f14857v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f14858w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f14859x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f14860y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AppManager f14861z;
    private boolean A = false;
    private View.OnClickListener H = new a();
    private Runnable I = new b();

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicedeleter.SmartDeviceRemovePromptFragment$a$a, reason: collision with other inner class name */
        class C0271a implements d.a {
            C0271a() {
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            public void N9() {
                SmartDeviceRemovePromptFragment.this.je(cn.f.f2107r.intValue() + cn.f.f2106q.intValue());
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            public void jc(IOTResponse iOTResponse, Object obj) {
                SmartDeviceRemovePromptFragment.this.f14851k.c(false);
                if (SmartDeviceRemovePromptFragment.this.f14850i == null && SmartDeviceRemovePromptFragment.this.getActivity() != null) {
                    String string = SmartDeviceRemovePromptFragment.this.getString(p.unable_to_connect_to_server_title);
                    String string2 = SmartDeviceRemovePromptFragment.this.getString(p.error_server_connection_failed);
                    AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(SmartDeviceRemovePromptFragment.this.getContext());
                    SmartDeviceRemovePromptFragment.this.f14850i = AlertStyleDialogFragment.gd(string, string2, builderTc);
                }
                if (SmartDeviceRemovePromptFragment.this.f14850i == null || SmartDeviceRemovePromptFragment.this.f14850i.isVisible() || SmartDeviceRemovePromptFragment.this.getActivity() == null) {
                    return;
                }
                SmartDeviceRemovePromptFragment.this.f14850i.sd(SmartDeviceRemovePromptFragment.this.getActivity(), SmartDeviceRemovePromptFragment.M);
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            public void v1() {
                SmartDeviceRemovePromptFragment.this.f14851k.c(false);
                if (SmartDeviceRemovePromptFragment.this.getActivity() != null) {
                    w00.a.i(SmartDeviceRemovePromptFragment.this.getActivity());
                }
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmartDeviceRemovePromptFragment.this.f14848f == null) {
                r.b(SmartDeviceRemovePromptFragment.L, "Device Context is null");
            } else if (SmartDeviceRemovePromptFragment.this.A) {
                i00.b.a().c(SmartDeviceRemovePromptFragment.this.B);
            } else {
                SmartDeviceRemovePromptFragment.this.f14851k.c(true);
                SmartDeviceRemovePromptFragment.this.f14849g.a(SmartDeviceRemovePromptFragment.this.f14848f).a(SmartDeviceRemovePromptFragment.this.f14848f, new C0271a());
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDeviceRemovePromptFragment.this.f14861z.getDiscoveryManager().B(Boolean.FALSE);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14865a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f14865a = iArr;
            try {
                iArr[DeviceType.SMART_SWITCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14865a[DeviceType.SMART_DIMMER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14865a[DeviceType.SMART_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void Sd() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_PARENT_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f14848f = this.f21517a.c().z(string);
            }
            this.B = getArguments().getString("EXTRA_KEY_DEVICE_ID");
        }
        if (this.f14848f == null) {
            this.f14848f = new DeviceContextImpl();
        }
    }

    private void Wd() {
        DeviceContext deviceContext = this.f14848f;
        if (deviceContext != null) {
            String model = deviceContext.getModel();
            if (!TextUtils.isEmpty(model)) {
                model.hashCode();
                switch (model) {
                    case "EP40":
                    case "EP40A":
                    case "HS107":
                    case "KP400":
                        de(getString(p.smart_plug), true);
                        break;
                    case "KL400L5":
                    case "KL420L5":
                    case "KL430":
                    case "KL400L10":
                        de(getString(p.light_strip), false);
                        break;
                    case "HS300":
                    case "KP303":
                        de(getString(p.smart_power_strip), true);
                        break;
                    case "KP200":
                        de(getString(p.smart_outlet), true);
                        break;
                }
                return;
            }
            int i11 = c.f14865a[DeviceType.getDeviceTypeFrom(this.f14848f).ordinal()];
            if (i11 == 1) {
                de(getString(p.smart_switch), false);
                return;
            }
            if (i11 == 2) {
                de(getString(p.smart_dimmer), false);
            } else if (i11 != 3) {
                de(getString(p.smart_plug), false);
            } else {
                de(getString(p.smart_bulb), false);
            }
        }
    }

    public static SmartDeviceRemovePromptFragment ce(DeviceContext deviceContext) {
        SmartDeviceRemovePromptFragment smartDeviceRemovePromptFragment = new SmartDeviceRemovePromptFragment();
        String strJ = td0.b.j(deviceContext);
        if (TextUtils.isEmpty(strJ)) {
            strJ = deviceContext.getDeviceId();
        }
        Bundle bundle = new Bundle();
        if (deviceContext != null) {
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        }
        bundle.putString("EXTRA_KEY_PARENT_DEVICE_ID", strJ);
        smartDeviceRemovePromptFragment.setArguments(bundle);
        return smartDeviceRemovePromptFragment;
    }

    private void de(String str, boolean z11) {
        this.f14852o.setText(getString(p.smart_device_remove_title, str));
        this.f14857v.setText(getString(p.smart_device_remove_desc, str));
        this.f14853p.setText(getString(p.smart_device_remove_detail_1, str));
        this.f14854q.setText(p.smart_device_remove_detail_2);
        if (z11) {
            this.f14855r.setText(getString(p.smart_device_remove_detail_3, str));
        } else if (this.f14848f != null) {
            this.f14855r.setText(p.smart_plug_kp125_remove_detail_3);
            this.f14856s.setVisibility(4);
            this.f14859x.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void je(long j11) {
        if (this.f14860y == null) {
            this.f14860y = new Handler();
        }
        this.f14860y.removeCallbacks(this.I);
        this.f14861z.getDiscoveryManager().B(Boolean.TRUE);
        this.f14860y.postDelayed(this.I, j11);
    }

    public void fe(boolean z11) {
        this.A = z11;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f14849g = (d) this.f21517a.h().get(d.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_smart_plug_two_outlet_remove_prompt, viewGroup, false);
        this.f14861z = this.f21517a.c();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Sd();
        this.f14852o = (TextViewPlus) view.findViewById(i.text_title);
        this.f14857v = (TextViewPlus) view.findViewById(i.text_desc);
        this.f14853p = (TextViewPlus) view.findViewById(i.text_bullet_one_text);
        this.f14854q = (TextViewPlus) view.findViewById(i.text_bullet_two_text);
        this.f14855r = (TextViewPlus) view.findViewById(i.text_bullet_three_text);
        this.f14856s = (TextViewPlus) view.findViewById(i.text_bullet_four_text);
        this.f14858w = view.findViewById(i.image_bullet_three_icon);
        this.f14859x = view.findViewById(i.image_bullet_four_icon);
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(i.button_delete_device);
        this.f14851k = buttonWithProgress;
        buttonWithProgress.setOnClickListener(this.H);
        Wd();
    }
}
