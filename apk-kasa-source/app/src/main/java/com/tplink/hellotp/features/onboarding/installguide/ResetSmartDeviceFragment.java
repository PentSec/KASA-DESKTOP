package com.tplink.hellotp.features.onboarding.installguide;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.ble.KasaBleAllowActivity;
import com.tplink.hellotp.features.onboarding.softap.OBChooseCorrectVersionFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.o;
import com.tplink.hellotp.util.s;
import pn.d;
import qi.g;
import u7.j;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ResetSmartDeviceFragment extends TPFragment implements d, g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private xk.b f18987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f18988g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private qi.d f18989i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AddDeviceViewType f18990k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ResetSmartDeviceFragment.this.getActivity() == null) {
                return;
            }
            ResetSmartDeviceFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements View.OnClickListener {

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                ni.d.e(ResetSmartDeviceFragment.this.getActivity());
                ResetSmartDeviceFragment.this.j();
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AddDeviceViewType.DEViCE_SMART_SWITCH_KS200 != ResetSmartDeviceFragment.this.f18990k && AddDeviceViewType.DEViCE_SMART_DIMMER_KS220 != ResetSmartDeviceFragment.this.f18990k) {
                if (ResetSmartDeviceFragment.this.f18989i != null) {
                    ResetSmartDeviceFragment.this.f18989i.A6();
                }
            } else if (ni.d.d(ResetSmartDeviceFragment.this.getActivity())) {
                ResetSmartDeviceFragment.this.j();
            } else if (z70.b.d()) {
                ResetSmartDeviceFragment.this.startActivityForResult(new Intent(ResetSmartDeviceFragment.this.getActivity(), (Class<?>) KasaBleAllowActivity.class), 101);
            } else {
                ni.d.f(ResetSmartDeviceFragment.this.getActivity(), new a());
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18994a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f18994a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private void Cd() {
        Bundle arguments = getArguments();
        this.f18987f = (xk.b) o.c(arguments, "EXTRA_PAGE_VIEW_MODEL", xk.b.class);
        if (arguments == null || !arguments.containsKey("EXTRA_ADD_DEVICE_VIEW_TYPE")) {
            return;
        }
        this.f18990k = AddDeviceViewType.fromValue(arguments.getString("EXTRA_ADD_DEVICE_VIEW_TYPE"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(View view) {
        OBChooseCorrectVersionFragment.INSTANCE.a(this.f18990k).show(getChildFragmentManager(), OBChooseCorrectVersionFragment.f19574g);
    }

    public static ResetSmartDeviceFragment Ed(xk.b bVar) {
        Bundle bundle = new Bundle();
        o.g(bundle, "EXTRA_PAGE_VIEW_MODEL", bVar);
        ResetSmartDeviceFragment resetSmartDeviceFragment = new ResetSmartDeviceFragment();
        resetSmartDeviceFragment.setArguments(bundle);
        return resetSmartDeviceFragment;
    }

    public static ResetSmartDeviceFragment Gd(xk.b bVar, AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        o.g(bundle, "EXTRA_PAGE_VIEW_MODEL", bVar);
        bundle.putString("EXTRA_ADD_DEVICE_VIEW_TYPE", addDeviceViewType.getValue());
        ResetSmartDeviceFragment resetSmartDeviceFragment = new ResetSmartDeviceFragment();
        resetSmartDeviceFragment.setArguments(bundle);
        return resetSmartDeviceFragment;
    }

    private int Ld() {
        AddDeviceViewType addDeviceViewType = this.f18990k;
        return addDeviceViewType != null ? c.f18994a[addDeviceViewType.ordinal()] != 1 ? j.fragment_common_page_with_animation_template : j.fragment_common_page_with_svg_template : j.fragment_common_page_with_animation_template;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        qi.d dVar = this.f18989i;
        if (dVar != null) {
            dVar.A6();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 101 && i12 == -1) {
            j();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Cd();
        return layoutInflater.inflate(Ld(), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f18987f == null) {
            return;
        }
        this.f18988g = new xk.a(view);
        b.C0802b c0802bR = new b.C0802b(this.f18987f).T(new b()).R(new a());
        if (s.h(this.f18990k)) {
            c0802bR.J(new View.OnClickListener() { // from class: jj.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f80172a.Dd(view2);
                }
            });
        }
        xk.b bVarE = c0802bR.E();
        this.f18987f = bVarE;
        this.f18988g.d(bVarE);
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f18989i = dVar;
    }
}
