package com.tplink.iot.kasalogin;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.kasalogin.view.SignOutBottomSheetDialog;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.iot.view.account.AccountChangeNameActivity;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager;
import com.tplink.iot.viewmodel.account.AccountInfoViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpcontrols.TPCircleMaskView;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaAccountActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 M2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001;B\u0007¢\u0006\u0004\bK\u0010LJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\u001e\u0010\u0015\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0013\u001a\u00020\fH\u0003J\b\u0010\u0016\u001a\u00020\u0004H\u0003J\u0016\u0010\u0017\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0004H\u0002J\b\u0010\u0019\u001a\u00020\u0004H\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0016\u0010#\u001a\u00020\u00042\f\u0010\"\u001a\b\u0018\u00010 R\u00020!H\u0002J\u0012\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\b\u0010'\u001a\u00020\u0004H\u0014J\"\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J/\u00100\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u000e\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0010\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u000202H\u0016J\b\u00105\u001a\u00020\u0004H\u0016J\u0010\u00109\u001a\u0004\u0018\u0001082\u0006\u00107\u001a\u000206R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006N"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaAccountActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/kasalogin/view/SignOutBottomSheetDialog$b;", "Lpf0/j;", "initView", "Ah", "xh", "Mh", "Lcom/tplink/cloud/context/TCAccountBean;", "accountBean", "Bh", "", "defaultAvatar", "zh", "Dh", "Lh", "", "permissionsList", "permission", "", "rh", "th", "vh", "Hh", "Jh", "Sh", "Rh", "yh", "Landroid/content/Intent;", "data", "wh", "Lcom/tplink/iot/viewmodel/account/AccountInfoViewModel$h;", "Lcom/tplink/iot/viewmodel/account/AccountInfoViewModel;", "notice", "Ch", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "", "requestCode", "resultCode", "onActivityResult", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/view/View;", "v", "onClick", "g7", "Landroid/content/Context;", "context", "Ljava/io/File;", "sh", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "accountName", "Lcom/tplink/libtpcontrols/TPCircleMaskView;", "b", "Lcom/tplink/libtpcontrols/TPCircleMaskView;", "accountIcon", "c", "Landroid/view/View;", "mSettingIcon", "d", "Lcom/tplink/iot/viewmodel/account/AccountInfoViewModel;", "mViewModel", "e", "Ljava/io/File;", "mImgFile", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaAccountActivity extends BaseActivity implements View.OnClickListener, SignOutBottomSheetDialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextView accountName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TPCircleMaskView accountIcon;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View mSettingIcon;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AccountInfoViewModel mViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private File mImgFile;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f45786f = new LinkedHashMap();

    private final void Ah() {
        e9.c cVarD = e9.c.d(this);
        String strB = cVarD.b();
        if (!(strB == null || strB.length() == 0)) {
            cVarD.b();
            return;
        }
        String strF = zd0.b.f();
        if (strF == null || strF.length() == 0) {
            return;
        }
        zd0.b.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bh(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null) {
            AccountInfoViewModel accountInfoViewModel = null;
            if (TextUtils.isEmpty(tCAccountBean.getNickName())) {
                TextView textView = this.accountName;
                if (textView == null) {
                    kotlin.jvm.internal.j.y("accountName");
                    textView = null;
                }
                textView.setText(com.tplink.iot.Utils.y0.c(tCAccountBean.getEmail()));
            } else {
                TextView textView2 = this.accountName;
                if (textView2 == null) {
                    kotlin.jvm.internal.j.y("accountName");
                    textView2 = null;
                }
                textView2.setText(tCAccountBean.getNickName());
            }
            String avatarUrl = tCAccountBean.getAvatarUrl();
            if (avatarUrl == null) {
                AccountInfoViewModel accountInfoViewModel2 = this.mViewModel;
                if (accountInfoViewModel2 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                } else {
                    accountInfoViewModel = accountInfoViewModel2;
                }
                String strD = accountInfoViewModel.D();
                kotlin.jvm.internal.j.g(strD, "mViewModel.defaultAvatar");
                zh(strD);
                return;
            }
            TPCircleMaskView tPCircleMaskView = this.accountIcon;
            if (tPCircleMaskView == null) {
                kotlin.jvm.internal.j.y("accountIcon");
                tPCircleMaskView = null;
            }
            tPCircleMaskView.setImageUrl(avatarUrl);
            AccountInfoViewModel accountInfoViewModel3 = this.mViewModel;
            if (accountInfoViewModel3 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                accountInfoViewModel = accountInfoViewModel3;
            }
            accountInfoViewModel.I(avatarUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ch(AccountInfoViewModel.h hVar) {
        if (hVar == null) {
            com.tplink.iot.Utils.i.a(this);
            return;
        }
        int iA = hVar.a();
        TPCircleMaskView tPCircleMaskView = null;
        if (iA == -1) {
            TPCircleMaskView tPCircleMaskView2 = this.accountIcon;
            if (tPCircleMaskView2 == null) {
                kotlin.jvm.internal.j.y("accountIcon");
            } else {
                tPCircleMaskView = tPCircleMaskView2;
            }
            tPCircleMaskView.setImageBitmap(hVar.b());
            com.tplink.libbaseui.base.utils.f0.w(this);
            return;
        }
        if (iA == 0) {
            com.tplink.libbaseui.base.utils.f0.j();
            com.tplink.libbaseui.base.utils.f0.Q(this, "", null);
        } else if (iA != 1) {
            com.tplink.libbaseui.base.utils.f0.j();
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.common_operation_failed));
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.common_operation_failed));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh() {
        new TPMaterialDialogV2.Builder(this).d(R.layout.layout_change_avatar_dlg).f(new TPMaterialDialogV2.c() { // from class: com.tplink.iot.kasalogin.g
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
            public final void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
                KasaAccountActivity.Eh(this.f45900a, tPMaterialDialogV2, view);
            }
        }).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(final KasaAccountActivity this$0, final TPMaterialDialogV2 tPMaterialDialogV2, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        View viewFindViewById = view.findViewById(R.id.dlg_take_photo);
        View viewFindViewById2 = view.findViewById(R.id.dlg_chose_album);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KasaAccountActivity.Fh(tPMaterialDialogV2, this$0, view2);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KasaAccountActivity.Gh(tPMaterialDialogV2, this$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(TPMaterialDialogV2 tPMaterialDialogV2, KasaAccountActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        tPMaterialDialogV2.dismiss();
        this$0.Lh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(TPMaterialDialogV2 tPMaterialDialogV2, KasaAccountActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        tPMaterialDialogV2.dismiss();
        this$0.Rh();
    }

    private final void Hh() {
        new TPMaterialDialogV2.Builder(this).s(R.string.common_permissions, R.color.common_black).setMessage(R.string.account_avatar_camera_permission_deny_tip).o(R.string.open_settings, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasalogin.e
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaAccountActivity.Ih(this.f45894a, view);
            }
        }).l(R.string.common_cancel, R.color.common_iot_light_black, null).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(KasaAccountActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this$0.getPackageName())));
    }

    private final void Jh() {
        new TPMaterialDialogV2.Builder(this).s(R.string.common_permissions, R.color.common_black).setMessage(R.string.account_avatar_storage_permission_deny_tip).o(R.string.open_settings, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasalogin.f
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaAccountActivity.Kh(this.f45898a, view);
            }
        }).l(R.string.common_cancel, R.color.common_iot_light_black, null).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(KasaAccountActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this$0.getPackageName())));
    }

    private final void Lh() {
        th();
    }

    private final void Mh() {
        AccountInfoViewModel accountInfoViewModel = this.mViewModel;
        AccountInfoViewModel accountInfoViewModel2 = null;
        if (accountInfoViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            accountInfoViewModel = null;
        }
        LiveData<TCAccountBean> liveDataZ = accountInfoViewModel.z();
        final yf0.l<TCAccountBean, pf0.j> lVar = new yf0.l<TCAccountBean, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaAccountActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TCAccountBean tCAccountBean) {
                invoke2(tCAccountBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TCAccountBean tCAccountBean) {
                this.this$0.Bh(tCAccountBean);
            }
        };
        liveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaAccountActivity.Nh(lVar, obj);
            }
        });
        AccountInfoViewModel accountInfoViewModel3 = this.mViewModel;
        if (accountInfoViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            accountInfoViewModel3 = null;
        }
        LiveData<Boolean> liveDataC = accountInfoViewModel3.C();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaAccountActivity$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool == null || !bool.booleanValue()) {
                    com.tplink.iot.Utils.i.a(this.this$0);
                } else {
                    this.this$0.Dh();
                }
            }
        };
        liveDataC.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaAccountActivity.Oh(lVar2, obj);
            }
        });
        AccountInfoViewModel accountInfoViewModel4 = this.mViewModel;
        if (accountInfoViewModel4 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            accountInfoViewModel4 = null;
        }
        LiveData<AccountInfoViewModel.h> liveDataB = accountInfoViewModel4.B();
        final yf0.l<AccountInfoViewModel.h, pf0.j> lVar3 = new yf0.l<AccountInfoViewModel.h, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaAccountActivity$subscribeViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AccountInfoViewModel.h hVar) {
                invoke2(hVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AccountInfoViewModel.h hVar) {
                this.this$0.Ch(hVar);
            }
        };
        liveDataB.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaAccountActivity.Ph(lVar3, obj);
            }
        });
        AccountInfoViewModel accountInfoViewModel5 = this.mViewModel;
        if (accountInfoViewModel5 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            accountInfoViewModel2 = accountInfoViewModel5;
        }
        LiveData<Boolean> liveDataE = accountInfoViewModel2.E();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaAccountActivity$subscribeViewModel$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool == null) {
                    com.tplink.libbaseui.base.utils.f0.w(this.this$0);
                    return;
                }
                com.tplink.libbaseui.base.utils.f0.j();
                NotificationUtils.z(this.this$0);
                com.tplink.hellotp.tpanalytics.a.d(x7.i.u(), false);
                vo.a.a(AppContext.f64084c);
                com.tplink.iot.view.smart.actionsetup.conditionterminal.f.n(this.this$0);
                GeofenceTriggerManager.INSTANCE.a(this.this$0).A();
                zd0.a.r().q0();
                this.this$0.setResult(-1);
                this.this$0.finish();
            }
        };
        liveDataE.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaAccountActivity.Qh(lVar4, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Rh() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        startActivityForResult(intent, 10);
    }

    private final void Sh() {
        File fileSh = sh(this);
        if (fileSh == null) {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.common_operation_failed));
            return;
        }
        this.mImgFile = new File(fileSh, System.currentTimeMillis() + ".jpg");
        String str = getApplicationContext().getPackageName() + ".provider";
        File file = this.mImgFile;
        kotlin.jvm.internal.j.e(file);
        Uri uriForFile = FileProvider.getUriForFile(this, str, file);
        kotlin.jvm.internal.j.g(uriForFile, "getUriForFile(this, appl… mImgFile!!\n            )");
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 11);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.account_name);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.account_name)");
        this.accountName = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.account_icon);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.account_icon)");
        this.accountIcon = (TPCircleMaskView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.setting_icon);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.setting_icon)");
        this.mSettingIcon = viewFindViewById3;
        if (viewFindViewById3 == null) {
            kotlin.jvm.internal.j.y("mSettingIcon");
            viewFindViewById3 = null;
        }
        viewFindViewById3.setOnClickListener(this);
        findViewById(R.id.setting_change_password).setOnClickListener(this);
        findViewById(R.id.setting_login_security).setOnClickListener(this);
        findViewById(R.id.account_manage_sign_out).setOnClickListener(this);
    }

    @TargetApi(23)
    private final boolean rh(List<String> permissionsList, String permission) {
        if (checkSelfPermission(permission) == 0) {
            return true;
        }
        permissionsList.add(permission);
        return shouldShowRequestPermissionRationale(permission);
    }

    @TargetApi(23)
    private final void th() {
        final ArrayList arrayList = new ArrayList();
        if (r10.d.H0().I0()) {
            rh(arrayList, "android.permission.CAMERA");
            if (!z70.b.f()) {
                if (z70.b.e()) {
                    rh(arrayList, "android.permission.READ_MEDIA_IMAGES");
                } else {
                    rh(arrayList, "android.permission.READ_EXTERNAL_STORAGE");
                }
                if (bp.b.c()) {
                    rh(arrayList, "android.permission.WRITE_EXTERNAL_STORAGE");
                }
            }
        } else if (!rh(arrayList, "android.permission.CAMERA")) {
            Hh();
            return;
        } else if (vh(arrayList)) {
            Jh();
            return;
        }
        if (!arrayList.isEmpty()) {
            new TPMaterialDialogV2.Builder(this).s(R.string.common_permissions, R.color.common_black).setMessage(R.string.account_avatar_permission_tip).o(R.string.common_allow, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasalogin.j
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view) {
                    KasaAccountActivity.uh(this.f45908a, arrayList, view);
                }
            }).l(R.string.common_cancel, R.color.common_iot_light_black, null).g(8, 8).show();
        } else {
            Sh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(KasaAccountActivity this$0, List permissionsList, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(permissionsList, "$permissionsList");
        this$0.requestPermissions((String[]) permissionsList.toArray(new String[0]), 13);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean vh(java.util.List<java.lang.String> r6) {
        /*
            r5 = this;
            boolean r0 = z70.b.f()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = bp.b.c()
            java.lang.String r2 = "android.permission.READ_MEDIA_IMAGES"
            java.lang.String r3 = "android.permission.READ_EXTERNAL_STORAGE"
            r4 = 1
            if (r0 == 0) goto L34
            boolean r0 = z70.b.e()
            if (r0 == 0) goto L20
            boolean r0 = r5.rh(r6, r2)
            if (r0 != 0) goto L28
            goto L26
        L20:
            boolean r0 = r5.rh(r6, r3)
            if (r0 != 0) goto L28
        L26:
            r0 = r4
            goto L29
        L28:
            r0 = r1
        L29:
            if (r0 != 0) goto L47
            java.lang.String r0 = "android.permission.WRITE_EXTERNAL_STORAGE"
            boolean r6 = r5.rh(r6, r0)
            if (r6 != 0) goto L48
            goto L47
        L34:
            boolean r0 = z70.b.e()
            if (r0 == 0) goto L41
            boolean r6 = r5.rh(r6, r2)
            if (r6 != 0) goto L48
            goto L47
        L41:
            boolean r6 = r5.rh(r6, r3)
            if (r6 != 0) goto L48
        L47:
            r1 = r4
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasalogin.KasaAccountActivity.vh(java.util.List):boolean");
    }

    private final void wh(Intent intent) {
        AccountInfoViewModel accountInfoViewModel = this.mViewModel;
        if (accountInfoViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            accountInfoViewModel = null;
        }
        accountInfoViewModel.J(intent.getData(), null);
    }

    private final void xh() {
        SignOutBottomSheetDialog.Companion companion = SignOutBottomSheetDialog.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        companion.a(supportFragmentManager, this);
    }

    private final void yh() {
        AccountInfoViewModel accountInfoViewModel = this.mViewModel;
        if (accountInfoViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            accountInfoViewModel = null;
        }
        accountInfoViewModel.K(this.mImgFile);
    }

    private final void zh(String str) {
        TPCircleMaskView tPCircleMaskView = null;
        if (str.length() == 0) {
            TPCircleMaskView tPCircleMaskView2 = this.accountIcon;
            if (tPCircleMaskView2 == null) {
                kotlin.jvm.internal.j.y("accountIcon");
            } else {
                tPCircleMaskView = tPCircleMaskView2;
            }
            tPCircleMaskView.setStrokeWidth(0.0f);
            return;
        }
        TPCircleMaskView tPCircleMaskView3 = this.accountIcon;
        if (tPCircleMaskView3 == null) {
            kotlin.jvm.internal.j.y("accountIcon");
        } else {
            tPCircleMaskView = tPCircleMaskView3;
        }
        tPCircleMaskView.setImageUrl(str);
    }

    @Override // com.tplink.iot.kasalogin.view.SignOutBottomSheetDialog.b
    public void g7() {
        uo.p.o();
        AccountInfoViewModel accountInfoViewModel = this.mViewModel;
        if (accountInfoViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            accountInfoViewModel = null;
        }
        accountInfoViewModel.G();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            return;
        }
        if (i11 == 10) {
            kotlin.jvm.internal.j.e(intent);
            wh(intent);
        } else if (i11 != 11) {
            super.onActivityResult(i11, i12, intent);
        } else {
            yh();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        switch (v11.getId()) {
            case R.id.account_manage_sign_out /* 2131361881 */:
                xh();
                break;
            case R.id.setting_change_password /* 2131368027 */:
                gotoActivity(KasaCheckUserPasswordActivity.class);
                break;
            case R.id.setting_icon /* 2131368029 */:
                AccountInfoViewModel accountInfoViewModel = this.mViewModel;
                if (accountInfoViewModel == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                    accountInfoViewModel = null;
                }
                accountInfoViewModel.H();
                break;
            case R.id.setting_login_security /* 2131368031 */:
                gotoActivity(LoginSecurityActivity.class);
                break;
            case R.id.setting_name /* 2131368033 */:
                gotoActivity(AccountChangeNameActivity.class);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_account);
        this.mViewModel = (AccountInfoViewModel) new ViewModelProvider(this).get(AccountInfoViewModel.class);
        initView();
        Mh();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.h(permissions, "permissions");
        kotlin.jvm.internal.j.h(grantResults, "grantResults");
        if (requestCode != 13) {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
            return;
        }
        boolean z11 = true;
        boolean z12 = true;
        for (int i11 = 0; i11 < permissions.length; i11++) {
            if (kotlin.jvm.internal.j.c("android.permission.CAMERA", permissions[i11])) {
                if (grantResults[i11] != 0) {
                    z11 = false;
                }
            } else if ((kotlin.jvm.internal.j.c("android.permission.READ_MEDIA_IMAGES", permissions[i11]) || kotlin.jvm.internal.j.c("android.permission.READ_EXTERNAL_STORAGE", permissions[i11]) || kotlin.jvm.internal.j.c("android.permission.WRITE_EXTERNAL_STORAGE", permissions[i11])) && grantResults[i11] != 0) {
                z12 = false;
            }
        }
        if (z11 && z12) {
            Sh();
        } else if (z11) {
            Jh();
        } else {
            Hh();
        }
        r10.d.H0().t1();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Ah();
    }

    public final File sh(Context context) {
        File externalStoragePublicDirectory;
        kotlin.jvm.internal.j.h(context, "context");
        if (Build.VERSION.SDK_INT >= 29) {
            externalStoragePublicDirectory = context.getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        } else {
            if (!kotlin.jvm.internal.j.c(Environment.getExternalStorageState(), "mounted")) {
                return null;
            }
            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        }
        if (externalStoragePublicDirectory != null && !externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        return externalStoragePublicDirectory;
    }
}
