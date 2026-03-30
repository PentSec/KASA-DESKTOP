package skin.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatToolbar extends Toolbar implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f89318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private il0.a f89320d;

    public SkinCompatToolbar(Context context) {
        this(context, null);
    }

    private void a() {
        int iA = il0.b.a(this.f89319c);
        this.f89319c = iA;
        if (iA != 0) {
            setNavigationIcon(fl0.d.d(getContext(), this.f89319c));
        }
    }

    private void b() {
        int iA = il0.b.a(this.f89318b);
        this.f89318b = iA;
        if (iA != 0) {
            setSubtitleTextColor(fl0.d.a(getContext(), this.f89318b));
        }
    }

    private void c() {
        int iA = il0.b.a(this.f89317a);
        this.f89317a = iA;
        if (iA != 0) {
            setTitleTextColor(fl0.d.a(getContext(), this.f89317a));
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89320d;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@DrawableRes int i11) {
        super.setNavigationIcon(i11);
        this.f89319c = i11;
        a();
    }

    public SkinCompatToolbar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, dl0.a.toolbarStyle);
    }

    public SkinCompatToolbar(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f89317a = 0;
        this.f89318b = 0;
        this.f89319c = 0;
        il0.a aVar = new il0.a(this);
        this.f89320d = aVar;
        aVar.c(attributeSet, i11);
        int[] iArr = dl0.d.Toolbar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        this.f89319c = typedArrayObtainStyledAttributes.getResourceId(dl0.d.Toolbar_navigationIcon, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(dl0.d.Toolbar_titleTextAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(dl0.d.Toolbar_subtitleTextAppearance, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, dl0.d.SkinTextAppearance);
            this.f89317a = typedArrayObtainStyledAttributes2.getResourceId(dl0.d.SkinTextAppearance_android_textColor, 0);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(resourceId2, dl0.d.SkinTextAppearance);
            this.f89318b = typedArrayObtainStyledAttributes3.getResourceId(dl0.d.SkinTextAppearance_android_textColor, 0);
            typedArrayObtainStyledAttributes3.recycle();
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        int i12 = dl0.d.Toolbar_titleTextColor;
        if (typedArrayObtainStyledAttributes4.hasValue(i12)) {
            this.f89317a = typedArrayObtainStyledAttributes4.getResourceId(i12, 0);
        }
        int i13 = dl0.d.Toolbar_subtitleTextColor;
        if (typedArrayObtainStyledAttributes4.hasValue(i13)) {
            this.f89318b = typedArrayObtainStyledAttributes4.getResourceId(i13, 0);
        }
        typedArrayObtainStyledAttributes4.recycle();
        c();
        b();
        a();
    }
}
