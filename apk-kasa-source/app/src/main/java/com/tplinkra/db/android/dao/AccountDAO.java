package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.schema.Nullable;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.DBEncryptionUtils;
import com.tplinkra.db.android.model.Account;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class AccountDAO {
    private Dao<Account, String> accountDAO;
    private Crypto crypto;
    private static final SDKLogger logger = SDKLogger.w(AccountDAO.class.getName());
    private static final Object LOCK = new Object();
    private static volatile AccountDAO INSTANCE = null;

    private AccountDAO(ConnectionSource connectionSource, boolean z11, Crypto crypto) {
        this.accountDAO = null;
        Trace.beginSection("AccountDAO#<init>");
        try {
            try {
                this.accountDAO = DaoManager.createDao(connectionSource, Account.class);
                if (z11) {
                    TableUtils.createTable(connectionSource, Account.class);
                }
                this.crypto = crypto;
            } catch (SQLException e11) {
                logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
            }
        } finally {
            Trace.endSection();
        }
    }

    @Nullable
    private Account decryptAccount(Account account) {
        if (account == null) {
            return null;
        }
        if (!TextUtils.a(account.getEmail())) {
            account.setEmail(DBEncryptionUtils.decryptString(account.getEmail(), this.crypto));
        }
        if (!TextUtils.a(account.getToken())) {
            account.setToken(DBEncryptionUtils.decryptString(account.getToken(), this.crypto));
        }
        if (!TextUtils.a(account.getPassword())) {
            account.setPassword(DBEncryptionUtils.decryptString(account.getPassword(), this.crypto));
        }
        return account;
    }

    private List<Account> decryptAccounts(List<Account> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Account account : list) {
                decryptAccount(account);
                arrayList.add(account);
            }
        }
        return arrayList;
    }

    @Nullable
    private Account encryptAccount(Account account) {
        if (account == null) {
            return null;
        }
        if (!TextUtils.a(account.getEmail())) {
            account.setEmail(DBEncryptionUtils.encryptString(account.getEmail(), this.crypto));
        }
        if (!TextUtils.a(account.getToken())) {
            account.setToken(DBEncryptionUtils.encryptString(account.getToken(), this.crypto));
        }
        if (!TextUtils.a(account.getPassword())) {
            account.setPassword(DBEncryptionUtils.encryptString(account.getPassword(), this.crypto));
        }
        return account;
    }

    private boolean exists(Account account) throws SQLException {
        Account accountQueryForId;
        if (Utils.h0(account.getId())) {
            String email = account.getEmail();
            if (TextUtils.a(email)) {
                accountQueryForId = null;
            } else {
                account.setId(Utils.Q(email));
                accountQueryForId = this.accountDAO.queryForId(account.getId());
            }
        } else {
            accountQueryForId = this.accountDAO.queryForId(account.getId());
        }
        return accountQueryForId != null;
    }

    public static AccountDAO getInstance() {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_DAO_NOT_INITIALIZED), "Account DAO not initialized");
    }

    public static AccountDAO init(ConnectionSource connectionSource, boolean z11, Crypto crypto) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new AccountDAO(connectionSource, z11, crypto);
            }
        }
        return INSTANCE;
    }

    private void stampInstance(Account account) {
        if (account.getCreatedOn() == null) {
            account.setCreatedOn(Long.valueOf(System.currentTimeMillis()));
        }
        account.setUpdatedOn(Long.valueOf(System.currentTimeMillis()));
    }

    public boolean create(Account account) {
        try {
            if (Utils.h0(account.getEmail())) {
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.APP_PARAMETER_NOT_FOUND), "Email Address is required");
            }
            account.setEmail(Utils.v0(account.getEmail()));
            if (Utils.h0(account.getId())) {
                account.setId(Utils.Q(account.getEmail()));
            }
            stampInstance(account);
            return this.accountDAO.create(encryptAccount(account)) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Account getAccountByEmail(String str) {
        try {
            List<Account> listQuery = this.accountDAO.query(this.accountDAO.queryBuilder().where().eq("id", Utils.Q(Utils.v0(str))).prepare());
            if (listQuery == null || listQuery.size() <= 0) {
                return null;
            }
            return decryptAccount(listQuery.get(0));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Account getAccountById(String str) {
        try {
            return decryptAccount(this.accountDAO.queryForId(str));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Account> getAllAccounts() {
        return decryptAccounts(getAllEncryptedAccounts());
    }

    public List<Account> getAllEncryptedAccounts() {
        try {
            return this.accountDAO.query(this.accountDAO.queryBuilder().prepare());
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean remove(Account account) {
        try {
            if (exists(account)) {
                return this.accountDAO.delete(account) == 1;
            }
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Account not found.");
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean update(Account account) {
        try {
            if (!exists(account)) {
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Account not found.");
            }
            stampInstance(account);
            if (!Utils.h0(account.getEmail())) {
                String strV0 = Utils.v0(account.getEmail());
                account.setEmail(strV0);
                account.setId(Utils.Q(strV0));
            }
            return this.accountDAO.update(encryptAccount(account)) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }
}
