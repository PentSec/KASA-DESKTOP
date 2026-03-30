package com.tplink.iot.view.lab;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.tplink.iot.aclauth.model.AclAuthEntry;
import com.tplink.iot.aclauth.utils.AclAuthUtilsKt;
import com.tplink.iot.aclauth.view.AclAuthActivity;
import com.tplink.iot.aclauth.viewmodel.AclAuthViewModel;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthStatusResult;
import com.tplink.iot.view.lab.locationandtime.LocationAndTimeActivity;
import com.tplink.iot.viewmodel.lab.LabViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.m;
import pf0.f;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: TapoLabActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0019\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/iot/view/lab/TapoLabActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "subscribeToViewModel", "loadData", "", "isLoading", "mh", "(Ljava/lang/Boolean;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "a", "Landroid/view/View;", "itemLocationAndTime", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "b", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "itemAclAuth", "Lcom/tplink/iot/viewmodel/lab/LabViewModel;", "c", "Lpf0/f;", "lh", "()Lcom/tplink/iot/viewmodel/lab/LabViewModel;", "mViewModel", "Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "d", "kh", "()Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "mAclAuthViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoLabActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View itemLocationAndTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ItemSettingLayout itemAclAuth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f mAclAuthViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f55317e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = kotlin.b.b(new yf0.a<LabViewModel>() { // from class: com.tplink.iot.view.lab.TapoLabActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LabViewModel invoke() {
            return (LabViewModel) new ViewModelProvider(this.this$0).get(LabViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.lab.TapoLabActivity$loadData$1, reason: invalid class name */
    /* JADX INFO: compiled from: TapoLabActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l<Boolean, j> {
        AnonymousClass1(Object obj) {
            super(1, obj, TapoLabActivity.class, "handleLoading", "handleLoading(Ljava/lang/Boolean;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ j invoke(Boolean bool) {
            invoke2(bool);
            return j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Boolean bool) {
            ((TapoLabActivity) this.receiver).mh(bool);
        }
    }

    public TapoLabActivity() {
        final yf0.a aVar = null;
        this.mAclAuthViewModel = new ViewModelLazy(m.b(AclAuthViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.view.lab.TapoLabActivity$special$$inlined$viewModels$default$2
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
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.lab.TapoLabActivity$special$$inlined$viewModels$default$1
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
        }, new yf0.a<CreationExtras>() { // from class: com.tplink.iot.view.lab.TapoLabActivity$special$$inlined$viewModels$default$3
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

    private final AclAuthViewModel kh() {
        return (AclAuthViewModel) this.mAclAuthViewModel.getValue();
    }

    private final void loadData() {
        if (kh().E().getValue() == null) {
            LiveData<Boolean> liveDataB = kh().B();
            final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
            liveDataB.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TapoLabActivity.nh(anonymousClass1, obj);
                }
            });
        }
        kh().D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mh(Boolean isLoading) {
        if (isLoading != null) {
            isLoading.booleanValue();
            if (isLoading.booleanValue()) {
                com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
            } else {
                com.tplink.iot.Utils.extension.l.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void subscribeToViewModel() {
        MediatorLiveData<Boolean> mediatorLiveDataQ = lh().q();
        final l<Boolean, j> lVar = new l<Boolean, j>() { // from class: com.tplink.iot.view.lab.TapoLabActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(Boolean bool) {
                invoke2(bool);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    TapoLabActivity tapoLabActivity = TapoLabActivity.this;
                    boolean zBooleanValue = bool.booleanValue();
                    View view = tapoLabActivity.itemLocationAndTime;
                    if (view == null) {
                        kotlin.jvm.internal.j.y("itemLocationAndTime");
                        view = null;
                    }
                    view.setVisibility(zBooleanValue ? 0 : 8);
                }
            }
        };
        mediatorLiveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoLabActivity.oh(lVar, obj);
            }
        });
        LiveData<AclAuthStatusResult> liveDataE = kh().E();
        final l<AclAuthStatusResult, j> lVar2 = new l<AclAuthStatusResult, j>() { // from class: com.tplink.iot.view.lab.TapoLabActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(AclAuthStatusResult aclAuthStatusResult) {
                invoke2(aclAuthStatusResult);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AclAuthStatusResult aclAuthStatusResult) {
                if (aclAuthStatusResult != null) {
                    TapoLabActivity tapoLabActivity = TapoLabActivity.this;
                    ItemSettingLayout itemSettingLayout = tapoLabActivity.itemAclAuth;
                    if (itemSettingLayout == null) {
                        kotlin.jvm.internal.j.y("itemAclAuth");
                        itemSettingLayout = null;
                    }
                    itemSettingLayout.setItemInfo(AclAuthUtilsKt.a(aclAuthStatusResult, tapoLabActivity));
                }
            }
        };
        liveDataE.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoLabActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LabViewModel lh() {
        return (LabViewModel) this.mViewModel.getValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_location_and_time) {
            startActivity(new Intent(this, (Class<?>) LocationAndTimeActivity.class));
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_acl_auth) {
            AclAuthActivity.INSTANCE.a(this, AclAuthEntry.NORMAL);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tapo_lab);
        View viewFindViewById = findViewById(R.id.item_location_and_time);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.item_location_and_time)");
        this.itemLocationAndTime = viewFindViewById;
        ItemSettingLayout itemSettingLayout = null;
        if (viewFindViewById == null) {
            kotlin.jvm.internal.j.y("itemLocationAndTime");
            viewFindViewById = null;
        }
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = findViewById(R.id.item_acl_auth);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.item_acl_auth)");
        ItemSettingLayout itemSettingLayout2 = (ItemSettingLayout) viewFindViewById2;
        this.itemAclAuth = itemSettingLayout2;
        if (itemSettingLayout2 == null) {
            kotlin.jvm.internal.j.y("itemAclAuth");
        } else {
            itemSettingLayout = itemSettingLayout2;
        }
        itemSettingLayout.setOnClickListener(this);
        setToolbarTitle(R.string.drawer_tapo_lab);
        subscribeToViewModel();
        loadData();
    }
}
