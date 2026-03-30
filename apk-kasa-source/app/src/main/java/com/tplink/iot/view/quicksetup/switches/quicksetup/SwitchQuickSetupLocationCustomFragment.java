package com.tplink.iot.view.quicksetup.switches.quicksetup;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.FragmentSubGSetupLocationCustomBinding;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchButton;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SwitchQuickSetupLocationCustomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001'B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u001a\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\u0012\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/SwitchQuickSetupLocationCustomFragment;", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchQuickSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubGSetupLocationCustomBinding;", "Lcom/tplink/iot/widget/FlowTagLayout$c;", "Lpf0/j;", "initView", "yd", "Ljava/util/ArrayList;", "", "td", "ud", "rd", "sd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onResume", "v", "onClick", "onDestroyView", "tag", "gc", "", "o", "Ljava/lang/CharSequence;", "mCustomLocation", "", "p", "Z", "isFirstSetRoom", "", "getLayoutId", "()I", "layoutId", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchQuickSetupLocationCustomFragment extends SwitchQuickSetupBaseFragment<FragmentSubGSetupLocationCustomBinding> implements FlowTagLayout.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56770q = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private CharSequence mCustomLocation = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isFirstSetRoom = true;

    /* JADX INFO: compiled from: SwitchQuickSetupLocationCustomFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J(\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/quicksetup/switches/quicksetup/SwitchQuickSetupLocationCustomFragment$b", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Lpf0/j;", "afterTextChanged", "", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            j.h(s11, "s");
            byte[] bytes = s11.toString().getBytes(kotlin.text.d.UTF_8);
            j.g(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length > 64) {
                s11.delete(SwitchQuickSetupLocationCustomFragment.this.mCustomLocation.length() - 1, SwitchQuickSetupLocationCustomFragment.this.mCustomLocation.length());
                SwitchQuickSetupLocationCustomFragment.kd(SwitchQuickSetupLocationCustomFragment.this).f35312b.setText(s11);
                SwitchQuickSetupLocationCustomFragment.kd(SwitchQuickSetupLocationCustomFragment.this).f35312b.setSelection(s11.length());
            }
            SwitchQuickSetupLocationCustomFragment.kd(SwitchQuickSetupLocationCustomFragment.this).f35311a.setEnabled(!TextUtils.isEmpty(s11));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
            SwitchQuickSetupLocationCustomFragment.this.mCustomLocation = s11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(SwitchQuickSetupLocationCustomFragment this$0, p20.a aVar) {
        Boolean bool;
        j.h(this$0, "this$0");
        if (aVar == null || (bool = (Boolean) aVar.a()) == null) {
            return;
        }
        this$0.sd();
        if (bool.booleanValue()) {
            this$0.Uc();
        } else {
            f0.B(this$0.getActivity(), R.string.common_operation_failed, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(SwitchQuickSetupLocationCustomFragment this$0, Integer it) {
        j.h(this$0, "this$0");
        TextView textView = this$0.getMBinding().f35318i;
        j.g(textView, "mBinding.tvContinue");
        j.g(it, "it");
        textView.setVisibility(it.intValue() > 0 ? 0 : 8);
    }

    private final void initView() {
        getMBinding().f35311a.setEnabled(false);
        getMBinding().f35312b.f(new b());
        getMBinding().f35312b.m();
        getMBinding().f35313c.setFlowTagLayout(td(), this);
    }

    public static final /* synthetic */ FragmentSubGSetupLocationCustomBinding kd(SwitchQuickSetupLocationCustomFragment switchQuickSetupLocationCustomFragment) {
        return switchQuickSetupLocationCustomFragment.getMBinding();
    }

    private final void rd() {
        View view = getMBinding().f35317g;
        j.g(view, "mBinding.maskView");
        z.x(view);
        getMBinding().f35318i.setEnabled(false);
    }

    private final void sd() {
        View view = getMBinding().f35317g;
        j.g(view, "mBinding.maskView");
        z.v(view);
        getMBinding().f35311a.h();
        getMBinding().f35318i.setEnabled(true);
    }

    private final ArrayList<String> td() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    private final void ud() {
        com.tplink.iot.view.quicksetup.base.j.O(getActivity());
        cd().R0(this.mCustomLocation.toString());
        cd().B0();
        if (this.isFirstSetRoom) {
            this.isFirstSetRoom = false;
            Zc().w2(this.mCustomLocation.toString(), r.l(cd().g0(SwitchButton.FIRST), cd().g0(SwitchButton.SECOND)));
        }
        rd();
        cd().c0();
    }

    private final void yd() {
        cd().x0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.quicksetup.switches.quicksetup.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchQuickSetupLocationCustomFragment.Ad(this.f56783a, (p20.a) obj);
            }
        });
        cd().w0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.quicksetup.switches.quicksetup.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchQuickSetupLocationCustomFragment.Cd(this.f56784a, (Integer) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56770q.clear();
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        q.q(getMBinding().f35312b, str);
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_setup_location_custom;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.btn_bottom) {
            ud();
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

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        com.tplink.iot.view.quicksetup.base.j.u0(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        initView();
        yd();
    }
}
