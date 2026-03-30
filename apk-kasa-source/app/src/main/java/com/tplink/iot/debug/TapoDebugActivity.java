package com.tplink.iot.debug;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.view.ViewGroupKt;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.aclauth.viewmodel.AclAuthViewModel;
import com.tplink.iot.databinding.ActivityTapoDebugBinding;
import com.tplink.iot.debug.TapoDebugActivity;
import com.tplink.iot.debug.TapoDebugActivity.b;
import com.tplink.iot.debug.floatingwindow.DebugFloatingWindow;
import com.tplink.iot.debug.uidemo.UiButtonsPreviewActivity;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.c0;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.debug.TapoDebugEntry;
import com.tplink.libbaseui.base.utils.debug.TapoDebugLevel;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.PrintStream;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.text.t;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: TapoDebugActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003=BEB\u0007¢\u0006\u0004\bd\u0010eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0003J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0003J\u0012\u0010\u0015\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0003J\b\u0010\u0017\u001a\u00020\u0004H\u0003J\u0016\u0010\u001a\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0002J\u0016\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0002J\u001e\u0010\u001e\u001a\u00020\u001b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00182\u0006\u0010\u001d\u001a\u00020\u0013H\u0003J\b\u0010\u001f\u001a\u00020\u0004H\u0002J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0013H\u0002J\u001a\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0002J\b\u0010&\u001a\u00020\u0004H\u0002J\b\u0010'\u001a\u00020\u0004H\u0002J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0013H\u0002J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0013H\u0002J\b\u0010+\u001a\u00020\u0004H\u0002J\n\u0010,\u001a\u0004\u0018\u00010\u0013H\u0002J\u0012\u0010/\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010-H\u0014J\u0012\u00102\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u000100H\u0016J\u0012\u00103\u001a\u00020\u001b2\b\u00101\u001a\u0004\u0018\u000100H\u0016J/\u0010:\u001a\u00020\u00042\u0006\u00105\u001a\u0002042\u000e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010D\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@R\u001b\u0010G\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\bF\u0010@R\u001b\u0010J\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bI\u0010@R\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001f\u0010V\u001a\u00060RR\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010>\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010>\u001a\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006g"}, d2 = {"Lcom/tplink/iot/debug/TapoDebugActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnLongClickListener;", "Lpf0/j;", "initData", "initDataBinding", "initView", "vi", "zh", "ri", "ti", "si", "fi", "gi", "hi", "ii", "oi", "ni", "", "env", "Bh", "mi", "ai", "", "permissionsList", "xh", "", "bi", "permission", "yh", "Jh", "log", "ji", "folderName", "appName", "Ljava/io/File;", "Ah", "pi", "ki", "logPath", "ui", "li", "di", "Ch", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "onLongClick", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lcom/tplink/iot/debug/TapoDebugActivity$c;", "a", "Lpf0/f;", "Fh", "()Lcom/tplink/iot/debug/TapoDebugActivity$c;", "mNavigationConfig1", "b", "Gh", "mNavigationConfig2", "c", "Hh", "mNavigationConfig3", "d", "Ih", "mNavigationConfig4", "Lcom/tplink/iot/databinding/ActivityTapoDebugBinding;", "e", "Lcom/tplink/iot/databinding/ActivityTapoDebugBinding;", "mBinding", "f", "Ljava/lang/String;", "mLatestSavedLogPath", "Lcom/tplink/iot/debug/TapoDebugActivity$b;", "g", "Eh", "()Lcom/tplink/iot/debug/TapoDebugActivity$b;", "mLogAdapter", "Lcom/tplink/iot/debug/floatingwindow/k;", "i", "Dh", "()Lcom/tplink/iot/debug/floatingwindow/k;", "mDebugSettingSP", "Lcom/tplink/libbaseui/base/utils/debug/TapoDebugEntry;", "k", "Lcom/tplink/libbaseui/base/utils/debug/TapoDebugEntry;", "mDebugEntry", "Lcom/tplink/libbaseui/base/utils/debug/TapoDebugLevel;", "o", "Lcom/tplink/libbaseui/base/utils/debug/TapoDebugLevel;", "mDebugLevel", "<init>", "()V", "q", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoDebugActivity extends BaseActivity implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ActivityTapoDebugBinding mBinding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mLatestSavedLogPath;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f38854p = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mNavigationConfig1 = kotlin.b.b(new yf0.a<c>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig1$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TapoDebugActivity.c invoke() {
            TapoDebugActivity.c.Companion companion = TapoDebugActivity.c.INSTANCE;
            final TapoDebugActivity tapoDebugActivity = this.this$0;
            return companion.a("/v2/things/other-brand接口请求", new yf0.l<Activity, pf0.j>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig1$2.1

                /* JADX INFO: renamed from: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig1$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: TapoDebugActivity.kt */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
                @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig1$2$1$1", f = "TapoDebugActivity.kt", l = {80}, m = "invokeSuspend")
                static final class C03681 extends SuspendLambda implements yf0.p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
                    int label;
                    final /* synthetic */ TapoDebugActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C03681(TapoDebugActivity tapoDebugActivity, kotlin.coroutines.c<? super C03681> cVar) {
                        super(2, cVar);
                        this.this$0 = tapoDebugActivity;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
                        return new C03681(this.this$0, cVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object objD = kotlin.coroutines.intrinsics.b.d();
                        int i11 = this.label;
                        if (i11 == 0) {
                            pf0.g.b(obj);
                            AclAuthViewModel aclAuthViewModel = (AclAuthViewModel) new ViewModelProvider(this.this$0).get(AclAuthViewModel.class);
                            this.label = 1;
                            if (aclAuthViewModel.K(this) == objD) {
                                return objD;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            pf0.g.b(obj);
                        }
                        return pf0.j.f86523a;
                    }

                    @Override // yf0.p
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
                        return ((C03681) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
                    }
                }

                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Activity activity) {
                    invoke2(activity);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Activity activity) {
                    kotlin.jvm.internal.j.h(activity, "activity");
                    kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(tapoDebugActivity), null, null, new C03681(tapoDebugActivity, null), 3, null);
                }
            });
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mNavigationConfig2 = kotlin.b.b(new yf0.a<c>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig2$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TapoDebugActivity.c invoke() {
            return TapoDebugActivity.c.INSTANCE.a("跳转页面按钮名称2", new yf0.l<Activity, pf0.j>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig2$2.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Activity activity) {
                    kotlin.jvm.internal.j.h(activity, "activity");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Activity activity) {
                    invoke2(activity);
                    return pf0.j.f86523a;
                }
            });
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mNavigationConfig3 = kotlin.b.b(new yf0.a<c>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig3$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TapoDebugActivity.c invoke() {
            return TapoDebugActivity.c.INSTANCE.a("跳转页面按钮名称3", new yf0.l<Activity, pf0.j>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig3$2.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Activity activity) {
                    kotlin.jvm.internal.j.h(activity, "activity");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Activity activity) {
                    invoke2(activity);
                    return pf0.j.f86523a;
                }
            });
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mNavigationConfig4 = kotlin.b.b(new yf0.a<c>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig4$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TapoDebugActivity.c invoke() {
            return TapoDebugActivity.c.INSTANCE.a("跳转页面按钮名称4", new yf0.l<Activity, pf0.j>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mNavigationConfig4$2.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Activity activity) {
                    kotlin.jvm.internal.j.h(activity, "activity");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Activity activity) {
                    invoke2(activity);
                    return pf0.j.f86523a;
                }
            });
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLogAdapter = kotlin.b.b(new yf0.a<b>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mLogAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TapoDebugActivity.b invoke() {
            return this.this$0.new b();
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDebugSettingSP = kotlin.b.b(new yf0.a<com.tplink.iot.debug.floatingwindow.k>() { // from class: com.tplink.iot.debug.TapoDebugActivity$mDebugSettingSP$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final com.tplink.iot.debug.floatingwindow.k invoke() {
            return com.tplink.iot.debug.floatingwindow.k.INSTANCE.a(this.this$0);
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TapoDebugEntry mDebugEntry = TapoDebugEntry.ABOUT;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TapoDebugLevel mDebugLevel = TapoDebugLevel.USER;

    /* JADX INFO: renamed from: com.tplink.iot.debug.TapoDebugActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TapoDebugActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/debug/TapoDebugActivity$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libbaseui/base/utils/debug/TapoDebugEntry;", "debugEntry", "Lpf0/j;", "a", "", "EXTRA_DEBUG_ENTRY", "Ljava/lang/String;", "FIRST_TIME", "", "REQUEST_CODE_ASK_READ_AND_WRITE_PERMISSIONS", "I", "REQUEST_PERMISSION_SETTING", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, TapoDebugEntry debugEntry) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(debugEntry, "debugEntry");
            Intent intent = new Intent(context, (Class<?>) TapoDebugActivity.class);
            intent.putExtra("DebugEntry", debugEntry);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TapoDebugActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/debug/TapoDebugActivity$b;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "", "", "viewType", "p", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "data", "pos", "Lpf0/j;", "B", "<init>", "(Lcom/tplink/iot/debug/TapoDebugActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    final class b extends GeneralAdapter<String> {
        public b() {
            super(TapoDebugActivity.this, new ArrayList());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void C(TapoDebugActivity this$0, String data, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(data, "$data");
            this$0.ui(data);
        }

        @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public void m(GeneralAdapter.GeneralVH holder, final String data, int i11) {
            kotlin.jvm.internal.j.h(holder, "holder");
            kotlin.jvm.internal.j.h(data, "data");
            TextView textView = (TextView) holder.getView(R.id.tv_log_path);
            if (textView != null) {
                textView.setText(data);
            }
            ImageView imageView = (ImageView) holder.getView(R.id.iv_share);
            if (imageView != null) {
                final TapoDebugActivity tapoDebugActivity = TapoDebugActivity.this;
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TapoDebugActivity.b.C(tapoDebugActivity, data, view);
                    }
                });
            }
        }

        @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
        public int p(int viewType) {
            return R.layout.item_debug_log_file;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TapoDebugActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0003B#\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0003\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/debug/TapoDebugActivity$c;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "btnName", "Lkotlin/Function1;", "Landroid/app/Activity;", "Lpf0/j;", "Lyf0/l;", "()Lyf0/l;", "action", "<init>", "(Ljava/lang/String;Lyf0/l;)V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String btnName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final yf0.l<Activity, pf0.j> action;

        /* JADX INFO: renamed from: com.tplink.iot.debug.TapoDebugActivity$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TapoDebugActivity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006\f"}, d2 = {"Lcom/tplink/iot/debug/TapoDebugActivity$c$a;", "", "", "btnName", "Lkotlin/Function1;", "Landroid/app/Activity;", "Lpf0/j;", "action", "Lcom/tplink/iot/debug/TapoDebugActivity$c;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final c a(String btnName, yf0.l<? super Activity, pf0.j> action) {
                kotlin.jvm.internal.j.h(btnName, "btnName");
                kotlin.jvm.internal.j.h(action, "action");
                return new c(btnName, action);
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(String btnName, yf0.l<? super Activity, pf0.j> action) {
            kotlin.jvm.internal.j.h(btnName, "btnName");
            kotlin.jvm.internal.j.h(action, "action");
            this.btnName = btnName;
            this.action = action;
        }

        public final yf0.l<Activity, pf0.j> a() {
            return this.action;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getBtnName() {
            return this.btnName;
        }
    }

    /* JADX INFO: compiled from: TapoDebugActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38859a;

        static {
            int[] iArr = new int[TapoDebugLevel.values().length];
            try {
                iArr[TapoDebugLevel.USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TapoDebugLevel.TESTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TapoDebugLevel.DEVELOPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38859a = iArr;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(Long.valueOf(((File) t12).lastModified()), Long.valueOf(((File) t11).lastModified()));
        }
    }

    private final File Ah(String folderName, String appName) {
        File file = new File(folderName);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        String str = appName + '_' + g0.d(this);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS", Locale.US);
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str2 = String.format("%s_%s.txt", Arrays.copyOf(new Object[]{str, simpleDateFormat.format(new Date(System.currentTimeMillis()))}, 2));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        return new File(file, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String Bh(String env) {
        if (env != null) {
            int iHashCode = env.hashCode();
            switch (iHashCode) {
                case -1897523141:
                    if (env.equals(AppEnvironment.STAGING)) {
                        return "Staging云环境";
                    }
                    break;
                case 99349:
                    if (env.equals("dev")) {
                        return "Dev云";
                    }
                    break;
                case 3020272:
                    if (env.equals(AppEnvironment.BETA)) {
                        return "Beta云";
                    }
                    break;
                case 3083686:
                    if (env.equals("dist")) {
                        return "正式环境";
                    }
                    break;
                default:
                    switch (iHashCode) {
                        case 93628482:
                            if (env.equals("beta2")) {
                                return "Beta2云";
                            }
                            break;
                        case 93628483:
                            if (env.equals("beta3")) {
                                return "Beta3云";
                            }
                            break;
                        case 93628484:
                            if (env.equals("beta4")) {
                                return "Beta4云";
                            }
                            break;
                        case 93628485:
                            if (env.equals("beta5")) {
                                return "Beta5云";
                            }
                            break;
                        case 93628486:
                            if (env.equals("beta6")) {
                                return "Beta6云";
                            }
                            break;
                    }
                    break;
            }
        }
        return "--";
    }

    private final String Ch() {
        File externalFilesDir = Build.VERSION.SDK_INT >= 29 ? getExternalFilesDir(null) : Environment.getExternalStorageDirectory();
        String absolutePath = externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(absolutePath);
        sb2.append(File.separatorChar);
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.j.g(ROOT, "ROOT");
        String upperCase = "TPLINK".toUpperCase(ROOT);
        kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        sb2.append(upperCase);
        sb2.append(File.separatorChar);
        kotlin.jvm.internal.j.g(ROOT, "ROOT");
        String upperCase2 = "Tapo".toUpperCase(ROOT);
        kotlin.jvm.internal.j.g(upperCase2, "this as java.lang.String).toUpperCase(locale)");
        sb2.append(upperCase2);
        return sb2.toString();
    }

    private final com.tplink.iot.debug.floatingwindow.k Dh() {
        return (com.tplink.iot.debug.floatingwindow.k) this.mDebugSettingSP.getValue();
    }

    private final b Eh() {
        return (b) this.mLogAdapter.getValue();
    }

    private final c Fh() {
        return (c) this.mNavigationConfig1.getValue();
    }

    private final c Gh() {
        return (c) this.mNavigationConfig2.getValue();
    }

    private final c Hh() {
        return (c) this.mNavigationConfig3.getValue();
    }

    private final c Ih() {
        return (c) this.mNavigationConfig4.getValue();
    }

    private final void Jh() {
        f0.w(this);
        new Thread(new Runnable() { // from class: com.tplink.iot.debug.a
            @Override // java.lang.Runnable
            public final void run() {
                TapoDebugActivity.Kh(this.f38860a);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(final TapoDebugActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        try {
            String log = tb0.d.d(this$0).c().get();
            kotlin.jvm.internal.j.g(log, "log");
            final String strJi = this$0.ji(log);
            if (TextUtils.isEmpty(strJi)) {
                this$0.runOnUiThread(new Runnable() { // from class: com.tplink.iot.debug.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        TapoDebugActivity.Mh(this.f38982a);
                    }
                });
            } else {
                this$0.runOnUiThread(new Runnable() { // from class: com.tplink.iot.debug.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        TapoDebugActivity.Lh(this.f38980a, strJi);
                    }
                });
            }
        } catch (Throwable unused) {
            this$0.runOnUiThread(new Runnable() { // from class: com.tplink.iot.debug.i
                @Override // java.lang.Runnable
                public final void run() {
                    TapoDebugActivity.Nh(this.f38983a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(TapoDebugActivity this$0, String filePath) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(filePath, "$filePath");
        ActivityTapoDebugBinding activityTapoDebugBinding = this$0.mBinding;
        if (activityTapoDebugBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding = null;
        }
        activityTapoDebugBinding.f30122u4.setText(filePath);
        ActivityTapoDebugBinding activityTapoDebugBinding2 = this$0.mBinding;
        if (activityTapoDebugBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding2 = null;
        }
        Group group = activityTapoDebugBinding2.A;
        kotlin.jvm.internal.j.g(group, "mBinding.groupLatestLog");
        group.setVisibility(0);
        f0.Q(this$0, "Save successfully", null);
        this$0.di();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(TapoDebugActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ActivityTapoDebugBinding activityTapoDebugBinding = this$0.mBinding;
        if (activityTapoDebugBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding = null;
        }
        activityTapoDebugBinding.f30122u4.setText("--");
        ActivityTapoDebugBinding activityTapoDebugBinding2 = this$0.mBinding;
        if (activityTapoDebugBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding2 = null;
        }
        Group group = activityTapoDebugBinding2.A;
        kotlin.jvm.internal.j.g(group, "mBinding.groupLatestLog");
        group.setVisibility(8);
        f0.D(this$0, this$0.getString(R.string.common_operation_failed), null);
        this$0.di();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(TapoDebugActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        f0.D(this$0, this$0.getString(R.string.common_operation_failed), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().q(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().u(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().t(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().v(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().A(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(CompoundButton compoundButton, boolean z11) {
        w10.c.Q0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().s(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().r(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().x(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().z(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().y(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zh(TapoDebugActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh().p(z11);
    }

    @TargetApi(23)
    private final void ai() {
        ArrayList arrayList = new ArrayList();
        if (r10.d.H0().c("is_first", true)) {
            xh(arrayList);
        } else if (bi(arrayList)) {
            pi();
            return;
        }
        if (arrayList.size() > 0) {
            requestPermissions((String[]) arrayList.toArray(new String[0]), BR.listener);
        } else {
            Jh();
        }
    }

    private final boolean bi(List<String> permissionsList) {
        if (z70.b.f()) {
            return false;
        }
        if (bp.b.c()) {
            if (yh(permissionsList, z70.b.e() ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE") && yh(permissionsList, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                return false;
            }
        } else if (z70.b.e()) {
            if (yh(permissionsList, "android.permission.READ_MEDIA_IMAGES")) {
                return false;
            }
        } else if (yh(permissionsList, "android.permission.READ_EXTERNAL_STORAGE")) {
            return false;
        }
        return true;
    }

    public static final void ci(Context context, TapoDebugEntry tapoDebugEntry) {
        INSTANCE.a(context, tapoDebugEntry);
    }

    private final void di() {
        String strCh = Ch();
        if (strCh == null) {
            qb0.a.f("TapoDebug", "Log files dir is null.");
            return;
        }
        File file = new File(strCh);
        if (!file.exists() || !file.isDirectory()) {
            qb0.a.f("TapoDebug", "Log folder [" + file.getAbsolutePath() + "] not exists or not directory.");
            Eh().x(kotlin.collections.r.i());
            return;
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.tplink.iot.debug.e
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return TapoDebugActivity.ei(file2, str);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        if (fileArrListFiles.length > 1) {
            kotlin.collections.l.l(fileArrListFiles, new e());
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            qb0.a.f("TapoDebug", "Log file path: " + file2.getAbsolutePath());
            if (!file2.isDirectory()) {
                String absolutePath = file2.getAbsolutePath();
                kotlin.jvm.internal.j.g(absolutePath, "file.absolutePath");
                arrayList.add(absolutePath);
            }
        }
        Eh().x(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ei(File file, String name) {
        kotlin.jvm.internal.j.g(name, "name");
        return t.q(name, ".txt", false, 2, null);
    }

    private final void fi() {
        Fh().a().invoke(this);
    }

    private final void gi() {
        Gh().a().invoke(this);
    }

    private final void hi() {
        Hh().a().invoke(this);
    }

    private final void ii() {
        Ih().a().invoke(this);
    }

    private final void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            Serializable serializableExtra = intent.getSerializableExtra("DebugEntry");
            TapoDebugEntry tapoDebugEntry = serializableExtra instanceof TapoDebugEntry ? (TapoDebugEntry) serializableExtra : null;
            if (tapoDebugEntry != null) {
                this.mDebugEntry = tapoDebugEntry;
            }
        }
        this.mDebugLevel = TapoDebugLevel.USER;
    }

    private final void initDataBinding() {
        ActivityTapoDebugBinding activityTapoDebugBinding = this.mBinding;
        ActivityTapoDebugBinding activityTapoDebugBinding2 = null;
        if (activityTapoDebugBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding = null;
        }
        activityTapoDebugBinding.d(this);
        ActivityTapoDebugBinding activityTapoDebugBinding3 = this.mBinding;
        if (activityTapoDebugBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoDebugBinding2 = activityTapoDebugBinding3;
        }
        activityTapoDebugBinding2.e(this);
    }

    @SuppressLint({"SetTextI18n"})
    private final void initView() {
        ActivityTapoDebugBinding activityTapoDebugBinding = this.mBinding;
        ActivityTapoDebugBinding activityTapoDebugBinding2 = null;
        if (activityTapoDebugBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding = null;
        }
        ((TextView) activityTapoDebugBinding.getRoot().findViewById(R.id.toolbar_title)).setText("Tapo Debug Page");
        ActivityTapoDebugBinding activityTapoDebugBinding3 = this.mBinding;
        if (activityTapoDebugBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding3 = null;
        }
        ((Toolbar) activityTapoDebugBinding3.getRoot().findViewById(R.id.toolbar)).setBackgroundColor(ContextCompat.getColor(this, R.color.white));
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.white));
        }
        vi();
        ni();
        mi();
        ActivityTapoDebugBinding activityTapoDebugBinding4 = this.mBinding;
        if (activityTapoDebugBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding4 = null;
        }
        activityTapoDebugBinding4.f30125v2.setChecked(Dh().o());
        ActivityTapoDebugBinding activityTapoDebugBinding5 = this.mBinding;
        if (activityTapoDebugBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding5 = null;
        }
        activityTapoDebugBinding5.f30135y1.setAdapter(Eh());
        ActivityTapoDebugBinding activityTapoDebugBinding6 = this.mBinding;
        if (activityTapoDebugBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding6 = null;
        }
        activityTapoDebugBinding6.f30098e.setText(Fh().getBtnName());
        ActivityTapoDebugBinding activityTapoDebugBinding7 = this.mBinding;
        if (activityTapoDebugBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding7 = null;
        }
        activityTapoDebugBinding7.f30099f.setText(Gh().getBtnName());
        ActivityTapoDebugBinding activityTapoDebugBinding8 = this.mBinding;
        if (activityTapoDebugBinding8 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding8 = null;
        }
        activityTapoDebugBinding8.f30100g.setText(Hh().getBtnName());
        ActivityTapoDebugBinding activityTapoDebugBinding9 = this.mBinding;
        if (activityTapoDebugBinding9 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding9 = null;
        }
        activityTapoDebugBinding9.f30101i.setText(Ih().getBtnName());
        ActivityTapoDebugBinding activityTapoDebugBinding10 = this.mBinding;
        if (activityTapoDebugBinding10 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding10 = null;
        }
        activityTapoDebugBinding10.f30131x1.setChecked(Dh().g());
        ActivityTapoDebugBinding activityTapoDebugBinding11 = this.mBinding;
        if (activityTapoDebugBinding11 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding11 = null;
        }
        activityTapoDebugBinding11.f30124v1.setChecked(Dh().f());
        ActivityTapoDebugBinding activityTapoDebugBinding12 = this.mBinding;
        if (activityTapoDebugBinding12 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding12 = null;
        }
        activityTapoDebugBinding12.M1.setChecked(Dh().l());
        ActivityTapoDebugBinding activityTapoDebugBinding13 = this.mBinding;
        if (activityTapoDebugBinding13 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding13 = null;
        }
        activityTapoDebugBinding13.f30095b2.setChecked(Dh().n());
        ActivityTapoDebugBinding activityTapoDebugBinding14 = this.mBinding;
        if (activityTapoDebugBinding14 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding14 = null;
        }
        activityTapoDebugBinding14.V1.setChecked(Dh().m());
        ActivityTapoDebugBinding activityTapoDebugBinding15 = this.mBinding;
        if (activityTapoDebugBinding15 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding15 = null;
        }
        activityTapoDebugBinding15.f30119s.setChecked(Dh().d());
        ActivityTapoDebugBinding activityTapoDebugBinding16 = this.mBinding;
        if (activityTapoDebugBinding16 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding16 = null;
        }
        activityTapoDebugBinding16.f30123v.setChecked(Dh().e());
        ActivityTapoDebugBinding activityTapoDebugBinding17 = this.mBinding;
        if (activityTapoDebugBinding17 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding17 = null;
        }
        activityTapoDebugBinding17.f30132x2.setChecked(Dh().i());
        ActivityTapoDebugBinding activityTapoDebugBinding18 = this.mBinding;
        if (activityTapoDebugBinding18 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding18 = null;
        }
        activityTapoDebugBinding18.f30112p2.setChecked(Dh().h());
        ActivityTapoDebugBinding activityTapoDebugBinding19 = this.mBinding;
        if (activityTapoDebugBinding19 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding19 = null;
        }
        activityTapoDebugBinding19.f30136y2.setChecked(Dh().j());
        ActivityTapoDebugBinding activityTapoDebugBinding20 = this.mBinding;
        if (activityTapoDebugBinding20 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding20 = null;
        }
        activityTapoDebugBinding20.f30103i2.setChecked(w10.c.Y());
        ActivityTapoDebugBinding activityTapoDebugBinding21 = this.mBinding;
        if (activityTapoDebugBinding21 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding21 = null;
        }
        activityTapoDebugBinding21.f30125v2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.j
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Sh(this.f38984a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding22 = this.mBinding;
        if (activityTapoDebugBinding22 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding22 = null;
        }
        activityTapoDebugBinding22.f30103i2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.m
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Th(compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding23 = this.mBinding;
        if (activityTapoDebugBinding23 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding23 = null;
        }
        activityTapoDebugBinding23.f30131x1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.n
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Uh(this.f38987a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding24 = this.mBinding;
        if (activityTapoDebugBinding24 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding24 = null;
        }
        activityTapoDebugBinding24.f30124v1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.o
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Vh(this.f38988a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding25 = this.mBinding;
        if (activityTapoDebugBinding25 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding25 = null;
        }
        activityTapoDebugBinding25.M1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Wh(this.f38989a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding26 = this.mBinding;
        if (activityTapoDebugBinding26 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding26 = null;
        }
        activityTapoDebugBinding26.f30095b2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.q
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Xh(this.f38990a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding27 = this.mBinding;
        if (activityTapoDebugBinding27 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding27 = null;
        }
        activityTapoDebugBinding27.V1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.r
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Yh(this.f38991a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding28 = this.mBinding;
        if (activityTapoDebugBinding28 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding28 = null;
        }
        activityTapoDebugBinding28.f30119s.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Zh(this.f38861a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding29 = this.mBinding;
        if (activityTapoDebugBinding29 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding29 = null;
        }
        activityTapoDebugBinding29.f30123v.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Oh(this.f38862a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding30 = this.mBinding;
        if (activityTapoDebugBinding30 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding30 = null;
        }
        activityTapoDebugBinding30.f30132x2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Ph(this.f38863a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding31 = this.mBinding;
        if (activityTapoDebugBinding31 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding31 = null;
        }
        activityTapoDebugBinding31.f30112p2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Qh(this.f38985a, compoundButton, z11);
            }
        });
        ActivityTapoDebugBinding activityTapoDebugBinding32 = this.mBinding;
        if (activityTapoDebugBinding32 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoDebugBinding2 = activityTapoDebugBinding32;
        }
        activityTapoDebugBinding2.f30136y2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.l
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoDebugActivity.Rh(this.f38986a, compoundButton, z11);
            }
        });
    }

    private final String ji(String log) throws FileNotFoundException {
        String strCh = Ch();
        if (strCh == null) {
            this.mLatestSavedLogPath = null;
            throw new FileNotFoundException("dest path doesn't exit.");
        }
        File fileAh = Ah(strCh, "Tapo");
        if (fileAh == null) {
            this.mLatestSavedLogPath = null;
            throw new FileNotFoundException("Folder " + strCh + " doesn't exit.");
        }
        new PrintStream(new FileOutputStream(fileAh)).println(log);
        this.mLatestSavedLogPath = fileAh.getAbsolutePath();
        qb0.a.f("TapoDebug", "保存日志成功。日志路径：" + this.mLatestSavedLogPath);
        String absolutePath = fileAh.getAbsolutePath();
        kotlin.jvm.internal.j.g(absolutePath, "destFile.absolutePath");
        return absolutePath;
    }

    private final void ki() {
        String str = this.mLatestSavedLogPath;
        if (str == null) {
            Toast.makeText(this, "日志路径为空", 0).show();
        } else {
            ui(str);
        }
    }

    private final void li(String str) {
        File file = new File(str);
        if (!file.exists()) {
            Toast.makeText(this, "日志不存在", 0).show();
            qb0.a.f("TapoDebug", "日志不存在。路径：" + file.getAbsolutePath());
            return;
        }
        Uri uriForFile = FileProvider.getUriForFile(getApplicationContext(), getApplicationInfo().packageName + ".provider", file);
        qb0.a.f("TapoDebug", "Log file uri: " + uriForFile);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setFlags(3);
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        startActivity(Intent.createChooser(intent, "分享日志文件"));
    }

    @SuppressLint({"SetTextI18n"})
    private final void mi() {
        ActivityTapoDebugBinding activityTapoDebugBinding = this.mBinding;
        ActivityTapoDebugBinding activityTapoDebugBinding2 = null;
        if (activityTapoDebugBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding = null;
        }
        activityTapoDebugBinding.V2.setText(getPackageName());
        ActivityTapoDebugBinding activityTapoDebugBinding3 = this.mBinding;
        if (activityTapoDebugBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoDebugBinding2 = activityTapoDebugBinding3;
        }
        activityTapoDebugBinding2.f30113p3.setText(com.tplink.libbaseui.base.core.h.f64142d + '(' + com.tplink.libbaseui.base.core.h.f64144f + ')');
    }

    @SuppressLint({"SetTextI18n"})
    private final void ni() {
        String strQ = q10.a.q();
        if (strQ == null || strQ.length() == 0) {
            strQ = "dist";
        }
        ActivityTapoDebugBinding activityTapoDebugBinding = this.mBinding;
        ActivityTapoDebugBinding activityTapoDebugBinding2 = null;
        if (activityTapoDebugBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding = null;
        }
        activityTapoDebugBinding.f30120s4.setText(Bh(strQ));
        ActivityTapoDebugBinding activityTapoDebugBinding3 = this.mBinding;
        if (activityTapoDebugBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding3 = null;
        }
        TextView textView = activityTapoDebugBinding3.f30133x4;
        boolean zC = kotlin.jvm.internal.j.c(strQ, "dist");
        String str = AppEnvironment.BETA;
        textView.setText(zC ? Bh(strQ) : Bh(AppEnvironment.BETA));
        String strS = q10.a.s();
        if (!(strS == null || strS.length() == 0)) {
            str = strS;
        }
        ActivityTapoDebugBinding activityTapoDebugBinding4 = this.mBinding;
        if (activityTapoDebugBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding4 = null;
        }
        activityTapoDebugBinding4.f30129w4.setText(Bh(str));
        String strR = q10.a.r();
        ActivityTapoDebugBinding activityTapoDebugBinding5 = this.mBinding;
        if (activityTapoDebugBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoDebugBinding2 = activityTapoDebugBinding5;
        }
        activityTapoDebugBinding2.f30126v3.setText(Bh(strR));
    }

    private final void oi() {
        DebugFloatingWindow.INSTANCE.d(this).A();
    }

    private final void pi() {
        new TPMaterialDialogV2.Builder(this).setTitle(R.string.login_deny_storage_permission_title).setMessage(R.string.login_deny_storage_permission_message).p(R.string.action_settings, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.debug.f
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                TapoDebugActivity.qi(this.f38914a, view);
            }
        }).l(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qi(TapoDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this$0.getPackageName())), BR.liveTagLiveData);
    }

    private final void ri() {
        c0.x(this, 0, this.mDebugEntry);
    }

    private final void si() {
        c0.x(this, 2, this.mDebugEntry);
    }

    private final void ti() {
        c0.x(this, 1, this.mDebugEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ui(String str) {
        try {
            li(str);
        } catch (Exception e11) {
            Toast.makeText(this, "分享日志失败，未知原因", 0).show();
            qb0.a.f("TapoDebug", "分享日志失败：" + e11);
        }
    }

    private final void vi() {
        ActivityTapoDebugBinding activityTapoDebugBinding = this.mBinding;
        ActivityTapoDebugBinding activityTapoDebugBinding2 = null;
        if (activityTapoDebugBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoDebugBinding = null;
        }
        ConstraintLayout updateViewsVisibility$lambda$15 = activityTapoDebugBinding.I;
        kotlin.jvm.internal.j.g(updateViewsVisibility$lambda$15, "updateViewsVisibility$lambda$15");
        updateViewsVisibility$lambda$15.setVisibility(8);
        Iterator<View> it = ViewGroupKt.getChildren(updateViewsVisibility$lambda$15).iterator();
        while (it.hasNext()) {
            it.next().setVisibility(8);
        }
        int i11 = d.f38859a[this.mDebugLevel.ordinal()];
        if (i11 == 1) {
            ActivityTapoDebugBinding activityTapoDebugBinding3 = this.mBinding;
            if (activityTapoDebugBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoDebugBinding2 = activityTapoDebugBinding3;
            }
            ConstraintLayout layoutRoot = activityTapoDebugBinding2.I;
            kotlin.jvm.internal.j.g(layoutRoot, "layoutRoot");
            layoutRoot.setVisibility(0);
            Group groupLog = activityTapoDebugBinding2.B;
            kotlin.jvm.internal.j.g(groupLog, "groupLog");
            groupLog.setVisibility(0);
            TextView tvHeaderSaveLog = activityTapoDebugBinding2.f30114p4;
            kotlin.jvm.internal.j.g(tvHeaderSaveLog, "tvHeaderSaveLog");
            ViewGroup.LayoutParams layoutParams = tvHeaderSaveLog.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            tvHeaderSaveLog.setLayoutParams(marginLayoutParams);
            activityTapoDebugBinding2.f30114p4.setText("Save Log");
            activityTapoDebugBinding2.f30104k.setText("Long click to save log");
            activityTapoDebugBinding2.f30121t4.setText("Log file path");
            activityTapoDebugBinding2.f30097d.setText("List all logs");
            activityTapoDebugBinding2.f30096c.setText("Collapse");
            return;
        }
        if (i11 == 2) {
            ActivityTapoDebugBinding activityTapoDebugBinding4 = this.mBinding;
            if (activityTapoDebugBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoDebugBinding2 = activityTapoDebugBinding4;
            }
            ConstraintLayout layoutRoot2 = activityTapoDebugBinding2.I;
            kotlin.jvm.internal.j.g(layoutRoot2, "layoutRoot");
            layoutRoot2.setVisibility(0);
            Group groupLog2 = activityTapoDebugBinding2.B;
            kotlin.jvm.internal.j.g(groupLog2, "groupLog");
            groupLog2.setVisibility(0);
            Group groupCloudEnv = activityTapoDebugBinding2.f30134y;
            kotlin.jvm.internal.j.g(groupCloudEnv, "groupCloudEnv");
            groupCloudEnv.setVisibility(0);
            Group groupAudioVideoSwitches = activityTapoDebugBinding2.f30130x;
            kotlin.jvm.internal.j.g(groupAudioVideoSwitches, "groupAudioVideoSwitches");
            groupAudioVideoSwitches.setVisibility(0);
            return;
        }
        if (i11 != 3) {
            return;
        }
        ActivityTapoDebugBinding activityTapoDebugBinding5 = this.mBinding;
        if (activityTapoDebugBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoDebugBinding2 = activityTapoDebugBinding5;
        }
        ConstraintLayout layoutRoot3 = activityTapoDebugBinding2.I;
        kotlin.jvm.internal.j.g(layoutRoot3, "layoutRoot");
        layoutRoot3.setVisibility(0);
        Group groupLog3 = activityTapoDebugBinding2.B;
        kotlin.jvm.internal.j.g(groupLog3, "groupLog");
        groupLog3.setVisibility(0);
        Group groupCloudEnv2 = activityTapoDebugBinding2.f30134y;
        kotlin.jvm.internal.j.g(groupCloudEnv2, "groupCloudEnv");
        groupCloudEnv2.setVisibility(0);
        Group groupAppInfo = activityTapoDebugBinding2.f30128w;
        kotlin.jvm.internal.j.g(groupAppInfo, "groupAppInfo");
        groupAppInfo.setVisibility(0);
        Group groupDebugFloatingWindow = activityTapoDebugBinding2.f30138z;
        kotlin.jvm.internal.j.g(groupDebugFloatingWindow, "groupDebugFloatingWindow");
        groupDebugFloatingWindow.setVisibility(0);
        Group groupNavigation = activityTapoDebugBinding2.H;
        kotlin.jvm.internal.j.g(groupNavigation, "groupNavigation");
        groupNavigation.setVisibility(0);
        LinearLayout llUiDemo = activityTapoDebugBinding2.f30111p1;
        kotlin.jvm.internal.j.g(llUiDemo, "llUiDemo");
        llUiDemo.setVisibility(0);
        Group groupAudioVideoSwitches2 = activityTapoDebugBinding2.f30130x;
        kotlin.jvm.internal.j.g(groupAudioVideoSwitches2, "groupAudioVideoSwitches");
        groupAudioVideoSwitches2.setVisibility(0);
        LinearLayout llSwitches = activityTapoDebugBinding2.f30110p0;
        kotlin.jvm.internal.j.g(llSwitches, "llSwitches");
        llSwitches.setVisibility(0);
    }

    private final void xh(List<String> list) {
        if (z70.b.f()) {
            return;
        }
        if (z70.b.e()) {
            yh(list, "android.permission.READ_MEDIA_IMAGES");
        } else {
            yh(list, "android.permission.READ_EXTERNAL_STORAGE");
        }
        if (bp.b.c()) {
            yh(list, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    @TargetApi(23)
    private final boolean yh(List<String> permissionsList, String permission) {
        if (checkSelfPermission(permission) == 0) {
            return true;
        }
        permissionsList.add(permission);
        return shouldShowRequestPermissionRationale(permission);
    }

    private final void zh() {
        if (z70.b.f()) {
            Jh();
        } else {
            ai();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_switch_cloud_env) {
            ri();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_switch_tapo_care_env) {
            ti();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_share_log) {
            ki();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_list_logs) {
            di();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_hide_logs) {
            Eh().x(kotlin.collections.r.i());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_navigation_1) {
            fi();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_navigation_2) {
            gi();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_navigation_3) {
            hi();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_navigation_4) {
            ii();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_debug_floating_window) {
            oi();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_ui_buttons_preview) {
            gotoActivity(UiButtonsPreviewActivity.class);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.ll_relay_cipc) {
            si();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_tapo_debug);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.layout.activity_tapo_debug)");
        this.mBinding = (ActivityTapoDebugBinding) contentView;
        initData();
        initDataBinding();
        initView();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v11) {
        Integer numValueOf = v11 != null ? Integer.valueOf(v11.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_save_log) {
            return true;
        }
        zh();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        boolean z11;
        kotlin.jvm.internal.j.h(permissions, "permissions");
        kotlin.jvm.internal.j.h(grantResults, "grantResults");
        if (requestCode != 125) {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
            return;
        }
        int length = grantResults.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z11 = true;
                break;
            } else {
                if (grantResults[i11] != 0) {
                    z11 = false;
                    break;
                }
                i11++;
            }
        }
        if (z11) {
            Jh();
        } else {
            pi();
        }
        r10.d.H0().h("is_first", false);
    }
}
