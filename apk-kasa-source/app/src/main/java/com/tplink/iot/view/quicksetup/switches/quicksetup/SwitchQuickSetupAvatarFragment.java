package com.tplink.iot.view.quicksetup.switches.quicksetup;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.iot.adapter.quicksetup.IoTIconAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.ActivityQsPlugIconSelectIconBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchButton;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SwitchQuickSetupAvatarFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\nH\u0016R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/SwitchQuickSetupAvatarFragment;", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchQuickSetupBaseFragment;", "Lcom/tplink/iot/databinding/ActivityQsPlugIconSelectIconBinding;", "Lpf0/j;", "kd", "pd", "", "gd", "qd", "jd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "", "Lqp/d;", "o", "Ljava/util/List;", "mAvatarSelectBeanList", "Lcom/tplink/iot/adapter/quicksetup/IoTIconAdapter;", "p", "Lcom/tplink/iot/adapter/quicksetup/IoTIconAdapter;", "mAvatarAdapter", "getLayoutId", "()I", "layoutId", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchQuickSetupAvatarFragment extends SwitchQuickSetupBaseFragment<ActivityQsPlugIconSelectIconBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private IoTIconAdapter mAvatarAdapter;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56763q = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<qp.d> mAvatarSelectBeanList = new ArrayList();

    private final int gd() {
        String strF0 = cd().f0(getMButton());
        Iterator<qp.d> it = this.mAvatarSelectBeanList.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (j.c(it.next().a(), strF0)) {
                break;
            }
            i11++;
        }
        if (i11 != -1) {
            return i11;
        }
        return 0;
    }

    private final void jd() {
        List<RoomInfo> listG0 = Zc().G0();
        if (listG0 == null || listG0.isEmpty()) {
            h2 mStepShowCallback = getMStepShowCallback();
            if (mStepShowCallback != null) {
                mStepShowCallback.Od("SwitchQuickSetupLocationCustomFragment", null);
                return;
            }
            return;
        }
        h2 mStepShowCallback2 = getMStepShowCallback();
        if (mStepShowCallback2 != null) {
            mStepShowCallback2.Od("SwitchQuickSetupLocationSelectFragment", null);
        }
    }

    private final void kd() {
        List<qp.d> list = this.mAvatarSelectBeanList;
        List<String> listI = EnumSwitchAvatarType.INSTANCE.i();
        ArrayList arrayList = new ArrayList(s.s(listI, 10));
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(new qp.d((String) it.next(), false));
        }
        list.addAll(arrayList);
        this.mAvatarSelectBeanList.get(0).d(true);
    }

    private final void pd() {
        this.mAvatarAdapter = new IoTIconAdapter(this.mAvatarSelectBeanList, EnumDeviceType.TAPO_SWITCH, Zc().J0().value());
        getMBinding().f28920b.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        getMBinding().f28920b.setAdapter(this.mAvatarAdapter);
        IoTIconAdapter ioTIconAdapter = this.mAvatarAdapter;
        if (ioTIconAdapter != null) {
            ioTIconAdapter.t(gd());
        }
    }

    private final void qd() {
        getMBinding().f28919a.h();
        SwitchQuickSetupViewModel switchQuickSetupViewModelCd = cd();
        SwitchButton mButton = getMButton();
        IoTIconAdapter ioTIconAdapter = this.mAvatarAdapter;
        String strP = ioTIconAdapter != null ? ioTIconAdapter.p() : null;
        if (strP == null) {
            strP = EnumSwitchAvatarType.SWITCH_S220.getValue();
        }
        switchQuickSetupViewModelCd.F0(mButton, strP);
        if (getMButton() != SwitchButton.FIRST) {
            jd();
            return;
        }
        h2 mStepShowCallback = getMStepShowCallback();
        if (mStepShowCallback != null) {
            mStepShowCallback.Od("SwitchQuickSetupGuideFragment", SwitchQuickSetupBaseFragment.INSTANCE.a(SwitchButton.SECOND));
        }
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56763q.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public int getLayoutId() {
        return R.layout.activity_qs_plug_icon_select_icon;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.btn_bottom) {
            qd();
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            Zc().z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        ActivityQsPlugIconSelectIconBinding mBinding = getMBinding();
        mBinding.f28921c.setOnClickListener(this);
        mBinding.f28919a.setOnClickListener(this);
        mBinding.f28923e.setText(R.string.switch_qs_avatar_title);
        kd();
        pd();
    }
}
