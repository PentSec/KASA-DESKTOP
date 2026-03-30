package com.tplink.iot.aclauth.view;

import android.view.View;
import com.tplink.iot.aclauth.view.base.AclAuthBaseFragment;
import com.tplink.iot.databinding.FragmentAclAuthCancelSuccessBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AclAuthCancelSuccessFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0014J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0014¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthCancelSuccessFragment;", "Lcom/tplink/iot/aclauth/view/base/AclAuthBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAclAuthCancelSuccessBinding;", "Lpf0/j;", "pd", "", "getLayoutId", "jd", "Landroid/view/View;", "v", "onClick", "kd", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthCancelSuccessFragment extends AclAuthBaseFragment<FragmentAclAuthCancelSuccessBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f23617o = new LinkedHashMap();

    private final void pd() {
        BasePageFragment.Yc(this, AclAuthConfirmFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f23617o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_acl_auth_cancel_success;
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void jd() {
        getMStepShowCallback().Le();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_ok) {
            pd();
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
