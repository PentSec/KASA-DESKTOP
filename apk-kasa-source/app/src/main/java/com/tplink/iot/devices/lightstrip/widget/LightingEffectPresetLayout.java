package com.tplink.iot.devices.lightstrip.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.LayoutLightingEffectPresetBinding;
import com.tplink.iot.devices.lightstrip.adapter.LightingEffectPresetAdapter;
import com.tplink.kasa_android.R;
import gr.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectPresetLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001#B'\b\u0007\u0012\u0006\u00104\u001a\u000203\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00107\u001a\u00020\n¢\u0006\u0004\b8\u00109J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0017\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\rJ\u0014\u0010\u001c\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004J\u0006\u0010\u001d\u001a\u00020\nJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\u001f\u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0014R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00101¨\u0006:"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout;", "Landroid/widget/FrameLayout;", "Lgr/a;", "Lir/a;", "", "data", "Lpf0/j;", "n", "m", "f", "", "pos", "i", "", "show", "setShowItemCenterEditIcon", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout$a;", "callback", "setPresetCallback", "k", "", "id", "l", "getPresetCount", "e", "j", "visible", "setAutoLightViewVisible", "o", "getSelectedPresetEffectPos", "h", "g", "deviceIdMD5", "setDeviceIdMD5", "Lcom/tplink/iot/databinding/LayoutLightingEffectPresetBinding;", "a", "Lcom/tplink/iot/databinding/LayoutLightingEffectPresetBinding;", "mBinding", "Lcom/tplink/iot/devices/lightstrip/adapter/LightingEffectPresetAdapter;", "b", "Lcom/tplink/iot/devices/lightstrip/adapter/LightingEffectPresetAdapter;", "mPresetEffectsAdapter", "c", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout$a;", "mPresetCallback", "d", "Z", "mShowCenterEditIcon", "mIsAutoViewVisible", "Ljava/lang/String;", "mDeviceIdMD5", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectPresetLayout extends FrameLayout implements gr.a<ir.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutLightingEffectPresetBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private LightingEffectPresetAdapter mPresetEffectsAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a mPresetCallback;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mShowCenterEditIcon;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mIsAutoViewVisible;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f40653g;

    /* JADX INFO: compiled from: LightingEffectPresetLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\u0006H&¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout$a;", "", "Lir/a;", "data", "", "pos", "Lpf0/j;", "Fe", "P", "O5", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void Fe(ir.a aVar, int i11);

        void O5();

        void P();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightingEffectPresetLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(LightingEffectPresetLayout this$0, View view) {
        j.h(this$0, "this$0");
        if (this$0.mBinding.f37499a.isSelected()) {
            a aVar = this$0.mPresetCallback;
            if (aVar != null) {
                aVar.O5();
                return;
            }
            return;
        }
        a aVar2 = this$0.mPresetCallback;
        if (aVar2 != null) {
            aVar2.P();
        }
    }

    private final void f() {
        this.mBinding.f37499a.setSelected(false);
    }

    private final void m() {
        this.mBinding.f37499a.setSelected(true);
    }

    private final void n(List<? extends ir.a> list) {
        RelativeLayout relativeLayout = this.mBinding.f37500b;
        j.g(relativeLayout, "mBinding.rlContent");
        relativeLayout.setVisibility(list.isEmpty() ^ true ? 0 : 8);
        if (list.isEmpty()) {
            return;
        }
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            String str = this.mDeviceIdMD5;
            if (str != null && lightingEffectPresetAdapter != null) {
                lightingEffectPresetAdapter.e0(str);
            }
            LightingEffectPresetAdapter lightingEffectPresetAdapter2 = this.mPresetEffectsAdapter;
            if (lightingEffectPresetAdapter2 != null) {
                lightingEffectPresetAdapter2.V(list);
                return;
            }
            return;
        }
        Context context = getContext();
        j.g(context, "context");
        LightingEffectPresetAdapter lightingEffectPresetAdapter3 = new LightingEffectPresetAdapter(context, list, this.mDeviceIdMD5);
        lightingEffectPresetAdapter3.U(this);
        lightingEffectPresetAdapter3.f0(this.mShowCenterEditIcon);
        this.mPresetEffectsAdapter = lightingEffectPresetAdapter3;
        RecyclerView updatePresetRecyclerView$lambda$2 = this.mBinding.f37501c;
        updatePresetRecyclerView$lambda$2.setAdapter(lightingEffectPresetAdapter3);
        j.g(updatePresetRecyclerView$lambda$2, "updatePresetRecyclerView$lambda$2");
        z.m(updatePresetRecyclerView$lambda$2);
    }

    @Override // gr.a
    public void a() {
        a.C0507a.a(this);
    }

    public final void e(int i11) {
        ir.a aVarO;
        a aVar;
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter == null || (aVarO = lightingEffectPresetAdapter.o(i11)) == null || (aVar = this.mPresetCallback) == null) {
            return;
        }
        aVar.Fe(aVarO, i11);
    }

    public final void g() {
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            lightingEffectPresetAdapter.C();
        }
        f();
    }

    public final int getPresetCount() {
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            return lightingEffectPresetAdapter.getItemCount();
        }
        return 0;
    }

    public final int getSelectedPresetEffectPos() {
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            return lightingEffectPresetAdapter.getMSelectIdx();
        }
        return -1;
    }

    public final ir.a h(int pos) {
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            return lightingEffectPresetAdapter.o(pos);
        }
        return null;
    }

    @Override // gr.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void b(ir.a data, int i11) {
        j.h(data, "data");
        a aVar = this.mPresetCallback;
        if (aVar != null) {
            aVar.Fe(data, i11);
        }
    }

    public final void j() {
        m();
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            lightingEffectPresetAdapter.C();
        }
    }

    public final void k(int i11) {
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            lightingEffectPresetAdapter.R(i11);
        }
        f();
    }

    public final void l(String str) {
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            lightingEffectPresetAdapter.T(str);
        }
        f();
    }

    public final void o(List<? extends ir.a> data) {
        j.h(data, "data");
        n(data);
    }

    public final void setAutoLightViewVisible(boolean z11) {
        this.mIsAutoViewVisible = z11;
        AutoLightFeaturePointView autoLightFeaturePointView = this.mBinding.f37499a;
        j.g(autoLightFeaturePointView, "mBinding.autoView");
        autoLightFeaturePointView.setVisibility(z11 ? 0 : 8);
    }

    public final void setDeviceIdMD5(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
    }

    public final void setPresetCallback(a callback) {
        j.h(callback, "callback");
        this.mPresetCallback = callback;
    }

    public final void setShowItemCenterEditIcon(boolean z11) {
        this.mShowCenterEditIcon = z11;
        LightingEffectPresetAdapter lightingEffectPresetAdapter = this.mPresetEffectsAdapter;
        if (lightingEffectPresetAdapter != null) {
            lightingEffectPresetAdapter.f0(z11);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightingEffectPresetLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectPresetLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f40653g = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_lighting_effect_preset, this, true);
        j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…ffect_preset, this, true)");
        LayoutLightingEffectPresetBinding layoutLightingEffectPresetBinding = (LayoutLightingEffectPresetBinding) viewDataBindingInflate;
        this.mBinding = layoutLightingEffectPresetBinding;
        this.mShowCenterEditIcon = true;
        layoutLightingEffectPresetBinding.f37499a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.widget.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightingEffectPresetLayout.d(this.f40677a, view);
            }
        });
        layoutLightingEffectPresetBinding.f37501c.setNestedScrollingEnabled(false);
    }

    public /* synthetic */ LightingEffectPresetLayout(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
