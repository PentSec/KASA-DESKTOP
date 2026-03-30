package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.exceptions.SceneNotFoundException;
import com.tplinkra.db.android.model.Scene;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class SceneDAO {
    private static final String TABLE_NAME = "scenes";
    private Dao<Scene, String> sceneDAO;
    private static final SDKLogger logger = SDKLogger.v(SceneDAO.class);
    private static final Object LOCK = new Object();
    private static volatile SceneDAO INSTANCE = null;
    private String SHADOWCOPY_SCENE_SUFFIX = "-shadowcopy";
    private String SHADOWCOPY_SCENE_FORMAT = "%s" + this.SHADOWCOPY_SCENE_SUFFIX;

    private SceneDAO(UserContext userContext, ConnectionSource connectionSource, boolean z11) {
        this.sceneDAO = null;
        Trace.beginSection("SceneDAO#<init>");
        try {
            try {
                this.sceneDAO = DaoManager.createDao(connectionSource, Scene.class);
                if (z11) {
                    TableUtils.createTable(connectionSource, Scene.class);
                }
            } catch (SQLException e11) {
                logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
            }
        } finally {
            Trace.endSection();
        }
    }

    private boolean deleteShadowCopy(String str) {
        String shadowCopySceneId = getShadowCopySceneId(str);
        if (getScene(shadowCopySceneId) == null) {
            return true;
        }
        logger.info("##### Deleting Shadow Copy: " + shadowCopySceneId);
        try {
            return this.sceneDAO.deleteById(shadowCopySceneId) == 1;
        } catch (SQLException e11) {
            logger.n(e11.getMessage(), e11);
            return false;
        }
    }

    private boolean exists(Scene scene) {
        try {
            return this.sceneDAO.queryForId(getSceneId(scene.getId())) != null;
        } catch (SQLException e11) {
            logger.n(e11.getMessage(), e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private List<Scene> filterShadowCopies(List<Scene> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Scene scene : list) {
                if (isShadowCopy(scene)) {
                    linkedHashMap2.put(getSceneId(scene.getId()), scene);
                } else {
                    linkedHashMap.put(scene.getId(), scene);
                }
            }
            if (linkedHashMap2.size() > 0) {
                for (String str : linkedHashMap2.keySet()) {
                    linkedHashMap.put(str, (Scene) linkedHashMap2.get(str));
                }
            }
            arrayList.addAll(linkedHashMap.values());
        }
        return arrayList;
    }

    public static SceneDAO getInstance() {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_DAO_NOT_INITIALIZED), "Scene DAO not initialized");
    }

    private String getSceneId(String str) {
        return str.endsWith(this.SHADOWCOPY_SCENE_SUFFIX) ? str.substring(0, str.indexOf(this.SHADOWCOPY_SCENE_SUFFIX)) : str;
    }

    private Scene getShadowCopy(String str, boolean z11, boolean z12) {
        String shadowCopySceneId = getShadowCopySceneId(str);
        Scene scene = getScene(shadowCopySceneId);
        if ((scene == null && z11) || (scene != null && z12)) {
            scene = getScene(str);
            if (!(scene != null)) {
                throw new SceneNotFoundException("Scene not found");
            }
            scene.setId(shadowCopySceneId);
            if (create(scene, false)) {
                return scene;
            }
        }
        return scene;
    }

    private String getShadowCopySceneId(String str) {
        return str.endsWith(this.SHADOWCOPY_SCENE_SUFFIX) ? str : String.format(this.SHADOWCOPY_SCENE_FORMAT, str);
    }

    public static SceneDAO init(UserContext userContext, ConnectionSource connectionSource, boolean z11) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new SceneDAO(userContext, connectionSource, z11);
            }
        }
        return INSTANCE;
    }

    private boolean isShadowCopy(Scene scene) {
        return scene.getId().endsWith(this.SHADOWCOPY_SCENE_SUFFIX);
    }

    private void stampInstance(Scene scene) {
        if (scene.getCreatedOn() == null) {
            scene.setCreatedOn(Long.valueOf(System.currentTimeMillis()));
        }
        scene.setUpdatedOn(Long.valueOf(System.currentTimeMillis()));
    }

    public boolean applyChanges(String str) {
        Scene shadowCopy = getShadowCopy(str, false, false);
        if (!(shadowCopy != null)) {
            throw new SceneNotFoundException("Scene not found");
        }
        shadowCopy.setId(getSceneId(str));
        if (update(shadowCopy, false, true)) {
            return deleteShadowCopy(str);
        }
        return false;
    }

    public boolean beginChanges(String str) {
        return getShadowCopy(str, true, true) != null;
    }

    public void cleanUp(List<String> list) {
        List<Scene> listQueryForAll;
        Integer numValueOf = Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR);
        if (list == null || list.size() == 0) {
            try {
                listQueryForAll = this.sceneDAO.queryForAll();
            } catch (SQLException e11) {
                logger.n(e11.getMessage(), e11);
                throw new DBRuntimeException(numValueOf, e11);
            }
        } else {
            listQueryForAll = new ArrayList<>();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                try {
                    Scene sceneQueryForId = this.sceneDAO.queryForId(getShadowCopySceneId(it.next()));
                    if (sceneQueryForId != null) {
                        listQueryForAll.add(sceneQueryForId);
                    }
                } catch (SQLException e12) {
                    logger.n(e12.getMessage(), e12);
                    throw new DBRuntimeException(numValueOf, e12);
                }
            }
        }
        if (listQueryForAll == null || listQueryForAll.size() <= 0) {
            return;
        }
        for (Scene scene : listQueryForAll) {
            if (isShadowCopy(scene)) {
                deleteShadowCopy(scene.getId());
            }
        }
    }

    public boolean create(Scene scene) {
        return create(scene, true);
    }

    public Scene getScene(String str) {
        try {
            Scene sceneQueryForId = this.sceneDAO.queryForId(getShadowCopySceneId(str));
            return sceneQueryForId == null ? this.sceneDAO.queryForId(str) : sceneQueryForId;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Scene> getScenes() {
        try {
            return filterShadowCopies(this.sceneDAO.queryForAll());
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Scene> getScenesByEmail(String str) {
        try {
            return filterShadowCopies(this.sceneDAO.query(this.sceneDAO.queryBuilder().orderBy("usageCount", false).where().eq(Scene.OWNER_EMAIL, str).prepare()));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Scene> getScenesByOwnerId(String str, String str2) {
        try {
            return filterShadowCopies(this.sceneDAO.query(this.sceneDAO.queryBuilder().orderBy("usageCount", false).where().eq("ownerId", str).and().eq("status", str2).prepare()));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean remove(String str) {
        return remove(str, true);
    }

    public void removeAll() {
        try {
            List<Scene> listQueryForAll = this.sceneDAO.queryForAll();
            if (listQueryForAll == null || listQueryForAll.isEmpty()) {
                return;
            }
            try {
                this.sceneDAO.delete(listQueryForAll);
            } catch (SQLException e11) {
                logger.n(e11.getMessage(), e11);
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
            }
        } catch (SQLException e12) {
            logger.n(e12.getMessage(), e12);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e12);
        }
    }

    public boolean update(Scene scene) {
        return update(scene, true, true);
    }

    private boolean create(Scene scene, boolean z11) {
        if (Utils.h0(scene.getId())) {
            scene.setId(Utils.G());
        }
        logger.info("##### Creating: " + scene.getId());
        try {
            stampInstance(scene);
            return this.sceneDAO.create(scene) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private boolean remove(String str, boolean z11) {
        try {
            String sceneId = getSceneId(str);
            logger.info("##### Deleting: " + sceneId);
            deleteShadowCopy(sceneId);
            if (this.sceneDAO.queryForId(sceneId) == null) {
                return true;
            }
            return this.sceneDAO.deleteById(sceneId) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private boolean update(Scene scene, boolean z11, boolean z12) {
        if (!exists(scene)) {
            throw new SceneNotFoundException("Scene not found");
        }
        if (z11) {
            try {
                Scene shadowCopy = getShadowCopy(scene.getId(), false, false);
                if (shadowCopy != null) {
                    scene.setId(shadowCopy.getId());
                }
            } catch (SQLException e11) {
                logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
            }
        }
        logger.info("##### Updating: " + scene.getId());
        stampInstance(scene);
        return this.sceneDAO.update(scene) == 1;
    }

    public List<Scene> getScenesByEmail(String str, String str2) {
        try {
            return filterShadowCopies(this.sceneDAO.query(this.sceneDAO.queryBuilder().orderBy("usageCount", false).where().eq(Scene.OWNER_EMAIL, str).and().eq("status", str2).prepare()));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Scene> getScenesByOwnerId(String str) {
        try {
            return filterShadowCopies(this.sceneDAO.query(this.sceneDAO.queryBuilder().orderBy("usageCount", false).where().eq("ownerId", str).prepare()));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }
}
