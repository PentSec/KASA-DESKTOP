package com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import eh.a;
import eh.b;
import eh.c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSwapSlotsFragment extends AbstractMvpFragment<b, a> implements b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f17568o = "AbstractSwapSlotsFragment";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f17569p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static final String f17570q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected DeviceContext f17571i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected xk.a f17572k;

    static {
        String simpleName = AbstractSwapSlotsFragment.class.getSimpleName();
        f17569p = simpleName + ".EXTRA_KEY_PARENT_DEVICE_ID";
        f17570q = simpleName + ".TAG_PROGRESS_DIALOG";
    }

    private void Dd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17569p;
            if (arguments.containsKey(str)) {
                this.f17571i = this.f21517a.c().z(getArguments().getString(str));
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        Dd();
        return new c(this.f17571i, td0.c.o(zd0.a.t(this.f21517a)));
    }

    public abstract int Ed();

    public abstract void Gd();

    @Override // eh.b
    public void L6(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), f17570q, true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), f17570q);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(Ed(), viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Gd();
        if (getPresenter() != null) {
            getPresenter().I7();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f17572k = new xk.a(view);
    }
}
