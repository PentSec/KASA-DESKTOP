package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.tplink.kasa_android.R;
import cu.e;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotMapShortcutBindingImpl extends ItemRobotMapShortcutBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36615g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36616i = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final ImageView f36618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final TextView f36619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f36620f;

    public ItemRobotMapShortcutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36615g, f36616i));
    }

    @Override // com.tplink.iot.databinding.ItemRobotMapShortcutBinding
    public void d(@Nullable e eVar) {
        this.f36614b = eVar;
        synchronized (this) {
            this.f36620f |= 1;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Drawable drawable;
        String str;
        String mapName;
        Context context;
        int i11;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f36620f;
            this.f36620f = 0L;
        }
        e eVar = this.f36614b;
        long j14 = j11 & 3;
        int i12 = 0;
        boolean mapSelected = false;
        Drawable drawable2 = null;
        if (j14 != 0) {
            if (eVar != null) {
                mapSelected = eVar.getMapSelected();
                drawable2 = eVar.getMapThumbnail();
                mapName = eVar.getMapName();
            } else {
                mapName = null;
            }
            if (j14 != 0) {
                if (mapSelected) {
                    j12 = j11 | 8;
                    j13 = 32;
                } else {
                    j12 = j11 | 4;
                    j13 = 16;
                }
                j11 = j12 | j13;
            }
            int colorFromResource = ViewDataBinding.getColorFromResource(this.f36619e, mapSelected ? R.color.text_black : R.color.robot_light_gray_text_color);
            if (mapSelected) {
                context = this.f36613a.getContext();
                i11 = R.drawable.bg_robot_map_shortcut_selected;
            } else {
                context = this.f36613a.getContext();
                i11 = R.drawable.bg_common_transparent;
            }
            str = mapName;
            drawable = drawable2;
            drawable2 = AppCompatResources.getDrawable(context, i11);
            i12 = colorFromResource;
        } else {
            drawable = null;
            str = null;
        }
        if ((j11 & 3) != 0) {
            ViewBindingAdapter.setBackground(this.f36613a, drawable2);
            ImageViewBindingAdapter.setImageDrawable(this.f36618d, drawable);
            TextViewBindingAdapter.setText(this.f36619e, str);
            this.f36619e.setTextColor(i12);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36620f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36620f = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (32 != i11) {
            return false;
        }
        d((e) obj);
        return true;
    }

    private ItemRobotMapShortcutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[1]);
        this.f36620f = -1L;
        this.f36613a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36617c = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.f36618d = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f36619e = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
