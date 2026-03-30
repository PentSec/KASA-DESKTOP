package com.tplink.iot.robot.setting.view.network;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotAddWifiNetworkBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import g80.y;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.t;

/* JADX INFO: compiled from: RobotAddWifiNetworkActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 /2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u00010B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J2\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\u0006\u0010\u0015\u001a\u00020\u0003J\b\u0010\u0016\u001a\u00020\u0012H\u0014J\b\u0010\u0017\u001a\u00020\u0012H\u0014J\b\u0010\u0018\u001a\u00020\u000fH\u0016J \u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fJ\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u001c\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0016J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fR\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00061"}, d2 = {"Lcom/tplink/iot/robot/setting/view/network/RobotAddWifiNetworkActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotAddWifiNetworkBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotNetworkViewModel;", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Lcom/tplink/iot/robot/setting/view/network/RobotChooseWifiFragment;", "kh", "Lcom/tplink/iot/robot/setting/view/network/RobotJoinNetworkFragment;", "lh", "Landroidx/fragment/app/Fragment;", "fragment", "", "fragmentTag", "Landroid/os/Bundle;", "bundle", "", "direction", "layoutId", "Lpf0/j;", "nh", "jh", "mh", "initView", "subscribeToViewModel", "getLayoutId", "tag", "ph", "Od", "f8", "Le", "onBackPressed", "", "isFullScreen", "oh", "Ljava/util/LinkedList;", "Lcom/tplink/libbaseui/base/utils/o;", "e", "Ljava/util/LinkedList;", "pageViewStack", "f", "Z", "canBack", "g", "Landroidx/fragment/app/Fragment;", "currentFragment", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAddWifiNetworkActivity extends RobotBaseSettingsActivity<ActivityRobotAddWifiNetworkBinding, RobotNetworkViewModel> implements h2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private LinkedList<com.tplink.libbaseui.base.utils.o> pageViewStack;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean canBack;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Fragment currentFragment;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f48190i = new LinkedHashMap();

    public RobotAddWifiNetworkActivity() {
        super(RobotNetworkViewModel.class);
        this.canBack = true;
    }

    private final void jh() {
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList = this.pageViewStack;
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList2 = null;
        if (linkedList == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
            linkedList = null;
        }
        if (linkedList.size() <= 1) {
            finish();
            return;
        }
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList3 = this.pageViewStack;
        if (linkedList3 == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
            linkedList3 = null;
        }
        linkedList3.pop();
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList4 = this.pageViewStack;
        if (linkedList4 == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
        } else {
            linkedList2 = linkedList4;
        }
        com.tplink.libbaseui.base.utils.o oVarPeek = linkedList2.peek();
        String strB = oVarPeek.b();
        kotlin.jvm.internal.j.g(strB, "pageView.tag");
        ph(strB, oVarPeek.a(), 4);
    }

    private final RobotChooseWifiFragment kh() {
        oh(false);
        RobotChooseWifiFragment robotChooseWifiFragment = (RobotChooseWifiFragment) getSupportFragmentManager().findFragmentByTag(RobotChooseWifiFragment.INSTANCE.a());
        return robotChooseWifiFragment == null ? new RobotChooseWifiFragment() : robotChooseWifiFragment;
    }

    private final RobotJoinNetworkFragment lh() {
        oh(false);
        RobotJoinNetworkFragment robotJoinNetworkFragment = (RobotJoinNetworkFragment) getSupportFragmentManager().findFragmentByTag(RobotJoinNetworkFragment.INSTANCE.a());
        return robotJoinNetworkFragment == null ? new RobotJoinNetworkFragment() : robotJoinNetworkFragment;
    }

    private final void nh(Fragment fragment, String str, Bundle bundle, int i11, int i12) {
        int i13;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded() || fragment.isVisible() || fragment.getArguments() != null) {
                Bundle arguments = fragment.getArguments();
                if (arguments != null) {
                    for (String str2 : bundle.keySet()) {
                        Object obj = bundle.get(str2);
                        if (kotlin.jvm.internal.j.c(obj, Boolean.valueOf(obj instanceof String))) {
                            kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type kotlin.String");
                            arguments.putString(str2, (String) obj);
                        } else if (kotlin.jvm.internal.j.c(obj, Boolean.valueOf(obj instanceof Boolean))) {
                            kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type kotlin.Boolean");
                            arguments.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (kotlin.jvm.internal.j.c(obj, Boolean.valueOf(obj instanceof Long))) {
                            kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type kotlin.Long");
                            arguments.putLong(str2, ((Long) obj).longValue());
                        } else if (kotlin.jvm.internal.j.c(obj, Boolean.valueOf(obj instanceof Serializable))) {
                            kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type java.io.Serializable");
                            arguments.putSerializable(str2, (Serializable) obj);
                        } else if (kotlin.jvm.internal.j.c(obj, Boolean.valueOf(obj instanceof Parcelable))) {
                            kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type android.os.Parcelable");
                            arguments.putParcelable(str2, (Parcelable) obj);
                        }
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        int[] iArrA = com.tplink.libbaseui.base.utils.g.a(i11);
        int i14 = iArrA[0];
        if (i14 != 0 && (i13 = iArrA[1]) != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
        }
        if (kotlin.jvm.internal.j.c(fragment, this.currentFragment)) {
            return;
        }
        if (fragment.isAdded()) {
            Fragment fragment2 = this.currentFragment;
            if (fragment2 != null) {
                fragmentTransactionBeginTransaction.hide(fragment2).show(fragment).commitAllowingStateLoss();
            }
        } else {
            Fragment fragment3 = this.currentFragment;
            if (fragment3 == null) {
                fragmentTransactionBeginTransaction.add(i12, fragment, str).commitAllowingStateLoss();
            } else {
                kotlin.jvm.internal.j.e(fragment3);
                fragmentTransactionBeginTransaction.hide(fragment3).add(i12, fragment, str).commitAllowingStateLoss();
            }
        }
        this.currentFragment = fragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.canBack = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String tag, Bundle bundle) {
        boolean z11;
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList;
        kotlin.jvm.internal.j.h(tag, "tag");
        com.tplink.libbaseui.base.utils.o oVar = new com.tplink.libbaseui.base.utils.o();
        oVar.d(tag);
        oVar.c(bundle);
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList2 = this.pageViewStack;
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList3 = null;
        if (linkedList2 == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
            linkedList2 = null;
        }
        if (linkedList2.size() > 0) {
            LinkedList<com.tplink.libbaseui.base.utils.o> linkedList4 = this.pageViewStack;
            if (linkedList4 == null) {
                kotlin.jvm.internal.j.y("pageViewStack");
                linkedList4 = null;
            }
            com.tplink.libbaseui.base.utils.o oVarPeek = linkedList4.peek();
            if (TextUtils.equals(tag, oVarPeek != null ? oVarPeek.b() : null)) {
                return;
            }
        }
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList5 = this.pageViewStack;
        if (linkedList5 == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
            linkedList5 = null;
        }
        Iterator<com.tplink.libbaseui.base.utils.o> it = linkedList5.iterator();
        kotlin.jvm.internal.j.g(it, "pageViewStack.iterator()");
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
                LinkedList<com.tplink.libbaseui.base.utils.o> linkedList6 = this.pageViewStack;
                if (linkedList6 == null) {
                    kotlin.jvm.internal.j.y("pageViewStack");
                    linkedList6 = null;
                }
                com.tplink.libbaseui.base.utils.o oVarPop = linkedList6.pop();
                kotlin.jvm.internal.j.g(oVarPop, "pageViewStack.pop()");
                if (t.r(oVarPop.b(), tag, true)) {
                    break;
                }
                linkedList = this.pageViewStack;
                if (linkedList == null) {
                    kotlin.jvm.internal.j.y("pageViewStack");
                    linkedList = null;
                }
            } while (linkedList.size() > 0);
        }
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList7 = this.pageViewStack;
        if (linkedList7 == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
        } else {
            linkedList3 = linkedList7;
        }
        linkedList3.push(oVar);
        ph(tag, bundle, z11 ? 4 : 3);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList;
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList2 = this.pageViewStack;
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList3 = null;
        if (linkedList2 == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
            linkedList2 = null;
        }
        if (linkedList2.size() < 1) {
            return;
        }
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList4 = this.pageViewStack;
        if (linkedList4 == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
            linkedList4 = null;
        }
        com.tplink.libbaseui.base.utils.o oVarPeek = linkedList4.peek();
        do {
            LinkedList<com.tplink.libbaseui.base.utils.o> linkedList5 = this.pageViewStack;
            if (linkedList5 == null) {
                kotlin.jvm.internal.j.y("pageViewStack");
                linkedList5 = null;
            }
            com.tplink.libbaseui.base.utils.o oVarPeek2 = linkedList5.peek();
            kotlin.jvm.internal.j.g(oVarPeek2, "pageViewStack.peek()");
            if (t.r(oVarPeek2.b(), str, true)) {
                break;
            }
            LinkedList<com.tplink.libbaseui.base.utils.o> linkedList6 = this.pageViewStack;
            if (linkedList6 == null) {
                kotlin.jvm.internal.j.y("pageViewStack");
                linkedList6 = null;
            }
            linkedList6.pop();
            linkedList = this.pageViewStack;
            if (linkedList == null) {
                kotlin.jvm.internal.j.y("pageViewStack");
                linkedList = null;
            }
        } while (linkedList.size() > 0);
        LinkedList<com.tplink.libbaseui.base.utils.o> linkedList7 = this.pageViewStack;
        if (linkedList7 == null) {
            kotlin.jvm.internal.j.y("pageViewStack");
        } else {
            linkedList3 = linkedList7;
        }
        linkedList3.push(oVarPeek);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_add_wifi_network;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        this.pageViewStack = new LinkedList<>();
        String strA = RobotChooseWifiFragment.INSTANCE.a();
        Bundle bundle = new Bundle();
        pf0.j jVar = pf0.j.f86523a;
        Od(strA, bundle);
    }

    public final RobotNetworkViewModel mh() {
        return gh();
    }

    public final void oh(boolean z11) {
        com.tplink.iot.view.quicksetup.base.j.l0(this, z11 ? R.color.common_colorAccent : R.color.white);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.canBack) {
            jh();
        }
    }

    public final void ph(String tag, Bundle bundle, int i11) {
        kotlin.jvm.internal.j.h(tag, "tag");
        Fragment fragmentKh = kotlin.jvm.internal.j.c(tag, RobotChooseWifiFragment.INSTANCE.a()) ? kh() : kotlin.jvm.internal.j.c(tag, RobotJoinNetworkFragment.INSTANCE.a()) ? lh() : null;
        this.canBack = true;
        if (fragmentKh != null) {
            nh(fragmentKh, tag, bundle, i11, R.id.container);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<p20.a<Integer>> mutableLiveDataY1 = gh().y1();
        final yf0.l<p20.a<Integer>, pf0.j> lVar = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotAddWifiNetworkActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                Integer numA = aVar.a();
                if (numA == null) {
                    return;
                }
                int iIntValue = numA.intValue();
                RobotNetworkViewModel.Companion companion = RobotNetworkViewModel.INSTANCE;
                if (iIntValue == companion.b()) {
                    y.a(RobotAddWifiNetworkActivity.this);
                    RobotAddWifiNetworkActivity.this.finish();
                } else if (iIntValue == companion.a()) {
                    RobotAddWifiNetworkActivity.this.onBackPressed();
                }
            }
        };
        mutableLiveDataY1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAddWifiNetworkActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }
}
