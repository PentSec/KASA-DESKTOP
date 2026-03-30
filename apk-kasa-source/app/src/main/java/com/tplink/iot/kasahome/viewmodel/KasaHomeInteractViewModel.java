package com.tplink.iot.kasahome.viewmodel;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaHomeInteractViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u000f2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\bP\u0010QJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0003J\u0006\u0010\u001a\u001a\u00020\u0003J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0003J\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0003J\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0003J\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0003J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\bJ\u000e\u0010#\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0003J\u000e\u0010$\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u000bJ\u0006\u0010%\u001a\u00020\u0003J\u0006\u0010&\u001a\u00020\u0018J\u0006\u0010'\u001a\u00020\u0018J\u0006\u0010(\u001a\u00020\u0018J\u0006\u0010)\u001a\u00020\u0018J\u0006\u0010*\u001a\u00020\u0018J\u000e\u0010+\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0003J\u000e\u0010-\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0014J\u000e\u0010.\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0003R\"\u00102\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00030\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u00104\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00030\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\"\u00106\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00030\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101R\"\u00108\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00030\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00101R\"\u0010:\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00030\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00101R\"\u0010<\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\b0\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101R\"\u0010>\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00030\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00101R\"\u0010@\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u000b0\u000b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00101R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00030A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010CR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00030A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010CR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00101R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00101R\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00140\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u00101R\u0016\u0010O\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010N¨\u0006R"}, d2 = {"Lcom/tplink/iot/kasahome/viewmodel/KasaHomeInteractViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LiveData;", "", "v", "y", "u", "w", "", "p", "o", "", "C", "D", "t", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "s", "Landroidx/lifecycle/MutableLiveData;", "q", "", "B", "r", "isSave", "Lpf0/j;", ExifInterface.LATITUDE_SOUTH, "F", "boolean", "O", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "P", "R", AppEnvironment.ALPHA, "L", "string", "Q", "U", ExifInterface.LONGITUDE_EAST, "K", "H", "I", "J", "G", "M", "value", ExifInterface.GPS_DIRECTION_TRUE, "N", "kotlin.jvm.PlatformType", "a", "Landroidx/lifecycle/MutableLiveData;", "isInEditMode", "b", "isShareEnable", "c", "isFavoriteEnable", "d", "isRelocateEnable", "e", "isMoveEnable", "f", "bottomOperationViewAlpha", "g", "bottomFavoriteText", "i", "selectNumberText", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "k", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "shareClick", "favoriteClick", "relocateClick", "saveClick", "enterDevicePage", "isLinear", "canScroll", "scrollToTop", "x", "canScrollToTop", "Z", "isSaveEditData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHomeInteractViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isInEditMode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isShareEnable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isFavoriteEnable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isRelocateEnable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isMoveEnable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Float> bottomOperationViewAlpha;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> bottomFavoriteText;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> selectNumberText;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> shareClick;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> favoriteClick;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> relocateClick;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> saveClick;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> enterDevicePage;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isLinear;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> canScroll;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> scrollToTop;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> canScrollToTop;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isSaveEditData;

    public KasaHomeInteractViewModel() {
        Boolean bool = Boolean.FALSE;
        this.isInEditMode = new MutableLiveData<>(bool);
        this.isShareEnable = new MutableLiveData<>(bool);
        this.isFavoriteEnable = new MutableLiveData<>(bool);
        this.isRelocateEnable = new MutableLiveData<>(bool);
        this.isMoveEnable = new MutableLiveData<>(bool);
        this.bottomOperationViewAlpha = new MutableLiveData<>(Float.valueOf(1.0f));
        this.bottomFavoriteText = new MutableLiveData<>(bool);
        this.selectNumberText = new MutableLiveData<>("");
        this.shareClick = new SingleLiveEvent<>();
        this.favoriteClick = new SingleLiveEvent<>();
        this.relocateClick = new SingleLiveEvent<>();
        this.saveClick = new SingleLiveEvent<>();
        this.enterDevicePage = new SingleLiveEvent<>();
        this.isLinear = new MutableLiveData<>(Boolean.TRUE);
        this.canScroll = new MutableLiveData<>(bool);
        this.scrollToTop = new MutableLiveData<>(-1);
        this.canScrollToTop = new MutableLiveData<>(bool);
    }

    public final LiveData<Boolean> A() {
        return this.saveClick;
    }

    public final MutableLiveData<Integer> B() {
        return this.scrollToTop;
    }

    public final LiveData<String> C() {
        return this.selectNumberText;
    }

    public final LiveData<Boolean> D() {
        return this.shareClick;
    }

    public final boolean E() {
        Boolean value = this.isInEditMode.getValue();
        if (value == null) {
            return false;
        }
        return value.booleanValue();
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getIsSaveEditData() {
        return this.isSaveEditData;
    }

    public final void G() {
        this.enterDevicePage.postValue(Boolean.TRUE);
    }

    public final void H() {
        this.favoriteClick.postValue(Boolean.TRUE);
    }

    public final void I() {
        this.relocateClick.postValue(Boolean.TRUE);
    }

    public final void J() {
        this.saveClick.postValue(Boolean.TRUE);
    }

    public final void K() {
        this.shareClick.postValue(Boolean.TRUE);
    }

    public final void L(float f11) {
        this.bottomOperationViewAlpha.postValue(Float.valueOf(f11));
    }

    public final void M(boolean z11) {
        if (j.c(this.canScroll.getValue(), Boolean.valueOf(z11))) {
            return;
        }
        this.canScroll.postValue(Boolean.valueOf(z11));
    }

    public final void N(boolean z11) {
        if (j.c(this.canScrollToTop.getValue(), Boolean.valueOf(z11))) {
            return;
        }
        this.canScrollToTop.postValue(Boolean.valueOf(z11));
    }

    public final void O(boolean z11) {
        if (z11 == (!E())) {
            this.isInEditMode.postValue(Boolean.valueOf(z11));
        }
    }

    public final void P(boolean z11) {
        this.isFavoriteEnable.postValue(Boolean.valueOf(z11));
    }

    public final void Q(boolean z11) {
        this.bottomFavoriteText.postValue(Boolean.valueOf(z11));
    }

    public final void R(boolean z11) {
        this.isRelocateEnable.postValue(Boolean.valueOf(z11));
    }

    public final void S(boolean z11) {
        this.isSaveEditData = z11;
    }

    public final void T(int i11) {
        this.scrollToTop.postValue(Integer.valueOf(i11));
    }

    public final void U(String string) {
        j.h(string, "string");
        this.selectNumberText.postValue(string);
    }

    public final void V(boolean z11) {
        this.isShareEnable.postValue(Boolean.valueOf(z11));
    }

    public final LiveData<Boolean> o() {
        return this.bottomFavoriteText;
    }

    public final LiveData<Float> p() {
        return this.bottomOperationViewAlpha;
    }

    public final MutableLiveData<Boolean> q() {
        return this.canScroll;
    }

    public final MutableLiveData<Boolean> r() {
        return this.canScrollToTop;
    }

    public final LiveData<Boolean> s() {
        return this.enterDevicePage;
    }

    public final LiveData<Boolean> t() {
        return this.favoriteClick;
    }

    public final LiveData<Boolean> u() {
        return this.isFavoriteEnable;
    }

    public final LiveData<Boolean> v() {
        return this.isInEditMode;
    }

    public final LiveData<Boolean> w() {
        return this.isRelocateEnable;
    }

    public final LiveData<Boolean> y() {
        return this.isShareEnable;
    }

    public final LiveData<Boolean> z() {
        return this.relocateClick;
    }
}
