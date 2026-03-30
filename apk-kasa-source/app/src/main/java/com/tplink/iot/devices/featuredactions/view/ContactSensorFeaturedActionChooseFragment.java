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

/* JADX INFO: compiled from: ContactSensorFeaturedActionFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/ContactSensorFeaturedActionChooseFragment;", "Lcom/tplink/iot/devices/featuredactions/view/base/AbstractFeaturedActionChooseFragment;", "", "Lyq/b;", "jd", "item", "Lpf0/j;", "U7", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ContactSensorFeaturedActionChooseFragment extends AbstractFeaturedActionChooseFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f39939r = new LinkedHashMap();

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, xq.e
    public void U7(FeaturedActionChooseItem item) {
        j.h(item, "item");
        super.U7(item);
        String id2 = item.getId();
        int iHashCode = id2.hashCode();
        if (iHashCode == -1700897934) {
            if (id2.equals("FA_BuildSmartAlarm")) {
                FragmentKt.findNavController(this).navigate(R.id.action_contactSensorFeaturedActionChooseFragment_to_contactSensorFABuildSmartAlarmFragment, pd());
            }
        } else if (iHashCode == -507879236) {
            if (id2.equals("FA_SecureDoorOrWindow")) {
                FragmentKt.findNavController(this).navigate(R.id.action_contactSensorFeaturedActionChooseFragment_to_contactSensorFASecureDoorOrWindowFragment, pd());
            }
        } else if (iHashCode == 399091818 && id2.equals("FA_LightWayWhenArrivingHome")) {
            FragmentKt.findNavController(this).navigate(R.id.action_contactSensorFeaturedActionChooseFragment_to_contactSensorFALightWayWhenArrivingHomeFragment, pd());
        }
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39939r.clear();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment
    public List<FeaturedActionChooseItem> jd() {
        b bVar = b.f39979a;
        return r.l(gd(bVar.a()), gd(bVar.b()), gd(bVar.c()));
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
