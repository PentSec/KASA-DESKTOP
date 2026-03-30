package com.tplink.iot.view.quicksetup.switches.quicksetup;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.FragmentSwitchQuicksetupGuideBinding;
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

/* JADX INFO: compiled from: SwitchQuickSetupGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0003J\u001a\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\bH\u0016R\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/SwitchQuickSetupGuideFragment;", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchQuickSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSwitchQuicksetupGuideBinding;", "Lpf0/j;", "kd", "gd", "", "jd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onActivityCreated", "v", "onClick", "getLayoutId", "()I", "layoutId", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchQuickSetupGuideFragment extends SwitchQuickSetupBaseFragment<FragmentSwitchQuicksetupGuideBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f56765o = new LinkedHashMap();

    /* JADX INFO: compiled from: SwitchQuickSetupGuideFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56766a;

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
            f56766a = iArr;
        }
    }

    private final void gd() {
        if (getMButton() == SwitchButton.FIRST) {
            Zc().z2(20001);
        } else {
            Zc().z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @DrawableRes
    private final int jd() {
        int i11 = b.f56766a[getMButton().ordinal()];
        if (i11 == 1) {
            return R.mipmap.iot_switch_left_button;
        }
        if (i11 == 2) {
            return R.mipmap.iot_switch_right_button;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void kd() {
        h2 mStepShowCallback = getMStepShowCallback();
        if (mStepShowCallback != null) {
            mStepShowCallback.Od("SwitchQuickSetupNameFragment", SwitchQuickSetupBaseFragment.INSTANCE.a(getMButton()));
        }
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56765o.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_switch_quicksetup_guide;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        cd().T0(Zc().E0());
        cd().P0(Zc().H0());
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.btn_bottom) {
            kd();
        } else {
            if (id2 != R.id.img_close) {
                return;
            }
            gd();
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
        if (getMButton() == SwitchButton.FIRST) {
            h2 mStepShowCallback = getMStepShowCallback();
            if (mStepShowCallback != null) {
                mStepShowCallback.Le();
            }
        } else {
            getMBinding().f35635b.setImageResource(2131231869);
            ImageView imageView = getMBinding().f35635b;
            j.g(imageView, "mBinding.imgClose");
            z.x(imageView);
            TextView textView = getMBinding().f35638e;
            j.g(textView, "mBinding.tvTitle");
            z.w(textView);
            getMBinding().f35637d.setText(R.string.switch_qs_guide_desc_right_v2);
        }
        getMBinding().f35636c.setImageResource(jd());
    }
}
