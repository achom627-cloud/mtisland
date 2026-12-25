package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eo7 implements f77 {
    public final /* synthetic */ int U;
    public final /* synthetic */ r96 V;

    public /* synthetic */ eo7(r96 r96Var, int i) {
        this.U = i;
        this.V = r96Var;
    }

    @Override // defpackage.f77
    public final Object c() {
        int i = this.U;
        r96 r96Var = this.V;
        switch (i) {
            case 0:
                r96Var.getClass();
                int i2 = gc1.e;
                gh5 gh5Var = new gh5(4, false);
                gh5Var.V = null;
                gh5Var.W = new ArrayList();
                gh5Var.X = null;
                gh5Var.Y = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseG = r96Var.g();
                sQLiteDatabaseG.beginTransaction();
                try {
                    gc1 gc1Var = (gc1) r96.E(sQLiteDatabaseG.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ca2(5, r96Var, map, gh5Var));
                    sQLiteDatabaseG.setTransactionSuccessful();
                    return gc1Var;
                } finally {
                    sQLiteDatabaseG.endTransaction();
                }
            default:
                long jB = r96Var.V.b() - r96Var.X.d;
                SQLiteDatabase sQLiteDatabaseG2 = r96Var.g();
                sQLiteDatabaseG2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jB)};
                    Cursor cursorRawQuery = sQLiteDatabaseG2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            r96Var.v(cursorRawQuery.getInt(0), wf4.W, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseG2.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseG2.setTransactionSuccessful();
                    sQLiteDatabaseG2.endTransaction();
                    return Integer.valueOf(iDelete);
                } catch (Throwable th2) {
                    sQLiteDatabaseG2.endTransaction();
                    throw th2;
                }
        }
    }
}
