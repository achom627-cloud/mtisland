package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tv5 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;

    public /* synthetic */ tv5(lu4 lu4Var, String str, z83 z83Var, String str2, z83 z83Var2, r43 r43Var, boolean z, ty5 ty5Var, x83 x83Var, x83 x83Var2, int i) {
        this.W = lu4Var;
        this.X = str;
        this.Y = z83Var;
        this.Z = str2;
        this.a0 = z83Var2;
        this.b0 = r43Var;
        this.V = z;
        this.c0 = ty5Var;
        this.d0 = x83Var;
        this.e0 = x83Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        q05 q05Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.e0;
        Object obj4 = this.d0;
        Object obj5 = this.c0;
        Object obj6 = this.b0;
        Object obj7 = this.a0;
        Object obj8 = this.Z;
        Object obj9 = this.Y;
        Object obj10 = this.X;
        Object obj11 = this.W;
        switch (i) {
            case 0:
                vd6 vd6Var = (vd6) obj11;
                gi5 gi5Var = (gi5) obj10;
                yv5 yv5Var = (yv5) obj9;
                q05 q05Var2 = (q05) obj8;
                rt5 rt5Var = (rt5) obj7;
                ch5 ch5Var = (ch5) obj6;
                qz6 qz6Var = (qz6) obj5;
                qz6 qz6Var2 = (qz6) obj4;
                qz6 qz6Var3 = (qz6) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else if (vd6Var == null) {
                    ra3Var.a0(1511066785);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1507614873);
                    xz2 xz2Var = nt6.c;
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    float f = gn1.a;
                    ij1 ij1VarC = i29.c(1116009245, new f31(gi5Var, 2), ra3Var);
                    ij1 ij1VarC2 = i29.c(2132229372, new x07(this.V, rt5Var, ch5Var, vd6Var, qz6Var, qz6Var2, qz6Var3, gi5Var), ra3Var);
                    boolean zF = ra3Var.f(gi5Var) | ra3Var.h(vd6Var) | ra3Var.h(yv5Var) | ra3Var.h(q05Var2);
                    Object objO = ra3Var.O();
                    if (zF || objO == wk1.a) {
                        q05Var = q05Var2;
                        objO = new n7(gi5Var, vd6Var, yv5Var, q05Var, 24);
                        ra3Var.k0(objO);
                    } else {
                        q05Var = q05Var2;
                    }
                    gf5.c(xz2Var, ij1VarC, ij1VarC2, (z83) objO, false, null, i29.c(1902142584, new f31(gi5Var, 3), ra3Var), null, ra3Var, 12586374, 352);
                    cs9.a(t70.a, i29.c(1484465685, new tx0(q05Var, 11), ra3Var), ra3Var, 54);
                    ra3Var.p(true);
                    ra3Var.p(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                lu9.e((lu4) obj11, (String) obj10, (z83) obj9, (String) obj8, (z83) obj7, (r43) obj6, this.V, (ty5) obj5, (x83) obj4, (x83) obj3, (ra3) obj, hv9.j(221569));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ tv5(vd6 vd6Var, gi5 gi5Var, yv5 yv5Var, q05 q05Var, boolean z, rt5 rt5Var, ch5 ch5Var, qz6 qz6Var, qz6 qz6Var2, qz6 qz6Var3) {
        this.W = vd6Var;
        this.X = gi5Var;
        this.Y = yv5Var;
        this.Z = q05Var;
        this.V = z;
        this.a0 = rt5Var;
        this.b0 = ch5Var;
        this.c0 = qz6Var;
        this.d0 = qz6Var2;
        this.e0 = qz6Var3;
    }
}
