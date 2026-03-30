package com.tplink.iot.aclauth.view;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.aclauth.adapter.AclAuthDeviceAdapter;
import com.tplink.iot.aclauth.view.base.AclAuthBaseFragment;
import com.tplink.iot.databinding.FragmentAclAuthSuccessBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AclAuthSuccessFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthSuccessFragment;", "Lcom/tplink/iot/aclauth/view/base/AclAuthBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAclAuthSuccessBinding;", "Lpf0/j;", "ud", "td", "", "getLayoutId", "jd", "Landroid/view/View;", "v", "onClick", "kd", "Lcom/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter;", "o", "Lpf0/f;", "sd", "()Lcom/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter;", "mDeviceAdapter", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthSuccessFragment extends AclAuthBaseFragment<FragmentAclAuthSuccessBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f23630p = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDeviceAdapter = kotlin.b.b(new yf0.a<AclAuthDeviceAdapter>() { // from class: com.tplink.iot.aclauth.view.AclAuthSuccessFragment$mDeviceAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AclAuthDeviceAdapter invoke() {
            return new AclAuthDeviceAdapter();
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentAclAuthSuccessBinding pd(AclAuthSuccessFragment aclAuthSuccessFragment) {
        return (FragmentAclAuthSuccessBinding) aclAuthSuccessFragment.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AclAuthDeviceAdapter sd() {
        return (AclAuthDeviceAdapter) this.mDeviceAdapter.getValue();
    }

    private final void td() {
        if (gd().getIsFirstTimeAclAuth().get()) {
            cd();
        } else {
            BasePageFragment.Yc(this, AclAuthGrantedFragment.class, null, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ud() {
        ((FragmentAclAuthSuccessBinding) getMBinding()).f31138c.setAdapter(sd());
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new AclAuthSuccessFragment$setupDeviceListView$1(this, null));
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f23630p.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_acl_auth_success;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void jd() {
        getMStepShowCallback().Le();
        z.q(((FragmentAclAuthSuccessBinding) getMBinding()).f31137b, R.color.color_3D1D2529);
        ud();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_ok) {
            td();
        }
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void kd() {
    }
}
