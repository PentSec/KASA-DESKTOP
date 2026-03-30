package com.tplink.hellotp.features.geofencing.chooselocation.mapview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.tplink.hellotp.util.a0;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MapMarkerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FB\u001b\b\u0016\u0012\u0006\u0010D\u001a\u00020C\u0012\b\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\bE\u0010IB#\b\u0016\u0012\u0006\u0010D\u001a\u00020C\u0012\b\u0010H\u001a\u0004\u0018\u00010G\u0012\u0006\u0010J\u001a\u00020\u0002¢\u0006\u0004\bE\u0010KJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011J \u0010\u0019\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002J\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002J\u0006\u0010\u001d\u001a\u00020\u0002J\u0016\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016J\u0010\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fJ\u000e\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0002R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010,\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00105\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u001a\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00104R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006L"}, d2 = {"Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapMarkerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "lines", "Lpf0/j;", "P", "", "isShow", "K", "M", "N", "O", "y", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "onFinishInflate", "G", "Lcom/google/android/gms/maps/GoogleMap;", "googleMap", "setMap", "", "addressStr", "", "lat", "lng", ExifInterface.LONGITUDE_EAST, "radiusInMeter", "setRadius", "setReleaseRadius", "getRadius", "setCenter", "Lcom/google/android/gms/maps/model/Circle;", "circle", "", "B", "radius", "setMaxRadiusInPixel", "Landroid/view/View;", "a", "Landroid/view/View;", "stick", "b", "ring", "c", "layoutAddress", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "primeAddress", "e", "subAddress", "f", "I", "maxRadiusInPixel", "g", "Lcom/google/android/gms/maps/GoogleMap;", "i", "Lcom/google/android/gms/maps/model/Circle;", "mapCircle", "k", "Z", "isAddressShowing", "o", "Lcom/google/android/gms/maps/model/LatLng;", "p", "Lcom/google/android/gms/maps/model/LatLng;", "center", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MapMarkerView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View stick;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View ring;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View layoutAddress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextView primeAddress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TextView subAddress;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int maxRadiusInPixel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private GoogleMap googleMap;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Circle mapCircle;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isAddressShowing;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int radiusInMeter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private LatLng center;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f17763q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapMarkerView(Context context) {
        this(context, null);
        j.h(context, "context");
    }

    private final void A() {
        Circle circle = this.mapCircle;
        if (circle == null) {
            return;
        }
        circle.setVisible(false);
    }

    private final void K(boolean z11) {
        View view = null;
        Animation animationLoadAnimation = z11 ? AnimationUtils.loadAnimation(getContext(), R.anim.anim_map_address_show) : this.isAddressShowing ? AnimationUtils.loadAnimation(getContext(), R.anim.anim_map_address_hide) : null;
        if (animationLoadAnimation == null) {
            return;
        }
        View view2 = this.layoutAddress;
        if (view2 == null) {
            j.y("layoutAddress");
            view2 = null;
        }
        view2.clearAnimation();
        animationLoadAnimation.setAnimationListener(new a(z11));
        View view3 = this.layoutAddress;
        if (view3 == null) {
            j.y("layoutAddress");
        } else {
            view = view3;
        }
        view.startAnimation(animationLoadAnimation);
        this.isAddressShowing = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void M() {
        /*
            r7 = this;
            com.google.android.gms.maps.model.Circle r0 = r7.mapCircle
            r1 = 1
            if (r0 != 0) goto L9
            r7.y()
            goto L5f
        L9:
            r2 = 0
            if (r0 == 0) goto L11
            com.google.android.gms.maps.model.LatLng r0 = r0.getCenter()
            goto L12
        L11:
            r0 = r2
        L12:
            if (r0 == 0) goto L1b
            double r3 = r0.latitude
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            goto L1c
        L1b:
            r3 = r2
        L1c:
            com.google.android.gms.maps.model.LatLng r4 = r7.center
            double r4 = r4.latitude
            boolean r3 = kotlin.jvm.internal.j.a(r3, r4)
            if (r3 == 0) goto L35
            double r3 = r0.longitude
            com.google.android.gms.maps.model.LatLng r0 = r7.center
            double r5 = r0.longitude
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L32
            r0 = r1
            goto L33
        L32:
            r0 = 0
        L33:
            if (r0 != 0) goto L3f
        L35:
            com.google.android.gms.maps.model.Circle r0 = r7.mapCircle
            if (r0 != 0) goto L3a
            goto L3f
        L3a:
            com.google.android.gms.maps.model.LatLng r3 = r7.center
            r0.setCenter(r3)
        L3f:
            com.google.android.gms.maps.model.Circle r0 = r7.mapCircle
            if (r0 == 0) goto L4b
            double r2 = r0.getRadius()
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
        L4b:
            int r0 = r7.radiusInMeter
            double r3 = (double) r0
            boolean r0 = kotlin.jvm.internal.j.a(r2, r3)
            if (r0 != 0) goto L5f
            com.google.android.gms.maps.model.Circle r0 = r7.mapCircle
            if (r0 != 0) goto L59
            goto L5f
        L59:
            int r2 = r7.radiusInMeter
            double r2 = (double) r2
            r0.setRadius(r2)
        L5f:
            com.google.android.gms.maps.model.Circle r0 = r7.mapCircle
            if (r0 != 0) goto L64
            goto L67
        L64:
            r0.setVisible(r1)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.geofencing.chooselocation.mapview.MapMarkerView.M():void");
    }

    private final void N() {
        Circle circle;
        Circle circle2 = this.mapCircle;
        if (circle2 == null) {
            y();
            return;
        }
        if (j.a(circle2 != null ? Double.valueOf(circle2.getRadius()) : null, this.radiusInMeter) || (circle = this.mapCircle) == null) {
            return;
        }
        circle.setRadius(this.radiusInMeter);
    }

    private final void O() {
        Circle circle;
        Circle circle2 = this.mapCircle;
        if (circle2 == null) {
            y();
        } else {
            if (!j.a(circle2 != null ? Double.valueOf(circle2.getRadius()) : null, this.radiusInMeter) && (circle = this.mapCircle) != null) {
                circle.setRadius(this.radiusInMeter);
            }
        }
        S();
    }

    private final void P(int i11) {
        TextView textView = this.primeAddress;
        TextView textView2 = null;
        if (textView == null) {
            j.y("primeAddress");
            textView = null;
        }
        if (textView.getMaxLines() != i11) {
            TextView textView3 = this.primeAddress;
            if (textView3 == null) {
                j.y("primeAddress");
            } else {
                textView2 = textView3;
            }
            textView2.setMaxLines(i11);
        }
    }

    private final void S() {
        GoogleMap googleMap;
        float fB = B(this.mapCircle);
        GoogleMap googleMap2 = this.googleMap;
        if (googleMap2 != null) {
            float f11 = googleMap2.getCameraPosition().zoom;
            if ((f11 > fB + 0.5f || f11 < fB - 0.5f) && (googleMap = this.googleMap) != null) {
                googleMap.animateCamera(CameraUpdateFactory.zoomTo(B(this.mapCircle)));
            }
        }
    }

    private final void y() {
        Circle circle = this.mapCircle;
        if (circle != null) {
            circle.remove();
        }
        CircleOptions circleOptionsStrokeWidth = new CircleOptions().center(this.center).radius(this.radiusInMeter).fillColor(436260020).strokeColor(getResources().getColor(R.color.blue_robins_egg)).strokeWidth(a0.e(2));
        j.g(circleOptionsStrokeWidth, "CircleOptions()\n        …Utils.dp2px(2).toFloat())");
        GoogleMap googleMap = this.googleMap;
        this.mapCircle = googleMap != null ? googleMap.addCircle(circleOptionsStrokeWidth) : null;
    }

    public final float B(Circle circle) {
        float fLog;
        if (circle != null) {
            fLog = (int) (((double) 16) - (Math.log(circle.getRadius() / ((double) this.maxRadiusInPixel)) / Math.log(2.0d)));
        } else {
            fLog = 0.0f;
        }
        return fLog - 0.5f;
    }

    public final void E(String str, double d11, double d12) {
        setCenter(d11, d12);
        if (str != null) {
            View view = this.ring;
            TextView textView = null;
            if (view == null) {
                j.y("ring");
                view = null;
            }
            view.setVisibility(8);
            List listM0 = StringsKt__StringsKt.m0(str, new String[]{", "}, false, 0, 6, null);
            String str2 = (String) listM0.get(0);
            TextView textView2 = this.primeAddress;
            if (textView2 == null) {
                j.y("primeAddress");
                textView2 = null;
            }
            textView2.setText(str2);
            if (listM0.size() > 1) {
                String strJoin = TextUtils.join(", ", listM0.subList(1, listM0.size()));
                TextView textView3 = this.subAddress;
                if (textView3 == null) {
                    j.y("subAddress");
                    textView3 = null;
                }
                textView3.setText(strJoin);
                TextView textView4 = this.subAddress;
                if (textView4 == null) {
                    j.y("subAddress");
                } else {
                    textView = textView4;
                }
                textView.setVisibility(0);
                P(1);
            } else {
                P(2);
                TextView textView5 = this.subAddress;
                if (textView5 == null) {
                    j.y("subAddress");
                } else {
                    textView = textView5;
                }
                textView.setVisibility(8);
            }
            K(true);
        }
    }

    public final void G() {
        A();
        View view = this.ring;
        if (view == null) {
            j.y("ring");
            view = null;
        }
        view.setVisibility(0);
        K(false);
    }

    /* JADX INFO: renamed from: getRadius, reason: from getter */
    public final int getRadiusInMeter() {
        return this.radiusInMeter;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.stick);
        j.g(viewFindViewById, "findViewById(R.id.stick)");
        this.stick = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ring);
        j.g(viewFindViewById2, "findViewById(R.id.ring)");
        this.ring = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.layout_address);
        j.g(viewFindViewById3, "findViewById(R.id.layout_address)");
        this.layoutAddress = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.address_primary);
        j.g(viewFindViewById4, "findViewById(R.id.address_primary)");
        this.primeAddress = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.address_sub);
        j.g(viewFindViewById5, "findViewById(R.id.address_sub)");
        this.subAddress = (TextView) viewFindViewById5;
    }

    public final void setCenter(double d11, double d12) {
        this.center = new LatLng(d11, d12);
        M();
    }

    public final void setMap(GoogleMap googleMap) {
        j.h(googleMap, "googleMap");
        this.googleMap = googleMap;
    }

    public final void setMaxRadiusInPixel(int i11) {
        this.maxRadiusInPixel = i11;
    }

    public final void setRadius(int i11) {
        this.radiusInMeter = i11;
        N();
    }

    public final void setReleaseRadius(int i11) {
        this.radiusInMeter = i11;
        O();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapMarkerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapMarkerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f17763q = new LinkedHashMap();
        this.maxRadiusInPixel = 500;
        this.radiusInMeter = 122;
        this.center = new LatLng(0.0d, 0.0d);
    }

    /* JADX INFO: compiled from: MapMarkerView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/geofencing/chooselocation/mapview/MapMarkerView$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "p0", "Lpf0/j;", "onAnimationStart", "onAnimationEnd", "onAnimationRepeat", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f17765b;

        a(boolean z11) {
            this.f17765b = z11;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            View view = MapMarkerView.this.layoutAddress;
            if (view == null) {
                j.y("layoutAddress");
                view = null;
            }
            view.setVisibility(this.f17765b ? 0 : 8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            View view = MapMarkerView.this.layoutAddress;
            if (view == null) {
                j.y("layoutAddress");
                view = null;
            }
            view.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }
}
