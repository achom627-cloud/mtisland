package defpackage;

import android.content.res.Resources;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xf implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ xf(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        j21 j21Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj5 = this.V;
        switch (i) {
            case 0:
                yf yfVar = (yf) obj5;
                bk7 bk7VarB = ((o53) yfVar.Y).b((n53) obj, (n63) obj2, ((j63) obj3).a, ((k63) obj4).a);
                if (bk7VarB instanceof ak7) {
                    Object obj6 = ((ak7) bk7VarB).U;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                uu4 uu4Var = new uu4(bk7VarB, yfVar.d0);
                yfVar.d0 = uu4Var;
                Object obj7 = uu4Var.X;
                obj7.getClass();
                return (Typeface) obj7;
            case 1:
                x6 x6Var = (x6) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if (!ra3Var.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    ra3Var.U();
                } else if (iIntValue == 0) {
                    ra3Var.a0(1492275227);
                    o58.i(x6Var, ra3Var, 8);
                    ra3Var.p(false);
                } else if (iIntValue == 1) {
                    ra3Var.a0(1492276988);
                    o58.h(x6Var, ra3Var, 8);
                    ra3Var.p(false);
                } else if (iIntValue == 2) {
                    ra3Var.a0(1492278782);
                    o58.b(x6Var, ra3Var, 8);
                    ra3Var.p(false);
                } else if (iIntValue == 3) {
                    ra3Var.a0(1492280637);
                    o58.m(x6Var, ra3Var, 8);
                    ra3Var.p(false);
                } else if (iIntValue == 4) {
                    ra3Var.a0(1492282461);
                    o58.d(x6Var, ra3Var, 8);
                    ra3Var.p(false);
                } else if (iIntValue != 5) {
                    ra3Var.a0(-983781756);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1492284283);
                    o58.j(x6Var, ra3Var, 8);
                    ra3Var.p(false);
                }
                return mm7Var;
            case 2:
                zo2 zo2Var = (zo2) obj5;
                xq7.I(zo2Var, new vo2(zo2Var, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), ((Boolean) obj4).booleanValue(), null));
                return mm7Var;
            case 3:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                ((k47) obj5).l(new u83(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
            case 4:
                Resources resources = (Resources) obj5;
                ch5 ch5Var = (ch5) obj2;
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ra3Var2.f(ch5Var) ? 32 : 16;
                }
                if (!ra3Var2.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    ra3Var2.U();
                } else if (ch5Var != null && (j21Var = (j21) ch5Var.U) != null) {
                    int iB = i70.b(j21Var);
                    String string = resources.getString(i70.f(j21Var));
                    string.getClass();
                    em7.a(iB, string, null, null, ra3Var2, 0, 12);
                }
                return mm7Var;
            case 5:
                o93 o93Var = (o93) obj5;
                q74 q74Var = (q74) obj;
                ((Integer) obj2).intValue();
                ra3 ra3Var3 = (ra3) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ra3Var3.f(q74Var) ? 4 : 2;
                }
                if (ra3Var3.R(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                    o93Var.h(q74Var, ra3Var3, Integer.valueOf(iIntValue4 & 14));
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 6:
                ij1 ij1Var = (ij1) obj5;
                ga4 ga4Var = (ga4) obj;
                ((Integer) obj2).getClass();
                ra3 ra3Var4 = (ra3) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ra3Var4.f(ga4Var) ? 4 : 2;
                }
                if (ra3Var4.R(iIntValue5 & 1, (iIntValue5 & 131) != 130)) {
                    ij1Var.h(ga4Var, ra3Var4, Integer.valueOf(iIntValue5 & 14));
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 7:
                qz6 qz6Var = (qz6) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ra3 ra3Var5 = (ra3) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= ra3Var5.g(zBooleanValue) ? 32 : 16;
                }
                if (ra3Var5.R(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    uq3.b(r89.b(zBooleanValue ? R.drawable.ic_note_action_voice : R.drawable.ic_plus, ra3Var5, 0), null, nt6.i(iu4.b, 30.0f), ((ef1) qz6Var.getValue()).a, ra3Var5, 440, 0);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            default:
                u65 u65Var = (u65) obj5;
                v65 v65Var = (v65) obj2;
                ra3 ra3Var6 = (ra3) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                v65Var.getClass();
                if ((iIntValue7 & 48) == 0) {
                    iIntValue7 |= ra3Var6.f(v65Var) ? 32 : 16;
                }
                if (ra3Var6.R(iIntValue7 & 1, (iIntValue7 & 145) != 144)) {
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var6, 48);
                    int iHashCode = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL = ra3Var6.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var6, iu4Var);
                    qk1.h.getClass();
                    ra3Var6.e0();
                    boolean z = ra3Var6.S;
                    e04 e04Var = u64.M0;
                    if (z) {
                        ra3Var6.k(e04Var);
                    } else {
                        ra3Var6.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var6, f96VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var6, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var6, numValueOf);
                    t58.d(ra3Var6);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var6, lu4VarD);
                    s4a.b(iu4Var, u65Var.c, u65Var.d, v65Var.a, ra3Var6, 6);
                    lu4 lu4VarM = ze9.m(new k74(1.0f, true), 16.0f, 0.0f, 16.0f, 0.0f, 10);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var6, 0);
                    int iHashCode2 = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL2 = ra3Var6.l();
                    lu4 lu4VarD2 = x29.d(ra3Var6, lu4VarM);
                    ra3Var6.e0();
                    if (ra3Var6.S) {
                        ra3Var6.k(e04Var);
                    } else {
                        ra3Var6.n0();
                    }
                    t58.e(xj1Var, ra3Var6, hh1VarA);
                    t58.e(xj1Var2, ra3Var6, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var6, xj1Var3, ra3Var6);
                    t58.e(xj1Var4, ra3Var6, lu4VarD2);
                    String str = v65Var.b;
                    i07 i07Var = jn4.a;
                    nc7.b(str, null, u65Var.b, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var6.j(i07Var)).b.k, ra3Var6, 0, 0, 131066);
                    String str2 = v65Var.c;
                    if (str2 == null || str2.length() == 0) {
                        ra3Var6.a0(1141971017);
                        ra3Var6.p(false);
                    } else {
                        ra3Var6.a0(1141613525);
                        nc7.b(v65Var.c, ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), ef1.b(0.8f, u65Var.b), null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var6.j(i07Var)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var6, 1572864, 0, 131000);
                        ra3Var6.p(false);
                    }
                    ra3Var6.p(true);
                    ra3Var6.p(true);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
        }
    }
}
