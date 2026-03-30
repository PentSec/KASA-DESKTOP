package com.tplink.iot.mfa.accountsetting.view.trusteddevices;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.LayoutTrustedActivityBinding;
import com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel;
import com.tplink.iot.mfa.accountsetting.view.TerminalListItemDecoration;
import com.tplink.iot.mfa.accountsetting.view.o0;
import com.tplink.iot.widget.g;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jt.c;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: TrustedDevicesActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/trusteddevices/TrustedDevicesActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/mfa/accountsetting/view/o0;", "Lpf0/j;", "kh", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "position", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "trustedTerminalInfo", "Pg", "Lcom/tplink/iot/mfa/accountsetting/view/trusteddevices/TrustedDevicesAdapter;", "a", "Lcom/tplink/iot/mfa/accountsetting/view/trusteddevices/TrustedDevicesAdapter;", "adapter", "Lcom/tplink/iot/databinding/LayoutTrustedActivityBinding;", "b", "Lcom/tplink/iot/databinding/LayoutTrustedActivityBinding;", "mBinding", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "c", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TrustedDevicesActivity extends BaseActivity implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TrustedDevicesAdapter adapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private LayoutTrustedActivityBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f46341d = new LinkedHashMap();

    private final void initView() {
        setToolbarTitle(getString(R.string.trusted_devices));
        this.adapter = new TrustedDevicesAdapter(this, this);
        LayoutTrustedActivityBinding layoutTrustedActivityBinding = this.mBinding;
        MFASettingsViewModel mFASettingsViewModel = null;
        if (layoutTrustedActivityBinding == null) {
            j.y("mBinding");
            layoutTrustedActivityBinding = null;
        }
        layoutTrustedActivityBinding.f38334b.setLayoutManager(new LinearLayoutManager(this));
        LayoutTrustedActivityBinding layoutTrustedActivityBinding2 = this.mBinding;
        if (layoutTrustedActivityBinding2 == null) {
            j.y("mBinding");
            layoutTrustedActivityBinding2 = null;
        }
        RecyclerView recyclerView = layoutTrustedActivityBinding2.f38334b;
        TrustedDevicesAdapter trustedDevicesAdapter = this.adapter;
        if (trustedDevicesAdapter == null) {
            j.y("adapter");
            trustedDevicesAdapter = null;
        }
        recyclerView.setAdapter(trustedDevicesAdapter);
        LayoutTrustedActivityBinding layoutTrustedActivityBinding3 = this.mBinding;
        if (layoutTrustedActivityBinding3 == null) {
            j.y("mBinding");
            layoutTrustedActivityBinding3 = null;
        }
        layoutTrustedActivityBinding3.f38334b.addItemDecoration(new TerminalListItemDecoration(this));
        LayoutTrustedActivityBinding layoutTrustedActivityBinding4 = this.mBinding;
        if (layoutTrustedActivityBinding4 == null) {
            j.y("mBinding");
            layoutTrustedActivityBinding4 = null;
        }
        layoutTrustedActivityBinding4.f38333a.setHeader(new g());
        LayoutTrustedActivityBinding layoutTrustedActivityBinding5 = this.mBinding;
        if (layoutTrustedActivityBinding5 == null) {
            j.y("mBinding");
            layoutTrustedActivityBinding5 = null;
        }
        layoutTrustedActivityBinding5.f38333a.setEnableFooter(false);
        LayoutTrustedActivityBinding layoutTrustedActivityBinding6 = this.mBinding;
        if (layoutTrustedActivityBinding6 == null) {
            j.y("mBinding");
            layoutTrustedActivityBinding6 = null;
        }
        layoutTrustedActivityBinding6.f38333a.setListener(new a());
        LayoutTrustedActivityBinding layoutTrustedActivityBinding7 = this.mBinding;
        if (layoutTrustedActivityBinding7 == null) {
            j.y("mBinding");
            layoutTrustedActivityBinding7 = null;
        }
        layoutTrustedActivityBinding7.f38333a.e();
        MFASettingsViewModel mFASettingsViewModel2 = this.mViewModel;
        if (mFASettingsViewModel2 == null) {
            j.y("mViewModel");
        } else {
            mFASettingsViewModel = mFASettingsViewModel2;
        }
        mFASettingsViewModel.k1();
    }

    private final void kh() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        MFASettingsViewModel mFASettingsViewModel2 = null;
        if (mFASettingsViewModel == null) {
            j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        LiveData<List<TerminalInfo>> liveDataJ1 = mFASettingsViewModel.j1();
        final l<List<TerminalInfo>, pf0.j> lVar = new l<List<TerminalInfo>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.trusteddevices.TrustedDevicesActivity$initViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<TerminalInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TerminalInfo> trustedDeviceList) {
                LayoutTrustedActivityBinding layoutTrustedActivityBinding = this.this$0.mBinding;
                TrustedDevicesAdapter trustedDevicesAdapter = null;
                if (layoutTrustedActivityBinding == null) {
                    j.y("mBinding");
                    layoutTrustedActivityBinding = null;
                }
                layoutTrustedActivityBinding.f38333a.A();
                j.g(trustedDeviceList, "trustedDeviceList");
                if (!trustedDeviceList.isEmpty()) {
                    TrustedDevicesAdapter trustedDevicesAdapter2 = this.this$0.adapter;
                    if (trustedDevicesAdapter2 == null) {
                        j.y("adapter");
                    } else {
                        trustedDevicesAdapter = trustedDevicesAdapter2;
                    }
                    trustedDevicesAdapter.q(trustedDeviceList);
                }
            }
        };
        liveDataJ1.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.trusteddevices.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TrustedDevicesActivity.lh(lVar, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel3 = this.mViewModel;
        if (mFASettingsViewModel3 == null) {
            j.y("mViewModel");
        } else {
            mFASettingsViewModel2 = mFASettingsViewModel3;
        }
        LiveData<Integer> liveDataH1 = mFASettingsViewModel2.h1();
        final l<Integer, pf0.j> lVar2 = new l<Integer, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.trusteddevices.TrustedDevicesActivity$initViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer removedPosition) {
                j.g(removedPosition, "removedPosition");
                if (removedPosition.intValue() >= 0) {
                    f0.O(this.this$0, R.string.wss_success, null);
                } else {
                    f0.A(this.this$0, R.string.general_failed);
                }
            }
        };
        liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.trusteddevices.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TrustedDevicesActivity.mh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(TPLongMaterialDialogV2 mRemoveTrustedDeviceDialog, TrustedDevicesActivity this$0, int i11, TerminalInfo trustedTerminalInfo, View view) {
        j.h(mRemoveTrustedDeviceDialog, "$mRemoveTrustedDeviceDialog");
        j.h(this$0, "this$0");
        j.h(trustedTerminalInfo, "$trustedTerminalInfo");
        mRemoveTrustedDeviceDialog.dismiss();
        f0.w(this$0);
        MFASettingsViewModel mFASettingsViewModel = this$0.mViewModel;
        if (mFASettingsViewModel == null) {
            j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        String terminalUUID = trustedTerminalInfo.getTerminalUUID();
        j.g(terminalUUID, "trustedTerminalInfo.terminalUUID");
        mFASettingsViewModel.t1(i11, terminalUUID);
    }

    @Override // com.tplink.iot.mfa.accountsetting.view.o0
    public void Pg(final int i11, final TerminalInfo trustedTerminalInfo) {
        j.h(trustedTerminalInfo, "trustedTerminalInfo");
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        c.Companion companion = jt.c.INSTANCE;
        builder.q(getString(R.string.remove_trusted_device_title, companion.e(this, trustedTerminalInfo.getTerminalName()))).g(getString(R.string.remove_trusted_device_message, getString(companion.c()))).l(R.string.common_remove, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.trusteddevices.c
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                TrustedDevicesActivity.nh(tPLongMaterialDialogV2Create, this, i11, trustedTerminalInfo, view);
            }
        }).i(R.string.common_cancel, R.color.common_grey, null).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.layout_trusted_activity);
        j.g(contentView, "setContentView(this, R.l….layout_trusted_activity)");
        this.mBinding = (LayoutTrustedActivityBinding) contentView;
        kh();
        initView();
    }

    /* JADX INFO: compiled from: TrustedDevicesActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/mfa/accountsetting/view/trusteddevices/TrustedDevicesActivity$a", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements PullToRefreshContainer.f {
        a() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            MFASettingsViewModel mFASettingsViewModel = TrustedDevicesActivity.this.mViewModel;
            if (mFASettingsViewModel == null) {
                j.y("mViewModel");
                mFASettingsViewModel = null;
            }
            mFASettingsViewModel.k1();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
