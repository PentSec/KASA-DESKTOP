package com.tplink.iot.aclauth.view;

import android.view.View;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.aclauth.model.AclAuthResultEnum;
import com.tplink.iot.aclauth.utils.AclAuthUtilsKt;
import com.tplink.iot.aclauth.view.base.AclAuthBaseFragment;
import com.tplink.iot.databinding.FragmentAclAuthConfirmBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AclAuthConfirmFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\u00020\u00032\u0016\u0010\r\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0018\u00010\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthConfirmFragment;", "Lcom/tplink/iot/aclauth/view/base/AclAuthBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAclAuthConfirmBinding;", "Lpf0/j;", "Ed", "ud", "Gd", "", "isLoading", "Cd", "(Ljava/lang/Boolean;)V", "Lp20/a;", "Lg20/b;", "resultEvent", "Dd", "Ad", "yd", "", "getLayoutId", "jd", "Landroid/view/View;", "v", "onClick", "kd", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthConfirmFragment extends AclAuthBaseFragment<FragmentAclAuthConfirmBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f23622o = new LinkedHashMap();

    /* JADX INFO: compiled from: AclAuthConfirmFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23623a;

        static {
            int[] iArr = new int[AclAuthResultEnum.values().length];
            try {
                iArr[AclAuthResultEnum.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AclAuthResultEnum.COMMON_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AclAuthResultEnum.ACCOUNT_ALREADY_AUTHORIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23623a = iArr;
        }
    }

    private final void Ad() {
        BasePageFragment.Vc(this, AclAuthSuccessFragment.class, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Cd(Boolean isLoading) {
        if (!kotlin.jvm.internal.j.c(isLoading, Boolean.TRUE)) {
            l.j();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l.w(activity, getString(R.string.auth_authorizing));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(p20.a<g20.b<Boolean>> aVar) {
        g20.b<Boolean> bVarA;
        if (aVar == null || (bVarA = aVar.a()) == null) {
            return;
        }
        int i11 = a.f23623a[dp.a.a(bVarA).ordinal()];
        if (i11 == 1) {
            Ad();
            return;
        }
        if (i11 == 2) {
            yd();
        } else {
            if (i11 != 3) {
                return;
            }
            AclAuthUtilsKt.b(new yf0.a<pf0.j>() { // from class: com.tplink.iot.aclauth.view.AclAuthConfirmFragment$handleAclAuthResult$1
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
                        l.t(activity, "Account has already been authorized.", null, 2, null);
                    }
                }
            });
            yd();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ed() {
        if (!gd().getIsFirstTimeAclAuth().get()) {
            ud();
        } else if (gd().getIsPrivacyPolicyBoxChecked().get()) {
            ud();
        } else {
            ((FragmentAclAuthConfirmBinding) getMBinding()).f31090c.fullScroll(BR.longClickListener);
            TSnackbar.A(((FragmentAclAuthConfirmBinding) getMBinding()).getRoot(), getString(R.string.auth_tick_the_box_below_first), PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
        }
    }

    private final void Gd() {
        AclAuthUtilsKt.f(getActivity(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.aclauth.view.AclAuthConfirmFragment$showMaybeLaterRemindDialog$1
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
                this.this$0.cd();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ud() {
        gd().y();
    }

    private final void yd() {
        BasePageFragment.Vc(this, AclAuthFailFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f23622o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_acl_auth_confirm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void jd() {
        if (gd().getIsFirstTimeAclAuth().get()) {
            getMStepShowCallback().Le();
        }
        FragmentAclAuthConfirmBinding fragmentAclAuthConfirmBinding = (FragmentAclAuthConfirmBinding) getMBinding();
        fragmentAclAuthConfirmBinding.e(gd().B());
        fragmentAclAuthConfirmBinding.d(gd().getIsFirstTimeAclAuth());
        fragmentAclAuthConfirmBinding.f(gd().getIsPrivacyPolicyBoxChecked());
        fragmentAclAuthConfirmBinding.f31093f.setPaintFlags(8);
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void kd() {
        LiveData<Boolean> liveDataB = gd().B();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final AclAuthConfirmFragment$subscribeToViewModel$1 aclAuthConfirmFragment$subscribeToViewModel$1 = new AclAuthConfirmFragment$subscribeToViewModel$1(this);
        liveDataB.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.aclauth.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AclAuthConfirmFragment.Ld(aclAuthConfirmFragment$subscribeToViewModel$1, obj);
            }
        });
        LiveData<p20.a<g20.b<Boolean>>> liveDataC = gd().C();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final AclAuthConfirmFragment$subscribeToViewModel$2 aclAuthConfirmFragment$subscribeToViewModel$2 = new AclAuthConfirmFragment$subscribeToViewModel$2(this);
        liveDataC.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.aclauth.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AclAuthConfirmFragment.Od(aclAuthConfirmFragment$subscribeToViewModel$2, obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            Gd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_later) {
            Gd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_confirm) {
            Ed();
        }
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
