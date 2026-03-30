package com.tplink.libtapocameranetwork.model;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "(Lcom/tplink/libtapocameranetwork/model/MultipleResponse;)Ljava/lang/Object;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface UnwrapFromMultipleResponse<T> {
    T fromMultipleResponse(MultipleResponse response);
}
