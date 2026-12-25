package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o96 implements p96, f77 {
    public final /* synthetic */ long U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ o96(long j, Object obj, Object obj2) {
        this.V = obj;
        this.W = obj2;
        this.U = j;
    }

    @Override // defpackage.p96
    public Object apply(Object obj) {
        String str = (String) this.V;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i = ((wf4) this.W).U;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.U;
            if (z) {
                sQLiteDatabase.execSQL(kq5.m(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(i)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // defpackage.f77
    public Object c() {
        io7 io7Var = (io7) this.V;
        nx nxVar = (nx) this.W;
        r96 r96Var = io7Var.c;
        long jB = io7Var.g.b() + this.U;
        r96Var.getClass();
        r96Var.m(new n96(jB, nxVar));
        return null;
    }
}
