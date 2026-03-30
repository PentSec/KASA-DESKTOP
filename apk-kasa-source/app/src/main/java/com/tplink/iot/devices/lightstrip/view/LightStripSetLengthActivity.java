package com.tplink.iot.devices.lightstrip.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.iot.databinding.ActivityLightStripSetLengthBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import io.netty.util.internal.StringUtil;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: LightStripSetLengthActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\tH\u0017J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0012\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripSetLengthActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityLightStripSetLengthBinding;", "Lpf0/j;", "lh", "", "nh", "()Ljava/lang/Float;", "len", "", "ph", "qh", LocalDBAbstractLightingEffect.SEGMENTS, "vh", "kh", Name.LENGTH, "", "mh", "getLayoutId", "initView", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "subscribeToViewModel", "Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripSettingsViewModel;", "a", "Lpf0/f;", "oh", "()Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripSettingsViewModel;", "mViewModel", "b", "Z", "mInit", "c", "I", "mOriginSegments", "d", "Landroid/view/MenuItem;", "mSaveMenuBtn", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripSetLengthActivity extends IoTMVVMBaseActivity<ActivityLightStripSetLengthBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mInit;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mOriginSegments;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveMenuBtn;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f40265e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LightStripSettingsViewModel>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripSetLengthActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightStripSettingsViewModel invoke() {
            LightStripSetLengthActivity lightStripSetLengthActivity = this.this$0;
            return (LightStripSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(lightStripSetLengthActivity, new IoTViewModelFactory(lightStripSetLengthActivity, lightStripSetLengthActivity.getMDeviceIdMD5())).get(LightStripSettingsViewModel.class));
        }
    });

    private final float kh(int segments) {
        return segments * 0.1f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lh() {
        Float fNh = nh();
        boolean z11 = false;
        if (fNh == null) {
            MenuItem menuItem = this.mSaveMenuBtn;
            if (menuItem == null) {
                return;
            }
            menuItem.setEnabled(false);
            return;
        }
        int iPh = ph(fNh.floatValue());
        MenuItem menuItem2 = this.mSaveMenuBtn;
        if (menuItem2 == null) {
            return;
        }
        if (iPh != this.mOriginSegments && iPh != 0) {
            z11 = true;
        }
        menuItem2.setEnabled(z11);
    }

    private final String mh(float length) {
        String str = String.format("%s", Arrays.copyOf(new Object[]{Float.valueOf(ag0.c.b(length * 10) / 10.0f)}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        return str;
    }

    private final Float nh() {
        String string;
        String strX;
        Editable text = getMBinding().f28057a.getText();
        if (text == null || (string = text.toString()) == null || (strX = kotlin.text.t.x(string, StringUtil.COMMA, '.', false, 4, null)) == null) {
            return null;
        }
        return kotlin.text.r.j(strX);
    }

    private final LightStripSettingsViewModel oh() {
        return (LightStripSettingsViewModel) this.mViewModel.getValue();
    }

    private final int ph(float len) {
        return ag0.c.b(len / 0.1f);
    }

    private final void qh() {
        Float fNh = nh();
        if (fNh == null) {
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
            return;
        }
        int iPh = ph(fNh.floatValue());
        if (iPh > 50) {
            String string = getString(R.string.light_strip_max_length_hint, Float.valueOf(kh(50)));
            kotlin.jvm.internal.j.g(string, "getString(R.string.light…pUtils.MAXIMUM_SEGMENTS))");
            com.tplink.iot.Utils.extension.l.B(this, string, null, 2, null);
        } else {
            if (iPh <= 0) {
                com.tplink.iot.Utils.extension.l.F(this, null, 1, null);
                return;
            }
            ze0.a aVarU = oh().H0(iPh).u(bf0.a.a());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripSetLengthActivity$saveLightStripLength$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                    invoke2(bVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(io.reactivex.disposables.b bVar) {
                    com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
                }
            };
            ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.z
                @Override // df0.g
                public final void accept(Object obj) {
                    LightStripSetLengthActivity.rh(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.view.a0
                @Override // df0.a
                public final void run() {
                    LightStripSetLengthActivity.sh(this.f40273a);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripSetLengthActivity$saveLightStripLength$3
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.b0
                @Override // df0.g
                public final void accept(Object obj) {
                    LightStripSetLengthActivity.th(lVar2, obj);
                }
            }).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(LightStripSetLengthActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(LightStripSetLengthActivity this$0, Integer num) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (num == null || this$0.mInit) {
            return;
        }
        this$0.mOriginSegments = num.intValue();
        this$0.vh(num.intValue());
        this$0.mInit = true;
    }

    private final void vh(int i11) {
        getMBinding().f28057a.setText(mh(kh(i11)));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40265e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40265e;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    @LayoutRes
    public int getLayoutId() {
        return R.layout.activity_light_strip_set_length;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.light_strip_length);
        getMBinding().f28059c.setText(getString(R.string.light_strip_length_hint_V2, Float.valueOf(kh(50))));
        vh(50);
        TextInputEditText initView$lambda$2 = getMBinding().f28057a;
        kotlin.jvm.internal.j.g(initView$lambda$2, "initView$lambda$2");
        initView$lambda$2.setPadding(0, initView$lambda$2.getPaddingTop(), 0, initView$lambda$2.getPaddingBottom());
        initView$lambda$2.setFilters(new jr.a[]{new jr.a(2, 1)});
        initView$lambda$2.addTextChangedListener(new a());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.mSaveMenuBtn = menu != null ? menu.findItem(R.id.common_save) : null;
        lh();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(item);
        }
        qh();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        oh().y0().observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripSetLengthActivity.uh(this.f40277a, (Integer) obj);
            }
        });
    }

    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J*\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000f¸\u0006\u0000"}, d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Lpf0/j;", "afterTextChanged", "", "text", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LightStripSetLengthActivity.this.lh();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
