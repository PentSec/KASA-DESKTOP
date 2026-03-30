package skin.support.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.SeekBar;
import fl0.d;

/* JADX INFO: compiled from: SkinCompatSeekBarHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class c extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SeekBar f89331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89332g;

    public c(SeekBar seekBar) {
        super(seekBar);
        this.f89332g = 0;
        this.f89331f = seekBar;
    }

    @Override // skin.support.widget.b
    public void b() {
        super.b();
        int iA = il0.b.a(this.f89332g);
        this.f89332g = iA;
        if (iA != 0) {
            SeekBar seekBar = this.f89331f;
            seekBar.setThumb(d.d(seekBar.getContext(), this.f89332g));
        }
    }

    @Override // skin.support.widget.b
    void e(AttributeSet attributeSet, int i11) {
        super.e(attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = this.f89331f.getContext().obtainStyledAttributes(attributeSet, dl0.d.AppCompatSeekBar, i11, 0);
        this.f89332g = typedArrayObtainStyledAttributes.getResourceId(dl0.d.AppCompatSeekBar_android_thumb, 0);
        typedArrayObtainStyledAttributes.recycle();
        b();
    }
}
