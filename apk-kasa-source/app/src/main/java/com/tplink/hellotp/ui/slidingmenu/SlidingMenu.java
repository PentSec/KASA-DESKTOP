package com.tplink.hellotp.ui.slidingmenu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.hellotp.ui.slidingmenu.CustomViewAbove;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class SlidingMenu extends RelativeLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f22808d = "SlidingMenu";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CustomViewAbove f22810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CustomViewBehind f22811c;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f22812a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (a) null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        public int a() {
            return this.f22812a;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f22812a);
        }

        public SavedState(Parcelable parcelable, int i11) {
            super(parcelable);
            this.f22812a = i11;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f22812a = parcel.readInt();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22814a;

        b(int i11) {
            this.f22814a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = SlidingMenu.f22808d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("changing layerType. hardware? ");
            sb2.append(this.f22814a == 2);
            Log.v(str, sb2.toString());
            SlidingMenu.this.getContent().setLayerType(this.f22814a, null);
            SlidingMenu.this.getMenu().setLayerType(this.f22814a, null);
            if (SlidingMenu.this.getSecondaryMenu() != null) {
                SlidingMenu.this.getSecondaryMenu().setLayerType(this.f22814a, null);
            }
        }
    }

    public interface c {
    }

    public interface d {
    }

    public interface e {
    }

    public interface f {
    }

    public interface g {
    }

    public SlidingMenu(Context context) {
        this(context, null);
    }

    static /* synthetic */ f a(SlidingMenu slidingMenu) {
        slidingMenu.getClass();
        return null;
    }

    static /* synthetic */ d b(SlidingMenu slidingMenu) {
        slidingMenu.getClass();
        return null;
    }

    static /* synthetic */ f c(SlidingMenu slidingMenu) {
        slidingMenu.getClass();
        return null;
    }

    public void e(float f11) {
        int i11 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1)) > 0 && (f11 > 1.0f ? 1 : (f11 == 1.0f ? 0 : -1)) < 0 ? 2 : 0;
        if (i11 != getContent().getLayerType()) {
            getHandler().post(new b(i11));
        }
    }

    public void f() {
        g(true);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected boolean fitSystemWindows(Rect rect) {
        Resources resources;
        int identifier;
        int i11 = rect.left;
        int i12 = rect.right;
        int i13 = rect.top;
        int dimensionPixelSize = rect.bottom;
        if (Build.VERSION.SDK_INT >= 29 && (identifier = (resources = getContent().getResources()).getIdentifier("navigation_bar_height", "dimen", AppPlatform.ANDROID)) > 0) {
            dimensionPixelSize += resources.getDimensionPixelSize(identifier);
        }
        if (this.f22809a) {
            return true;
        }
        Log.v(f22808d, "setting padding!");
        setPadding(i11, i13, i12, dimensionPixelSize);
        return true;
    }

    public void g(boolean z11) {
        this.f22810b.setCurrentItem(1, z11);
    }

    public int getBehindOffset() {
        return ((RelativeLayout.LayoutParams) this.f22811c.getLayoutParams()).rightMargin;
    }

    public float getBehindScrollScale() {
        return this.f22811c.getScrollScale();
    }

    public View getContent() {
        return this.f22810b.getContent();
    }

    public View getMenu() {
        return this.f22811c.getContent();
    }

    public int getMode() {
        return this.f22811c.getMode();
    }

    public View getSecondaryMenu() {
        return this.f22811c.getSecondaryContent();
    }

    public int getTouchModeAbove() {
        return this.f22810b.getTouchMode();
    }

    public int getTouchmodeMarginThreshold() {
        return this.f22811c.getMarginThreshold();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f22810b.setCurrentItem(savedState.a());
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.f22810b.getCurrentItem());
    }

    public void setAboveOffset(int i11) {
        this.f22810b.setAboveOffset(i11);
    }

    public void setAboveOffsetRes(int i11) {
        setAboveOffset((int) getContext().getResources().getDimension(i11));
    }

    public void setBehindCanvasTransformer(c cVar) {
        this.f22811c.setCanvasTransformer(cVar);
    }

    public void setBehindOffset(int i11) {
        this.f22811c.setWidthOffset(i11);
    }

    public void setBehindOffsetRes(int i11) {
        setBehindOffset((int) getContext().getResources().getDimension(i11));
    }

    public void setBehindScrollScale(float f11) {
        if (f11 < 0.0f && f11 > 1.0f) {
            throw new IllegalStateException("ScrollScale must be between 0 and 1");
        }
        this.f22811c.setScrollScale(f11);
    }

    public void setBehindWidth(int i11) {
        int width;
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        try {
            Point point = new Point();
            Display.class.getMethod("getSize", Point.class).invoke(defaultDisplay, point);
            width = point.x;
        } catch (Exception unused) {
            width = defaultDisplay.getWidth();
        }
        setBehindOffset(width - i11);
    }

    public void setBehindWidthRes(int i11) {
        setBehindWidth((int) getContext().getResources().getDimension(i11));
    }

    public void setContent(int i11) {
        setContent(LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) null));
    }

    public void setFadeDegree(float f11) {
        this.f22811c.setFadeDegree(f11);
    }

    public void setFadeEnabled(boolean z11) {
        this.f22811c.setFadeEnabled(z11);
    }

    public void setMenu(int i11) {
        setMenu(LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) null));
    }

    public void setMode(int i11) {
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalStateException("SlidingMenu mode must be LEFT, RIGHT, or LEFT_RIGHT");
        }
        this.f22811c.setMode(i11);
    }

    public void setOnClosedListener(e eVar) {
        this.f22810b.setOnClosedListener(eVar);
    }

    public void setOnOpenedListener(g gVar) {
        this.f22810b.setOnOpenedListener(gVar);
    }

    public void setSecondaryMenu(int i11) {
        setSecondaryMenu(LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) null));
    }

    public void setSecondaryShadowDrawable(int i11) {
        setSecondaryShadowDrawable(getContext().getResources().getDrawable(i11));
    }

    public void setSelectedView(View view) {
        this.f22811c.setSelectedView(view);
    }

    public void setSelectorBitmap(Bitmap bitmap) {
        this.f22811c.setSelectorBitmap(bitmap);
    }

    public void setSelectorDrawable(int i11) {
        this.f22811c.setSelectorBitmap(BitmapFactory.decodeResource(getResources(), i11));
    }

    public void setSelectorEnabled(boolean z11) {
        this.f22811c.setSelectorEnabled(true);
    }

    public void setShadowDrawable(int i11) {
        setShadowDrawable(getContext().getResources().getDrawable(i11));
    }

    public void setShadowWidth(int i11) {
        this.f22811c.setShadowWidth(i11);
    }

    public void setShadowWidthRes(int i11) {
        setShadowWidth((int) getResources().getDimension(i11));
    }

    public void setSlidingEnabled(boolean z11) {
        this.f22810b.setSlidingEnabled(z11);
    }

    public void setStatic(boolean z11) {
        if (z11) {
            setSlidingEnabled(false);
            this.f22810b.setCustomViewBehind(null);
            this.f22810b.setCurrentItem(1);
        } else {
            this.f22810b.setCurrentItem(1);
            this.f22810b.setCustomViewBehind(this.f22811c);
            setSlidingEnabled(true);
        }
    }

    public void setTouchModeAbove(int i11) {
        if (i11 != 1 && i11 != 0 && i11 != 2) {
            throw new IllegalStateException("TouchMode must be set to eitherTOUCHMODE_FULLSCREEN or TOUCHMODE_MARGIN or TOUCHMODE_NONE.");
        }
        this.f22810b.setTouchMode(i11);
    }

    public void setTouchModeBehind(int i11) {
        if (i11 != 1 && i11 != 0 && i11 != 2) {
            throw new IllegalStateException("TouchMode must be set to eitherTOUCHMODE_FULLSCREEN or TOUCHMODE_MARGIN or TOUCHMODE_NONE.");
        }
        this.f22811c.setTouchMode(i11);
    }

    public void setTouchmodeMarginThreshold(int i11) {
        this.f22811c.setMarginThreshold(i11);
    }

    public SlidingMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setContent(View view) {
        this.f22810b.setContent(view);
        f();
    }

    public void setMenu(View view) {
        this.f22811c.setContent(view);
    }

    public void setSecondaryMenu(View view) {
        this.f22811c.setSecondaryContent(view);
    }

    public void setSecondaryShadowDrawable(Drawable drawable) {
        this.f22811c.setSecondaryShadowDrawable(drawable);
    }

    public void setShadowDrawable(Drawable drawable) {
        this.f22811c.setShadowDrawable(drawable);
    }

    public SlidingMenu(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22809a = false;
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        CustomViewBehind customViewBehind = new CustomViewBehind(context);
        this.f22811c = customViewBehind;
        addView(customViewBehind, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        CustomViewAbove customViewAbove = new CustomViewAbove(context);
        this.f22810b = customViewAbove;
        addView(customViewAbove, layoutParams2);
        this.f22810b.setCustomViewBehind(this.f22811c);
        this.f22811c.setCustomViewAbove(this.f22810b);
        this.f22810b.setOnPageChangeListener(new a());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.SlidingMenu);
        setMode(typedArrayObtainStyledAttributes.getInt(r.SlidingMenu_slideMenuMode, 0));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(r.SlidingMenu_viewAbove, -1);
        if (resourceId != -1) {
            setContent(resourceId);
        } else {
            setContent(new FrameLayout(context));
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(r.SlidingMenu_viewBehind, -1);
        if (resourceId2 != -1) {
            setMenu(resourceId2);
        } else {
            setMenu(new FrameLayout(context));
        }
        setTouchModeAbove(typedArrayObtainStyledAttributes.getInt(r.SlidingMenu_touchModeAbove, 0));
        setTouchModeBehind(typedArrayObtainStyledAttributes.getInt(r.SlidingMenu_touchModeBehind, 0));
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(r.SlidingMenu_behindOffset, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(r.SlidingMenu_behindWidth, -1.0f);
        if (dimension != -1 && dimension2 != -1) {
            throw new IllegalStateException("Cannot set both behindOffset and behindWidth for a SlidingMenu");
        }
        if (dimension != -1) {
            setBehindOffset(dimension);
        } else if (dimension2 != -1) {
            setBehindWidth(dimension2);
        } else {
            setBehindOffset(0);
        }
        setBehindScrollScale(typedArrayObtainStyledAttributes.getFloat(r.SlidingMenu_behindScrollScale, 0.33f));
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(r.SlidingMenu_shadowDrawable, -1);
        if (resourceId3 != -1) {
            setShadowDrawable(resourceId3);
        }
        setShadowWidth((int) typedArrayObtainStyledAttributes.getDimension(r.SlidingMenu_shadowWidth, 0.0f));
        setFadeEnabled(typedArrayObtainStyledAttributes.getBoolean(r.SlidingMenu_fadeEnabled, true));
        setFadeDegree(typedArrayObtainStyledAttributes.getFloat(r.SlidingMenu_fadeDegree, 0.33f));
        setSelectorEnabled(typedArrayObtainStyledAttributes.getBoolean(r.SlidingMenu_selectorEnabled, false));
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(r.SlidingMenu_selectorDrawable, -1);
        if (resourceId4 != -1) {
            setSelectorDrawable(resourceId4);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setOnCloseListener(d dVar) {
    }

    public void setOnOpenListener(f fVar) {
    }

    public void setSecondaryOnOpenListner(f fVar) {
    }

    class a implements CustomViewAbove.c {
        a() {
        }

        @Override // com.tplink.hellotp.ui.slidingmenu.CustomViewAbove.c
        public void onPageSelected(int i11) {
            if (i11 == 0) {
                SlidingMenu.a(SlidingMenu.this);
            }
            if (i11 == 1) {
                SlidingMenu.b(SlidingMenu.this);
            }
            if (i11 == 2) {
                SlidingMenu.c(SlidingMenu.this);
            }
        }

        @Override // com.tplink.hellotp.ui.slidingmenu.CustomViewAbove.c
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
