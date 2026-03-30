package com.tplink.iot.devicecommon.view.pager;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.iot.databinding.ActivityFragmentContainerNoToolbarBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.g;
import com.tplink.libbaseui.base.utils.o;
import iq.b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: FragmentPagerBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0007\b&\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\bB\u0010CJ*\u0010\t\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0004J$\u0010\u0014\u001a\u00020\f2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0005J\u001a\u0010\u0015\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u0016\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\u0017\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\fH$J \u0010\u001a\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005H\u0004J\u0018\u0010\u001b\u001a\u00020\f2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005H\u0004J\"\u0010\u001e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014J4\u0010\"\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001cH\u0004R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010.\u001a\u00020\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00106\u001a\u0004\u0018\u00010/8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010=\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010A\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00050>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006E"}, d2 = {"Lcom/tplink/iot/devicecommon/view/pager/FragmentPagerBaseActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Landroidx/fragment/app/Fragment;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "fragmentClass", "", "tag", "hh", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "", "isFullScreen", "mh", "onBackPressed", "eh", "bundle", "fh", "Od", "oh", "f8", "Le", "kh", "jh", "ih", "", "direction", "nh", "fragment", "fragmentTag", "layoutId", "lh", "Ljava/util/Stack;", "Lcom/tplink/libbaseui/base/utils/o;", "a", "Ljava/util/Stack;", "mPageViewStack", "b", "Z", "getCanBack", "()Z", "setCanBack", "(Z)V", "canBack", "Lcom/tplink/iot/databinding/ActivityFragmentContainerNoToolbarBinding;", "c", "Lcom/tplink/iot/databinding/ActivityFragmentContainerNoToolbarBinding;", "getMBinding", "()Lcom/tplink/iot/databinding/ActivityFragmentContainerNoToolbarBinding;", "setMBinding", "(Lcom/tplink/iot/databinding/ActivityFragmentContainerNoToolbarBinding;)V", "mBinding", "d", "Ljava/lang/String;", "getStackTopFragmentTag", "()Ljava/lang/String;", "setStackTopFragmentTag", "(Ljava/lang/String;)V", "stackTopFragmentTag", "", "e", "Ljava/util/Map;", "mFragmentPageMap", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class FragmentPagerBaseActivity extends BaseActivity implements h2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ActivityFragmentContainerNoToolbarBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String stackTopFragmentTag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f39211f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Stack<o> mPageViewStack = new Stack<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean canBack = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Class<? extends Fragment>> mFragmentPageMap = new HashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FragmentPagerBaseActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devicecommon/view/pager/FragmentPagerBaseActivity$a;", "", "", "direction", "Landroid/os/Bundle;", "bundle", "a", "c", "(Landroid/os/Bundle;)Ljava/lang/Integer;", "", "ARG_CUSTOM_DIRECTION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ Bundle b(Companion companion, int i11, Bundle bundle, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                bundle = null;
            }
            return companion.a(i11, bundle);
        }

        public final Bundle a(int direction, Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("Arg.CustomDirection", direction);
            return bundle;
        }

        public final Integer c(Bundle bundle) {
            if (bundle != null && bundle.containsKey("Arg.CustomDirection")) {
                return Integer.valueOf(bundle.getInt("Arg.CustomDirection"));
            }
            return null;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void gh(FragmentPagerBaseActivity fragmentPagerBaseActivity, Class cls, Bundle bundle, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFragment");
        }
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        fragmentPagerBaseActivity.fh(cls, bundle);
    }

    private final <T extends Fragment> Fragment hh(Class<? extends T> fragmentClass, String tag) {
        T fragment;
        mh(false);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(tag);
        if (fragmentFindFragmentByTag != null && fragmentClass.isInstance(fragmentFindFragmentByTag)) {
            return fragmentFindFragmentByTag;
        }
        try {
            fragment = fragmentClass.newInstance();
            if (fragment == null) {
                fragment = new Fragment();
            }
        } catch (Exception unused) {
            fragment = new Fragment();
        }
        return fragment;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.canBack = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String tag, Bundle bundle) {
        boolean z11;
        j.h(tag, "tag");
        o oVar = new o();
        oVar.d(tag);
        oVar.c(bundle);
        if (this.mPageViewStack.size() <= 0 || !TextUtils.equals(tag, this.mPageViewStack.peek().b())) {
            Iterator<o> it = this.mPageViewStack.iterator();
            j.g(it, "mPageViewStack.iterator()");
            while (it.hasNext() && !oh(tag)) {
                if (t.r(it.next().b(), tag, true)) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
            if (z11) {
                while (!t.r(this.mPageViewStack.pop().b(), tag, true) && this.mPageViewStack.size() > 0) {
                }
            }
            this.mPageViewStack.push(oVar);
            if (z11) {
                nh(tag, bundle, 4);
            } else {
                nh(tag, bundle, 3);
            }
        }
    }

    protected final void eh() {
        if (this.mPageViewStack.size() <= 1) {
            finish();
            return;
        }
        this.mPageViewStack.pop();
        o oVarPeek = this.mPageViewStack.peek();
        String strB = oVarPeek.b();
        j.g(strB, "pageView.tag");
        nh(strB, oVarPeek.a(), 4);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
        if (str == null || str.length() == 0) {
            this.mPageViewStack.clear();
            return;
        }
        if (this.mPageViewStack.isEmpty()) {
            return;
        }
        o oVarPeek = this.mPageViewStack.peek();
        while (!t.r(this.mPageViewStack.peek().b(), str, true)) {
            this.mPageViewStack.pop();
            if (this.mPageViewStack.size() <= 0) {
                break;
            }
        }
        if (oVarPeek != null) {
            this.mPageViewStack.push(oVarPeek);
        }
    }

    protected final void fh(Class<? extends Fragment> fragmentClass, Bundle bundle) {
        j.h(fragmentClass, "fragmentClass");
        Od(b.a(fragmentClass), bundle);
    }

    protected final void ih(Class<? extends Fragment> fragmentClass) {
        j.h(fragmentClass, "fragmentClass");
        this.mFragmentPageMap.put(b.a(fragmentClass), fragmentClass);
    }

    protected final void jh(String tag, Class<? extends Fragment> fragmentClass) {
        j.h(tag, "tag");
        j.h(fragmentClass, "fragmentClass");
        this.mFragmentPageMap.put(tag, fragmentClass);
    }

    protected abstract void kh();

    protected final void lh(Fragment fragment, String str, Bundle bundle, int i11, int i12) {
        int i13;
        Bundle arguments;
        j.h(fragment, "fragment");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded() || fragment.isVisible() || fragment.getArguments() != null) {
                if (fragment.getArguments() == null) {
                    fragment.setArguments(new Bundle());
                }
                for (String str2 : bundle.keySet()) {
                    if (bundle.get(str2) instanceof String) {
                        Bundle arguments2 = fragment.getArguments();
                        if (arguments2 != null) {
                            arguments2.putString(str2, bundle.getString(str2));
                        }
                    } else if (bundle.get(str2) instanceof Boolean) {
                        Bundle arguments3 = fragment.getArguments();
                        if (arguments3 != null) {
                            arguments3.putBoolean(str2, bundle.getBoolean(str2));
                        }
                    } else if (bundle.get(str2) instanceof Long) {
                        Bundle arguments4 = fragment.getArguments();
                        if (arguments4 != null) {
                            arguments4.putLong(str2, bundle.getLong(str2));
                        }
                    } else if (bundle.get(str2) instanceof Serializable) {
                        Bundle arguments5 = fragment.getArguments();
                        if (arguments5 != null) {
                            arguments5.putSerializable(str2, bundle.getSerializable(str2));
                        }
                    } else if ((bundle.get(str2) instanceof Parcelable) && (arguments = fragment.getArguments()) != null) {
                        arguments.putParcelable(str2, bundle.getParcelable(str2));
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        Integer numC = INSTANCE.c(bundle);
        if (numC != null) {
            i11 = numC.intValue();
        }
        int[] iArrA = g.a(i11);
        int i14 = iArrA[0];
        if (i14 != 0 && (i13 = iArrA[1]) != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
        }
        fragmentTransactionBeginTransaction.replace(i12, fragment, str).commitAllowingStateLoss();
    }

    public final void mh(boolean z11) {
        com.tplink.iot.view.quicksetup.base.j.l0(this, z11 ? R.color.common_colorAccent : R.color.white);
    }

    protected void nh(String tag, Bundle bundle, int i11) {
        j.h(tag, "tag");
        Fragment fragment = new Fragment();
        this.stackTopFragmentTag = tag;
        Class<? extends Fragment> cls = this.mFragmentPageMap.get(tag);
        if (cls != null) {
            fragment = hh(cls, tag);
        }
        this.canBack = true;
        lh(fragment, tag, bundle, i11, R.id.fragment_container);
    }

    protected boolean oh(String tag) {
        return false;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.canBack) {
            eh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mBinding = (ActivityFragmentContainerNoToolbarBinding) DataBindingUtil.setContentView(this, R.layout.activity_fragment_container_no_toolbar);
        kh();
    }
}
