package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j20 implements n93 {
    public final /* synthetic */ int U = 5;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ j20(int i, u10 u10Var, q05 q05Var, oy4 oy4Var, oy4 oy4Var2, qz6 qz6Var) {
        this.X = i;
        this.Y = u10Var;
        this.W = q05Var;
        this.Z = oy4Var;
        this.a0 = oy4Var2;
        this.V = qz6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        int i2 = this.X;
        Object obj5 = this.V;
        Object obj6 = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj7 = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                j5a.a((or5) obj6, (ij1) obj7, (xg7) obj3, (lu4) obj5, (ij1) obj4, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                r58.b((lu4) obj5, (y31) obj6, (x83) obj4, (List) obj3, (ij1) obj7, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                r19.a((ht0) obj6, (pq3) obj3, (pq3) obj5, (ij1) obj7, (ij1) obj4, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((ij1) obj7).l(this.Y, this.Z, this.a0, this.V, (ra3) obj, hv9.j(i2) | 1);
                break;
            case 4:
                ((Integer) obj2).intValue();
                lg9.b((lu4) obj5, (y31) obj6, (n93) obj7, (z83) obj4, (x83) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 5:
                u10 u10Var = (u10) obj6;
                q05 q05Var = (q05) obj7;
                oy4 oy4Var = (oy4) obj4;
                oy4 oy4Var2 = (oy4) obj3;
                qz6 qz6Var = (qz6) obj5;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, iu4.b);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    boolean z = ((Number) oy4Var.getValue()).intValue() != 2;
                    boolean z2 = ((n31) oy4Var2.getValue()).b;
                    boolean z3 = ((y31) qz6Var.getValue()).a.K;
                    boolean zH = ra3Var.h(u10Var);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new ls4(u10Var, 3);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zH2 = ra3Var.h(u10Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new ls4(u10Var, 4);
                        ra3Var.k0(objO2);
                    }
                    x83 x83Var2 = (x83) objO2;
                    Object objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = new gg1(2);
                        ra3Var.k0(objO3);
                    }
                    x83 x83Var3 = (x83) objO3;
                    Object objO4 = ra3Var.O();
                    if (objO4 == lo8Var) {
                        objO4 = new gg1(2);
                        ra3Var.k0(objO4);
                    }
                    x83 x83Var4 = (x83) objO4;
                    boolean zH3 = ra3Var.h(q05Var);
                    Object objO5 = ra3Var.O();
                    if (zH3 || objO5 == lo8Var) {
                        objO5 = new ak4(q05Var, 16);
                        ra3Var.k0(objO5);
                    }
                    r79.a(z, z2, this.X, z3, true, false, x83Var, x83Var2, x83Var3, x83Var4, (x83) objO5, ra3Var, 807100416, 6);
                    if (((y31) qz6Var.getValue()).a.c.V) {
                        ra3Var.a0(-2106979929);
                        ia9.b(mk5.U, ra3Var, 6);
                    } else {
                        ra3Var.a0(-891791477);
                    }
                    ra3Var.p(false);
                    ra3Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                lu9.j((fi7) obj6, (di7) obj7, this.Z, this.a0, (d03) obj5, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ j20(ht0 ht0Var, pq3 pq3Var, pq3 pq3Var2, ij1 ij1Var, ij1 ij1Var2, int i) {
        this.Y = ht0Var;
        this.a0 = pq3Var;
        this.V = pq3Var2;
        this.W = ij1Var;
        this.Z = ij1Var2;
        this.X = i;
    }

    public /* synthetic */ j20(ij1 ij1Var, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.W = ij1Var;
        this.Y = obj;
        this.Z = obj2;
        this.a0 = obj3;
        this.V = obj4;
        this.X = i;
    }

    public /* synthetic */ j20(lu4 lu4Var, y31 y31Var, x83 x83Var, List list, ij1 ij1Var, int i) {
        this.V = lu4Var;
        this.Y = y31Var;
        this.Z = x83Var;
        this.a0 = list;
        this.W = ij1Var;
        this.X = i;
    }

    public /* synthetic */ j20(lu4 lu4Var, y31 y31Var, n93 n93Var, z83 z83Var, x83 x83Var, int i) {
        this.V = lu4Var;
        this.Y = y31Var;
        this.W = n93Var;
        this.Z = z83Var;
        this.a0 = x83Var;
        this.X = i;
    }

    public /* synthetic */ j20(or5 or5Var, ij1 ij1Var, xg7 xg7Var, lu4 lu4Var, ij1 ij1Var2, int i) {
        this.Y = or5Var;
        this.W = ij1Var;
        this.a0 = xg7Var;
        this.V = lu4Var;
        this.Z = ij1Var2;
        this.X = i;
    }

    public /* synthetic */ j20(fi7 fi7Var, di7 di7Var, Object obj, Object obj2, d03 d03Var, int i) {
        this.Y = fi7Var;
        this.W = di7Var;
        this.Z = obj;
        this.a0 = obj2;
        this.V = d03Var;
        this.X = i;
    }
}
