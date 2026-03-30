package com.tplink.iot.devices.switches.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.databinding.LayoutFanSpeedLevelBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: FanSpeedLevelView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0011B\u001d\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003J\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcom/tplink/iot/devices/switches/widget/FanSpeedLevelView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View$OnClickListener;", "", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "setIndexChecked", "Landroid/view/View;", "v", "onClick", FirebaseAnalytics.Param.LEVEL, "setLevel", "getLevel", "Lcom/tplink/iot/devices/switches/widget/FanSpeedLevelView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnItemCheckChangeListener", "Lcom/tplink/libbaseui/databinding/LayoutFanSpeedLevelBinding;", "a", "Lcom/tplink/libbaseui/databinding/LayoutFanSpeedLevelBinding;", "mBinding", "b", "I", "levels", "", "c", "[Landroid/view/View;", "levelViewList", "d", "currentSelectedIndex", "e", "Lcom/tplink/iot/devices/switches/widget/FanSpeedLevelView$a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FanSpeedLevelView extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutFanSpeedLevelBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int levels;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View[] levelViewList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int currentSelectedIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f41224f;

    /* JADX INFO: compiled from: FanSpeedLevelView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/devices/switches/widget/FanSpeedLevelView$a;", "", "", FirebaseAnalytics.Param.LEVEL, "Lpf0/j;", "ra", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void ra(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FanSpeedLevelView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        j.h(context, "context");
    }

    private final void setIndexChecked(int i11) {
        int i12 = this.currentSelectedIndex;
        if (i12 != i11) {
            this.levelViewList[i12].setSelected(false);
            this.levelViewList[i11].setSelected(true);
            this.currentSelectedIndex = i11;
            a aVar = this.listener;
            if (aVar != null) {
                aVar.ra(i11 + 1);
            }
        }
    }

    public final int getLevel() {
        return this.currentSelectedIndex + 1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_level1) {
            setIndexChecked(0);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_level2) {
            setIndexChecked(1);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_level3) {
            setIndexChecked(2);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_level4) {
            setIndexChecked(3);
        }
    }

    public final void setLevel(int i11) {
        if (i11 < 1 || i11 > this.levels) {
            return;
        }
        setIndexChecked(i11 - 1);
    }

    public final void setOnItemCheckChangeListener(a listener) {
        j.h(listener, "listener");
        this.listener = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FanSpeedLevelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f41224f = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_fan_speed_level, this, true);
        j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…              this, true)");
        LayoutFanSpeedLevelBinding layoutFanSpeedLevelBinding = (LayoutFanSpeedLevelBinding) viewDataBindingInflate;
        this.mBinding = layoutFanSpeedLevelBinding;
        layoutFanSpeedLevelBinding.d(this);
        View root = layoutFanSpeedLevelBinding.getRoot();
        j.f(root, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) root;
        int childCount = viewGroup.getChildCount();
        this.levels = childCount;
        View[] viewArr = new View[childCount];
        for (int i11 = 0; i11 < childCount; i11++) {
            viewArr[i11] = (View) SequencesKt___SequencesKt.i(ViewGroupKt.getChildren(viewGroup), i11);
        }
        this.levelViewList = viewArr;
        viewArr[0].setSelected(true);
    }

    public /* synthetic */ FanSpeedLevelView(Context context, AttributeSet attributeSet, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
