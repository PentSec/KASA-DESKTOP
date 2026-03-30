package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.google.gson.e;
import com.google.gson.j;
import com.j256.ormlite.dao.GenericRawResults;
import com.j256.ormlite.dao.RawRowMapper;
import com.j256.ormlite.stmt.UpdateBuilder;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.LocalDBScene;
import com.tplinkra.db.ormlite.adapter.AbstractDataAccessObject;
import com.tplinkra.db.ormlite.adapter.OrmliteUtils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.exceptions.DBGeneralException;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class SceneV2DAO extends AbstractDataAccessObject<LocalDBScene> {
    private static final SDKLogger logger = SDKLogger.v(SceneV2DAO.class);
    private static final Object LOCK = new Object();
    private static volatile SceneV2DAO INSTANCE = null;

    private static class LocalDBSceneRawRowMapper implements RawRowMapper<LocalDBScene> {
        private static final int ID = 0;
        private static final int UPDATEDON = 1;
        private final Map<Long, LocalDBScene> localDBSceneMap;

        private LocalDBSceneRawRowMapper(Map<Long, LocalDBScene> map) {
            this.localDBSceneMap = map;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.j256.ormlite.dao.RawRowMapper
        public LocalDBScene mapRow(String[] strArr, String[] strArr2) throws SQLException {
            LocalDBScene localDBScene = new LocalDBScene();
            Long lValueOf = Long.valueOf(Long.parseLong(strArr2[0]));
            localDBScene.setId(lValueOf);
            String str = strArr2[1];
            if (!TextUtils.a(str)) {
                try {
                    localDBScene.setUpdatedOn(new Date(Long.valueOf(str).longValue()));
                } catch (NumberFormatException e11) {
                    SceneV2DAO.logger.m(e11.getMessage());
                }
            }
            this.localDBSceneMap.put(lValueOf, localDBScene);
            return localDBScene;
        }
    }

    private SceneV2DAO(ConnectionSource connectionSource) {
        super(connectionSource, LocalDBScene.class);
    }

    public static SceneV2DAO getInstance() {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_DAO_NOT_INITIALIZED), "SceneV2DAO not initialized");
    }

    public static SceneV2DAO init(ConnectionSource connectionSource) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                Trace.beginSection("SceneV2DAO.init");
                INSTANCE = new SceneV2DAO(connectionSource);
                try {
                    try {
                        TableUtils.createTableIfNotExists(connectionSource, LocalDBScene.class);
                    } catch (SQLException e11) {
                        throw new DBGeneralException(e11);
                    }
                } finally {
                    Trace.endSection();
                }
            }
        }
        return INSTANCE;
    }

    public void deleteAll() throws SQLException {
        getWriteableDao().deleteIds(queryAllSceneIds().keySet());
    }

    public void deviceRemoved(Long l11, String str) throws SQLException {
        List<LocalDBScene> listQuery;
        if (l11 == null || l11.longValue() == 0 || Utils.h0(str) || (listQuery = getWriteableDao().queryBuilder().where().eq("accountId", l11).query()) == null || listQuery.size() == 0) {
            return;
        }
        for (LocalDBScene localDBScene : listQuery) {
            String controls = localDBScene.getControls();
            if (!Utils.h0(controls)) {
                try {
                    e eVarR0 = Utils.r0(controls);
                    if (eVarR0 != null) {
                        e eVar = new e();
                        for (int i11 = 0; i11 < eVarR0.size(); i11++) {
                            j jVarF = eVarR0.s(i11).f();
                            if (jVarF.v("iotContext")) {
                                j jVarF2 = jVarF.s("iotContext").f();
                                if (jVarF2.v("deviceContext")) {
                                    j jVarF3 = jVarF2.s("deviceContext").f();
                                    if (jVarF3.v("deviceId") && !str.equals(jVarF3.s("deviceId").j())) {
                                        eVar.o(jVarF);
                                    }
                                }
                            }
                        }
                        if (eVar.size() != eVarR0.size()) {
                            localDBScene.setControls(eVar.toString());
                            update(localDBScene);
                        }
                    }
                } catch (Exception e11) {
                    logger.m(e11.getMessage());
                }
            }
        }
    }

    public Map<Long, LocalDBScene> queryAllSceneIds() {
        HashMap map = new HashMap();
        try {
            GenericRawResults<UO> genericRawResultsQueryRaw = getReadableDao().queryRaw(getReadableDao().queryBuilder().selectColumns("id", "updatedOn").prepare().getStatement(), new LocalDBSceneRawRowMapper(map), new String[0]);
            if (genericRawResultsQueryRaw != 0 && genericRawResultsQueryRaw.getResults() != null) {
                logger.k("Successfully queried for scene ids");
            }
        } catch (SQLException e11) {
            logger.m(e11.getMessage());
        }
        return map;
    }

    public void scenePlayed(Long l11) throws SQLException {
        UpdateBuilder<LocalDBScene, Long> updateBuilder = getWriteableDao().updateBuilder();
        updateBuilder.where().idEq(l11);
        updateBuilder.updateColumnExpression("usageCount", "usageCount + 1");
        updateBuilder.updateColumnValue(LocalDBScene.LASTPLAYED, new Date());
        updateBuilder.update();
    }

    @Override // com.tplinkra.db.ormlite.adapter.AbstractDataAccessObject
    public void update(LocalDBScene localDBScene) throws SQLException {
        UpdateBuilder<LocalDBScene, Long> updateBuilder = getWriteableDao().updateBuilder();
        updateBuilder.where().idEq(localDBScene.getId());
        if (localDBScene.getAccountId() != null) {
            updateBuilder.updateColumnValue("accountId", localDBScene.getAccountId());
        }
        if (localDBScene.getAlias() != null) {
            updateBuilder.updateColumnValue("alias", OrmliteUtils.escapeQuote(localDBScene.getAlias()));
        }
        if (localDBScene.getImageUrl() != null) {
            updateBuilder.updateColumnValue(LocalDBScene.IMAGEURL, localDBScene.getImageUrl());
        }
        if (localDBScene.getUsageCount() != null) {
            updateBuilder.updateColumnValue("usageCount", localDBScene.getUsageCount());
        }
        if (localDBScene.getLastPlayed() != null) {
            updateBuilder.updateColumnValue(LocalDBScene.LASTPLAYED, localDBScene.getLastPlayed());
        }
        if (localDBScene.getControls() != null) {
            updateBuilder.updateColumnValue(LocalDBScene.CONTROLS, localDBScene.getControls());
        }
        updateBuilder.updateColumnValue("updatedOn", new Date());
        updateBuilder.update();
    }
}
