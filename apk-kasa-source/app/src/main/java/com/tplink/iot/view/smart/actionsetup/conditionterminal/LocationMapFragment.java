package com.tplink.iot.view.smart.actionsetup.conditionterminal;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.KeyEventDispatcher;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.UiSettings;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.tplink.hellotp.features.geofencing.chooselocation.mapview.MapMarkerView;
import com.tplink.hellotp.features.geofencing.chooselocation.mapview.MapRadiusControlView;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.ZoomOverlayView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationMapFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0001SB\u0007¢\u0006\u0004\bP\u0010QJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002J&\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J \u0010!\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eJ\b\u0010\"\u001a\u00020\u000bH\u0016R\u0018\u0010%\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010,\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0018\u0010 \u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010'R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006T"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/LocationMapFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "Lpf0/j;", "Ld", "Landroid/view/View;", "view", "je", "de", "xe", "De", "", "boolean", "Fe", "", "lat", "lng", "", "Od", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "Ed", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "onViewCreated", "Lcom/google/android/gms/maps/GoogleMap;", "map", "onMapReady", "address", "Gd", "onBackPressed", "c", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "place", "d", "Z", "isMapMoving", "e", "isMapReady", "f", "isGetFirstLocation", "g", "Ljava/lang/String;", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "i", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient", "k", "Lcom/google/android/gms/maps/GoogleMap;", "googleMap", "Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapMarkerView;", "o", "Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapMarkerView;", "mapMarkerView", "Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapRadiusControlView;", "p", "Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapRadiusControlView;", "mapRadiusControlView", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/ZoomOverlayView;", "q", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/ZoomOverlayView;", "mOverlay", "r", "isZooming", "Lio/reactivex/disposables/b;", "s", "Lio/reactivex/disposables/b;", "getLocationNameDispose", "Landroid/widget/TextView;", "v", "Landroid/widget/TextView;", "btnNext", "Lcn/n;", "w", "Lcn/n;", "rateLimiter", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LocationMapFragment extends BaseFragment implements OnMapReadyCallback {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Place place;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isMapMoving;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isMapReady;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isGetFirstLocation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String address;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private FusedLocationProviderClient fusedLocationClient;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private GoogleMap googleMap;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private MapMarkerView mapMarkerView;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private MapRadiusControlView mapRadiusControlView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ZoomOverlayView mOverlay;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isZooming;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b getLocationNameDispose;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextView btnNext;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f57299x = new LinkedHashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final cn.n rateLimiter = new cn.n(1.0d, 16.0d);

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocationMapFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/LocationMapFragment$a;", "", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "place", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/LocationMapFragment;", "a", "", "AUTOCOMPLETE_REQUEST_CODE", "I", "", "EXTRA_KEY_USER_PLACE", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final LocationMapFragment a(Place place) {
            Bundle bundle = new Bundle();
            if (place != null) {
                bundle.putSerializable("EXTRA_KEY_USER_PLACE", place);
            }
            LocationMapFragment locationMapFragment = new LocationMapFragment();
            locationMapFragment.setArguments(bundle);
            return locationMapFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LocationMapFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/smart/actionsetup/conditionterminal/LocationMapFragment$b", "Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapRadiusControlView$a;", "", "radiusInMeter", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements MapRadiusControlView.a {
        b() {
        }

        @Override // com.tplink.hellotp.features.geofencing.chooselocation.mapview.MapRadiusControlView.a
        public void a(int i11) {
            if (LocationMapFragment.this.rateLimiter.c()) {
                return;
            }
            MapMarkerView mapMarkerView = LocationMapFragment.this.mapMarkerView;
            if (mapMarkerView == null) {
                kotlin.jvm.internal.j.y("mapMarkerView");
                mapMarkerView = null;
            }
            mapMarkerView.setRadius(i11);
        }

        @Override // com.tplink.hellotp.features.geofencing.chooselocation.mapview.MapRadiusControlView.a
        public void b(int i11) {
            MapMarkerView mapMarkerView = LocationMapFragment.this.mapMarkerView;
            if (mapMarkerView == null) {
                kotlin.jvm.internal.j.y("mapMarkerView");
                mapMarkerView = null;
            }
            mapMarkerView.setReleaseRadius(i11);
        }
    }

    /* JADX INFO: compiled from: LocationMapFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/smart/actionsetup/conditionterminal/LocationMapFragment$c", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/ZoomOverlayView$a;", "Lpf0/j;", "onStart", "", "scale", "a", "onStop", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements ZoomOverlayView.a {
        c() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.conditionterminal.ZoomOverlayView.a
        public void a(float f11) {
            GoogleMap googleMap = LocationMapFragment.this.googleMap;
            GoogleMap googleMap2 = null;
            if (googleMap == null) {
                kotlin.jvm.internal.j.y("googleMap");
                googleMap = null;
            }
            float f12 = 1;
            qb0.a.c("LocationMapFragment", Float.valueOf((googleMap.getCameraPosition().zoom + f11) - f12));
            GoogleMap googleMap3 = LocationMapFragment.this.googleMap;
            if (googleMap3 == null) {
                kotlin.jvm.internal.j.y("googleMap");
                googleMap3 = null;
            }
            GoogleMap googleMap4 = LocationMapFragment.this.googleMap;
            if (googleMap4 == null) {
                kotlin.jvm.internal.j.y("googleMap");
            } else {
                googleMap2 = googleMap4;
            }
            googleMap3.moveCamera(CameraUpdateFactory.zoomTo((googleMap2.getCameraPosition().zoom + f11) - f12));
        }

        @Override // com.tplink.iot.view.smart.actionsetup.conditionterminal.ZoomOverlayView.a
        public void onStart() {
            LocationMapFragment.this.isZooming = true;
        }

        @Override // com.tplink.iot.view.smart.actionsetup.conditionterminal.ZoomOverlayView.a
        public void onStop() {
            LocationMapFragment.this.isZooming = false;
            LocationMapFragment.this.isMapMoving = false;
            GoogleMap googleMap = LocationMapFragment.this.googleMap;
            if (googleMap == null) {
                kotlin.jvm.internal.j.y("googleMap");
                googleMap = null;
            }
            LatLng latLng = googleMap.getCameraPosition().target;
            LocationMapFragment locationMapFragment = LocationMapFragment.this;
            if (locationMapFragment.getContext() != null) {
                locationMapFragment.Od(latLng.latitude, latLng.longitude);
            }
        }
    }

    private final void De() {
        View view;
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.map);
        View viewFindViewById = (fragmentFindFragmentById == null || (view = fragmentFindFragmentById.getView()) == null) ? null : view.findViewById(Integer.parseInt("1"));
        if (viewFindViewById == null || !(viewFindViewById.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(10, 0);
        layoutParams2.addRule(12);
        layoutParams2.addRule(20, 0);
        layoutParams2.addRule(21);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, getResources().getDisplayMetrics());
        layoutParams2.setMargins(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
        viewFindViewById.setLayoutParams(layoutParams2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.tplink.iot.cloud.bean.smart.common.Place Ed() {
        /*
            r8 = this;
            com.tplink.iot.cloud.bean.smart.common.Place r0 = r8.place
            if (r0 != 0) goto Lb
            com.tplink.iot.cloud.bean.smart.common.Place r0 = new com.tplink.iot.cloud.bean.smart.common.Place
            r0.<init>()
            r8.place = r0
        Lb:
            com.tplink.iot.cloud.bean.smart.common.Place r0 = r8.place
            android.content.Context r1 = r8.getContext()
            if (r0 == 0) goto L9d
            if (r1 == 0) goto L9d
            java.lang.String r1 = r8.address
            r0.setName(r1)
            com.google.android.gms.maps.GoogleMap r1 = r8.googleMap
            java.lang.String r2 = "googleMap"
            r3 = 0
            if (r1 != 0) goto L25
            kotlin.jvm.internal.j.y(r2)
            r1 = r3
        L25:
            com.google.android.gms.maps.model.CameraPosition r1 = r1.getCameraPosition()
            com.google.android.gms.maps.model.LatLng r1 = r1.target
            double r4 = r1.latitude
            r1 = 1000000(0xf4240, float:1.401298E-39)
            double r6 = (double) r1
            double r4 = r4 * r6
            int r1 = ag0.a.a(r4)
            com.google.android.gms.maps.GoogleMap r4 = r8.googleMap
            if (r4 != 0) goto L3e
            kotlin.jvm.internal.j.y(r2)
            r4 = r3
        L3e:
            com.google.android.gms.maps.model.CameraPosition r2 = r4.getCameraPosition()
            com.google.android.gms.maps.model.LatLng r2 = r2.target
            double r4 = r2.longitude
            double r4 = r4 * r6
            int r2 = ag0.a.a(r4)
            int r4 = r0.getLatitude()
            java.lang.String r5 = "mapMarkerView"
            if (r1 == r4) goto L60
            int r4 = r0.getLatitude()
            int r4 = r1 - r4
            int r4 = java.lang.Math.abs(r4)
            r6 = 1
            if (r4 > r6) goto L84
        L60:
            int r4 = r0.getLongitude()
            if (r2 != r4) goto L84
            com.tplink.hellotp.features.geofencing.chooselocation.mapview.MapMarkerView r4 = r8.mapMarkerView
            if (r4 != 0) goto L6e
            kotlin.jvm.internal.j.y(r5)
            r4 = r3
        L6e:
            int r4 = r4.getRadiusInMeter()
            int r6 = r0.getRadix()
            if (r4 != r6) goto L84
            java.lang.String r4 = r8.address
            java.lang.String r6 = r0.getName()
            boolean r4 = kotlin.jvm.internal.j.c(r4, r6)
            if (r4 != 0) goto L9d
        L84:
            r0.setPlaceId(r3)
            r0.setLatitude(r1)
            r0.setLongitude(r2)
            com.tplink.hellotp.features.geofencing.chooselocation.mapview.MapMarkerView r1 = r8.mapMarkerView
            if (r1 != 0) goto L95
            kotlin.jvm.internal.j.y(r5)
            goto L96
        L95:
            r3 = r1
        L96:
            int r1 = r3.getRadiusInMeter()
            r0.setRadix(r1)
        L9d:
            com.tplink.iot.cloud.bean.smart.common.Place r0 = r8.place
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment.Ed():com.tplink.iot.cloud.bean.smart.common.Place");
    }

    private final void Fe(boolean z11) {
        TextView textView = this.btnNext;
        if (textView == null) {
            kotlin.jvm.internal.j.y("btnNext");
            textView = null;
        }
        textView.setEnabled(!z11);
    }

    private final void Ld() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("EXTRA_KEY_USER_PLACE")) {
            return;
        }
        this.place = (Place) arguments.getSerializable("EXTRA_KEY_USER_PLACE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Od(final double lat, final double lng) {
        io.reactivex.disposables.b bVar;
        io.reactivex.disposables.b bVar2 = this.getLocationNameDispose;
        boolean z11 = false;
        if (bVar2 != null && !bVar2.isDisposed()) {
            z11 = true;
        }
        if (z11 && (bVar = this.getLocationNameDispose) != null) {
            bVar.dispose();
        }
        try {
            ze0.q qVarH0 = ze0.q.h0(1);
            final yf0.l<Integer, String> lVar = new yf0.l<Integer, String>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment$getAddressByLatLng$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
                @Override // yf0.l
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.String invoke(java.lang.Integer r8) throws java.io.IOException {
                    /*
                        r7 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.j.h(r8, r0)
                        com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment r8 = r7.this$0
                        android.content.Context r8 = r8.getContext()
                        r0 = 0
                        if (r8 != 0) goto Lf
                        return r0
                    Lf:
                        android.location.Geocoder r1 = new android.location.Geocoder
                        com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment r8 = r7.this$0
                        android.content.Context r8 = r8.requireContext()
                        java.util.Locale r2 = java.util.Locale.getDefault()
                        r1.<init>(r8, r2)
                        double r2 = r2
                        double r4 = r4
                        r6 = 1
                        java.util.List r8 = r1.getFromLocation(r2, r4, r6)
                        r1 = 0
                        if (r8 == 0) goto L36
                        r2 = r8
                        java.util.Collection r2 = (java.util.Collection) r2
                        boolean r2 = r2.isEmpty()
                        r3 = 1
                        r2 = r2 ^ r3
                        if (r2 != r3) goto L36
                        goto L37
                    L36:
                        r3 = r1
                    L37:
                        if (r3 == 0) goto L54
                        java.lang.Object r2 = r8.get(r1)
                        android.location.Address r2 = (android.location.Address) r2
                        java.lang.String r2 = r2.getAddressLine(r1)
                        boolean r2 = android.text.TextUtils.isEmpty(r2)
                        if (r2 != 0) goto L54
                        java.lang.Object r8 = r8.get(r1)
                        android.location.Address r8 = (android.location.Address) r8
                        java.lang.String r8 = r8.getAddressLine(r1)
                        return r8
                    L54:
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment$getAddressByLatLng$1.invoke(java.lang.Integer):java.lang.String");
                }
            };
            ze0.q qVarO0 = qVarH0.i0(new df0.l() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.m
                @Override // df0.l
                public final Object apply(Object obj) {
                    return LocationMapFragment.Sd(lVar, obj);
                }
            }).R0(jf0.a.c()).o0(bf0.a.a());
            final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment$getAddressByLatLng$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                    invoke2(str);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String str) {
                    if (this.this$0.isMapMoving) {
                        return;
                    }
                    this.this$0.Gd(str, lat, lng);
                }
            };
            df0.g gVar = new df0.g() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.n
                @Override // df0.g
                public final void accept(Object obj) {
                    LocationMapFragment.Wd(lVar2, obj);
                }
            };
            final LocationMapFragment$getAddressByLatLng$3 locationMapFragment$getAddressByLatLng$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment$getAddressByLatLng$3
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    qb0.a.a(th2);
                }
            };
            this.getLocationNameDispose = qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.o
                @Override // df0.g
                public final void accept(Object obj) {
                    LocationMapFragment.ce(locationMapFragment$getAddressByLatLng$3, obj);
                }
            });
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (String) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void de() {
        TextView textView = this.btnNext;
        MapMarkerView mapMarkerView = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("btnNext");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocationMapFragment.fe(this.f57360a, view);
            }
        });
        MapMarkerView mapMarkerView2 = this.mapMarkerView;
        if (mapMarkerView2 == null) {
            kotlin.jvm.internal.j.y("mapMarkerView");
            mapMarkerView2 = null;
        }
        GoogleMap googleMap = this.googleMap;
        if (googleMap == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap = null;
        }
        mapMarkerView2.setMap(googleMap);
        MapMarkerView mapMarkerView3 = this.mapMarkerView;
        if (mapMarkerView3 == null) {
            kotlin.jvm.internal.j.y("mapMarkerView");
        } else {
            mapMarkerView = mapMarkerView3;
        }
        mapMarkerView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(LocationMapFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KeyEventDispatcher.Component activity = this$0.getActivity();
        kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.smart.actionsetup.conditionterminal.ChooseLocationActivityDelegate");
        ((d) activity).Bc(this$0.Ed());
    }

    private final void je(View view) {
        View viewFindViewById = view.findViewById(R.id.toolbar_title);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById(R.id.toolbar_title)");
        ((TextView) viewFindViewById).setText(R.string.geofencing_places_choose_location_title);
        ((Toolbar) view.findViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LocationMapFragment.le(this.f57339a, view2);
            }
        });
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.map);
        kotlin.jvm.internal.j.f(fragmentFindFragmentById, "null cannot be cast to non-null type com.google.android.gms.maps.SupportMapFragment");
        ((SupportMapFragment) fragmentFindFragmentById).getMapAsync(this);
        View viewFindViewById2 = view.findViewById(R.id.map_marker_view);
        kotlin.jvm.internal.j.g(viewFindViewById2, "view.findViewById(R.id.map_marker_view)");
        this.mapMarkerView = (MapMarkerView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.view_radius_control);
        kotlin.jvm.internal.j.g(viewFindViewById3, "view.findViewById(R.id.view_radius_control)");
        MapRadiusControlView mapRadiusControlView = (MapRadiusControlView) viewFindViewById3;
        this.mapRadiusControlView = mapRadiusControlView;
        TextView textView = null;
        if (mapRadiusControlView == null) {
            kotlin.jvm.internal.j.y("mapRadiusControlView");
            mapRadiusControlView = null;
        }
        mapRadiusControlView.setOnRadiusChangeListener(new b());
        View viewFindViewById4 = view.findViewById(R.id.view_overlay);
        kotlin.jvm.internal.j.g(viewFindViewById4, "view.findViewById(R.id.view_overlay)");
        this.mOverlay = (ZoomOverlayView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.button_next);
        kotlin.jvm.internal.j.g(viewFindViewById5, "view.findViewById(R.id.button_next)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.btnNext = textView2;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("btnNext");
        } else {
            textView = textView2;
        }
        textView.setText(getString(this.place == null ? R.string.button_next : R.string.button_save));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(LocationMapFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KeyEventDispatcher.Component activity = this$0.getActivity();
        kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.smart.actionsetup.conditionterminal.ChooseLocationActivityDelegate");
        ((d) activity).onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(Exception it) {
        kotlin.jvm.internal.j.h(it, "it");
        qb0.a.d("LocationMapFragment", xc0.b.g(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(LocationMapFragment this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!this$0.isMapMoving) {
            this$0.Fe(true);
        }
        this$0.isMapMoving = true;
        MapMarkerView mapMarkerView = this$0.mapMarkerView;
        if (mapMarkerView == null) {
            kotlin.jvm.internal.j.y("mapMarkerView");
            mapMarkerView = null;
        }
        mapMarkerView.G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(LocationMapFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.isZooming) {
            return;
        }
        this$0.isMapMoving = false;
        GoogleMap googleMap = this$0.googleMap;
        if (googleMap == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap = null;
        }
        LatLng latLng = googleMap.getCameraPosition().target;
        if (this$0.getContext() != null) {
            this$0.Od(latLng.latitude, latLng.longitude);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(LocationMapFragment this$0, LatLng latLng) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(latLng, "$latLng");
        ZoomOverlayView zoomOverlayView = this$0.mOverlay;
        GoogleMap googleMap = null;
        if (zoomOverlayView == null) {
            kotlin.jvm.internal.j.y("mOverlay");
            zoomOverlayView = null;
        }
        if (zoomOverlayView.getWidth() != 0) {
            ZoomOverlayView zoomOverlayView2 = this$0.mOverlay;
            if (zoomOverlayView2 == null) {
                kotlin.jvm.internal.j.y("mOverlay");
                zoomOverlayView2 = null;
            }
            if (zoomOverlayView2.getHeight() != 0) {
                ZoomOverlayView zoomOverlayView3 = this$0.mOverlay;
                if (zoomOverlayView3 == null) {
                    kotlin.jvm.internal.j.y("mOverlay");
                    zoomOverlayView3 = null;
                }
                int width = zoomOverlayView3.getWidth();
                ZoomOverlayView zoomOverlayView4 = this$0.mOverlay;
                if (zoomOverlayView4 == null) {
                    kotlin.jvm.internal.j.y("mOverlay");
                    zoomOverlayView4 = null;
                }
                int iD = eg0.g.d(width, zoomOverlayView4.getHeight()) / 2;
                MapMarkerView mapMarkerView = this$0.mapMarkerView;
                if (mapMarkerView == null) {
                    kotlin.jvm.internal.j.y("mapMarkerView");
                    mapMarkerView = null;
                }
                mapMarkerView.setMaxRadiusInPixel(iD);
                GoogleMap googleMap2 = this$0.googleMap;
                if (googleMap2 == null) {
                    kotlin.jvm.internal.j.y("googleMap");
                } else {
                    googleMap = googleMap2;
                }
                f fVar = f.f57333a;
                kotlin.jvm.internal.j.e(this$0.place);
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, fVar.d(r5.getRadix(), iD)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void xe() {
        View view;
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.map);
        View viewFindViewById = (fragmentFindFragmentById == null || (view = fragmentFindFragmentById.getView()) == null) ? null : view.findViewById(Integer.parseInt(ExifInterface.GPS_MEASUREMENT_2D));
        if (viewFindViewById == null || !(viewFindViewById.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(10, 0);
        layoutParams2.addRule(12);
        layoutParams2.addRule(20, 0);
        layoutParams2.addRule(21);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        layoutParams2.setMargins(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
        viewFindViewById.setLayoutParams(layoutParams2);
    }

    public final void Gd(String str, double d11, double d12) {
        if (this.isMapMoving) {
            return;
        }
        GoogleMap googleMap = this.googleMap;
        if (googleMap == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap = null;
        }
        if (googleMap.getCameraPosition().target.latitude == d11) {
            GoogleMap googleMap2 = this.googleMap;
            if (googleMap2 == null) {
                kotlin.jvm.internal.j.y("googleMap");
                googleMap2 = null;
            }
            if (googleMap2.getCameraPosition().target.longitude == d12) {
                this.address = str;
                if (str != null) {
                    MapMarkerView mapMarkerView = this.mapMarkerView;
                    if (mapMarkerView == null) {
                        kotlin.jvm.internal.j.y("mapMarkerView");
                        mapMarkerView = null;
                    }
                    mapMarkerView.E(str, d11, d12);
                    Fe(false);
                }
            }
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f57299x.clear();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        GoogleMap googleMap = this.googleMap;
        if (googleMap == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap = null;
        }
        googleMap.clear();
        io.reactivex.disposables.b bVar = this.getLocationNameDispose;
        if (bVar != null) {
            bVar.dispose();
        }
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_place_location_map, container, false);
        FragmentActivity activity = getActivity();
        if (activity instanceof ChooseLocationActivity) {
            com.tplink.iot.view.quicksetup.base.j.P(activity, viewInflate.findViewById(R.id.toolbar));
            return viewInflate;
        }
        Lc();
        return null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(GoogleMap map) {
        Task<Location> lastLocation;
        kotlin.jvm.internal.j.h(map, "map");
        this.googleMap = map;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        GoogleMap googleMap = null;
        ZoomOverlayView zoomOverlayView = null;
        GoogleMap googleMap2 = null;
        if (f.g(contextRequireContext)) {
            Context contextRequireContext2 = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext2, "requireContext()");
            if (f.h(contextRequireContext2)) {
                GoogleMap googleMap3 = this.googleMap;
                if (googleMap3 == null) {
                    kotlin.jvm.internal.j.y("googleMap");
                    googleMap3 = null;
                }
                googleMap3.setMyLocationEnabled(true);
                xe();
            }
        }
        GoogleMap googleMap4 = this.googleMap;
        if (googleMap4 == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap4 = null;
        }
        googleMap4.getUiSettings().setZoomGesturesEnabled(true);
        GoogleMap googleMap5 = this.googleMap;
        if (googleMap5 == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap5 = null;
        }
        googleMap5.getUiSettings().setZoomControlsEnabled(true);
        De();
        GoogleMap googleMap6 = this.googleMap;
        if (googleMap6 == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap6 = null;
        }
        UiSettings uiSettings = googleMap6.getUiSettings();
        GoogleMap googleMap7 = this.googleMap;
        if (googleMap7 == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap7 = null;
        }
        uiSettings.setMyLocationButtonEnabled(googleMap7.isMyLocationEnabled());
        if (!this.isMapReady) {
            de();
            this.isMapReady = true;
        }
        GoogleMap googleMap8 = this.googleMap;
        if (googleMap8 == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap8 = null;
        }
        googleMap8.setOnCameraMoveStartedListener(new GoogleMap.OnCameraMoveStartedListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.g
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraMoveStartedListener
            public final void onCameraMoveStarted(int i11) {
                LocationMapFragment.ne(this.f57334a, i11);
            }
        });
        GoogleMap googleMap9 = this.googleMap;
        if (googleMap9 == null) {
            kotlin.jvm.internal.j.y("googleMap");
            googleMap9 = null;
        }
        googleMap9.setOnCameraIdleListener(new GoogleMap.OnCameraIdleListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.h
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraIdleListener
            public final void onCameraIdle() {
                LocationMapFragment.pe(this.f57335a);
            }
        });
        ZoomOverlayView zoomOverlayView2 = this.mOverlay;
        if (zoomOverlayView2 == null) {
            kotlin.jvm.internal.j.y("mOverlay");
            zoomOverlayView2 = null;
        }
        zoomOverlayView2.setScaleListener(new c());
        if (this.place == null) {
            MapRadiusControlView mapRadiusControlView = this.mapRadiusControlView;
            if (mapRadiusControlView == null) {
                kotlin.jvm.internal.j.y("mapRadiusControlView");
                mapRadiusControlView = null;
            }
            mapRadiusControlView.setRadiusMeter(100);
            GoogleMap googleMap10 = this.googleMap;
            if (googleMap10 == null) {
                kotlin.jvm.internal.j.y("googleMap");
                googleMap10 = null;
            }
            if (!googleMap10.isMyLocationEnabled()) {
                GoogleMap googleMap11 = this.googleMap;
                if (googleMap11 == null) {
                    kotlin.jvm.internal.j.y("googleMap");
                } else {
                    googleMap = googleMap11;
                }
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(38.6363d, -96.8846d), 3.2f));
                return;
            }
            FusedLocationProviderClient fusedLocationProviderClient = this.fusedLocationClient;
            if (fusedLocationProviderClient == null || (lastLocation = fusedLocationProviderClient.getLastLocation()) == null) {
                return;
            }
            final yf0.l<Location, pf0.j> lVar = new yf0.l<Location, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.LocationMapFragment.onMapReady.5
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Location location) {
                    invoke2(location);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Location location) {
                    pf0.j jVar;
                    if (LocationMapFragment.this.isGetFirstLocation) {
                        return;
                    }
                    LocationMapFragment.this.isGetFirstLocation = true;
                    GoogleMap googleMap12 = null;
                    if (location != null) {
                        GoogleMap googleMap13 = LocationMapFragment.this.googleMap;
                        if (googleMap13 == null) {
                            kotlin.jvm.internal.j.y("googleMap");
                            googleMap13 = null;
                        }
                        googleMap13.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 15.5f));
                        jVar = pf0.j.f86523a;
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        GoogleMap googleMap14 = LocationMapFragment.this.googleMap;
                        if (googleMap14 == null) {
                            kotlin.jvm.internal.j.y("googleMap");
                        } else {
                            googleMap12 = googleMap14;
                        }
                        googleMap12.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(38.6363d, -96.8846d), 3.2f));
                    }
                }
            };
            Task<Location> taskAddOnSuccessListener = lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.j
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    LocationMapFragment.ve(lVar, obj);
                }
            });
            if (taskAddOnSuccessListener != null) {
                taskAddOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.k
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        LocationMapFragment.me(exc);
                    }
                });
                return;
            }
            return;
        }
        MapRadiusControlView mapRadiusControlView2 = this.mapRadiusControlView;
        if (mapRadiusControlView2 == null) {
            kotlin.jvm.internal.j.y("mapRadiusControlView");
            mapRadiusControlView2 = null;
        }
        Place place = this.place;
        kotlin.jvm.internal.j.e(place);
        mapRadiusControlView2.setRadiusMeter(place.getRadix());
        Place place2 = this.place;
        kotlin.jvm.internal.j.e(place2);
        double latitude = place2.getLatitude();
        double d11 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
        Place place3 = this.place;
        kotlin.jvm.internal.j.e(place3);
        final LatLng latLng = new LatLng(latitude / d11, ((double) place3.getLongitude()) / d11);
        Place place4 = this.place;
        kotlin.jvm.internal.j.e(place4);
        if (place4.getRadix() != 0) {
            ZoomOverlayView zoomOverlayView3 = this.mOverlay;
            if (zoomOverlayView3 == null) {
                kotlin.jvm.internal.j.y("mOverlay");
            } else {
                zoomOverlayView = zoomOverlayView3;
            }
            zoomOverlayView.post(new Runnable() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.i
                @Override // java.lang.Runnable
                public final void run() {
                    LocationMapFragment.re(this.f57336a, latLng);
                }
            });
            return;
        }
        GoogleMap googleMap12 = this.googleMap;
        if (googleMap12 == null) {
            kotlin.jvm.internal.j.y("googleMap");
        } else {
            googleMap2 = googleMap12;
        }
        googleMap2.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15.5f));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ld();
        je(view);
        Context context = getContext();
        this.fusedLocationClient = context != null ? LocationServices.getFusedLocationProviderClient(context) : null;
    }
}
