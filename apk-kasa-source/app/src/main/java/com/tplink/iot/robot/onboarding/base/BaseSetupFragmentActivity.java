package com.tplink.iot.robot.onboarding.base;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.g;
import com.tplink.libbaseui.base.utils.o;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: BaseSetupFragmentActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u00052\u00020\u0006B\u0015\u0012\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00010C¢\u0006\u0004\bE\u0010FJ\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\tH%J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0001H$¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u0007H$J\b\u0010\u000f\u001a\u00020\u0007H$J\b\u0010\u0010\u001a\u00020\u0007H$J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0018\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J2\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0004J\b\u0010\u001f\u001a\u00020\u0007H\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016J\"\u0010$\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\tH$R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\"\u00100\u001a\u00028\u00008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u0010\u000b\u001a\u00028\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R$\u0010;\u001a\u0004\u0018\u00010\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010B\u001a\u00020!8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006G"}, d2 = {"Lcom/tplink/iot/robot/onboarding/base/BaseSetupFragmentActivity;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Landroidx/lifecycle/AndroidViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Lpf0/j;", "eh", "", "getLayoutId", "viewModel", "oh", "(Landroidx/lifecycle/AndroidViewModel;)V", "ih", "qh", "fh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "tag", "bundle", "Od", "f8", "Landroidx/fragment/app/Fragment;", "fragment", "fragmentTag", "direction", "layoutId", "jh", "Le", "onBackPressed", "", "isFullScreen", "mh", "ph", "Ljava/util/Stack;", "Lcom/tplink/libbaseui/base/utils/o;", "a", "Ljava/util/Stack;", "pageViewStack", "b", "Landroidx/databinding/ViewDataBinding;", "gh", "()Landroidx/databinding/ViewDataBinding;", "kh", "(Landroidx/databinding/ViewDataBinding;)V", "binding", "c", "Lpf0/f;", "hh", "()Landroidx/lifecycle/AndroidViewModel;", "d", "Ljava/lang/String;", "getStackTopFragmentTag", "()Ljava/lang/String;", "nh", "(Ljava/lang/String;)V", "stackTopFragmentTag", "e", "Z", "getCanBack", "()Z", "lh", "(Z)V", "canBack", "Ljava/lang/Class;", "vmClz", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BaseSetupFragmentActivity<VDB extends ViewDataBinding, VM extends AndroidViewModel> extends BaseActivity implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Stack<o> pageViewStack;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public VDB binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f viewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String stackTopFragmentTag;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean canBack;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47639f;

    public BaseSetupFragmentActivity(final Class<VM> vmClz) {
        j.h(vmClz, "vmClz");
        this.f47639f = new LinkedHashMap();
        this.viewModel = b.b(new a<VM>(this) { // from class: com.tplink.iot.robot.onboarding.base.BaseSetupFragmentActivity$viewModel$2
            final /* synthetic */ BaseSetupFragmentActivity<VDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final AndroidViewModel invoke() {
                return (AndroidViewModel) new ViewModelProvider(this.this$0).get(vmClz);
            }
        });
        this.canBack = true;
    }

    private final void eh() {
        Stack<o> stack = this.pageViewStack;
        Stack<o> stack2 = null;
        if (stack == null) {
            j.y("pageViewStack");
            stack = null;
        }
        if (stack.size() <= 1) {
            finish();
            return;
        }
        Stack<o> stack3 = this.pageViewStack;
        if (stack3 == null) {
            j.y("pageViewStack");
            stack3 = null;
        }
        stack3.pop();
        Stack<o> stack4 = this.pageViewStack;
        if (stack4 == null) {
            j.y("pageViewStack");
        } else {
            stack2 = stack4;
        }
        o oVarPeek = stack2.peek();
        String strB = oVarPeek.b();
        j.g(strB, "pageView.tag");
        ph(strB, oVarPeek.a(), 4);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.canBack = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String tag, Bundle bundle) {
        boolean z11;
        Stack<o> stack;
        j.h(tag, "tag");
        o oVar = new o();
        oVar.d(tag);
        oVar.c(bundle);
        Stack<o> stack2 = this.pageViewStack;
        Stack<o> stack3 = null;
        if (stack2 == null) {
            j.y("pageViewStack");
            stack2 = null;
        }
        if (stack2.size() > 0) {
            Stack<o> stack4 = this.pageViewStack;
            if (stack4 == null) {
                j.y("pageViewStack");
                stack4 = null;
            }
            o oVarPeek = stack4.peek();
            if (TextUtils.equals(tag, oVarPeek != null ? oVarPeek.b() : null)) {
                return;
            }
        }
        Stack<o> stack5 = this.pageViewStack;
        if (stack5 == null) {
            j.y("pageViewStack");
            stack5 = null;
        }
        Iterator<o> it = stack5.iterator();
        j.g(it, "pageViewStack.iterator()");
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            } else if (t.r(it.next().b(), tag, true)) {
                z11 = true;
                break;
            }
        }
        if (z11) {
            do {
                Stack<o> stack6 = this.pageViewStack;
                if (stack6 == null) {
                    j.y("pageViewStack");
                    stack6 = null;
                }
                o oVarPop = stack6.pop();
                j.g(oVarPop, "pageViewStack.pop()");
                if (t.r(oVarPop.b(), tag, true)) {
                    break;
                }
                stack = this.pageViewStack;
                if (stack == null) {
                    j.y("pageViewStack");
                    stack = null;
                }
            } while (stack.size() > 0);
        }
        Stack<o> stack7 = this.pageViewStack;
        if (stack7 == null) {
            j.y("pageViewStack");
        } else {
            stack3 = stack7;
        }
        stack3.push(oVar);
        ph(tag, bundle, z11 ? 4 : 3);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
        Stack<o> stack;
        Stack<o> stack2 = this.pageViewStack;
        Stack<o> stack3 = null;
        if (stack2 == null) {
            j.y("pageViewStack");
            stack2 = null;
        }
        if (stack2.size() < 1) {
            return;
        }
        Stack<o> stack4 = this.pageViewStack;
        if (stack4 == null) {
            j.y("pageViewStack");
            stack4 = null;
        }
        o oVarPeek = stack4.peek();
        do {
            Stack<o> stack5 = this.pageViewStack;
            if (stack5 == null) {
                j.y("pageViewStack");
                stack5 = null;
            }
            o oVarPeek2 = stack5.peek();
            j.g(oVarPeek2, "pageViewStack.peek()");
            if (t.r(oVarPeek2.b(), str, true)) {
                break;
            }
            Stack<o> stack6 = this.pageViewStack;
            if (stack6 == null) {
                j.y("pageViewStack");
                stack6 = null;
            }
            stack6.pop();
            stack = this.pageViewStack;
            if (stack == null) {
                j.y("pageViewStack");
                stack = null;
            }
        } while (stack.size() > 0);
        Stack<o> stack7 = this.pageViewStack;
        if (stack7 == null) {
            j.y("pageViewStack");
        } else {
            stack3 = stack7;
        }
        stack3.push(oVarPeek);
    }

    protected abstract void fh();

    @LayoutRes
    protected abstract int getLayoutId();

    public final VDB gh() {
        VDB vdb = this.binding;
        if (vdb != null) {
            return vdb;
        }
        j.y("binding");
        return null;
    }

    public final VM hh() {
        return (VM) this.viewModel.getValue();
    }

    protected abstract void ih();

    protected final void jh(Fragment fragment, String fragmentTag, Bundle bundle, int i11, int i12) {
        int i13;
        j.h(fragment, "fragment");
        j.h(fragmentTag, "fragmentTag");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded() || fragment.isVisible() || fragment.getArguments() != null) {
                Bundle arguments = fragment.getArguments();
                if (arguments != null) {
                    for (String str : bundle.keySet()) {
                        Object obj = bundle.get(str);
                        if (j.c(obj, Boolean.valueOf(obj instanceof String))) {
                            j.f(obj, "null cannot be cast to non-null type kotlin.String");
                            arguments.putString(str, (String) obj);
                        } else if (j.c(obj, Boolean.valueOf(obj instanceof Boolean))) {
                            j.f(obj, "null cannot be cast to non-null type kotlin.Boolean");
                            arguments.putBoolean(str, ((Boolean) obj).booleanValue());
                        } else if (j.c(obj, Boolean.valueOf(obj instanceof Long))) {
                            j.f(obj, "null cannot be cast to non-null type kotlin.Long");
                            arguments.putLong(str, ((Long) obj).longValue());
                        } else if (j.c(obj, Boolean.valueOf(obj instanceof Serializable))) {
                            j.f(obj, "null cannot be cast to non-null type java.io.Serializable");
                            arguments.putSerializable(str, (Serializable) obj);
                        } else if (j.c(obj, Boolean.valueOf(obj instanceof Parcelable))) {
                            j.f(obj, "null cannot be cast to non-null type android.os.Parcelable");
                            arguments.putParcelable(str, (Parcelable) obj);
                        }
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        int[] iArrA = g.a(i11);
        int i14 = iArrA[0];
        if (i14 != 0 && (i13 = iArrA[1]) != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
        }
        fragmentTransactionBeginTransaction.replace(i12, fragment, fragmentTag).commitAllowingStateLoss();
    }

    public final void kh(VDB vdb) {
        j.h(vdb, "<set-?>");
        this.binding = vdb;
    }

    protected final void lh(boolean z11) {
        this.canBack = z11;
    }

    public void mh(boolean z11) {
        com.tplink.iot.view.quicksetup.base.j.l0(this, z11 ? R.color.common_colorAccent : R.color.white);
    }

    protected final void nh(String str) {
        this.stackTopFragmentTag = str;
    }

    protected abstract void oh(VM viewModel);

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.canBack) {
            eh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, getLayoutId());
        j.g(contentView, "setContentView(this, getLayoutId())");
        kh(contentView);
        ih();
        oh(hh());
        this.pageViewStack = new Stack<>();
        fh();
        qh();
    }

    protected abstract void ph(String str, Bundle bundle, int i11);

    protected abstract void qh();
}
