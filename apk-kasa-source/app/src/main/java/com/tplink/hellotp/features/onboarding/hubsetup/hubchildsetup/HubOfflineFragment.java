package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.fragment.TPFragment;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class HubOfflineFragment extends TPFragment implements gj.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f18901k = "HubOfflineFragment";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f18902o = HubOfflineFragment.class.getSimpleName() + ".ADD_DEVICE_VIEW_TYPE";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static AddDeviceViewType f18903p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gj.b f18904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    View.OnClickListener f18905g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View.OnClickListener f18906i = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HubOfflineFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (HubOfflineFragment.this.f18904f != null) {
                HubOfflineFragment.this.f18904f.p();
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18909a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f18909a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18909a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static HubOfflineFragment Ad(AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString(f18902o, addDeviceViewType.getValue());
        HubOfflineFragment hubOfflineFragment = new HubOfflineFragment();
        hubOfflineFragment.setArguments(bundle);
        return hubOfflineFragment;
    }

    private String yd() {
        int i11 = c.f18909a[f18903p.ordinal()];
        if (i11 == 1) {
            return "svg/onboarding/kc300_hub_offline.svg";
        }
        if (i11 != 2) {
            return null;
        }
        return "svg/installguide/hubdevice/kh310/kh310_hub_offline.svg";
    }

    @Override // gj.c
    public void P6(gj.b bVar) {
        this.f18904f = bVar;
    }

    @Override // gj.c
    public String f() {
        return f18901k;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ud();
        new xk.a(view).d(new b.C0802b().f0(getString(p.kc300_hub_offline_title)).c0(getString(p.kc300_hub_offline_msg)).G(h.ic_arrow_back).W(yd()).L(getString(p.button_exit_setup)).K(j.widget_style_link_text_button_negative).J(this.f18906i).R(this.f18905g).E());
    }

    public void ud() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f18902o;
            if (arguments.containsKey(str)) {
                f18903p = AddDeviceViewType.fromValue(getArguments().getString(str));
                return;
            }
        }
        f18903p = AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD;
    }
}
