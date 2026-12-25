package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class io7 {
    public final Context a;
    public final er4 b;
    public final r96 c;
    public final ic1 d;
    public final Executor e;
    public final r96 f;
    public final sc1 g;
    public final sc1 h;
    public final r96 i;

    public io7(Context context, er4 er4Var, r96 r96Var, ic1 ic1Var, Executor executor, r96 r96Var2, sc1 sc1Var, sc1 sc1Var2, r96 r96Var3) {
        this.a = context;
        this.b = er4Var;
        this.c = r96Var;
        this.d = ic1Var;
        this.e = executor;
        this.f = r96Var2;
        this.g = sc1Var;
        this.h = sc1Var2;
        this.i = r96Var3;
    }

    public final void a(final nx nxVar, int i) {
        byte[] bArr;
        long j;
        yv yvVar;
        String str;
        yv yvVar2;
        int i2;
        qj0 qj0VarF;
        String str2;
        Integer numValueOf;
        uw uwVar;
        final io7 io7Var = this;
        final nx nxVar2 = nxVar;
        byte[] bArr2 = nxVar2.b;
        ki7 ki7VarA = io7Var.b.a(nxVar2.a);
        long jMax = 0;
        while (true) {
            final int i3 = 0;
            f77 f77Var = new f77(io7Var) { // from class: go7
                public final /* synthetic */ io7 V;

                {
                    this.V = io7Var;
                }

                @Override // defpackage.f77
                public final Object c() {
                    Boolean bool;
                    int i4 = i3;
                    nx nxVar3 = nxVar2;
                    io7 io7Var2 = this.V;
                    switch (i4) {
                        case 0:
                            r96 r96Var = io7Var2.c;
                            SQLiteDatabase sQLiteDatabaseG = r96Var.g();
                            sQLiteDatabaseG.beginTransaction();
                            try {
                                Long lH = r96.h(sQLiteDatabaseG, nxVar3);
                                if (lH == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = r96Var.g().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lH.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseG.setTransactionSuccessful();
                                sQLiteDatabaseG.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseG.endTransaction();
                                throw th2;
                            }
                        default:
                            r96 r96Var2 = io7Var2.c;
                            r96Var2.getClass();
                            return (Iterable) r96Var2.m(new d11(4, r96Var2, nxVar3));
                    }
                }
            };
            r96 r96Var = io7Var.f;
            if (!((Boolean) r96Var.y(f77Var)).booleanValue()) {
                r96Var.y(new o96(jMax, io7Var, nxVar2));
                return;
            }
            final int i4 = 1;
            final Iterable iterable = (Iterable) r96Var.y(new f77(io7Var) { // from class: go7
                public final /* synthetic */ io7 V;

                {
                    this.V = io7Var;
                }

                @Override // defpackage.f77
                public final Object c() {
                    Boolean bool;
                    int i5 = i4;
                    nx nxVar3 = nxVar2;
                    io7 io7Var2 = this.V;
                    switch (i5) {
                        case 0:
                            r96 r96Var2 = io7Var2.c;
                            SQLiteDatabase sQLiteDatabaseG = r96Var2.g();
                            sQLiteDatabaseG.beginTransaction();
                            try {
                                Long lH = r96.h(sQLiteDatabaseG, nxVar3);
                                if (lH == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = r96Var2.g().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lH.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseG.setTransactionSuccessful();
                                sQLiteDatabaseG.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseG.endTransaction();
                                throw th2;
                            }
                        default:
                            r96 r96Var3 = io7Var2.c;
                            r96Var3.getClass();
                            return (Iterable) r96Var3.m(new d11(4, r96Var3, nxVar3));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (ki7VarA == null) {
                eba.c("Uploader", "Unknown backend for %s, deleting event batch for it...", nxVar2);
                yvVar2 = new yv(3, -1L);
                bArr = bArr2;
                j = jMax;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((bx) it.next()).c);
                }
                if (bArr2 != null) {
                    r96 r96Var2 = io7Var.i;
                    Objects.requireNonNull(r96Var2);
                    gc1 gc1Var = (gc1) r96Var.y(new eo7(r96Var2, i3));
                    xo xoVar = new xo();
                    xoVar.f = new HashMap();
                    xoVar.d = Long.valueOf(io7Var.g.b());
                    xoVar.e = Long.valueOf(io7Var.h.b());
                    xoVar.a = "GDT_CLIENT_METRICS";
                    as2 as2Var = new as2("proto");
                    gc1Var.getClass();
                    uu4 uu4Var = tw5.a;
                    uu4Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        uu4Var.z(gc1Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    xoVar.c = new sr2(as2Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((a61) ki7VarA).a(xoVar.d()));
                }
                a61 a61Var = (a61) ki7VarA;
                HashMap map = new HashMap();
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    ow owVar = (ow) obj;
                    String str3 = owVar.a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(owVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(owVar);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    ow owVar2 = (ow) ((List) entry.getValue()).get(0);
                    oy5 oy5Var = oy5.U;
                    long jB = a61Var.f.b();
                    long jB2 = a61Var.e.b();
                    ew ewVar = new ew(new wv(Integer.valueOf(owVar2.b("sdk-version")), owVar2.a("model"), owVar2.a("hardware"), owVar2.a("device"), owVar2.a("product"), owVar2.a("os-uild"), owVar2.a("manufacturer"), owVar2.a("fingerprint"), owVar2.a("locale"), owVar2.a("country"), owVar2.a("mcc_mnc"), owVar2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (ow owVar3 : (List) entry.getValue()) {
                        byte[] bArr3 = bArr2;
                        sr2 sr2Var = owVar3.c;
                        as2 as2Var2 = sr2Var.a;
                        byte[] bArr4 = sr2Var.b;
                        long j2 = jMax;
                        if (as2Var2.equals(new as2("proto"))) {
                            uwVar = new uw(0);
                            uwVar.f = bArr4;
                        } else {
                            if (as2Var2.equals(new as2("json"))) {
                                String str4 = new String(bArr4, Charset.forName("UTF-8"));
                                uw uwVar2 = new uw(0);
                                uwVar2.g = str4;
                                uwVar = uwVar2;
                            } else {
                                String strConcat = "TRuntime.".concat("CctTransportBackend");
                                if (Log.isLoggable(strConcat, 5)) {
                                    Log.w(strConcat, "Received event of unsupported encoding " + as2Var2 + ". Skipping...");
                                }
                            }
                            bArr2 = bArr3;
                            jMax = j2;
                        }
                        uwVar.c = Long.valueOf(owVar3.d);
                        uwVar.d = Long.valueOf(owVar3.e);
                        String str5 = (String) owVar3.f.get("tz-offset");
                        uwVar.e = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        uwVar.h = new yw((z25) z25.U.get(owVar3.b("net-type")), (y25) y25.U.get(owVar3.b("mobile-subtype")));
                        Integer num = owVar3.b;
                        if (num != null) {
                            uwVar.b = num;
                        }
                        String strConcat2 = ((Long) uwVar.c) == null ? " eventTimeMs" : "";
                        if (((Long) uwVar.d) == null) {
                            strConcat2 = strConcat2.concat(" eventUptimeMs");
                        }
                        if (((Long) uwVar.e) == null) {
                            strConcat2 = strConcat2.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat2.isEmpty()) {
                            ev2.r("Missing required properties:".concat(strConcat2));
                            return;
                        } else {
                            arrayList4.add(new vw(((Long) uwVar.c).longValue(), (Integer) uwVar.b, ((Long) uwVar.d).longValue(), (byte[]) uwVar.f, (String) uwVar.g, ((Long) uwVar.e).longValue(), (yw) uwVar.h));
                            bArr2 = bArr3;
                            jMax = j2;
                        }
                    }
                    arrayList3.add(new ww(jB, jB2, ewVar, numValueOf, str2, arrayList4));
                    bArr2 = bArr2;
                }
                bArr = bArr2;
                j = jMax;
                zv zvVar = new zv(arrayList3);
                URL urlB = a61Var.d;
                if (bArr != null) {
                    try {
                        kc0 kc0VarA = kc0.a(bArr);
                        str = kc0VarA.b;
                        if (str == null) {
                            str = null;
                        }
                        urlB = a61.b(kc0VarA.a);
                    } catch (IllegalArgumentException unused3) {
                        yvVar = new yv(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    ic1 ic1Var = new ic1(12, urlB, zvVar, str);
                    tq1 tq1Var = new tq1(6, a61Var);
                    int i6 = 5;
                    do {
                        qj0VarF = tq1Var.f(ic1Var);
                        URL url = (URL) qj0VarF.c;
                        if (url != null) {
                            eba.c("CctTransportBackend", "Following redirect to: %s", url);
                            ic1Var = new ic1(12, url, (zv) ic1Var.W, (String) ic1Var.X);
                        } else {
                            ic1Var = null;
                        }
                        if (ic1Var == null) {
                            break;
                        } else {
                            i6--;
                        }
                    } while (i6 >= 1);
                    int i7 = qj0VarF.a;
                    if (i7 == 200) {
                        yvVar2 = new yv(1, qj0VarF.b);
                    } else {
                        if (i7 >= 500 || i7 == 404) {
                            yvVar = new yv(2, -1L);
                        } else if (i7 == 400) {
                            try {
                                yvVar = new yv(4, -1L);
                            } catch (IOException e) {
                                e = e;
                                eba.d("CctTransportBackend", "Could not make request to the backend", e);
                                i2 = 2;
                                yvVar2 = new yv(2, -1L);
                            }
                        } else {
                            yvVar = new yv(3, -1L);
                        }
                        yvVar2 = yvVar;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            }
            i2 = 2;
            int i8 = yvVar2.a;
            if (i8 == i2) {
                final long j3 = j;
                r96Var.y(new f77() { // from class: ho7
                    @Override // defpackage.f77
                    public final Object c() {
                        io7 io7Var2 = this.U;
                        r96 r96Var3 = io7Var2.c;
                        r96Var3.getClass();
                        Iterable iterable2 = iterable;
                        if (iterable2.iterator().hasNext()) {
                            String strConcat3 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(r96.z(iterable2));
                            SQLiteDatabase sQLiteDatabaseG = r96Var3.g();
                            sQLiteDatabaseG.beginTransaction();
                            try {
                                sQLiteDatabaseG.compileStatement(strConcat3).execute();
                                Cursor cursorRawQuery = sQLiteDatabaseG.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        r96Var3.v(cursorRawQuery.getInt(0), wf4.Z, cursorRawQuery.getString(1));
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                cursorRawQuery.close();
                                sQLiteDatabaseG.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                                sQLiteDatabaseG.setTransactionSuccessful();
                                sQLiteDatabaseG.endTransaction();
                            } catch (Throwable th2) {
                                sQLiteDatabaseG.endTransaction();
                                throw th2;
                            }
                        }
                        r96Var3.m(new n96(io7Var2.g.b() + j3, nxVar));
                        return null;
                    }
                });
                this.d.C(nxVar, i + 1, true);
                return;
            }
            io7Var = this;
            nxVar2 = nxVar;
            jMax = j;
            r96Var.y(new d11(8, io7Var, iterable));
            if (i8 == 1) {
                jMax = Math.max(jMax, yvVar2.b);
                if (bArr != null) {
                    r96Var.y(new tq1(14, io7Var));
                }
            } else if (i8 == 4) {
                HashMap map2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str6 = ((bx) it2.next()).c.a;
                    if (map2.containsKey(str6)) {
                        map2.put(str6, Integer.valueOf(((Integer) map2.get(str6)).intValue() + 1));
                    } else {
                        map2.put(str6, 1);
                    }
                }
                r96Var.y(new d11(9, io7Var, map2));
            }
            bArr2 = bArr;
        }
    }
}
