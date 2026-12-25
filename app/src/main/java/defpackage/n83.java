package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n83 implements Closeable {
    public static final String[] V = new String[0];
    public static final m74 W;
    public static final m74 X;
    public final SQLiteDatabase U;

    static {
        tj2 tj2Var = new tj2(8);
        ya4 ya4Var = ya4.U;
        W = u8a.d(ya4Var, tj2Var);
        X = u8a.d(ya4Var, new tj2(9));
    }

    public n83(SQLiteDatabase sQLiteDatabase) {
        this.U = sQLiteDatabase;
    }

    public final boolean M() {
        return this.U.inTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.U.close();
    }

    public final void g() {
        this.U.beginTransaction();
    }

    public final void h() {
        this.U.endTransaction();
    }

    public final boolean isOpen() {
        return this.U.isOpen();
    }

    public final void m(String str) {
        this.U.execSQL(str);
    }

    public final int r() {
        return this.U.getVersion();
    }

    public final Cursor v(k47 k47Var) {
        final xf xfVar = new xf(3, k47Var);
        Cursor cursorRawQueryWithFactory = this.U.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: m83
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) xfVar.s(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, k47Var.i(), V, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    public final Cursor y(String str) {
        return v(new e26(5, str, (Object) null));
    }

    public final void z() {
        this.U.setTransactionSuccessful();
    }
}
