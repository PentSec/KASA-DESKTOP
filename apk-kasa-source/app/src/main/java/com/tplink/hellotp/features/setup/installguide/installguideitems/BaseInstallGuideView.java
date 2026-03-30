package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class BaseInstallGuideView extends AbstractInstallItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView f20687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f20688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ImageView f20689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View f20690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Button f20691e;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20692a;

        static {
            int[] iArr = new int[BaseInstallGuideViewModel.CustomResourceType.values().length];
            f20692a = iArr;
            try {
                iArr[BaseInstallGuideViewModel.CustomResourceType.CUSTOM_IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20692a[BaseInstallGuideViewModel.CustomResourceType.PARTIAL_BOLD_DESC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public BaseInstallGuideView(Context context) {
        super(context);
    }

    private void b(com.tplink.hellotp.features.setup.installguide.installguideitems.a aVar) {
        if (aVar.c() == null) {
            return;
        }
        int i11 = a.f20692a[aVar.c().ordinal()];
        if (i11 == 1) {
            View viewFindViewById = findViewById(aVar.d());
            this.f20690d = viewFindViewById;
            viewFindViewById.setVisibility(0);
        } else {
            if (i11 != 2) {
                return;
            }
            String string = getResources().getString(aVar.d());
            String str = String.format(getResources().getString(aVar.f()), string);
            int iIndexOf = str.indexOf(string);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new StyleSpan(1), iIndexOf, string.length() + iIndexOf, 33);
            this.f20688b.setText(spannableStringBuilder);
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(com.tplink.hellotp.features.setup.installguide.installguideitems.a aVar) {
        if (aVar != null) {
            this.f20687a.setText(aVar.a());
            this.f20688b.setText(aVar.f());
            if (aVar.c() != null) {
                b(aVar);
            }
            if (aVar.b() > 0) {
                Drawable drawable = getContext().getResources().getDrawable(aVar.b());
                this.f20689c.setImageDrawable(drawable);
                if (drawable instanceof AnimationDrawable) {
                    AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
                    animationDrawable.setOneShot(false);
                    animationDrawable.start();
                }
            }
            if (aVar.e() != 0) {
                this.f20691e.setText(aVar.e());
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20687a = (TextView) findViewById(u7.i.guide_title);
        this.f20688b = (TextView) findViewById(u7.i.guide_text);
        this.f20689c = (ImageView) findViewById(u7.i.guide_image);
        this.f20691e = (Button) findViewById(u7.i.install_guide_next_button);
    }

    public BaseInstallGuideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseInstallGuideView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
