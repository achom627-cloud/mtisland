package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ca2 implements f77, s57, p96 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ ca2(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    public void a() {
        zm4 zm4Var = (zm4) this.V;
        ut5 ut5Var = (ut5) this.W;
        oi0 oi0Var = (oi0) this.X;
        AtomicReference atomicReference = ((bu5) zm4Var.U).d0;
        do {
            if (atomicReference.compareAndSet(ut5Var, null)) {
                ut5Var.b(au5.U);
                break;
            }
        } while (atomicReference.get() == ut5Var);
        ba3 ba3Var = ut5Var.e;
        if (ba3Var != null) {
            ba3Var.cancel(false);
            ut5Var.e = null;
        }
        oi0Var.c().f(ut5Var);
    }

    @Override // defpackage.p96
    public Object apply(Object obj) throws Throwable {
        long jInsert;
        Cursor cursor;
        r96 r96Var;
        wf4 wf4Var;
        int i = this.U;
        int i2 = 6;
        int i3 = 5;
        int i4 = 4;
        int i5 = 3;
        wf4 wf4Var2 = wf4.X;
        int i6 = 2;
        int i7 = 1;
        Object obj2 = this.X;
        Object obj3 = this.W;
        Object obj4 = this.V;
        int i8 = 0;
        switch (i) {
            case 3:
                r96 r96Var2 = (r96) obj4;
                ow owVar = (ow) obj2;
                sr2 sr2Var = owVar.c;
                String str = owVar.a;
                nx nxVar = (nx) obj3;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = r96Var2.g().compileStatement("PRAGMA page_size").simpleQueryForLong() * r96Var2.g().compileStatement("PRAGMA page_count").simpleQueryForLong();
                pw pwVar = r96Var2.X;
                if (jSimpleQueryForLong >= pwVar.a) {
                    r96Var2.v(1L, wf4Var2, str);
                    return -1L;
                }
                Long lH = r96.h(sQLiteDatabase, nxVar);
                if (lH != null) {
                    jInsert = lH.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", nxVar.a);
                    contentValues.put("priority", Integer.valueOf(nu5.a(nxVar.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = nxVar.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i9 = pwVar.e;
                byte[] bArr2 = sr2Var.b;
                boolean z = bArr2.length <= i9;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(owVar.d));
                contentValues2.put("uptime_ms", Long.valueOf(owVar.e));
                contentValues2.put("payload_encoding", sr2Var.a.a);
                contentValues2.put("code", owVar.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i9));
                    for (int i10 = 1; i10 <= iCeil; i10++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i10 - 1) * i9, Math.min(i10 * i9, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i10));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(owVar.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 4:
                r96 r96Var3 = (r96) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                nx nxVar2 = (nx) obj3;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i11 = cursor2.getInt(7) != 0 ? i7 : 0;
                    xo xoVar = new xo();
                    xoVar.f = new HashMap();
                    String string = cursor2.getString(i7);
                    if (string == null) {
                        b66.d("Null transportName");
                        return null;
                    }
                    xoVar.a = string;
                    xoVar.d = Long.valueOf(cursor2.getLong(i6));
                    xoVar.e = Long.valueOf(cursor2.getLong(3));
                    if (i11 != 0) {
                        String string2 = cursor2.getString(4);
                        xoVar.c = new sr2(string2 == null ? r96.Z : new as2(string2), cursor2.getBlob(5));
                        r96Var = r96Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        as2 as2Var = string3 == null ? r96.Z : new as2(string3);
                        Cursor cursorQuery = r96Var3.g().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr3 = new byte[length];
                            int i12 = 0;
                            int length2 = 0;
                            while (i12 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i12);
                                r96 r96Var4 = r96Var3;
                                cursor = cursorQuery;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                                    length2 += bArr4.length;
                                    i12++;
                                    cursorQuery = cursor;
                                    r96Var3 = r96Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            r96Var = r96Var3;
                            cursorQuery.close();
                            xoVar.c = new sr2(as2Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        xoVar.b = Integer.valueOf(cursor2.getInt(6));
                    }
                    arrayList.add(new bx(j, nxVar2, xoVar.d()));
                    r96Var3 = r96Var;
                    i6 = 2;
                    i7 = 1;
                }
                return null;
            default:
                r96 r96Var5 = (r96) obj4;
                HashMap map = (HashMap) obj3;
                gh5 gh5Var = (gh5) obj2;
                ArrayList arrayList3 = (ArrayList) gh5Var.W;
                Cursor cursor3 = (Cursor) obj;
                r96Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i8);
                    int i13 = cursor3.getInt(1);
                    wf4 wf4Var3 = wf4.V;
                    if (i13 != 0) {
                        if (i13 == 1) {
                            wf4Var3 = wf4.W;
                        } else if (i13 == 2) {
                            wf4Var = wf4Var2;
                        } else if (i13 == i5) {
                            wf4Var3 = wf4.Y;
                        } else if (i13 == i4) {
                            wf4Var3 = wf4.Z;
                        } else if (i13 == i3) {
                            wf4Var3 = wf4.a0;
                        } else if (i13 == i2) {
                            wf4Var3 = wf4.b0;
                        } else {
                            eba.c("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i13));
                        }
                        wf4Var = wf4Var3;
                    } else {
                        wf4Var = wf4Var3;
                    }
                    long j2 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new xf4(j2, wf4Var));
                    i2 = 6;
                    i3 = 5;
                    i4 = 4;
                    i5 = 3;
                    i8 = 0;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i14 = zf4.c;
                    new ArrayList();
                    arrayList3.add(new zf4((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jB = r96Var5.V.b();
                SQLiteDatabase sQLiteDatabaseG = r96Var5.g();
                sQLiteDatabaseG.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseG.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        af7 af7Var = new af7(cursorRawQuery.getLong(0), jB);
                        cursorRawQuery.close();
                        sQLiteDatabaseG.setTransactionSuccessful();
                        sQLiteDatabaseG.endTransaction();
                        gh5Var.V = af7Var;
                        gh5Var.X = new je3(new l17(r96Var5.g().compileStatement("PRAGMA page_size").simpleQueryForLong() * r96Var5.g().compileStatement("PRAGMA page_count").simpleQueryForLong(), pw.f.a));
                        gh5Var.Y = (String) r96Var5.Y.get();
                        return new gc1((af7) gh5Var.V, Collections.unmodifiableList(arrayList3), (je3) gh5Var.X, (String) gh5Var.Y);
                    } catch (Throwable th3) {
                        cursorRawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    sQLiteDatabaseG.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // defpackage.s57
    public void b(kx kxVar) {
        cu5 cu5Var;
        zm4 zm4Var = (zm4) this.V;
        oi0 oi0Var = (oi0) this.W;
        t57 t57Var = (t57) this.X;
        bu5 bu5Var = (bu5) zm4Var.U;
        cba.b("PreviewView", "Preview transformation info updated. " + kxVar);
        boolean z = oi0Var.m().e() == 0;
        wt5 wt5Var = bu5Var.a0;
        Size size = t57Var.b;
        wt5Var.getClass();
        cba.b("PreviewTransform", "Transformation info set: " + kxVar + " " + size + " " + z);
        wt5Var.b = kxVar.a;
        wt5Var.c = kxVar.b;
        int i = kxVar.c;
        wt5Var.e = i;
        wt5Var.a = size;
        wt5Var.f = z;
        wt5Var.g = kxVar.d;
        wt5Var.d = kxVar.e;
        if (i == -1 || ((cu5Var = bu5Var.V) != null && (cu5Var instanceof y57))) {
            bu5Var.b0 = true;
        } else {
            bu5Var.b0 = false;
        }
        bu5Var.a();
    }

    @Override // defpackage.f77
    public Object c() {
        ea2 ea2Var = (ea2) this.V;
        nx nxVar = (nx) this.W;
        ow owVar = (ow) this.X;
        r96 r96Var = ea2Var.d;
        r96Var.getClass();
        mu5 mu5Var = nxVar.c;
        String str = owVar.a;
        String str2 = nxVar.a;
        String strConcat = "TRuntime.".concat("SQLiteEventStore");
        int i = 3;
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, "Storing event with priority=" + mu5Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) r96Var.m(new ca2(r96Var, owVar, nxVar, i))).getClass();
        ea2Var.a.C(nxVar, 1, false);
        return null;
    }

    public /* synthetic */ ca2(r96 r96Var, Object obj, nx nxVar, int i) {
        this.U = i;
        this.V = r96Var;
        this.X = obj;
        this.W = nxVar;
    }
}
