package com.tplink.iot.aclauth.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.aclauth.model.AclAuthEntry;
import com.tplink.iot.aclauth.utils.AclAuthUtilsKt;
import com.tplink.iot.aclauth.viewmodel.AclAuthViewModel;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthStatusResult;
import com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: AclAuthActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthActivity;", "Lcom/tplink/iot/devicecommon/view/pager/FragmentPagerBaseActivity;", "Lpf0/j;", "qh", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "kh", "Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "i", "Lpf0/f;", "rh", "()Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "mViewModel", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthActivity extends FragmentPagerBaseActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f23614k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.aclauth.view.AclAuthActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AclAuthActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthActivity$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/iot/aclauth/model/AclAuthEntry;", "entry", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, AclAuthEntry entry) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(entry, "entry");
            Intent intent = new Intent(context, (Class<?>) AclAuthActivity.class);
            intent.putExtra("ExtraArg.AclAuthEntry", entry);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public AclAuthActivity() {
        final yf0.a aVar = null;
        this.mViewModel = new ViewModelLazy(m.b(AclAuthViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.aclauth.view.AclAuthActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                kotlin.jvm.internal.j.g(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.aclauth.view.AclAuthActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                kotlin.jvm.internal.j.g(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new yf0.a<CreationExtras>() { // from class: com.tplink.iot.aclauth.view.AclAuthActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                yf0.a aVar2 = aVar;
                if (aVar2 != null && (creationExtras = (CreationExtras) aVar2.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.getDefaultViewModelCreationExtras();
                kotlin.jvm.internal.j.g(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        });
    }

    private final void ph() {
        AclAuthStatusResult value = rh().E().getValue();
        if (value == null) {
            l.B(this, "Null Acl Auth Status.", null, 2, null);
            return;
        }
        Bundle bundleB = FragmentPagerBaseActivity.Companion.b(FragmentPagerBaseActivity.INSTANCE, 2, null, 2, null);
        if (AclAuthUtilsKt.c(value)) {
            fh(AclAuthGrantedFragment.class, bundleB);
        } else {
            fh(AclAuthConfirmFragment.class, bundleB);
        }
    }

    private final void qh() {
        Intent intent = getIntent();
        if (intent != null) {
            Serializable serializableExtra = intent.getSerializableExtra("ExtraArg.AclAuthEntry");
            AclAuthEntry aclAuthEntry = serializableExtra instanceof AclAuthEntry ? (AclAuthEntry) serializableExtra : null;
            AclAuthViewModel aclAuthViewModelRh = rh();
            if (aclAuthEntry == null) {
                aclAuthEntry = AclAuthEntry.NORMAL;
            }
            aclAuthViewModelRh.O(aclAuthEntry);
        }
    }

    private final AclAuthViewModel rh() {
        return (AclAuthViewModel) this.mViewModel.getValue();
    }

    public static final void sh(Context context, AclAuthEntry aclAuthEntry) {
        INSTANCE.a(context, aclAuthEntry);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity
    protected void kh() {
        ih(AclAuthConfirmFragment.class);
        ih(AclAuthSuccessFragment.class);
        ih(AclAuthFailFragment.class);
        ih(AclAuthGrantedFragment.class);
        ih(AclAuthCancelSuccessFragment.class);
        ih(AclAuthCancelFailFragment.class);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qh();
        ph();
    }
}
