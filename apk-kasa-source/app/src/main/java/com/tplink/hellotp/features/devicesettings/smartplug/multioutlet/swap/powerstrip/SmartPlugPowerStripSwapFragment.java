package com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment;
import com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.slot.impl.SlotInfo;
import fh.c;
import java.util.ArrayList;
import java.util.List;
import pn.d;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugPowerStripSwapFragment extends AbstractSwapSlotsFragment implements c, d {
    private ImageView A;
    private com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RecyclerView f17591r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SmartPlugPowerStripSwapAdapter f17592s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ItemTouchHelper f17593v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ImageView f17596y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f17597z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f17594w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<SlotInfo> f17595x = new ArrayList();
    View.OnClickListener H = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmartPlugPowerStripSwapFragment.this.getActivity() != null) {
                SmartPlugPowerStripSwapFragment.this.getActivity().onBackPressed();
            }
        }
    }

    private boolean Ld(List<SlotInfo> list, List<SlotInfo> list2) {
        return list.containsAll(list2) && list2.containsAll(list);
    }

    public static SmartPlugPowerStripSwapFragment Od(DeviceContext deviceContext) {
        SmartPlugPowerStripSwapFragment smartPlugPowerStripSwapFragment = new SmartPlugPowerStripSwapFragment();
        Bundle bundle = new Bundle();
        bundle.putString(AbstractSwapSlotsFragment.f17569p, deviceContext.getDeviceId());
        smartPlugPowerStripSwapFragment.setArguments(bundle);
        return smartPlugPowerStripSwapFragment;
    }

    private void Sd(DeviceContext deviceContext) {
        ImageView imageView = this.f17596y;
        a.Companion companion = com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a.INSTANCE;
        imageView.setImageDrawable(companion.b(getContext(), deviceContext));
        this.f17597z.setImageDrawable(this.B.a(getContext(), deviceContext));
        this.A.setImageDrawable(companion.a(getContext(), deviceContext));
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment
    public int Ed() {
        return j.fragment_multi_outlet_swap;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment
    public void Gd() {
        List<DeviceContext> listX = this.f21517a.c().x(this.f17571i);
        if (listX == null || listX.isEmpty()) {
            return;
        }
        this.f17592s.q(listX);
        this.f17592s.notifyDataSetChanged();
    }

    @Override // fh.c
    public void H5(RecyclerView.ViewHolder viewHolder) {
        this.f17593v.startDrag(viewHolder);
    }

    public boolean Wd() {
        List<DeviceContext> listN = this.f17592s.n();
        ArrayList arrayList = new ArrayList();
        if (listN == null || listN.isEmpty()) {
            return true;
        }
        for (int i11 = 0; i11 < listN.size(); i11++) {
            arrayList.add(new SlotInfo(listN.get(i11).getDeviceId(), Integer.valueOf(i11)));
        }
        if (Ld(this.f17595x, arrayList)) {
            return false;
        }
        getPresenter().w2(arrayList, this.f21517a.c());
        return true;
    }

    public void ce() {
        if (getView() == null || getActivity() == null) {
            return;
        }
        Snackbar.make(getView(), getString(p.error_try_again_later), 0).show();
        getActivity().onBackPressed();
    }

    @Override // eh.b
    public void d2(List<SlotInfo> list) {
        if (this.f21519c) {
            this.f17594w = false;
            L6(false);
            if (list != null) {
                getActivity().onBackPressed();
            } else {
                ce();
            }
        }
    }

    @Override // eh.b
    public void ie(List<SlotInfo> list) {
        if (this.f21519c) {
            L6(false);
            if (list == null || list.isEmpty()) {
                return;
            }
            this.f17595x = list;
            Gd();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (getPresenter() != null && this.f17594w) {
            if (Wd()) {
                L6(true);
            } else {
                this.f17594w = false;
            }
        }
        return this.f17594w;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.B = (com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a) this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a.class);
        this.f17572k.d(new b.C0802b().f0(getString(p.device_settings_reorder_title)).c0(getString(p.device_settings_reorder_message)).S(h.ic_arrow_back).R(this.H).E());
        this.f17591r = (RecyclerView) view.findViewById(i.child_plug_recycler_view);
        SmartPlugPowerStripSwapAdapter smartPlugPowerStripSwapAdapter = new SmartPlugPowerStripSwapAdapter(getResources(), new ArrayList(), this);
        this.f17592s = smartPlugPowerStripSwapAdapter;
        this.f17591r.setAdapter(smartPlugPowerStripSwapAdapter);
        this.f17591r.addItemDecoration(new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20));
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new SimpleItemTouchHelperCallback(this.f17592s));
        this.f17593v = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f17591r);
        this.f17596y = (ImageView) view.findViewById(i.image_top_power_strip);
        this.f17597z = (ImageView) view.findViewById(i.image_middle_power_strip);
        this.A = (ImageView) view.findViewById(i.image_bottom_power_strip);
        Sd(this.f17571i);
    }
}
