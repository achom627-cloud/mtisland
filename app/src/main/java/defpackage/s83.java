package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s83 extends SQLiteOpenHelper {
    public static final /* synthetic */ int a0 = 0;
    public final Context U;
    public final o83 V;
    public final ts8 W;
    public boolean X;
    public final xu5 Y;
    public boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s83(Context context, String str, final o83 o83Var, final ts8 ts8Var) {
        String string;
        super(context, str, null, ts8Var.b, new DatabaseErrorHandler() { // from class: p83
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = s83.a0;
                sQLiteDatabase.getClass();
                o83 o83Var2 = o83Var;
                n83 n83Var = (n83) o83Var2.U;
                if (n83Var == null || !n83Var.U.equals(sQLiteDatabase)) {
                    n83Var = new n83(sQLiteDatabase);
                    o83Var2.U = n83Var;
                }
                SQLiteDatabase sQLiteDatabase2 = n83Var.U;
                ts8Var.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + n83Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        ts8.e(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                ts8.e((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                ts8.e(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    n83Var.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        ts8Var.getClass();
        this.U = context;
        this.V = o83Var;
        this.W = ts8Var;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        this.Y = new xu5(string, context.getCacheDir(), false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        xu5 xu5Var = this.Y;
        try {
            xu5Var.a(xu5Var.a);
            super.close();
            this.V.U = null;
            this.Z = false;
        } finally {
            xu5Var.b();
        }
    }

    public final n83 g(boolean z) {
        xu5 xu5Var = this.Y;
        try {
            xu5Var.a((this.Z || getDatabaseName() == null) ? false : true);
            this.X = false;
            SQLiteDatabase sQLiteDatabaseM = m(z);
            if (!this.X) {
                return h(sQLiteDatabaseM);
            }
            close();
            return g(z);
        } finally {
            xu5Var.b();
        }
    }

    public final n83 h(SQLiteDatabase sQLiteDatabase) {
        o83 o83Var = this.V;
        o83Var.getClass();
        n83 n83Var = (n83) o83Var.U;
        if (n83Var != null && n83Var.U.equals(sQLiteDatabase)) {
            return n83Var;
        }
        n83 n83Var2 = new n83(sQLiteDatabase);
        o83Var.U = n83Var2;
        return n83Var2;
    }

    public final SQLiteDatabase m(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.Z;
        if (databaseName != null && !z2 && (parentFile = this.U.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase2 = getReadableDatabase();
            readableDatabase2.getClass();
            return readableDatabase2;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase = getWritableDatabase();
                    readableDatabase.getClass();
                } else {
                    readableDatabase = getReadableDatabase();
                    readableDatabase.getClass();
                }
                return readableDatabase;
            } catch (Throwable th) {
                th = th;
                if (th instanceof q83) {
                    q83 q83Var = (q83) th;
                    int iOrdinal = q83Var.U.ordinal();
                    th = q83Var.V;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th;
                    }
                    if (iOrdinal != 4) {
                        ev2.m();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.X;
        ts8 ts8Var = this.W;
        if (!z && ts8Var.b != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            h(sQLiteDatabase);
            ts8Var.getClass();
        } catch (Throwable th) {
            throw new q83(r83.U, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            ((kz2) this.W.c).c(new h47(h(sQLiteDatabase)));
        } catch (Throwable th) {
            throw new q83(r83.V, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.X = true;
        try {
            this.W.i(h(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new q83(r83.X, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.X) {
            try {
                ts8 ts8Var = this.W;
                n83 n83VarH = h(sQLiteDatabase);
                kz2 kz2Var = (kz2) ts8Var.c;
                kz2Var.e(new h47(n83VarH));
                kz2Var.i = n83VarH;
            } catch (Throwable th) {
                throw new q83(r83.Y, th);
            }
        }
        this.Z = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.X = true;
        try {
            this.W.i(h(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new q83(r83.W, th);
        }
    }
}
