package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.tplink.iot.robot.utils.a;
import com.tplink.kasa_android.R;
import cu.e;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotMapInManageBindingImpl extends ItemRobotMapInManageBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36609q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36610r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final CardView f36611o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f36612p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36610r = sparseIntArray;
        sparseIntArray.put(R.id.layout_robot_map_item_in_manage, 8);
    }

    public ItemRobotMapInManageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f36609q, f36610r));
    }

    @Override // com.tplink.iot.databinding.ItemRobotMapInManageBinding
    public void d(@Nullable e eVar) {
        this.f36608k = eVar;
        synchronized (this) {
            this.f36612p |= 1;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String mapName;
        int i11;
        int i12;
        Drawable mapThumbnail;
        boolean mapSelected;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f36612p;
            this.f36612p = 0L;
        }
        e eVar = this.f36608k;
        long j14 = j11 & 3;
        Drawable drawable = null;
        if (j14 != 0) {
            if (eVar != null) {
                mapSelected = eVar.getMapSelected();
                mapThumbnail = eVar.getMapThumbnail();
                mapName = eVar.getMapName();
            } else {
                mapThumbnail = null;
                mapName = null;
                mapSelected = false;
            }
            if (j14 != 0) {
                if (mapSelected) {
                    j12 = j11 | 8 | 32;
                    j13 = 128;
                } else {
                    j12 = j11 | 4 | 16;
                    j13 = 64;
                }
                j11 = j12 | j13;
            }
            i11 = mapSelected ? 0 : 4;
            i12 = mapSelected ? 0 : 8;
            i = mapSelected ? 8 : 0;
            drawable = mapThumbnail;
        } else {
            mapName = null;
            i11 = 0;
            i12 = 0;
        }
        if ((j11 & 3) != 0) {
            this.f36600a.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(this.f36601b, drawable);
            this.f36602c.setVisibility(i11);
            this.f36604e.setVisibility(i);
            this.f36605f.setVisibility(i12);
            TextViewBindingAdapter.setText(this.f36606g, mapName);
            a.a(this.f36607i, eVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36612p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36612p = 2L;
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

    private ItemRobotMapInManageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[4], (ImageView) objArr[6], (ImageView) objArr[3], (ConstraintLayout) objArr[8], (TextView) objArr[7], (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[5]);
        this.f36612p = -1L;
        this.f36600a.setTag(null);
        this.f36601b.setTag(null);
        this.f36602c.setTag(null);
        CardView cardView = (CardView) objArr[0];
        this.f36611o = cardView;
        cardView.setTag(null);
        this.f36604e.setTag(null);
        this.f36605f.setTag(null);
        this.f36606g.setTag(null);
        this.f36607i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
