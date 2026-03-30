package com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.common.deviceiconview.DevicePortraitAliasView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.slot.impl.SlotInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class BaseSwapSlotsFragment extends AbstractSwapSlotsFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected List<SlotInfo> f17573r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected List<DevicePortraitAliasView> f17574s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    View.OnClickListener f17575v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    View.OnClickListener f17576w = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseSwapSlotsFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseSwapSlotsFragment.this.L6(true);
            BaseSwapSlotsFragment.this.Od();
        }
    }

    private List<SlotInfo> Ld() {
        List<SlotInfo> list = this.f17573r;
        if (list == null || list.isEmpty()) {
            return null;
        }
        SlotInfo slotInfo = this.f17573r.get(0);
        SlotInfo slotInfo2 = this.f17573r.get(1);
        Integer hwSlotIndex = slotInfo.getHwSlotIndex();
        slotInfo.setHwSlotIndex(slotInfo2.getHwSlotIndex());
        slotInfo2.setHwSlotIndex(hwSlotIndex);
        return Arrays.asList(slotInfo, slotInfo2);
    }

    private void Sd(List<SlotInfo> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            SlotInfo slotInfo = list.get(i11);
            if (slotInfo.getHwSlotIndex() != null) {
                int iIntValue = slotInfo.getHwSlotIndex().intValue();
                DeviceContext deviceContextZ = this.f21517a.c().z(slotInfo.getDeviceId());
                if (deviceContextZ != null) {
                    this.f17574s.get(iIntValue).setDeviceIconAlias(deviceContextZ, false);
                }
            }
        }
    }

    private void Wd(List<SlotInfo> list) {
        if (this.f21519c) {
            if (list == null || list.isEmpty()) {
                ce();
            } else {
                this.f17573r = list;
                Sd(list);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment
    public int Ed() {
        return j.fragment_common_page_template;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment
    public void Gd() {
        this.f17573r = new ArrayList();
        List<DeviceContext> listX = this.f21517a.c().x(this.f17571i);
        if (listX == null || listX.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < listX.size(); i11++) {
            this.f17573r.add(new SlotInfo(listX.get(i11).getDeviceId(), Integer.valueOf(i11)));
        }
        Wd(this.f17573r);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment, eh.b
    public void L6(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.b((AppCompatActivity) getActivity(), AbstractSwapSlotsFragment.f17570q);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), AbstractSwapSlotsFragment.f17570q);
            }
        }
    }

    public void Od() {
        List<SlotInfo> listLd = Ld();
        if (listLd != null) {
            getPresenter().w2(listLd, this.f21517a.c());
        }
    }

    public void ce() {
        if (getView() == null) {
            return;
        }
        Snackbar.make(getView(), getString(p.error_try_again_later), 0).show();
    }

    @Override // eh.b
    public void d2(List<SlotInfo> list) {
        L6(false);
        Wd(list);
    }

    @Override // eh.b
    public void ie(List<SlotInfo> list) {
        L6(false);
        Wd(list);
    }
}
