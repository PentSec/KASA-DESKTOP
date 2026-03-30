package com.tplink.hellotp.features.device.devicepicker;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.smarthome.model.PortraitManager;
import java.util.List;
import u7.f;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDevicePickerFragment<T> extends TPFragment implements tn.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Toolbar f15240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected RecyclerView f15241g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected RecyclerView.LayoutManager f15242i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected AbstractDevicePickerAdapter f15243k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected List<wd.a> f15244o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected ButtonWithProgressView f15245p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected d f15246q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected DeviceImageResolver f15247r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected View.OnClickListener f15248s = new b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected View.OnClickListener f15249v = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDevicePickerFragment.this.getActivity().finish();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!AbstractDevicePickerFragment.this.f15245p.isEnabled() || AbstractDevicePickerFragment.this.f15243k.o() == null) {
                return;
            }
            AbstractDevicePickerFragment abstractDevicePickerFragment = AbstractDevicePickerFragment.this;
            abstractDevicePickerFragment.f15246q.D9(abstractDevicePickerFragment.f15243k.o());
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDevicePickerFragment.this.Cd(true);
        }
    }

    public interface d {
        void D9(wd.a aVar);
    }

    abstract AbstractDevicePickerAdapter Ad();

    protected void Cd(boolean z11) {
        Resources resources;
        int i11;
        this.f15245p.setEnabled(z11);
        ButtonWithProgressView buttonWithProgressView = this.f15245p;
        if (z11) {
            resources = getResources();
            i11 = f.theme_lt_blue;
        } else {
            resources = getResources();
            i11 = f.pinkish_grey;
        }
        buttonWithProgressView.setBackgroundColor(resources.getColor(i11));
    }

    protected void Dd() {
        Toolbar toolbar = this.f15240f;
        if (toolbar != null) {
            toolbar.setNavigationIcon(h.close);
            this.f15240f.setNavigationOnClickListener(new a());
        }
    }

    @Override // tn.a
    public int K() {
        return i.save_button;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof d)) {
            throw new IllegalArgumentException("Activity need to implement DevicePickerInterface");
        }
        this.f15246q = (d) activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_device_picker, viewGroup, false);
        this.f21518b = viewInflate;
        this.f15240f = (Toolbar) viewInflate.findViewById(i.toolbar);
        Dd();
        this.f15247r = new DeviceImageResolver(PortraitManager.D(getActivity()), getResources(), getActivity());
        RecyclerView recyclerView = (RecyclerView) this.f21518b.findViewById(i.recycler_view);
        this.f15241g = recyclerView;
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.f15242i = linearLayoutManager;
        this.f15241g.setLayoutManager(linearLayoutManager);
        this.f15241g.addItemDecoration(new DividerItemDecoration(getActivity(), 1));
        this.f15244o = td(ud());
        AbstractDevicePickerAdapter abstractDevicePickerAdapterAd = Ad();
        this.f15243k = abstractDevicePickerAdapterAd;
        abstractDevicePickerAdapterAd.s(this.f15249v);
        this.f15241g.setAdapter(this.f15243k);
        this.f15245p = (ButtonWithProgressView) this.f21518b.findViewById(i.save_button);
        Cd(this.f15243k.o() != null);
        this.f15245p.setOnClickListener(this.f15248s);
        if (this.f15243k.n() != -1) {
            this.f15241g.scrollToPosition(this.f15243k.n());
        }
        return this.f21518b;
    }

    abstract List<wd.a> td(List<T> list);

    abstract List<T> ud();

    protected String yd(String str) {
        return (getArguments() == null || !getArguments().containsKey(str)) ? "" : getArguments().getString(str);
    }
}
