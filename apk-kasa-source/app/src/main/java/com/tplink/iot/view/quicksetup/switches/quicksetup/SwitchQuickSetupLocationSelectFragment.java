package com.tplink.iot.view.quicksetup.switches.quicksetup;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.FragmentSubGSetupLocationSelectBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchButton;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: SwitchQuickSetupLocationSelectFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000bH\u0016R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/SwitchQuickSetupLocationSelectFragment;", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchQuickSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubGSetupLocationSelectBinding;", "Lpf0/j;", "ud", "initView", "Cd", "td", "Ad", "qd", "rd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onDestroyView", "v", "onClick", "", "Lcom/tplink/iot/cloud/bean/family/common/RoomInfo;", "o", "Lpf0/f;", "sd", "()Ljava/util/List;", "mRoomList", "", "p", "I", "mSelectPos", "", "q", "Ljava/lang/String;", "mSelectLocation", "", "r", "Z", "isFirstSetRoom", "getLayoutId", "()I", "layoutId", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchQuickSetupLocationSelectFragment extends SwitchQuickSetupBaseFragment<FragmentSubGSetupLocationSelectBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mSelectPos;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f56777s = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f mRoomList = kotlin.b.b(new yf0.a<List<? extends RoomInfo>>() { // from class: com.tplink.iot.view.quicksetup.switches.quicksetup.SwitchQuickSetupLocationSelectFragment$mRoomList$2
        {
            super(0);
        }

        @Override // yf0.a
        public final List<? extends RoomInfo> invoke() {
            List<RoomInfo> listG0 = this.this$0.Zc().G0();
            return listG0 == null ? r.i() : listG0;
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String mSelectLocation = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isFirstSetRoom = true;

    private final void Ad() {
        cd().R0(this.mSelectLocation);
        cd().B0();
        if (this.isFirstSetRoom) {
            this.isFirstSetRoom = false;
            Zc().w2(this.mSelectLocation, r.l(cd().g0(SwitchButton.FIRST), cd().g0(SwitchButton.SECOND)));
        }
        qd();
        cd().c0();
    }

    private final void Cd() {
        cd().x0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.quicksetup.switches.quicksetup.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchQuickSetupLocationSelectFragment.Dd(this.f56792a, (p20.a) obj);
            }
        });
        cd().w0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.quicksetup.switches.quicksetup.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchQuickSetupLocationSelectFragment.Ed(this.f56793a, (Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(SwitchQuickSetupLocationSelectFragment this$0, p20.a aVar) {
        Boolean bool;
        j.h(this$0, "this$0");
        if (aVar == null || (bool = (Boolean) aVar.a()) == null) {
            return;
        }
        this$0.rd();
        if (bool.booleanValue()) {
            this$0.Uc();
        } else {
            f0.B(this$0.getActivity(), R.string.common_operation_failed, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(SwitchQuickSetupLocationSelectFragment this$0, Integer it) {
        j.h(this$0, "this$0");
        TextView textView = this$0.getMBinding().f35334f;
        j.g(textView, "mBinding.tvContinue");
        j.g(it, "it");
        textView.setVisibility(it.intValue() > 0 ? 0 : 8);
    }

    private final void initView() {
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(getActivity(), sd(), this.mSelectPos);
        roomLocationAdapter.q(new qp.e() { // from class: com.tplink.iot.view.quicksetup.switches.quicksetup.e
            @Override // qp.e
            public final void c(View view, int i11) {
                SwitchQuickSetupLocationSelectFragment.yd(this.f56794a, view, i11);
            }
        });
        getMBinding().f35330b.setLayoutManager(new LinearLayoutManager(getActivity()));
        getMBinding().f35330b.setAdapter(roomLocationAdapter);
    }

    private final void qd() {
        View view = getMBinding().f35333e;
        j.g(view, "mBinding.maskView");
        z.x(view);
        getMBinding().f35334f.setEnabled(false);
    }

    private final void rd() {
        View view = getMBinding().f35333e;
        j.g(view, "mBinding.maskView");
        z.v(view);
        getMBinding().f35329a.h();
        getMBinding().f35334f.setEnabled(true);
    }

    private final List<RoomInfo> sd() {
        return (List) this.mRoomList.getValue();
    }

    private final void td() {
        if (ky.b.a(sd().size())) {
            ky.b.b(getContext());
            return;
        }
        cd().R0(this.mSelectLocation);
        h2 mStepShowCallback = getMStepShowCallback();
        if (mStepShowCallback != null) {
            mStepShowCallback.Od("SwitchQuickSetupLocationCustomFragment", null);
        }
    }

    private final void ud() {
        if (!sd().isEmpty()) {
            Iterator<RoomInfo> it = sd().iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                } else if (j.c(it.next().getName(), cd().r0())) {
                    break;
                } else {
                    i11++;
                }
            }
            this.mSelectPos = i11 != -1 ? i11 : 0;
            String name = sd().get(this.mSelectPos).getName();
            j.g(name, "mRoomList[mSelectPos].name");
            this.mSelectLocation = name;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(SwitchQuickSetupLocationSelectFragment this$0, View view, int i11) {
        j.h(this$0, "this$0");
        if (i11 >= this$0.sd().size()) {
            this$0.td();
            return;
        }
        String name = this$0.sd().get(i11).getName();
        j.g(name, "mRoomList[position].name");
        this$0.mSelectLocation = name;
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56777s.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_setup_location_select;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.btn_bottom) {
            Ad();
        } else if (id2 == R.id.img_back) {
            Zc().z2(TDPDefine.TDP_SERVER_PORT);
        } else {
            if (id2 != R.id.tv_continue) {
                return;
            }
            Uc();
        }
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        cd().T();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ud();
        initView();
        Cd();
    }
}
