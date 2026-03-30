package com.tplink.iot.view.ipcamera.play;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

/* JADX INFO: loaded from: classes5.dex */
public class CustomPagerTitle extends FrameLayout implements CommonPagerTitleView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f52202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f52203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f52204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f52205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f52206e;

    public CustomPagerTitle(Context context) {
        this(context, null);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
    public void a(int i11, int i12, float f11, boolean z11) {
        this.f52203b.setTextColor(og0.a.a(f11, this.f52206e, this.f52205d));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
    public void b(int i11, int i12) {
        this.f52203b.setTextColor(this.f52206e);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
    public void c(int i11, int i12) {
        this.f52203b.setTextColor(this.f52205d);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
    public void d(int i11, int i12, float f11, boolean z11) {
        this.f52203b.setTextColor(og0.a.a(f11, this.f52205d, this.f52206e));
    }

    public int getNormalColor() {
        return this.f52206e;
    }

    public int getSelectedColor() {
        return this.f52205d;
    }

    public void setNormalColor(int i11) {
        this.f52206e = i11;
    }

    public void setSelectedColor(int i11) {
        this.f52205d = i11;
    }

    public CustomPagerTitle(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomPagerTitle(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f52202a = context;
        LayoutInflater.from(context).inflate(R.layout.view_custom_pager_title, (ViewGroup) this, true);
        this.f52203b = (TextView) findViewById(R.id.title);
        this.f52204c = (TextView) findViewById(R.id.label);
    }
}
