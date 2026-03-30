package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.MenuSaveBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.OSDTextSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: OSDTextSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J(\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J(\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/OSDTextSettingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/text/TextWatcher;", "Lpf0/j;", "lh", "initView", "initData", "kh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/text/Editable;", "s", "afterTextChanged", "", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Landroid/view/MenuItem;", "a", "Landroid/view/MenuItem;", "mSaveMenu", "Lcom/tplink/iot/viewmodel/ipcamera/setting/OSDTextSettingViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/OSDTextSettingViewModel;", "viewModel", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "enabledLiveData", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OSDTextSettingActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveMenu;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private OSDTextSettingViewModel viewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f53560d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> enabledLiveData = new MutableLiveData<>(Boolean.FALSE);

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.OSDTextSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OSDTextSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/OSDTextSettingActivity$a;", "", "", "deviceIdMD5", "Landroid/app/Activity;", "context", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(String deviceIdMD5, Activity context) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) OSDTextSettingActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivityForResult(intent, 100);
        }

        private Companion() {
        }
    }

    private final void initData() {
        OSDTextSettingViewModel oSDTextSettingViewModel = (OSDTextSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getIntent().getStringExtra("device_id_md5"))).get(OSDTextSettingViewModel.class);
        this.viewModel = oSDTextSettingViewModel;
        if (oSDTextSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            oSDTextSettingViewModel = null;
        }
        oSDTextSettingViewModel.A();
    }

    private final void initView() {
        setTitle(R.string.osd_customized_info);
        View viewFindViewById = findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.toolbar)");
        ((Toolbar) viewFindViewById).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.n9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OSDTextSettingActivity.qh(this.f54488a, view);
            }
        });
        ((DrawableEditText) _$_findCachedViewById(oo.a.osd_info_customize_et)).f(this);
    }

    private final void kh() {
        Object systemService = getSystemService("input_method");
        kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((DrawableEditText) _$_findCachedViewById(oo.a.osd_info_customize_et)).getWindowToken(), 0);
    }

    private final void lh() {
        OSDTextSettingViewModel oSDTextSettingViewModel = this.viewModel;
        OSDTextSettingViewModel oSDTextSettingViewModel2 = null;
        if (oSDTextSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            oSDTextSettingViewModel = null;
        }
        oSDTextSettingViewModel.z().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.o9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OSDTextSettingActivity.mh(this.f54502a, (String) obj);
            }
        });
        OSDTextSettingViewModel oSDTextSettingViewModel3 = this.viewModel;
        if (oSDTextSettingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            oSDTextSettingViewModel3 = null;
        }
        oSDTextSettingViewModel3.w().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.p9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OSDTextSettingActivity.nh(this.f54516a, (Boolean) obj);
            }
        });
        OSDTextSettingViewModel oSDTextSettingViewModel4 = this.viewModel;
        if (oSDTextSettingViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            oSDTextSettingViewModel4 = null;
        }
        oSDTextSettingViewModel4.v().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.q9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OSDTextSettingActivity.oh(this.f54619a, (Boolean) obj);
            }
        });
        OSDTextSettingViewModel oSDTextSettingViewModel5 = this.viewModel;
        if (oSDTextSettingViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            oSDTextSettingViewModel2 = oSDTextSettingViewModel5;
        }
        oSDTextSettingViewModel2.y().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.r9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OSDTextSettingActivity.ph(this.f54633a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(OSDTextSettingActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ((DrawableEditText) this$0._$_findCachedViewById(oo.a.osd_info_customize_et)).setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(OSDTextSettingActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setResult(100);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(OSDTextSettingActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TSnackbar.y(this$0, this$0.getString(R.string.general_failed), -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(OSDTextSettingActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            ((CameraLoadingView) this$0._$_findCachedViewById(oo.a.live_loading_view)).b();
        } else {
            ((CameraLoadingView) this$0._$_findCachedViewById(oo.a.live_loading_view)).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(OSDTextSettingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(OSDTextSettingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        OSDTextSettingViewModel oSDTextSettingViewModel = this$0.viewModel;
        OSDTextSettingViewModel oSDTextSettingViewModel2 = null;
        if (oSDTextSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            oSDTextSettingViewModel = null;
        }
        int i11 = oo.a.osd_info_customize_et;
        if (!oSDTextSettingViewModel.u(((DrawableEditText) this$0._$_findCachedViewById(i11)).getText().toString())) {
            TSnackbar.y(this$0, this$0.getString(R.string.osd_customized_info_character_error), -1).O();
            return;
        }
        this$0.kh();
        Editable text = ((DrawableEditText) this$0._$_findCachedViewById(i11)).getText();
        kotlin.jvm.internal.j.g(text, "osd_info_customize_et.text");
        Object text2 = text.length() == 0 ? SSLClient.WHITE_SPACE : ((DrawableEditText) this$0._$_findCachedViewById(i11)).getText();
        OSDTextSettingViewModel oSDTextSettingViewModel3 = this$0.viewModel;
        if (oSDTextSettingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            oSDTextSettingViewModel2 = oSDTextSettingViewModel3;
        }
        oSDTextSettingViewModel2.D(text2.toString());
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53560d;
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

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        kotlin.jvm.internal.j.h(s11, "s");
        this.enabledLiveData.postValue(Boolean.valueOf(s11.length() > 0));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
        kotlin.jvm.internal.j.h(s11, "s");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_osd_text_setting_activity);
        initData();
        initView();
        lh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuSaveBinding menuSaveBinding;
        kotlin.jvm.internal.j.h(menu, "menu");
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        kotlin.jvm.internal.j.g(menuItemFindItem, "menu.findItem(R.id.common_save)");
        this.mSaveMenu = menuItemFindItem;
        MenuItem menuItem = null;
        if (menuItemFindItem == null) {
            kotlin.jvm.internal.j.y("mSaveMenu");
            menuItemFindItem = null;
        }
        menuItemFindItem.setActionView(R.layout.menu_save);
        MenuItem menuItem2 = this.mSaveMenu;
        if (menuItem2 == null) {
            kotlin.jvm.internal.j.y("mSaveMenu");
        } else {
            menuItem = menuItem2;
        }
        View actionView = menuItem.getActionView();
        if (actionView == null || (menuSaveBinding = (MenuSaveBinding) DataBindingUtil.bind(actionView)) == null) {
            return true;
        }
        kotlin.jvm.internal.j.g(menuSaveBinding, "DataBindingUtil.bind(it) ?: return true");
        menuSaveBinding.setLifecycleOwner(this);
        menuSaveBinding.d(this.enabledLiveData);
        menuSaveBinding.f38551a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.s9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OSDTextSettingActivity.rh(this.f54685a, view);
            }
        });
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
        kotlin.jvm.internal.j.h(s11, "s");
    }
}
