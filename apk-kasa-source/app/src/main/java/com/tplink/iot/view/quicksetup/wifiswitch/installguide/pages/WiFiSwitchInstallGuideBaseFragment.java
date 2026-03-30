package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.quicksetup.ble.common.BleCommonGuideActivity;
import com.tplink.iot.view.quicksetup.ble.common.BleCommonGuideKasaStyleActivity;
import com.tplink.iot.view.quicksetup.softap.common.SoftApCommonGuideActivity;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.viewmodel.WiFiSwitchInstallGuideViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import pf0.f;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007R\u001b\u0010\u0010\u001a\u00020\u000b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/devicecommon/view/pager/BasePageFragment;", "Landroid/view/View$OnClickListener;", "", "kd", "Lpf0/j;", "qd", "rd", "gd", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/viewmodel/WiFiSwitchInstallGuideViewModel;", "i", "Lpf0/f;", "pd", "()Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/viewmodel/WiFiSwitchInstallGuideViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class WiFiSwitchInstallGuideBaseFragment<VDB extends ViewDataBinding> extends BasePageFragment<VDB> implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56839k = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(WiFiSwitchInstallGuideViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(WiFiSwitchInstallGuideBaseFragment this$0, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        this$0.qd();
    }

    @Override // com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56839k.clear();
    }

    public final void gd() {
        String string = getString(R.string.confirm_exit);
        j.g(string, "getString(R.string.confirm_exit)");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AlertDialog.Builder builderPc = AlertStyleDialogFragment.Pc(activity, R.style.AppAlertDialog);
            builderPc.setPositiveButton(R.string.button_exit, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    WiFiSwitchInstallGuideBaseFragment.jd(this.f56897a, dialogInterface, i11);
                }
            });
            AlertStyleDialogFragment.gd("", string, builderPc).sd(activity, "ConfirmExitDialogFragment");
        }
    }

    public final String kd() {
        return isAdded() ? pd().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String() : "S500";
    }

    @Override // com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    protected final WiFiSwitchInstallGuideViewModel pd() {
        return (WiFiSwitchInstallGuideViewModel) this.mViewModel.getValue();
    }

    public final void qd() {
        if (isAdded()) {
            Intent intent = new Intent(getActivity(), (Class<?>) MainActivity.class);
            intent.addFlags(67108864);
            startActivity(intent);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
            }
        }
    }

    public final void rd() {
        if (isAdded()) {
            String strO = pd().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String();
            if (!com.tplink.iot.devices.wifiswitch.utils.a.h(strO)) {
                SoftApCommonGuideActivity.Companion aVar = SoftApCommonGuideActivity.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                j.g(fragmentActivityRequireActivity, "requireActivity()");
                aVar.a(fragmentActivityRequireActivity, strO);
                return;
            }
            if (com.tplink.iot.devices.wifiswitch.utils.a.j(strO)) {
                BleCommonGuideKasaStyleActivity.Companion aVar2 = BleCommonGuideKasaStyleActivity.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                j.g(fragmentActivityRequireActivity2, "requireActivity()");
                aVar2.a(fragmentActivityRequireActivity2, strO);
                return;
            }
            BleCommonGuideActivity.Companion aVar3 = BleCommonGuideActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            j.g(fragmentActivityRequireActivity3, "requireActivity()");
            aVar3.a(fragmentActivityRequireActivity3, strO);
        }
    }
}
