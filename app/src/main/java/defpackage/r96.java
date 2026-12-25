package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r96 implements Closeable {
    public static final as2 Z = new as2("proto");
    public final zb6 U;
    public final sc1 V;
    public final sc1 W;
    public final pw X;
    public final ix5 Y;

    public r96(sc1 sc1Var, sc1 sc1Var2, pw pwVar, zb6 zb6Var, ix5 ix5Var) {
        this.U = zb6Var;
        this.V = sc1Var;
        this.W = sc1Var2;
        this.X = pwVar;
        this.Y = ix5Var;
    }

    public static Object E(Cursor cursor, p96 p96Var) {
        try {
            return p96Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static Long h(SQLiteDatabase sQLiteDatabase, nx nxVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(nxVar.a, String.valueOf(nu5.a(nxVar.c))));
        byte[] bArr = nxVar.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String z(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((bx) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.U.close();
    }

    public final SQLiteDatabase g() {
        zb6 zb6Var = this.U;
        Objects.requireNonNull(zb6Var);
        sc1 sc1Var = this.W;
        long jB = sc1Var.b();
        while (true) {
            try {
                return zb6Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (sc1Var.b() >= ((long) this.X.c) + jB) {
                    throw new e77("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object m(p96 p96Var) {
        SQLiteDatabase sQLiteDatabaseG = g();
        sQLiteDatabaseG.beginTransaction();
        try {
            Object objApply = p96Var.apply(sQLiteDatabaseG);
            sQLiteDatabaseG.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseG.endTransaction();
        }
    }

    public final ArrayList r(SQLiteDatabase sQLiteDatabase, nx nxVar, int i) {
        ArrayList arrayList = new ArrayList();
        Long lH = h(sQLiteDatabase, nxVar);
        if (lH == null) {
            return arrayList;
        }
        E(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lH.toString()}, null, null, null, String.valueOf(i)), new ca2(this, arrayList, nxVar, 4));
        return arrayList;
    }

    public final void v(long j, wf4 wf4Var, String str) {
        m(new o96(j, str, wf4Var));
    }

    public final Object y(f77 f77Var) {
        SQLiteDatabase sQLiteDatabaseG = g();
        sc1 sc1Var = this.W;
        long jB = sc1Var.b();
        while (true) {
            try {
                sQLiteDatabaseG.beginTransaction();
                try {
                    Object objC = f77Var.c();
                    sQLiteDatabaseG.setTransactionSuccessful();
                    return objC;
                } finally {
                    sQLiteDatabaseG.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (sc1Var.b() >= ((long) this.X.c) + jB) {
                    throw new e77("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
