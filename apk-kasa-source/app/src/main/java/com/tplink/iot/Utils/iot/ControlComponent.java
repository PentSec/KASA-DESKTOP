package com.tplink.iot.Utils.iot;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.iot.Utils.iot.p, reason: from toString */
/* JADX INFO: compiled from: ControlComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\t\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/Utils/iot/p;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "c", "()I", "id", "b", "d", "textId", "setDrawableId", "(I)V", "drawableId", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnClickListener;", "()Landroid/view/View$OnClickListener;", "e", "(Landroid/view/View$OnClickListener;)V", "clickListener", "<init>", "(IIILandroid/view/View$OnClickListener;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ControlComponent {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int textId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int drawableId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private View.OnClickListener clickListener;

    public ControlComponent(int i11, int i12, int i13, View.OnClickListener onClickListener) {
        this.id = i11;
        this.textId = i12;
        this.drawableId = i13;
        this.clickListener = onClickListener;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDrawableId() {
        return this.drawableId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTextId() {
        return this.textId;
    }

    public final void e(View.OnClickListener onClickListener) {
        this.clickListener = onClickListener;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ControlComponent)) {
            return false;
        }
        ControlComponent controlComponent = (ControlComponent) other;
        return this.id == controlComponent.id && this.textId == controlComponent.textId && this.drawableId == controlComponent.drawableId && kotlin.jvm.internal.j.c(this.clickListener, controlComponent.clickListener);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.textId)) * 31) + Integer.hashCode(this.drawableId)) * 31;
        View.OnClickListener onClickListener = this.clickListener;
        return iHashCode + (onClickListener == null ? 0 : onClickListener.hashCode());
    }

    public String toString() {
        return "ControlComponent(id=" + this.id + ", textId=" + this.textId + ", drawableId=" + this.drawableId + ", clickListener=" + this.clickListener + ')';
    }

    public /* synthetic */ ControlComponent(int i11, int i12, int i13, View.OnClickListener onClickListener, int i14, kotlin.jvm.internal.f fVar) {
        this(i11, i12, i13, (i14 & 8) != 0 ? null : onClickListener);
    }
}
