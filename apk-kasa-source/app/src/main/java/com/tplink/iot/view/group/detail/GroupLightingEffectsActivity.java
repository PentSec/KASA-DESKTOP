package com.tplink.iot.view.group.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.databinding.ActivityGroupLightingEffectsBinding;
import com.tplink.iot.devices.lightstrip.view.effects.LightStripLightingEffectFragment;
import com.tplink.iot.viewmodel.group.GroupLightingEffectsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import hr.ColorPaintingItem;
import hr.CustomizedEffectsItem;
import hr.NormalColorItem;
import hr.PredefinedEffectsItem;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: GroupLightingEffectsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 82\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b6\u00107J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0017H\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u001bH\u0016R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/tplink/iot/view/group/detail/GroupLightingEffectsActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lgr/b;", "Lpf0/j;", "initData", "initView", "subscribeToViewModel", "", "code", "kh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lhr/d;", "data", "Ud", "Lhr/a;", "pf", "Lhr/b;", "z3", "Lhr/e;", "n8", "Lcom/tplink/iot/databinding/ActivityGroupLightingEffectsBinding;", "a", "Lcom/tplink/iot/databinding/ActivityGroupLightingEffectsBinding;", "mBinding", "Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment;", "b", "Lpf0/f;", "hh", "()Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment;", "mEffectsFragment", "Lcom/tplink/iot/viewmodel/group/GroupLightingEffectsViewModel;", "c", "ih", "()Lcom/tplink/iot/viewmodel/group/GroupLightingEffectsViewModel;", "mViewModel", "d", "Landroid/view/MenuItem;", "mEditMenuBtn", "", "e", "Ljava/lang/String;", "mGroupId", "f", "Z", "mIsSupportColorPainting", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupLightingEffectsActivity extends BaseActivity implements gr.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityGroupLightingEffectsBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MenuItem mEditMenuBtn;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mGroupId;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f50383g = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mEffectsFragment = kotlin.b.b(new yf0.a<LightStripLightingEffectFragment>() { // from class: com.tplink.iot.view.group.detail.GroupLightingEffectsActivity$mEffectsFragment$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightStripLightingEffectFragment invoke() {
            return LightStripLightingEffectFragment.INSTANCE.a("", 2, this.this$0.mIsSupportColorPainting);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsSupportColorPainting = true;

    /* JADX INFO: renamed from: com.tplink.iot.view.group.detail.GroupLightingEffectsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GroupLightingEffectsActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/group/detail/GroupLightingEffectsActivity$a;", "", "Landroid/content/Context;", "context", "", "groupId", "", "isSupportColorPainting", "Lpf0/j;", "a", "EXTRA_GROUP_ID", "Ljava/lang/String;", "EXTRA_IS_SUPPORT_COLOR_PAINTING", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) GroupLightingEffectsActivity.class);
            intent.putExtra("GroupIdExtra", str);
            intent.putExtra("extraIsSupportColorPainting", z11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public GroupLightingEffectsActivity() {
        final yf0.a aVar = null;
        this.mViewModel = new ViewModelLazy(m.b(GroupLightingEffectsViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.view.group.detail.GroupLightingEffectsActivity$special$$inlined$viewModels$default$2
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
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.group.detail.GroupLightingEffectsActivity$special$$inlined$viewModels$default$1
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
        }, new yf0.a<CreationExtras>() { // from class: com.tplink.iot.view.group.detail.GroupLightingEffectsActivity$special$$inlined$viewModels$default$3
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

    private final LightStripLightingEffectFragment hh() {
        return (LightStripLightingEffectFragment) this.mEffectsFragment.getValue();
    }

    private final GroupLightingEffectsViewModel ih() {
        return (GroupLightingEffectsViewModel) this.mViewModel.getValue();
    }

    private final void initData() {
        Intent intent = getIntent();
        this.mGroupId = intent != null ? intent.getStringExtra("GroupIdExtra") : null;
        Intent intent2 = getIntent();
        boolean z11 = false;
        if (intent2 != null && intent2.getBooleanExtra("extraIsSupportColorPainting", true)) {
            z11 = true;
        }
        this.mIsSupportColorPainting = z11;
    }

    private final void initView() {
        setToolbarTitle(R.string.light_strip_effects);
        hh().ve(this);
        getSupportFragmentManager().beginTransaction().add(R.id.fragment_container, hh(), (String) null).commit();
    }

    public static final void jh(Context context, String str, boolean z11) {
        INSTANCE.a(context, str, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kh(int i11) {
        if (i11 == 100) {
            l.x(this, null, 1, null);
        } else if (i11 == 200) {
            l.o(this, null, 1, null);
        } else {
            if (i11 != 300) {
                return;
            }
            l.l(this, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void subscribeToViewModel() {
        LiveData<p20.a<Integer>> liveDataG = ih().G();
        final yf0.l<p20.a<Integer>, pf0.j> lVar = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.view.group.detail.GroupLightingEffectsActivity.subscribeToViewModel.1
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
                Integer numA;
                if (aVar == null || (numA = aVar.a()) == null) {
                    return;
                }
                GroupLightingEffectsActivity.this.kh(numA.intValue());
            }
        };
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.view.group.detail.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupLightingEffectsActivity.lh(lVar, obj);
            }
        });
    }

    @Override // gr.b
    public void Ud(NormalColorItem data) {
        kotlin.jvm.internal.j.h(data, "data");
    }

    @Override // gr.b
    public void n8(PredefinedEffectsItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        String strF = data.f();
        if (strF != null) {
            ih().z(this.mGroupId, strF);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_group_lighting_effects);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…y_group_lighting_effects)");
        this.mBinding = (ActivityGroupLightingEffectsBinding) contentView;
        initData();
        initView();
        subscribeToViewModel();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_edit, menu);
        this.mEditMenuBtn = menu != null ? menu.findItem(R.id.item_edit) : null;
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != R.id.item_edit) {
            return super.onOptionsItemSelected(item);
        }
        boolean z11 = !hh().getMInEdit();
        MenuItem menuItem = this.mEditMenuBtn;
        if (menuItem != null) {
            menuItem.setTitle(z11 ? R.string.common_done : R.string.common_edit);
        }
        hh().ne(z11);
        return true;
    }

    @Override // gr.b
    public void pf(ColorPaintingItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        String strE = data.e();
        if (strE != null) {
            ih().w(this.mGroupId, strE);
        }
    }

    @Override // gr.b
    public void z3(CustomizedEffectsItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        String strE = data.e();
        if (strE != null) {
            ih().w(this.mGroupId, strE);
        }
    }
}
