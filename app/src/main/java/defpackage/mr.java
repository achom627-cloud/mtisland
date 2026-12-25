package defpackage;

import android.graphics.Bitmap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mr implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ zf W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public mr(List list, fg1 fg1Var, int i, qx0 qx0Var, zf zfVar) {
        this.U = 0;
        this.V = list;
        this.Y = fg1Var;
        this.X = i;
        this.Z = qx0Var;
        this.W = zfVar;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0350  */
    /* JADX WARN: Code duplicated, block: B:163:0x0368  */
    /* JADX WARN: Code duplicated, block: B:167:0x038e  */
    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        lo8 lo8Var;
        Object objO;
        int i;
        boolean zF;
        Object objO2;
        zf zfVar;
        boolean zH;
        Object objO3;
        ye yeVar;
        sq1 sq1Var;
        sq1 sq1Var2;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        List list = this.V;
        lo8 lo8Var2 = wk1.a;
        int i3 = this.X;
        Object obj5 = this.Y;
        Object obj6 = this.Z;
        int i4 = 2;
        switch (i2) {
            case 0:
                q74 q74Var = (q74) obj;
                int iIntValue = ((Number) obj2).intValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                qx0 qx0Var = (qx0) obj6;
                fg1 fg1Var = (fg1) obj5;
                long j = fg1Var.F;
                int i5 = (iIntValue2 & 6) == 0 ? iIntValue2 | (ra3Var.f(q74Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i5 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if (!ra3Var.R(i5 & 1, (i5 & 147) != 146)) {
                    ra3Var.U();
                } else {
                    oq3 oq3Var = (oq3) list.get(iIntValue);
                    ra3Var.a0(-1209440575);
                    boolean z = iIntValue == 0;
                    qz6 qz6VarB = wj.b(z ? 0.9f : 0.85f, u2a.e(0.7f, 1500.0f, null, 4), "iconSelection", ra3Var, 3120, 20);
                    qz6 qz6VarB2 = at6.b(z ? fg1Var.a : j, u2a.f(200, 0, null, 6), "iconBorder", ra3Var, 432, 8);
                    lj7 lj7VarF = u2a.f(220, 0, null, 6);
                    Map map = dv7.a;
                    xy6 xy6Var = new xy6(0.85f, 400.0f, new lx3(4294967297L));
                    lj7 lj7VarF2 = u2a.f(150, 0, null, 6);
                    q74Var.getClass();
                    lu4 lu4VarI = nt6.i(new r74(lj7VarF, xy6Var, lj7VarF2), st6.m);
                    boolean zH2 = ra3Var.h(qx0Var) | ra3Var.h(oq3Var);
                    Object objO4 = ra3Var.O();
                    if (!zH2) {
                        lo8Var = lo8Var2;
                        if (objO4 == lo8Var) {
                        }
                        lu4 lu4VarB = u58.b(lu4VarI, false, null, null, (x83) objO4, 15);
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = mg.W;
                            ra3Var.k0(objO);
                        }
                        i = 0;
                        lu4 lu4VarB2 = pk6.b(lu4VarB, false, (z83) objO);
                        zF = ra3Var.f(qz6VarB);
                        objO2 = ra3Var.O();
                        if (zF || objO2 == lo8Var) {
                            objO2 = new kr(qz6VarB, i);
                            ra3Var.k0(objO2);
                        }
                        lu4 lu4VarB3 = j89.b(lu4VarB2, (z83) objO2);
                        zfVar = this.W;
                        zH = ra3Var.h(zfVar) | ra3Var.e(j) | ra3Var.f(qz6VarB2);
                        objO3 = ra3Var.O();
                        if (zH || objO3 == lo8Var) {
                            objO3 = new lr(zfVar, j, qz6VarB2);
                            ra3Var.k0(objO3);
                        }
                        or.a(oq3Var, i3, d79.d(lu4VarB3, (z83) objO3), ra3Var, 8);
                        ra3Var.p(false);
                    } else {
                        lo8Var = lo8Var2;
                    }
                    objO4 = new jr(0, qx0Var, oq3Var);
                    ra3Var.k0(objO4);
                    lu4 lu4VarB4 = u58.b(lu4VarI, false, null, null, (x83) objO4, 15);
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = mg.W;
                        ra3Var.k0(objO);
                    }
                    i = 0;
                    lu4 lu4VarB5 = pk6.b(lu4VarB4, false, (z83) objO);
                    zF = ra3Var.f(qz6VarB);
                    objO2 = ra3Var.O();
                    if (zF) {
                        objO2 = new kr(qz6VarB, i);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new kr(qz6VarB, i);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarB6 = j89.b(lu4VarB5, (z83) objO2);
                    zfVar = this.W;
                    zH = ra3Var.h(zfVar) | ra3Var.e(j) | ra3Var.f(qz6VarB2);
                    objO3 = ra3Var.O();
                    if (zH) {
                        objO3 = new lr(zfVar, j, qz6VarB2);
                        ra3Var.k0(objO3);
                    } else {
                        objO3 = new lr(zfVar, j, qz6VarB2);
                        ra3Var.k0(objO3);
                    }
                    or.a(oq3Var, i3, d79.d(lu4VarB6, (z83) objO3), ra3Var, 8);
                    ra3Var.p(false);
                }
                break;
            case 1:
                q74 q74Var2 = (q74) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                ya1 ya1Var = (ya1) obj6;
                qz6 qz6Var = (qz6) obj5;
                int i6 = (iIntValue4 & 6) == 0 ? iIntValue4 | (ra3Var2.f(q74Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i6 |= ra3Var2.d(iIntValue3) ? 32 : 16;
                }
                if (!ra3Var2.R(i6 & 1, (i6 & 147) != 146)) {
                    ra3Var2.U();
                } else {
                    oq3 oq3Var2 = (oq3) list.get(iIntValue3);
                    ra3Var2.a0(-505069204);
                    boolean zF2 = ra3Var2.f(oq3Var2);
                    Object objO5 = ra3Var2.O();
                    if (zF2 || objO5 == lo8Var2) {
                        objO5 = new ye(oq3Var2.b(i3));
                        ra3Var2.k0(objO5);
                    }
                    ye yeVar2 = (ye) objO5;
                    boolean zF3 = ra3Var2.f(oq3Var2);
                    Object objO6 = ra3Var2.O();
                    if (zF3 || objO6 == lo8Var2) {
                        Bitmap bitmapC = oq3Var2.c(i3);
                        yeVar = bitmapC != null ? new ye(bitmapC) : null;
                        ra3Var2.k0(yeVar);
                        objO6 = yeVar;
                    }
                    ye yeVar3 = (ye) objO6;
                    if (iIntValue3 == 0 && ((List) qz6Var.getValue()).size() == 1) {
                        sq1Var = sq1.Y;
                    } else if (iIntValue3 == 0) {
                        sq1Var = sq1.V;
                    } else {
                        sq1Var = iIntValue3 == ((List) qz6Var.getValue()).size() - 1 ? sq1.X : sq1.W;
                    }
                    lu4 lu4VarM = ze9.m(iu4.b, 0.0f, (sq1Var == sq1.W || sq1Var == sq1.X) ? 2.0f : 0.0f, 0.0f, 0.0f, 13);
                    String str = oq3Var2.a;
                    String str2 = oq3Var2.b;
                    boolean zH3 = ra3Var2.h(ya1Var) | ra3Var2.h(oq3Var2);
                    Object objO7 = ra3Var2.O();
                    if (zH3 || objO7 == lo8Var2) {
                        objO7 = new jr(i4, ya1Var, oq3Var2);
                        ra3Var2.k0(objO7);
                    }
                    zz9.b(lu4VarM, yeVar2, yeVar3, str, str2, this.W, sq1Var, (x83) objO7, ra3Var2, 0);
                    ra3Var2.p(false);
                }
                break;
            default:
                q74 q74Var3 = (q74) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                ra3 ra3Var3 = (ra3) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                cb1 cb1Var = (cb1) obj6;
                qz6 qz6Var2 = (qz6) obj5;
                int i7 = (iIntValue6 & 6) == 0 ? iIntValue6 | (ra3Var3.f(q74Var3) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i7 |= ra3Var3.d(iIntValue5) ? 32 : 16;
                }
                if (!ra3Var3.R(i7 & 1, (i7 & 147) != 146)) {
                    ra3Var3.U();
                } else {
                    oq3 oq3Var3 = (oq3) list.get(iIntValue5);
                    ra3Var3.a0(-252014525);
                    boolean zF4 = ra3Var3.f(oq3Var3);
                    Object objO8 = ra3Var3.O();
                    if (zF4 || objO8 == lo8Var2) {
                        objO8 = new ye(oq3Var3.b(i3));
                        ra3Var3.k0(objO8);
                    }
                    ye yeVar4 = (ye) objO8;
                    boolean zF5 = ra3Var3.f(oq3Var3);
                    Object objO9 = ra3Var3.O();
                    if (zF5 || objO9 == lo8Var2) {
                        Bitmap bitmapC2 = oq3Var3.c(i3);
                        yeVar = bitmapC2 != null ? new ye(bitmapC2) : null;
                        ra3Var3.k0(yeVar);
                        objO9 = yeVar;
                    }
                    ye yeVar5 = (ye) objO9;
                    if (iIntValue5 == 0 && ((List) qz6Var2.getValue()).size() == 1) {
                        sq1Var2 = sq1.Y;
                    } else if (iIntValue5 == 0) {
                        sq1Var2 = sq1.V;
                    } else {
                        sq1Var2 = iIntValue5 == ((List) qz6Var2.getValue()).size() - 1 ? sq1.X : sq1.W;
                    }
                    lu4 lu4VarM2 = ze9.m(iu4.b, 0.0f, (sq1Var2 == sq1.W || sq1Var2 == sq1.X) ? 2.0f : 0.0f, 0.0f, 0.0f, 13);
                    String str3 = oq3Var3.a;
                    String str4 = oq3Var3.b;
                    boolean zH4 = ra3Var3.h(cb1Var) | ra3Var3.h(oq3Var3);
                    Object objO10 = ra3Var3.O();
                    if (zH4 || objO10 == lo8Var2) {
                        objO10 = new jr(3, cb1Var, oq3Var3);
                        ra3Var3.k0(objO10);
                    }
                    zz9.b(lu4VarM2, yeVar4, yeVar5, str3, str4, this.W, sq1Var2, (x83) objO10, ra3Var3, 0);
                    ra3Var3.p(false);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ mr(List list, qz6 qz6Var, zf zfVar, cu7 cu7Var, int i, int i2) {
        this.U = i2;
        this.V = list;
        this.Y = qz6Var;
        this.W = zfVar;
        this.Z = cu7Var;
        this.X = i;
    }
}
