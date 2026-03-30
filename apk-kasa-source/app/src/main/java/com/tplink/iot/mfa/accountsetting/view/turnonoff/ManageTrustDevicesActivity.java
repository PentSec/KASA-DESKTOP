package com.tplink.iot.mfa.accountsetting.view.turnonoff;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ActivityManageTrustedDevicesBinding;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel;
import com.tplink.iot.mfa.accountsetting.view.TerminalListItemDecoration;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jt.c;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManageTrustDevicesActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\t\u001a\u00020\u0002H\u0016R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/ManageTrustDevicesActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "lh", "initView", "nh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onBackPressed", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "a", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "Lcom/tplink/iot/databinding/ActivityManageTrustedDevicesBinding;", "b", "Lcom/tplink/iot/databinding/ActivityManageTrustedDevicesBinding;", "mBinding", "Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/ManageTrustDeviceAdapter;", "c", "Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/ManageTrustDeviceAdapter;", "adapter", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ManageTrustDevicesActivity extends BaseActivity {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityManageTrustedDevicesBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ManageTrustDeviceAdapter adapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f46367d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.turnonoff.ManageTrustDevicesActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ManageTrustDevicesActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/ManageTrustDevicesActivity$a;", "", "Landroid/app/Activity;", "activity", "", "Lcom/tplink/cloud/bean/mfa/result/CandidateTerminalInfo;", "candidateTerminalInfoList", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, List<? extends CandidateTerminalInfo> candidateTerminalInfoList) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(candidateTerminalInfoList, "candidateTerminalInfoList");
            Intent intent = new Intent(activity, (Class<?>) ManageTrustDevicesActivity.class);
            intent.putExtra("CANDIDATE_TERMINAL_INFO_LIST", xc0.b.g(candidateTerminalInfoList));
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void initView() {
        ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding = this.mBinding;
        ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding2 = null;
        if (activityManageTrustedDevicesBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityManageTrustedDevicesBinding = null;
        }
        TextView textView = activityManageTrustedDevicesBinding.f28195g;
        c.Companion companion = jt.c.INSTANCE;
        boolean z11 = true;
        textView.setText(getString(R.string.manage_trusted_devices_subtitle, getString(companion.c()), getString(companion.c())));
        if (com.tplink.libbaseui.base.core.m.i()) {
            ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding3 = this.mBinding;
            if (activityManageTrustedDevicesBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityManageTrustedDevicesBinding3 = null;
            }
            activityManageTrustedDevicesBinding3.f28191c.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        } else {
            ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding4 = this.mBinding;
            if (activityManageTrustedDevicesBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityManageTrustedDevicesBinding4 = null;
            }
            activityManageTrustedDevicesBinding4.f28191c.setTextColor(getResources().getColor(R.color.color_3742FA));
        }
        Intent intent = getIntent();
        if (intent == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        String stringExtra = intent.getStringExtra("CANDIDATE_TERMINAL_INFO_LIST");
        List arrayList = new ArrayList();
        if (stringExtra != null && stringExtra.length() != 0) {
            z11 = false;
        }
        if (!z11) {
            arrayList = xc0.b.e(stringExtra, CandidateTerminalInfo.class);
            kotlin.jvm.internal.j.g(arrayList, "jsonToList(candidateTerm…TerminalInfo::class.java)");
        }
        CandidateTerminalInfo candidateTerminalInfo = new CandidateTerminalInfo();
        candidateTerminalInfo.setTerminalMeta("1");
        candidateTerminalInfo.setAppType(com.tplink.libbaseui.base.core.h.f64139a);
        candidateTerminalInfo.setTerminalUUID(com.tplink.libbaseui.base.core.h.f64140b);
        candidateTerminalInfo.setTerminalName(com.tplink.libbaseui.base.core.h.f64146h);
        arrayList.add(0, candidateTerminalInfo);
        this.adapter = new ManageTrustDeviceAdapter(this, arrayList);
        ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding5 = this.mBinding;
        if (activityManageTrustedDevicesBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityManageTrustedDevicesBinding5 = null;
        }
        activityManageTrustedDevicesBinding5.f28192d.setLayoutManager(new LinearLayoutManager(this));
        ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding6 = this.mBinding;
        if (activityManageTrustedDevicesBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityManageTrustedDevicesBinding6 = null;
        }
        RecyclerView recyclerView = activityManageTrustedDevicesBinding6.f28192d;
        ManageTrustDeviceAdapter manageTrustDeviceAdapter = this.adapter;
        if (manageTrustDeviceAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            manageTrustDeviceAdapter = null;
        }
        recyclerView.setAdapter(manageTrustDeviceAdapter);
        ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding7 = this.mBinding;
        if (activityManageTrustedDevicesBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityManageTrustedDevicesBinding7 = null;
        }
        activityManageTrustedDevicesBinding7.f28192d.addItemDecoration(new TerminalListItemDecoration(this));
        ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding8 = this.mBinding;
        if (activityManageTrustedDevicesBinding8 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityManageTrustedDevicesBinding8 = null;
        }
        activityManageTrustedDevicesBinding8.f28190b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageTrustDevicesActivity.jh(this.f46414a, view);
            }
        });
        ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding9 = this.mBinding;
        if (activityManageTrustedDevicesBinding9 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityManageTrustedDevicesBinding2 = activityManageTrustedDevicesBinding9;
        }
        activityManageTrustedDevicesBinding2.f28191c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageTrustDevicesActivity.kh(this.f46415a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(ManageTrustDevicesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MFASettingsViewModel mFASettingsViewModel = this$0.mViewModel;
        ManageTrustDeviceAdapter manageTrustDeviceAdapter = null;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        ManageTrustDeviceAdapter manageTrustDeviceAdapter2 = this$0.adapter;
        if (manageTrustDeviceAdapter2 == null) {
            kotlin.jvm.internal.j.y("adapter");
        } else {
            manageTrustDeviceAdapter = manageTrustDeviceAdapter2;
        }
        mFASettingsViewModel.C1(manageTrustDeviceAdapter.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(ManageTrustDevicesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    private final void lh() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        LiveData<Boolean> liveDataI1 = mFASettingsViewModel.i1();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.ManageTrustDevicesActivity$initViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean trusted) {
                ActivityManageTrustedDevicesBinding activityManageTrustedDevicesBinding = this.this$0.mBinding;
                if (activityManageTrustedDevicesBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityManageTrustedDevicesBinding = null;
                }
                activityManageTrustedDevicesBinding.f28190b.f();
                kotlin.jvm.internal.j.g(trusted, "trusted");
                if (!trusted.booleanValue()) {
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                } else {
                    this.this$0.finish();
                    this.this$0.gotoActivity(LoginSecurityActivity.class);
                }
            }
        };
        liveDataI1.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ManageTrustDevicesActivity.mh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void nh() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        c.Companion companion = jt.c.INSTANCE;
        builder.q(getString(R.string.unselect_candidate_terminal_title, getString(companion.c()), getString(companion.c()))).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.c
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                ManageTrustDevicesActivity.oh(tPLongMaterialDialogV2Create, this, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TPLongMaterialDialogV2 mUnselectDialog, ManageTrustDevicesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(mUnselectDialog, "$mUnselectDialog");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        mUnselectDialog.dismiss();
        this$0.gotoActivity(LoginSecurityActivity.class);
        this$0.finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ManageTrustDeviceAdapter manageTrustDeviceAdapter = this.adapter;
        ManageTrustDeviceAdapter manageTrustDeviceAdapter2 = null;
        if (manageTrustDeviceAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            manageTrustDeviceAdapter = null;
        }
        if (manageTrustDeviceAdapter.getHasShowDialog()) {
            gotoActivity(LoginSecurityActivity.class);
            finish();
            return;
        }
        nh();
        ManageTrustDeviceAdapter manageTrustDeviceAdapter3 = this.adapter;
        if (manageTrustDeviceAdapter3 == null) {
            kotlin.jvm.internal.j.y("adapter");
        } else {
            manageTrustDeviceAdapter2 = manageTrustDeviceAdapter3;
        }
        manageTrustDeviceAdapter2.t();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_manage_trusted_devices);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…y_manage_trusted_devices)");
        this.mBinding = (ActivityManageTrustedDevicesBinding) contentView;
        lh();
        initView();
    }
}
