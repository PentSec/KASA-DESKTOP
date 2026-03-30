package com.tplink.iot.aclauth.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.aclauth.model.CancelAclAuthResultEnum;
import com.tplink.iot.aclauth.utils.AclAuthUtilsKt;
import com.tplink.iot.aclauth.view.AclAuthConfirmCancelFragment;
import com.tplink.iot.aclauth.view.base.AclAuthBaseFragment;
import com.tplink.iot.databinding.FragmentAclAuthGrantedBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AclAuthGrantedFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0018\u00010\tH\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0014J\u0012\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0014J\b\u0010\u001b\u001a\u00020\u0006H\u0016R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthGrantedFragment;", "Lcom/tplink/iot/aclauth/view/base/AclAuthBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAclAuthGrantedBinding;", "Lcom/tplink/iot/aclauth/view/AclAuthConfirmCancelFragment$a;", "", "isLoading", "Lpf0/j;", "Cd", "(Ljava/lang/Boolean;)V", "Lp20/a;", "Lg20/b;", "resultEvent", "Dd", "Ad", "yd", "Wd", "Landroid/widget/PopupWindow;", "Ed", "Sd", "Od", "", "getLayoutId", "jd", "Landroid/view/View;", "v", "onClick", "kd", "fb", "o", "Landroid/widget/PopupWindow;", "mPopupWindow", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthGrantedFragment extends AclAuthBaseFragment<FragmentAclAuthGrantedBinding> implements AclAuthConfirmCancelFragment.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private PopupWindow mPopupWindow;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f23627p = new LinkedHashMap();

    /* JADX INFO: compiled from: AclAuthGrantedFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23628a;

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
            f23628a = iArr;
        }
    }

    private final void Ad() {
        BasePageFragment.Vc(this, AclAuthCancelSuccessFragment.class, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Cd(Boolean isLoading) {
        if (!kotlin.jvm.internal.j.c(isLoading, Boolean.TRUE)) {
            l.j();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l.w(activity, getString(R.string.auth_canceling_authorizing));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(p20.a<g20.b<Boolean>> aVar) {
        g20.b<Boolean> bVarA;
        if (aVar == null || (bVarA = aVar.a()) == null) {
            return;
        }
        int i11 = a.f23628a[dp.a.b(bVarA).ordinal()];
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
            AclAuthUtilsKt.b(new yf0.a<pf0.j>() { // from class: com.tplink.iot.aclauth.view.AclAuthGrantedFragment$handleCancelAuthResult$1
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
            yd();
        }
    }

    private final PopupWindow Ed() {
        View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.layout_acl_auth_granted_menu, (ViewGroup) null);
        kotlin.jvm.internal.j.g(viewInflate, "from(requireContext())\n …_auth_granted_menu, null)");
        viewInflate.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.aclauth.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AclAuthGrantedFragment.Gd(this.f23640a, view);
            }
        });
        viewInflate.findViewById(R.id.tv_devices).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.aclauth.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AclAuthGrantedFragment.Ld(this.f23641a, view);
            }
        });
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2);
        popupWindow.setFocusable(true);
        popupWindow.setElevation(wb0.a.a(requireContext(), 4.0f));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setAnimationStyle(R.style.popupAnim);
        this.mPopupWindow = popupWindow;
        return popupWindow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(AclAuthGrantedFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.mPopupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this$0.Sd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(AclAuthGrantedFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.mPopupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this$0.Od();
    }

    private final void Sd() {
        AclAuthConfirmCancelFragment aclAuthConfirmCancelFragment = new AclAuthConfirmCancelFragment();
        FragmentManager childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
        aclAuthConfirmCancelFragment.showSingle(childFragmentManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void Wd() {
        /*
            r6 = this;
            android.widget.PopupWindow r0 = r6.mPopupWindow
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.isShowing()
            r2 = 1
            if (r0 != r2) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 == 0) goto L11
            return
        L11:
            android.widget.PopupWindow r0 = r6.mPopupWindow
            if (r0 != 0) goto L19
            android.widget.PopupWindow r0 = r6.Ed()
        L19:
            android.view.View r2 = r0.getContentView()
            int r2 = r2.getMeasuredWidth()
            if (r2 != 0) goto L2a
            android.view.View r2 = r0.getContentView()
            r2.measure(r1, r1)
        L2a:
            androidx.databinding.ViewDataBinding r2 = r6.getMBinding()
            com.tplink.iot.databinding.FragmentAclAuthGrantedBinding r2 = (com.tplink.iot.databinding.FragmentAclAuthGrantedBinding) r2
            android.widget.ImageView r2 = r2.f31128b
            android.view.View r3 = r0.getContentView()
            int r3 = r3.getMeasuredWidth()
            int r3 = -r3
            android.content.Context r4 = r6.requireContext()
            r5 = 1103101952(0x41c00000, float:24.0)
            int r4 = wb0.a.a(r4, r5)
            int r3 = r3 - r4
            r4 = 8388693(0x800055, float:1.1755063E-38)
            r0.showAsDropDown(r2, r3, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.aclauth.view.AclAuthGrantedFragment.Wd():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void yd() {
        BasePageFragment.Vc(this, AclAuthCancelFailFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f23627p.clear();
    }

    @Override // com.tplink.iot.aclauth.view.AclAuthConfirmCancelFragment.a
    public void fb() {
        gd().v();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_acl_auth_granted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void jd() {
        ((FragmentAclAuthGrantedBinding) getMBinding()).d(gd().A());
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment
    protected void kd() {
        LiveData<Boolean> liveDataB = gd().B();
        final AclAuthGrantedFragment$subscribeToViewModel$1 aclAuthGrantedFragment$subscribeToViewModel$1 = new AclAuthGrantedFragment$subscribeToViewModel$1(this);
        liveDataB.observe(this, new Observer() { // from class: com.tplink.iot.aclauth.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AclAuthGrantedFragment.ce(aclAuthGrantedFragment$subscribeToViewModel$1, obj);
            }
        });
        LiveData<p20.a<g20.b<Boolean>>> liveDataF = gd().F();
        final AclAuthGrantedFragment$subscribeToViewModel$2 aclAuthGrantedFragment$subscribeToViewModel$2 = new AclAuthGrantedFragment$subscribeToViewModel$2(this);
        liveDataF.observe(this, new Observer() { // from class: com.tplink.iot.aclauth.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AclAuthGrantedFragment.de(aclAuthGrantedFragment$subscribeToViewModel$2, obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_more) {
            Wd();
        }
    }

    @Override // com.tplink.iot.aclauth.view.base.AclAuthBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void Od() {
    }
}
