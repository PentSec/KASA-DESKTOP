package com.tplink.iot.mfa.accountsetting.view.loginactivity;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ActivityLoginRecordBinding;
import com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel;
import com.tplink.iot.mfa.accountsetting.view.TerminalListItemDecoration;
import com.tplink.iot.mfa.accountsetting.view.loginactivity.LoginRecordBottomSheetDialog;
import com.tplink.iot.mfa.accountsetting.view.o0;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jt.c;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: LoginRecordActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000eH\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/mfa/accountsetting/view/o0;", "Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordBottomSheetDialog$b;", "Lpf0/j;", "initView", "mh", "lh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "", "position", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "loginTerminalInfo", "Pg", "terminalInfo", "Ke", "Lcom/tplink/iot/databinding/ActivityLoginRecordBinding;", "a", "Lcom/tplink/iot/databinding/ActivityLoginRecordBinding;", "mBinding", "Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordAdapter;", "b", "Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordAdapter;", "adapter", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "c", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "", "d", "Z", "mIs24HourFormat", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LoginRecordActivity extends BaseActivity implements o0, LoginRecordBottomSheetDialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityLoginRecordBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private LoginRecordAdapter adapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f46295e = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIs24HourFormat = true;

    private final void initView() {
        setToolbarTitle(R.string.login_activity);
        this.adapter = new LoginRecordAdapter(this, this);
        ActivityLoginRecordBinding activityLoginRecordBinding = this.mBinding;
        MFASettingsViewModel mFASettingsViewModel = null;
        if (activityLoginRecordBinding == null) {
            j.y("mBinding");
            activityLoginRecordBinding = null;
        }
        activityLoginRecordBinding.f28183a.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ActivityLoginRecordBinding activityLoginRecordBinding2 = this.mBinding;
        if (activityLoginRecordBinding2 == null) {
            j.y("mBinding");
            activityLoginRecordBinding2 = null;
        }
        activityLoginRecordBinding2.f28183a.addItemDecoration(new TerminalListItemDecoration(this));
        ActivityLoginRecordBinding activityLoginRecordBinding3 = this.mBinding;
        if (activityLoginRecordBinding3 == null) {
            j.y("mBinding");
            activityLoginRecordBinding3 = null;
        }
        RecyclerView recyclerView = activityLoginRecordBinding3.f28183a;
        LoginRecordAdapter loginRecordAdapter = this.adapter;
        if (loginRecordAdapter == null) {
            j.y("adapter");
            loginRecordAdapter = null;
        }
        recyclerView.setAdapter(loginRecordAdapter);
        ActivityLoginRecordBinding activityLoginRecordBinding4 = this.mBinding;
        if (activityLoginRecordBinding4 == null) {
            j.y("mBinding");
            activityLoginRecordBinding4 = null;
        }
        activityLoginRecordBinding4.f28184b.setHeader(new com.tplink.iot.widget.g());
        ActivityLoginRecordBinding activityLoginRecordBinding5 = this.mBinding;
        if (activityLoginRecordBinding5 == null) {
            j.y("mBinding");
            activityLoginRecordBinding5 = null;
        }
        activityLoginRecordBinding5.f28184b.setEnableFooter(false);
        ActivityLoginRecordBinding activityLoginRecordBinding6 = this.mBinding;
        if (activityLoginRecordBinding6 == null) {
            j.y("mBinding");
            activityLoginRecordBinding6 = null;
        }
        activityLoginRecordBinding6.f28184b.setListener(new a());
        ActivityLoginRecordBinding activityLoginRecordBinding7 = this.mBinding;
        if (activityLoginRecordBinding7 == null) {
            j.y("mBinding");
            activityLoginRecordBinding7 = null;
        }
        activityLoginRecordBinding7.f28184b.e();
        MFASettingsViewModel mFASettingsViewModel2 = this.mViewModel;
        if (mFASettingsViewModel2 == null) {
            j.y("mViewModel");
        } else {
            mFASettingsViewModel = mFASettingsViewModel2;
        }
        mFASettingsViewModel.k1();
    }

    private final void lh() {
        boolean zU = y.u(this);
        if (zU != this.mIs24HourFormat) {
            this.mIs24HourFormat = zU;
            LoginRecordAdapter loginRecordAdapter = this.adapter;
            if (loginRecordAdapter == null) {
                j.y("adapter");
                loginRecordAdapter = null;
            }
            loginRecordAdapter.notifyDataSetChanged();
        }
    }

    private final void mh() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        MFASettingsViewModel mFASettingsViewModel2 = null;
        if (mFASettingsViewModel == null) {
            j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        LiveData<List<TerminalInfo>> liveDataR0 = mFASettingsViewModel.R0();
        final l<List<TerminalInfo>, pf0.j> lVar = new l<List<TerminalInfo>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.LoginRecordActivity$initViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<TerminalInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TerminalInfo> terminalInfoList) {
                ActivityLoginRecordBinding activityLoginRecordBinding = this.this$0.mBinding;
                LoginRecordAdapter loginRecordAdapter = null;
                if (activityLoginRecordBinding == null) {
                    j.y("mBinding");
                    activityLoginRecordBinding = null;
                }
                activityLoginRecordBinding.f28184b.A();
                j.g(terminalInfoList, "terminalInfoList");
                if (!terminalInfoList.isEmpty()) {
                    LoginRecordAdapter loginRecordAdapter2 = this.this$0.adapter;
                    if (loginRecordAdapter2 == null) {
                        j.y("adapter");
                    } else {
                        loginRecordAdapter = loginRecordAdapter2;
                    }
                    loginRecordAdapter.q(terminalInfoList);
                }
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginRecordActivity.nh(lVar, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel3 = this.mViewModel;
        if (mFASettingsViewModel3 == null) {
            j.y("mViewModel");
            mFASettingsViewModel3 = null;
        }
        LiveData<Integer> liveDataK0 = mFASettingsViewModel3.K0();
        final l<Integer, pf0.j> lVar2 = new l<Integer, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.LoginRecordActivity$initViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer deletedPosition) {
                j.g(deletedPosition, "deletedPosition");
                if (deletedPosition.intValue() >= 0) {
                    f0.O(this.this$0, R.string.wss_success, null);
                } else {
                    f0.A(this.this$0, R.string.general_failed);
                }
            }
        };
        liveDataK0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginRecordActivity.oh(lVar2, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel4 = this.mViewModel;
        if (mFASettingsViewModel4 == null) {
            j.y("mViewModel");
        } else {
            mFASettingsViewModel2 = mFASettingsViewModel4;
        }
        LiveData<Boolean> liveDataG1 = mFASettingsViewModel2.g1();
        final l<Boolean, pf0.j> lVar3 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.LoginRecordActivity$initViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean removed) {
                j.g(removed, "removed");
                if (removed.booleanValue()) {
                    f0.P(this.this$0, null);
                } else {
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataG1.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginRecordActivity.ph(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(TPLongMaterialDialogV2 mRemoveTrustedDeviceDialog, LoginRecordActivity this$0, TerminalInfo terminalInfo, View view) {
        j.h(mRemoveTrustedDeviceDialog, "$mRemoveTrustedDeviceDialog");
        j.h(this$0, "this$0");
        j.h(terminalInfo, "$terminalInfo");
        mRemoveTrustedDeviceDialog.dismiss();
        f0.w(this$0);
        MFASettingsViewModel mFASettingsViewModel = this$0.mViewModel;
        if (mFASettingsViewModel == null) {
            j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        String terminalUUID = terminalInfo.getTerminalUUID();
        j.g(terminalUUID, "terminalInfo.terminalUUID");
        mFASettingsViewModel.w1(terminalUUID);
    }

    @Override // com.tplink.iot.mfa.accountsetting.view.loginactivity.LoginRecordBottomSheetDialog.b
    public void Ke(final TerminalInfo terminalInfo) {
        j.h(terminalInfo, "terminalInfo");
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        c.Companion companion = jt.c.INSTANCE;
        builder.q(getString(R.string.untrust_terminal_title, companion.e(this, terminalInfo.getTerminalName()))).g(getString(R.string.remove_trusted_device_message, getString(companion.c()))).l(R.string.common_untrust, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.d
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                LoginRecordActivity.qh(tPLongMaterialDialogV2Create, this, terminalInfo, view);
            }
        }).i(R.string.common_cancel, R.color.common_grey, null).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    @Override // com.tplink.iot.mfa.accountsetting.view.o0
    public void Pg(int i11, TerminalInfo loginTerminalInfo) {
        j.h(loginTerminalInfo, "loginTerminalInfo");
        LoginRecordBottomSheetDialog.Companion aVar = LoginRecordBottomSheetDialog.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        j.g(supportFragmentManager, "supportFragmentManager");
        aVar.a(loginTerminalInfo, this, supportFragmentManager);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_login_record);
        j.g(contentView, "setContentView(this, R.l…ut.activity_login_record)");
        ActivityLoginRecordBinding activityLoginRecordBinding = (ActivityLoginRecordBinding) contentView;
        this.mBinding = activityLoginRecordBinding;
        if (activityLoginRecordBinding == null) {
            j.y("mBinding");
            activityLoginRecordBinding = null;
        }
        activityLoginRecordBinding.setLifecycleOwner(this);
        this.mIs24HourFormat = y.u(this);
        mh();
        initView();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        lh();
    }

    /* JADX INFO: compiled from: LoginRecordActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordActivity$a", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements PullToRefreshContainer.f {
        a() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            MFASettingsViewModel mFASettingsViewModel = LoginRecordActivity.this.mViewModel;
            if (mFASettingsViewModel == null) {
                j.y("mViewModel");
                mFASettingsViewModel = null;
            }
            mFASettingsViewModel.O0();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
