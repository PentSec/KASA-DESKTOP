package com.tplink.iot.dailysummary.viewmodel;

import android.app.Activity;
import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;

/* JADX INFO: compiled from: SummaryViewModelFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/dailysummary/viewmodel/SummaryViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$NewInstanceFactory;", "Landroidx/lifecycle/ViewModel;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "mActivity", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "b", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "mCameraDevice", "<init>", "(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryViewModelFactory extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Activity mActivity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ALCameraDevice mCameraDevice;

    public SummaryViewModelFactory(Activity mActivity, ALCameraDevice mCameraDevice) {
        kotlin.jvm.internal.j.h(mActivity, "mActivity");
        kotlin.jvm.internal.j.h(mCameraDevice, "mCameraDevice");
        this.mActivity = mActivity;
        this.mCameraDevice = mCameraDevice;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        kotlin.jvm.internal.j.h(modelClass, "modelClass");
        Application application = this.mActivity.getApplication();
        if (application == null) {
            throw new IllegalStateException("Your activity is not yet attached to Application. You can't request ViewModel before onCreate call.");
        }
        T tNewInstance = modelClass.getConstructor(Application.class, ALCameraDevice.class).newInstance(application, this.mCameraDevice);
        kotlin.jvm.internal.j.g(tNewInstance, "modelClass.getConstructo…stance(it, mCameraDevice)");
        return tNewInstance;
    }
}
