package com.scwang.smart.refresh.layout.simple;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import x6.a;
import x6.c;
import x6.d;
import x6.e;
import x6.f;
import y6.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SimpleComponent extends RelativeLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected View f10455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b f10456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a f10457c;

    /* JADX WARN: Multi-variable type inference failed */
    protected SimpleComponent(@NonNull View view) {
        this(view, view instanceof a ? (a) view : null);
    }

    @SuppressLint({"RestrictedApi"})
    public boolean a(boolean z11) {
        a aVar = this.f10457c;
        return (aVar instanceof c) && ((c) aVar).a(z11);
    }

    @Override // x6.a
    public void d(float f11, int i11, int i12) {
        a aVar = this.f10457c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.d(f11, i11, i12);
    }

    @Override // x6.a
    public boolean e() {
        a aVar = this.f10457c;
        return (aVar == null || aVar == this || !aVar.e()) ? false : true;
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return (obj instanceof a) && getView() == ((a) obj).getView();
    }

    @Override // x6.a
    public void f(@NonNull f fVar, int i11, int i12) {
        a aVar = this.f10457c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.f(fVar, i11, i12);
    }

    @Override // x6.a
    public void g(@NonNull f fVar, int i11, int i12) {
        a aVar = this.f10457c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.g(fVar, i11, i12);
    }

    @Override // x6.a
    @NonNull
    public b getSpinnerStyle() {
        int i11;
        b bVar = this.f10456b;
        if (bVar != null) {
            return bVar;
        }
        a aVar = this.f10457c;
        if (aVar != null && aVar != this) {
            return aVar.getSpinnerStyle();
        }
        View view = this.f10455a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                b bVar2 = ((SmartRefreshLayout.LayoutParams) layoutParams).f10411b;
                this.f10456b = bVar2;
                if (bVar2 != null) {
                    return bVar2;
                }
            }
            if (layoutParams != null && ((i11 = layoutParams.height) == 0 || i11 == -1)) {
                for (b bVar3 : b.f93113i) {
                    if (bVar3.f93116c) {
                        this.f10456b = bVar3;
                        return bVar3;
                    }
                }
            }
        }
        b bVar4 = b.f93108d;
        this.f10456b = bVar4;
        return bVar4;
    }

    @Override // x6.a
    @NonNull
    public View getView() {
        View view = this.f10455a;
        return view == null ? this : view;
    }

    @Override // x6.a
    public int k(@NonNull f fVar, boolean z11) {
        a aVar = this.f10457c;
        if (aVar == null || aVar == this) {
            return 0;
        }
        return aVar.k(fVar, z11);
    }

    @Override // a7.h
    public void q(@NonNull f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        a aVar = this.f10457c;
        if (aVar == null || aVar == this) {
            return;
        }
        if ((this instanceof c) && (aVar instanceof d)) {
            if (refreshState.isFooter) {
                refreshState = refreshState.toHeader();
            }
            if (refreshState2.isFooter) {
                refreshState2 = refreshState2.toHeader();
            }
        } else if ((this instanceof d) && (aVar instanceof c)) {
            if (refreshState.isHeader) {
                refreshState = refreshState.toFooter();
            }
            if (refreshState2.isHeader) {
                refreshState2 = refreshState2.toFooter();
            }
        }
        a aVar2 = this.f10457c;
        if (aVar2 != null) {
            aVar2.q(fVar, refreshState, refreshState2);
        }
    }

    @Override // x6.a
    public void r(@NonNull e eVar, int i11, int i12) {
        a aVar = this.f10457c;
        if (aVar != null && aVar != this) {
            aVar.r(eVar, i11, i12);
            return;
        }
        View view = this.f10455a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                eVar.e(this, ((SmartRefreshLayout.LayoutParams) layoutParams).f10410a);
            }
        }
    }

    @Override // x6.a
    public void s(boolean z11, float f11, int i11, int i12, int i13) {
        a aVar = this.f10457c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.s(z11, f11, i11, i12, i13);
    }

    @Override // x6.a
    public void setPrimaryColors(@ColorInt int... iArr) {
        a aVar = this.f10457c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.setPrimaryColors(iArr);
    }

    protected SimpleComponent(@NonNull View view, @Nullable a aVar) {
        super(view.getContext(), null, 0);
        this.f10455a = view;
        this.f10457c = aVar;
        if ((this instanceof c) && (aVar instanceof d) && aVar.getSpinnerStyle() == b.f93112h) {
            aVar.getView().setScaleY(-1.0f);
            return;
        }
        if (this instanceof d) {
            a aVar2 = this.f10457c;
            if ((aVar2 instanceof c) && aVar2.getSpinnerStyle() == b.f93112h) {
                aVar.getView().setScaleY(-1.0f);
            }
        }
    }

    protected SimpleComponent(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
