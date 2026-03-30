package com.tplink.iot.kasadevices.kasaswitch.view;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.manager.SupportRequestManagerFragment;
import com.tplink.iot.databinding.ActivityBaseOnboardingFlowBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchDimmerConfigurationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\u001c\u0010\u0011\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchDimmerConfigurationActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityBaseOnboardingFlowBinding;", "Lve/a;", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "Lpf0/j;", "L2", "", "gh", "eh", "fh", "", "getLayoutId", "initView", "jf", "onBackPressed", StreamFinish.StreamFinishReason.FINISH, "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchDimmerConfigurationActivity extends IoTMVVMBaseActivity<ActivityBaseOnboardingFlowBinding> implements ve.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f42938a = new LinkedHashMap();

    private final void L2(Fragment fragment, String str) {
        Fragment fragmentPrevious;
        if (fragment == null || str == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        kotlin.jvm.internal.j.g(fragments, "supportFragmentManager.fragments");
        if (fragments.size() > 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right);
            ListIterator<Fragment> listIterator = fragments.listIterator(fragments.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    fragmentPrevious = null;
                    break;
                } else {
                    fragmentPrevious = listIterator.previous();
                    if (!(fragmentPrevious instanceof SupportRequestManagerFragment)) {
                        break;
                    }
                }
            }
            Fragment fragment2 = fragmentPrevious;
            if (fragment2 == null) {
                fragment2 = fragments.get(fragments.size() - 1);
            }
            fragmentTransactionBeginTransaction.hide(fragment2).addToBackStack(fragment2.getTag());
        }
        if (fragment.isAdded()) {
            fragmentTransactionBeginTransaction.show(fragment);
        } else {
            fragmentTransactionBeginTransaction.add(getMBinding().f25841a.getId(), fragment, str);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    private final boolean eh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof a)) {
            return false;
        }
        Boolean boolD9 = ((a) lifecycleOwnerFindFragmentById).D9();
        kotlin.jvm.internal.j.g(boolD9, "{\n            fragment.goMainFragment()\n        }");
        return boolD9.booleanValue();
    }

    private final boolean fh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof a)) {
            return false;
        }
        Boolean boolU8 = ((a) lifecycleOwnerFindFragmentById).U8();
        kotlin.jvm.internal.j.g(boolU8, "{\n            fragment.o…ntBackPressed()\n        }");
        return boolU8.booleanValue();
    }

    private final boolean gh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42938a.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42938a;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.app.Activity
    public void finish() {
        if (gh()) {
            return;
        }
        super.finish();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_base_onboarding_flow;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        L2((SwitchDimmerConfigurationFragment) IoTMVVMBaseFragment.INSTANCE.b(new SwitchDimmerConfigurationFragment(), getMDeviceIdMD5()), SwitchDimmerConfigurationFragment.INSTANCE.b());
    }

    @Override // ve.a
    public void jf(Fragment fragment, String str) {
        L2(fragment, str);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (fh()) {
            return;
        }
        if (eh()) {
            clearFragmentBackStack();
        } else if (gh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }
}
