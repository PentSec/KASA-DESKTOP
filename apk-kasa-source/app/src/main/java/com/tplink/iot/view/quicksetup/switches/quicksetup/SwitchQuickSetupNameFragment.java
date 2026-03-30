package com.tplink.iot.view.quicksetup.switches.quicksetup;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.StringRes;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.FragmentSubGSetupNameBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchButton;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: SwitchQuickSetupNameFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u000b\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0003J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/SwitchQuickSetupNameFragment;", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchQuickSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubGSetupNameBinding;", "Lpf0/j;", "rd", "qd", "sd", "", "pd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "onResume", "", "o", "Ljava/lang/CharSequence;", "mButtonName", "getLayoutId", "()I", "layoutId", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchQuickSetupNameFragment extends SwitchQuickSetupBaseFragment<FragmentSubGSetupNameBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f56780p = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private CharSequence mButtonName = "";

    /* JADX INFO: compiled from: SwitchQuickSetupNameFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56781a;

        static {
            int[] iArr = new int[SwitchButton.values().length];
            try {
                iArr[SwitchButton.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SwitchButton.SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f56781a = iArr;
        }
    }

    /* JADX INFO: compiled from: SwitchQuickSetupNameFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J(\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/quicksetup/switches/quicksetup/SwitchQuickSetupNameFragment$c", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Lpf0/j;", "afterTextChanged", "", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            j.h(s11, "s");
            byte[] bytes = s11.toString().getBytes(kotlin.text.d.UTF_8);
            j.g(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length > 64) {
                s11.delete(SwitchQuickSetupNameFragment.this.mButtonName.length() - 1, SwitchQuickSetupNameFragment.this.mButtonName.length());
                SwitchQuickSetupNameFragment.gd(SwitchQuickSetupNameFragment.this).f35347b.setText(s11);
                SwitchQuickSetupNameFragment.gd(SwitchQuickSetupNameFragment.this).f35347b.setSelection(s11.length());
            }
            SwitchQuickSetupNameFragment.gd(SwitchQuickSetupNameFragment.this).f35346a.setEnabled(!TextUtils.isEmpty(s11));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
            SwitchQuickSetupNameFragment.this.mButtonName = s11;
        }
    }

    public static final /* synthetic */ FragmentSubGSetupNameBinding gd(SwitchQuickSetupNameFragment switchQuickSetupNameFragment) {
        return switchQuickSetupNameFragment.getMBinding();
    }

    @StringRes
    private final int pd() {
        int i11 = b.f56781a[getMButton().ordinal()];
        if (i11 == 1) {
            return R.string.switch_qs_left_button;
        }
        if (i11 == 2) {
            return R.string.switch_qs_right_button;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void qd() {
        getMBinding().f35347b.f(new c());
    }

    private final void rd() {
        String strH0 = cd().h0(getMButton());
        if (!(!t.t(strH0))) {
            strH0 = getString(R.string.smart_switch);
            j.g(strH0, "getString(R.string.smart_switch)");
        }
        this.mButtonName = strH0;
        Zc().A.set(strH0);
        getMBinding().f35347b.m();
    }

    private final void sd() {
        cd().G0(getMButton(), this.mButtonName.toString());
        h2 mStepShowCallback = getMStepShowCallback();
        if (mStepShowCallback != null) {
            mStepShowCallback.Od("SwitchQuickSetupAvatarFragment", SwitchQuickSetupBaseFragment.INSTANCE.a(getMButton()));
        }
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56780p.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_setup_name;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.btn_bottom) {
            sd();
        } else {
            if (id2 != R.id.img_close) {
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

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        com.tplink.iot.view.quicksetup.base.j.u0(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        FragmentSubGSetupNameBinding mBinding = getMBinding();
        mBinding.f35348c.setImageResource(2131231869);
        ImageView imgClose = mBinding.f35348c;
        j.g(imgClose, "imgClose");
        z.x(imgClose);
        mBinding.f35351f.setText(R.string.switch_qs_name_title);
        mBinding.f35350e.setText(pd());
        rd();
        qd();
    }
}
