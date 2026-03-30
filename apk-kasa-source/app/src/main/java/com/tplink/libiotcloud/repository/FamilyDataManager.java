package com.tplink.libiotcloud.repository;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public enum FamilyDataManager {
    INSTANCE;

    private static final String TAG = "FamilyDataManager";
    private FamilyBean mCurFamilyBean;
    private RoomBean mCurRoomBean;
    private List<FamilyBean> mFamilyList = new ArrayList();
    private Map<FamilyBean, List<DeviceBean>> mFamilyDeviceMap = new ConcurrentHashMap();

    FamilyDataManager() {
    }

    private void removeDevicesBelong(List<DeviceBean> list) {
        boolean z11;
        FamilyBean familyBean = this.mCurFamilyBean;
        if (familyBean == null) {
            return;
        }
        List<RoomBean> roomList = familyBean.getRoomList();
        for (DeviceBean deviceBean : list) {
            for (RoomBean roomBean : roomList) {
                if (deviceBean.getRoomId().equals(roomBean.getRoomId())) {
                    roomBean.getDeviceList().remove(deviceBean);
                }
            }
            for (FamilyBean familyBean2 : this.mFamilyDeviceMap.keySet()) {
                if (!deviceBean.getFamilyId().equals(this.mCurFamilyBean.getFamilyId())) {
                    this.mFamilyDeviceMap.get(familyBean2).remove(deviceBean);
                }
                Iterator<RoomBean> it = familyBean2.getRoomList().iterator();
                while (it.hasNext()) {
                    Iterator<DeviceBean> it2 = it.next().getDeviceList().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (it2.next().getDeviceId().equals(deviceBean.getDeviceId())) {
                                z11 = true;
                                familyBean2.setDeviceCount(familyBean2.getDeviceCount() - 1);
                                it2.remove();
                                break;
                            }
                        } else {
                            z11 = false;
                            break;
                        }
                    }
                    if (z11) {
                        break;
                    }
                }
            }
        }
        this.mCurFamilyBean.setRoomList(roomList);
    }

    public void addFamilyBean(FamilyBean familyBean) {
        if (familyBean != null) {
            this.mFamilyList.add(familyBean);
            this.mFamilyDeviceMap.put(familyBean, new ArrayList());
        }
    }

    public void addRoom(RoomBean roomBean) {
        if (roomBean == null) {
            return;
        }
        List<RoomBean> curRoomList = getCurRoomList();
        if (curRoomList == null) {
            curRoomList = new ArrayList<>();
        }
        curRoomList.add(roomBean);
        this.mCurFamilyBean.setRoomList(curRoomList);
    }

    public void clearData() {
        this.mFamilyList.clear();
        this.mCurFamilyBean = null;
        this.mCurRoomBean = null;
        this.mFamilyDeviceMap.clear();
    }

    public void deleteCurRoomBeanDevice(List<DeviceBean> list) {
        List<DeviceBean> deviceList = this.mCurRoomBean.getDeviceList();
        if (list == null || deviceList == null) {
            return;
        }
        for (DeviceBean deviceBean : list) {
            Iterator<DeviceBean> it = deviceList.iterator();
            while (true) {
                if (it.hasNext()) {
                    DeviceBean next = it.next();
                    if (deviceBean.getDeviceId().equals(next.getDeviceId())) {
                        deviceList.remove(next);
                        next.setRoomId("");
                        this.mCurRoomBean.setDeviceList(deviceList);
                        break;
                    }
                }
            }
        }
        updateCurRoomBean(this.mCurRoomBean);
    }

    public void deleteRoom(RoomBean roomBean) {
        List<RoomBean> curRoomList;
        if (roomBean == null || (curRoomList = getCurRoomList()) == null || !curRoomList.contains(roomBean)) {
            return;
        }
        curRoomList.remove(roomBean);
        this.mCurFamilyBean.setRoomList(curRoomList);
    }

    public void deleteRoomById(String str) {
        List<RoomBean> curRoomList = getCurRoomList();
        if (str == null || curRoomList == null) {
            return;
        }
        for (RoomBean roomBean : curRoomList) {
            if (roomBean.getRoomId() == str) {
                curRoomList.remove(roomBean);
                this.mCurFamilyBean.setRoomList(curRoomList);
                return;
            }
        }
    }

    public FamilyBean getCurFamily() {
        return this.mCurFamilyBean;
    }

    public List<RoomBean> getCurRoomList() {
        FamilyBean familyBean = this.mCurFamilyBean;
        return familyBean != null ? familyBean.getRoomList() : new ArrayList();
    }

    public RoomBean getCurRoombean() {
        return this.mCurRoomBean;
    }

    public FamilyBean getFamilyBeanById(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i11 = 0; i11 < this.mFamilyList.size(); i11++) {
            if (str.equals(this.mFamilyList.get(i11).getFamilyId())) {
                return this.mFamilyList.get(i11);
            }
        }
        return null;
    }

    public Map<FamilyBean, List<DeviceBean>> getFamilyDeviceMap() {
        return this.mFamilyDeviceMap;
    }

    public List<FamilyBean> getFamilyList() {
        return this.mFamilyList;
    }

    public Map<String, List<DeviceBean>> getFamilyNameDeviceMap(String str, String str2) {
        HashMap map = new HashMap();
        Map<FamilyBean, List<DeviceBean>> map2 = this.mFamilyDeviceMap;
        if (map2 == null || str == null) {
            return null;
        }
        for (FamilyBean familyBean : map2.keySet()) {
            List<DeviceBean> list = this.mFamilyDeviceMap.get(familyBean);
            if (list != null && list.size() != 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                for (DeviceBean deviceBean : list) {
                    if (str.equals(deviceBean.getRoomId())) {
                        arrayList.remove(deviceBean);
                    }
                }
                if (arrayList.size() > 0) {
                    map.put((familyBean.getDefault() && TextUtils.isEmpty(familyBean.getFamilyName())) ? str2 : familyBean.getFamilyName(), arrayList);
                }
            }
        }
        return map;
    }

    public RoomBean getRoomBeanById(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (int i11 = 0; i11 < this.mFamilyList.size(); i11++) {
                if (str.equals(this.mFamilyList.get(i11).getFamilyId())) {
                    for (RoomBean roomBean : this.mFamilyList.get(i11).getRoomList()) {
                        if (str2.equals(roomBean.getRoomId())) {
                            return roomBean;
                        }
                    }
                }
            }
        }
        return null;
    }

    public boolean isExistFamily(String str) {
        Iterator<FamilyBean> it = this.mFamilyList.iterator();
        while (it.hasNext()) {
            if (it.next().getFamilyId().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isHomeNameAlreadyExist(String str) {
        List<FamilyBean> list;
        if (str != null && (list = this.mFamilyList) != null) {
            Iterator<FamilyBean> it = list.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getFamilyName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isRoomNameAlreadyExist(String str) {
        FamilyBean familyBean;
        if (str != null && (familyBean = this.mCurFamilyBean) != null && familyBean.getRoomList() != null) {
            Iterator<RoomBean> it = this.mCurFamilyBean.getRoomList().iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getRoomName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void moveDevicesToTargetRoom(List<DeviceBean> list) {
        if (list == null) {
            return;
        }
        removeDevicesBelong(list);
        List<DeviceBean> deviceList = this.mCurRoomBean.getDeviceList();
        int i11 = 0;
        for (DeviceBean deviceBean : list) {
            if (!deviceBean.getFamilyId().equals(this.mCurFamilyBean.getFamilyId())) {
                i11++;
                deviceBean.setFamilyId(this.mCurFamilyBean.getFamilyId());
                this.mFamilyDeviceMap.get(this.mCurFamilyBean).add(deviceBean);
            }
            deviceBean.setRoomId(this.mCurRoomBean.getRoomId());
        }
        deviceList.addAll(list);
        this.mCurRoomBean.setDeviceList(deviceList);
        FamilyBean familyBean = this.mCurFamilyBean;
        familyBean.setDeviceCount(familyBean.getDeviceCount() + i11);
        updateCurRoomBean(this.mCurRoomBean);
    }

    public void reorderCurFamilyRooms(List<String> list) {
        List<RoomBean> curRoomList;
        if (list == null || list.size() == 1 || (curRoomList = getCurRoomList()) == null || curRoomList.size() != list.size()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                if (!list.get(i11).equals(curRoomList.get(i11).getRoomId())) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= curRoomList.size()) {
                            break;
                        }
                        if (curRoomList.get(i12).getRoomId().equals(list.get(i11))) {
                            Collections.swap(curRoomList, i12, i11);
                            break;
                        }
                        i12++;
                    }
                }
            } catch (Exception e11) {
                qb0.a.f(TAG, Log.getStackTraceString(e11));
                return;
            }
        }
    }

    public void setFamilyDeviceMap(Map<FamilyBean, List<DeviceBean>> map) {
        if (map == null) {
            return;
        }
        this.mFamilyDeviceMap = map;
    }

    public void setFamilyList(List<FamilyBean> list) {
        if (list != null) {
            this.mFamilyList.clear();
            this.mFamilyList.addAll(list);
        }
    }

    public void updateCurFamilybean(FamilyBean familyBean) {
        if (familyBean == null) {
            return;
        }
        for (int i11 = 0; i11 < this.mFamilyList.size(); i11++) {
            if (this.mFamilyList.get(i11).getFamilyId().equals(familyBean.getFamilyId())) {
                this.mFamilyList.set(i11, familyBean);
                this.mCurFamilyBean = familyBean;
                return;
            }
        }
    }

    public void updateCurRoomBean(RoomBean roomBean) {
        List<RoomBean> curRoomList = getCurRoomList();
        if (roomBean == null || curRoomList == null) {
            return;
        }
        for (int i11 = 0; i11 < curRoomList.size(); i11++) {
            if (curRoomList.get(i11).getRoomId().equals(roomBean.getRoomId())) {
                curRoomList.set(i11, roomBean);
                this.mCurRoomBean = roomBean;
                this.mCurFamilyBean.setRoomList(curRoomList);
                return;
            }
        }
    }
}
