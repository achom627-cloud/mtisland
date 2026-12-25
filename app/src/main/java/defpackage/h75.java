package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h75 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ h75(long j, hd7 hd7Var, n93 n93Var) {
        this.U = 3;
        this.V = j;
        this.W = hd7Var;
        this.X = n93Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        zg5 zg5VarB;
        ?? r14;
        boolean z;
        long j;
        float f;
        ra3 ra3Var;
        int i = this.U;
        is isVar = i18.a;
        iu4 iu4Var = iu4.b;
        x83 x83Var = u64.M0;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.X;
        Object obj5 = this.W;
        switch (i) {
            case 0:
                er3 er3Var = (er3) obj5;
                mo6 mo6Var = (mo6) obj4;
                ye yeVar = (ye) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var2.f(yeVar) : ra3Var2.h(yeVar) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    float fM = y48.m(yeVar, er3Var, ra3Var2, iIntValue & 14);
                    Object obj6 = wk1.a;
                    if (yeVar == null) {
                        ra3Var2.a0(-597928453);
                        r14 = 0;
                        ra3Var2.p(false);
                        zg5VarB = null;
                    } else {
                        ra3Var2.a0(-597928452);
                        boolean zF = ra3Var2.f(yeVar);
                        Object objO = ra3Var2.O();
                        if (zF || objO == obj6) {
                            objO = new m40(yeVar);
                            ra3Var2.k0(objO);
                        }
                        zg5VarB = (m40) objO;
                        r14 = 0;
                        ra3Var2.p(false);
                    }
                    if (zg5VarB == null) {
                        ra3Var2.a0(673450887);
                        zg5VarB = r89.b(R.drawable.ic_contact_icon, ra3Var2, r14);
                    } else {
                        ra3Var2.a0(673448562);
                    }
                    ra3Var2.p(r14);
                    zg5 zg5Var = zg5VarB;
                    lu4 lu4VarC = ln8.e(nt6.c, mo6Var).c(iu4Var);
                    Object objO2 = ra3Var2.O();
                    if (objO2 == obj6) {
                        objO2 = new i35(26);
                        ra3Var2.k0(objO2);
                    }
                    lu4 lu4VarD = d79.d(lu4VarC, (z83) objO2);
                    long j2 = this.V;
                    e5a.b(zg5Var, null, g0a.b(r48.d(lu4VarD, ef1.b(0.3f, j2), ej9.a), fM, fM), null, yo1.a, 0.0f, yeVar == null ? new o40(5, j2) : null, ra3Var2, 24632, 40);
                }
                break;
            case 1:
                String str = (String) obj5;
                oy4 oy4Var = (oy4) obj4;
                n93 n93Var = (n93) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                n93Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var3.h(n93Var) ? 4 : 2;
                }
                if (!ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var3.U();
                } else {
                    lu4 lu4VarJ = ze9.j(nt6.c(iu4Var, 1.0f), 16.0f, 12.0f);
                    sn4 sn4VarD = o70.d(ro3.Y, false);
                    int iHashCode = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL = ra3Var3.l();
                    lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarJ);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(x83Var);
                    } else {
                        ra3Var3.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var3, sn4VarD);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var3, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var3, numValueOf);
                    t58.d(ra3Var3);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var3, lu4VarD2);
                    if (str.length() > 0) {
                        ra3Var3.a0(1859011357);
                        f96 f96VarA = e96.a(isVar, ro3.e0, ra3Var3, 0);
                        int iHashCode2 = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL2 = ra3Var3.l();
                        lu4 lu4VarD3 = x29.d(ra3Var3, iu4Var);
                        ra3Var3.e0();
                        if (ra3Var3.S) {
                            ra3Var3.k(x83Var);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(xj1Var, ra3Var3, f96VarA);
                        t58.e(xj1Var2, ra3Var3, qk5VarL2);
                        hi0.r(iHashCode2, ra3Var3, xj1Var3, ra3Var3);
                        t58.e(xj1Var4, ra3Var3, lu4VarD3);
                        String str2 = (String) oy4Var.getValue();
                        long j3 = ef1.i;
                        dx5 dx5Var = jn4.a;
                        nc7.b(str2, null, j3, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(dx5Var)).b.j, ra3Var3, 384, 0, 131066);
                        nc7.b(str, null, this.V, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(dx5Var)).b.j, ra3Var3, 0, 0, 131066);
                        z = true;
                        ra3Var3.p(true);
                        ra3Var3.p(false);
                    } else {
                        z = true;
                        ra3Var3.a0(1859300618);
                        ra3Var3.p(false);
                    }
                    n93Var.k(ra3Var3, Integer.valueOf(iIntValue2 & 14));
                    ra3Var3.p(z);
                }
                break;
            case 2:
                v85 v85Var = (v85) obj5;
                List list = (List) obj4;
                u70 u70Var = (u70) obj;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                u70Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ra3Var4.f(u70Var) ? 4 : 2;
                }
                if (!ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ra3Var4.U();
                } else {
                    float fC = u70Var.c();
                    float f2 = fC / 3.0f;
                    lu4 lu4VarA = rv4.a(bd9.e(iu4Var, v85Var.b == null ? -0.4f : list.size() <= 2 ? 1.0f : 0.0f, 0.0f, 2), null, 3);
                    f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var4, 48);
                    int iHashCode3 = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL3 = ra3Var4.l();
                    lu4 lu4VarD4 = x29.d(ra3Var4, lu4VarA);
                    qk1.h.getClass();
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(x83Var);
                    } else {
                        ra3Var4.n0();
                    }
                    t58.e(m7a.a0, ra3Var4, f96VarA2);
                    t58.e(m7a.Z, ra3Var4, qk5VarL3);
                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var4);
                    t58.e(m7a.Y, ra3Var4, lu4VarD4);
                    lu4 lu4VarE = nt6.e(nt6.n(iu4Var, f2), fC);
                    Integer num = (Integer) df1.I(0, list);
                    long j4 = this.V;
                    if (num == null) {
                        ra3Var4.a0(1478797774);
                        ra3Var4.p(false);
                        j = j4;
                        ra3Var = ra3Var4;
                        f = 3.0f;
                    } else {
                        ra3Var4.a0(1478797775);
                        j = j4;
                        f = 3.0f;
                        po8.a(3.0f, lu4VarE, v85Var.c, num.intValue(), j, ra3Var4, 6);
                        ra3Var = ra3Var4;
                        ra3Var.p(false);
                    }
                    Integer num2 = (Integer) df1.I(1, list);
                    if (num2 == null) {
                        ra3Var.a0(1478999150);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1478999151);
                        po8.a(f, lu4VarE, v85Var.c, num2.intValue(), j, ra3Var, 6);
                        ra3Var.p(false);
                    }
                    Integer num3 = (Integer) df1.I(2, list);
                    if (num3 == null) {
                        ra3Var.a0(1479200526);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1479200527);
                        po8.a(f, lu4VarE, v85Var.c, num3.intValue(), j, ra3Var, 6);
                        ra3Var.p(false);
                    }
                    ra3Var.p(true);
                }
                break;
            default:
                hd7 hd7Var = (hd7) obj5;
                n93 n93Var2 = (n93) obj4;
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ra3Var5.f(lu4Var) ? 4 : 2;
                }
                if (!ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    ra3Var5.U();
                } else {
                    sn4 sn4VarD2 = o70.d(ro3.V, false);
                    int iHashCode4 = Long.hashCode(ra3Var5.T);
                    qk5 qk5VarL4 = ra3Var5.l();
                    lu4 lu4VarD5 = x29.d(ra3Var5, lu4Var);
                    qk1.h.getClass();
                    ra3Var5.e0();
                    if (ra3Var5.S) {
                        ra3Var5.k(x83Var);
                    } else {
                        ra3Var5.n0();
                    }
                    t58.e(m7a.a0, ra3Var5, sn4VarD2);
                    t58.e(m7a.Z, ra3Var5, qk5VarL4);
                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode4));
                    t58.d(ra3Var5);
                    t58.e(m7a.Y, ra3Var5, lu4VarD5);
                    m9a.c(this.V, hd7Var, n93Var2, ra3Var5, 0);
                    ra3Var5.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ h75(int i, long j, Object obj, Object obj2) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.V = j;
    }
}
