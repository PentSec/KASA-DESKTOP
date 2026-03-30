package com.tplink.iot.devices.featuredactions.view;

import android.view.View;
import androidx.navigation.fragment.FragmentKt;
import com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import yq.FeaturedActionChooseItem;

/* JADX INFO: compiled from: HubFeaturedActionFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/HubFeaturedActionChooseFragment;", "Lcom/tplink/iot/devices/featuredactions/view/base/AbstractFeaturedActionChooseFragment;", "", "Lyq/b;", "jd", "item", "Lpf0/j;", "U7", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubFeaturedActionChooseFragment extends AbstractFeaturedActionChooseFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f39956r = new LinkedHashMap();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, xq.e
    public void U7(FeaturedActionChooseItem item) {
        j.h(item, "item");
        super.U7(item);
        String id2 = item.getId();
        switch (id2.hashCode()) {
            case -507879236:
                if (id2.equals("FA_SecureDoorOrWindow")) {
                    FragmentKt.findNavController(this).navigate(R.id.action_hubFeaturedActionChooseFragment_to_hubFASecureDoorOrWindowFragment, pd());
                    break;
                }
                break;
            case -430752909:
                if (id2.equals("FA_BuildNeedHelpButton")) {
                    FragmentKt.findNavController(this).navigate(R.id.action_hubFeaturedActionChooseFragment_to_hubFABuildNeedHelpButtonFragment, pd());
                    break;
                }
                break;
            case 275394800:
                if (id2.equals("FA_BuildSmartDoorbell")) {
                    FragmentKt.findNavController(this).navigate(R.id.action_hubFeaturedActionChooseFragment_to_hubFABuildSmartDoorbellFragment, pd());
                    break;
                }
                break;
            case 440898213:
                if (id2.equals("FA_PersonDetectionAlarm")) {
                    FragmentKt.findNavController(this).navigate(R.id.action_hubFeaturedActionChooseFragment_to_hubFAPersonDetectionAlarmFragment, pd());
                    break;
                }
                break;
            case 452069246:
                if (id2.equals("FA_SleepWithPeaceOfMind")) {
                    FragmentKt.findNavController(this).navigate(R.id.action_hubFeaturedActionChooseFragment_to_hubFASleepWithPeaceOfMindFragment, pd());
                    break;
                }
                break;
            case 1470499362:
                if (id2.equals("FA_LeaveHomeWithConfidence")) {
                    FragmentKt.findNavController(this).navigate(R.id.action_hubFeaturedActionChooseFragment_to_hubFALeaveHomeWithConfidenceFragment, pd());
                    break;
                }
                break;
        }
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39956r.clear();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment
    public List<FeaturedActionChooseItem> jd() {
        c cVar = c.f40000a;
        List<FeaturedActionChooseItem> listN = r.n(gd(cVar.c()), gd(cVar.f()), gd(cVar.e()), gd(cVar.b()), gd(cVar.a()));
        if (qd().m0()) {
            listN.add(gd(cVar.d()));
        }
        return listN;
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
