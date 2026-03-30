package com.tplink.hellotp.features.device.devicelist.item.groups;

import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import g80.e;
import x7.i;

/* JADX INFO: compiled from: MixGroupsListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupRepository f15063b = (GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class);

    public c(i iVar) {
    }

    public boolean D8(String str, boolean z11) {
        if (E8(str)) {
            if (z11 && C8()) {
                B8().m2();
            }
            return true;
        }
        GroupInfo groupInfoH = this.f15063b.H(str);
        if (e.t(groupInfoH)) {
            if (z11 && C8()) {
                B8().og(true);
            }
            return true;
        }
        if (e.B(groupInfoH) && z11 && C8()) {
            B8().og(false);
        }
        return false;
    }

    public boolean E8(String str) {
        GroupInfo groupInfoH = this.f15063b.H(str);
        return groupInfoH == null || groupInfoH.getThings() == null || groupInfoH.getThings().size() == 0;
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.groups.a
    public void r4(String str) {
        if (D8(str, false)) {
            return;
        }
        this.f15063b.k0(str, false);
        if (B8() != null) {
            B8().X8();
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.groups.a
    public void z8(String str) {
        if (D8(str, false)) {
            return;
        }
        this.f15063b.k0(str, true);
        if (B8() != null) {
            B8().X8();
        }
    }
}
