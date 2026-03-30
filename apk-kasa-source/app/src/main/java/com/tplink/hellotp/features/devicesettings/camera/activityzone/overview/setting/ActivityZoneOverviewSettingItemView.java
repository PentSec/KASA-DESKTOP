package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.h;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewItemViewModel;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.f;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018B\u001b\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0017\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0014J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingItemView;", "Landroid/widget/LinearLayout;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "viewModel", "Lpf0/j;", "setSnapShotImage", "setViewPointAlias", "setViewPort", "onFinishInflate", "b", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "viewPointAliasTextView", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "snapShotImageView", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/viewport/ViewPortLayout;", "c", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/viewport/ViewPortLayout;", "viewPortLayout", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverviewSettingItemView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextView viewPointAliasTextView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ImageView snapShotImageView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ViewPortLayout viewPortLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f16164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewSettingItemView(Context context) {
        super(context);
        j.h(context, "context");
        this.f16164d = new LinkedHashMap();
    }

    private final void setSnapShotImage(ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel) {
        ImageView imageView;
        String refreshSignature;
        PresetAttribute presetAttribute = activityZoneOverviewItemViewModel.getPresetAttribute();
        if (presetAttribute != null && (imageView = this.snapShotImageView) != null && (refreshSignature = activityZoneOverviewItemViewModel.getRefreshSignature()) != null && !TextUtils.isEmpty(presetAttribute.getPresetSnapshotUrl()) && !TextUtils.isEmpty(activityZoneOverviewItemViewModel.getRefreshSignature())) {
            h<Drawable> hVarV = com.bumptech.glide.c.u(getContext()).v(presetAttribute.getPresetSnapshotUrl());
            int i11 = u7.h.ic_overview_place_holder;
            hVarV.n(i11).g0(i11).n0(new q0.d(refreshSignature)).I0(imageView);
        } else {
            ImageView imageView2 = this.snapShotImageView;
            if (imageView2 != null) {
                imageView2.setImageResource(u7.h.ic_overview_place_holder);
            }
        }
    }

    private final void setViewPointAlias(ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel) {
        Resources resources;
        PresetAttribute presetAttribute = activityZoneOverviewItemViewModel.getPresetAttribute();
        if (presetAttribute != null) {
            TextView textView = this.viewPointAliasTextView;
            if (textView != null) {
                textView.setText(presetAttribute.getName());
            }
            TextView textView2 = this.viewPointAliasTextView;
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(getContext(), f.activity_zone_preset_defined_text));
                return;
            }
            return;
        }
        TextView textView3 = this.viewPointAliasTextView;
        if (textView3 != null) {
            Context context = getContext();
            textView3.setText((context == null || (resources = context.getResources()) == null) ? null : resources.getString(p.patrol_viewpoint_default_name, activityZoneOverviewItemViewModel.getPresetIndex()));
        }
        TextView textView4 = this.viewPointAliasTextView;
        if (textView4 != null) {
            textView4.setTextColor(ContextCompat.getColor(getContext(), f.activity_zone_preset_empty_text));
        }
    }

    private final void setViewPort(ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel) {
        if (activityZoneOverviewItemViewModel.getPresetAttribute() == null) {
            return;
        }
        List<DetectArea> listA = activityZoneOverviewItemViewModel.a();
        List<DetectArea> listC = activityZoneOverviewItemViewModel.c();
        if (listA == null && listC == null) {
            return;
        }
        ViewPortLayout viewPortLayout = this.viewPortLayout;
        if (viewPortLayout != null) {
            viewPortLayout.setVisibility(0);
        }
        ViewPortLayout viewPortLayout2 = this.viewPortLayout;
        RectF contentRect = viewPortLayout2 != null ? viewPortLayout2.getContentRect() : null;
        if (contentRect != null) {
            ViewPortLayout viewPortLayout3 = this.viewPortLayout;
            if (viewPortLayout3 != null) {
                viewPortLayout3.Q();
            }
            if (listA != null) {
                Iterator<DetectArea> it = listA.iterator();
                while (it.hasNext()) {
                    List<hf.a> listB = xe.c.b(contentRect, it.next());
                    j.g(listB, "convert(it, area)");
                    ViewPortLayout viewPortLayout4 = this.viewPortLayout;
                    if (viewPortLayout4 != null) {
                        viewPortLayout4.c(listB, false);
                    }
                }
            }
            if (listC != null) {
                Iterator<DetectArea> it2 = listC.iterator();
                while (it2.hasNext()) {
                    List<hf.a> listB2 = xe.c.b(contentRect, it2.next());
                    j.g(listB2, "convert(it, area)");
                    ViewPortLayout viewPortLayout5 = this.viewPortLayout;
                    if (viewPortLayout5 != null) {
                        viewPortLayout5.c(listB2, true);
                    }
                }
            }
        }
    }

    public View a(int i11) {
        Map<Integer, View> map = this.f16164d;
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

    public final void b(ActivityZoneOverviewItemViewModel viewModel) {
        j.h(viewModel, "viewModel");
        setSnapShotImage(viewModel);
        setViewPointAlias(viewModel);
        setViewPort(viewModel);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.viewPointAliasTextView = (TextViewPlus) a(i.tv_viewpoint_alias);
        this.snapShotImageView = (ImageView) a(i.iv_snapshot);
        this.viewPortLayout = (ViewPortLayout) a(i.layout_viewport);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewSettingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f16164d = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewSettingItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f16164d = new LinkedHashMap();
    }
}
