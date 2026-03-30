package com.tplink.iot.aclauth.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.aclauth.model.CancelAclAuthResultEnum;
import com.tplink.iot.aclauth.utils.AclAuthUtilsKt;
import com.tplink.iot.aclauth.view.base.AclAuthBaseFragment;
import com.tplink.iot.databinding.FragmentAclAuthCancelFailBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AclAuthCancelFailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\u00020\u00052\u0016\u0010\n\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0018\u00010\bH\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0014J\b\u0010\u0012\u001a\u00020\u0005H\u0014J\u0012\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthCancelFailFragment;", "Lcom/tplink/iot/aclauth/view/base/AclAuthBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAclAuthCancelFailBinding;", "", "isLoading", "Lpf0/j;", "yd", "(Ljava/lang/Boolean;)V", "Lp20/a;", "Lg20/b;", "resultEvent", "Ad", "Cd", "td", "ud", "", "getLayoutId", "jd", "kd", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthCancelFailFragment extends AclAuthBaseFragment<FragmentAclAuthCancelFailBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f23615o = new LinkedHashMap();

    /* JADX INFO: compiled from: AclAuthCancelFailFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23616a;

        static {
            int[] iArr = new int[CancelAclAuthResultEnum.values().length];
            try {
                iArr[CancelAclAuthResultEnum.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CancelAclAuthResultEnum.COMMON_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CancelAclAuthResultEnum.ACCOUNT_NOT_AUTHORIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23616a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ad(p20.a<g20.b<Boolean>> aVar) {
        g20.b<Boolean> bVarA;
        if (aVar == null || (bVarA = aVar.a()) == null) {
            return;
        }
        int i11 = a.f23616a[dp.a.b(bVarA).ordinal()];
        if (i11 == 1) {
            ud();
        } else {
            if (i11 != 3) {
                return;
            }
            AclAuthUtilsKt.b(new yf0.a<pf0.j>() { // from class: com.tplink.iot.aclauth.view.AclAuthCancelFailFragment$handleCancelAuthResult$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        l.t(activity, "Account hasn't been authorized yet. Can not cancel.", null, 2, null);
                    }
                }
            });
        }
    }

    private final void Cd() {
        gd().v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void td() {
        Wc(AclAuthGrantedFragment.class, FragmentPagerBaseActivity.Companion.b(FragmentPagerBaseActivity.INSTANCE, 4, null, 2, null));
    }

    private final void ud() {
        BasePageFragment.Vc(this, AclAuthCancelSuccessFragment.class, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yd(Boolean isLoading) {
        if (!kotlin.jvm.internal.j.c(isLoading, Boolean.TRUE)) {
            l.j();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l.w(activity, getString(R.string.auth_canceling_authorizing));
        }
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f23615o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_acl_auth_cancel_fail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void jd() {
        getMStepShowCallback().Le();
        ((FragmentAclAuthCancelFailBinding) getMBinding()).d(gd().B());
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void kd() {
        LiveData<Boolean> liveDataB = gd().B();
        final AclAuthCancelFailFragment$subscribeToViewModel$1 aclAuthCancelFailFragment$subscribeToViewModel$1 = new AclAuthCancelFailFragment$subscribeToViewModel$1(this);
        liveDataB.observe(this, new Observer() { // from class: com.tplink.iot.aclauth.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AclAuthCancelFailFragment.Dd(aclAuthCancelFailFragment$subscribeToViewModel$1, obj);
            }
        });
        LiveData<p20.a<g20.b<Boolean>>> liveDataF = gd().F();
        final AclAuthCancelFailFragment$subscribeToViewModel$2 aclAuthCancelFailFragment$subscribeToViewModel$2 = new AclAuthCancelFailFragment$subscribeToViewModel$2(this);
        liveDataF.observe(this, new Observer() { // from class: com.tplink.iot.aclauth.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AclAuthCancelFailFragment.Ed(aclAuthCancelFailFragment$subscribeToViewModel$2, obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_retry) {
            Cd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_cancel) {
            td();
        }
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
