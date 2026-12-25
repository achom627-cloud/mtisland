package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rr6 implements n93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ rr6(dc2 dc2Var, sd6 sd6Var, dk5 dk5Var, dt7 dt7Var, boolean z, boolean z2, ij1 ij1Var) {
        this.Z = dc2Var;
        this.a0 = sd6Var;
        this.V = dk5Var;
        this.W = dt7Var;
        this.X = z;
        this.Y = z2;
        this.b0 = ij1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.b0;
        Object obj4 = this.W;
        Object obj5 = this.V;
        Object obj6 = this.a0;
        Object obj7 = this.Z;
        switch (i) {
            case 0:
                y31 y31Var = (y31) obj7;
                pg1 pg1Var = (pg1) obj6;
                x83 x83Var = (x83) obj5;
                n93 n93Var = (n93) obj3;
                x83 x83Var2 = (x83) obj4;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    is9.b(this.X, y31Var, this.Y, true, pg1Var, null, x83Var, n93Var, x83Var2, ra3Var, (y31.c << 3) | 199680);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                x3a.f((x83) obj5, (x83) obj4, (hp0) obj7, this.X, (z83) obj6, (x83) obj3, this.Y, (ra3) obj, hv9.j(196609));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((cn2) obj7).d(this.X, this.Y, (nx4) obj6, (lu4) obj5, (ma7) obj4, (mo6) obj3, (ra3) obj, hv9.j(114822145));
                break;
            default:
                dc2 dc2Var = (dc2) obj7;
                sd6 sd6Var = (sd6) obj6;
                dk5 dk5Var = (dk5) obj5;
                dt7 dt7Var = (dt7) obj4;
                ij1 ij1Var = (ij1) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    e39.b(new gx5[]{ol1.h.a(dc2Var), xq7.d.a(sd6Var), xq7.e.a(dk5Var), xq7.f.a(dt7Var), xq7.g.a(Boolean.valueOf(this.X)), xq7.h.a(Boolean.valueOf(this.Y))}, i29.c(103479929, new g60(ij1Var, 19), ra3Var2), ra3Var2, 48);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ rr6(cn2 cn2Var, boolean z, boolean z2, nx4 nx4Var, lu4 lu4Var, ma7 ma7Var, mo6 mo6Var, int i) {
        this.Z = cn2Var;
        this.X = z;
        this.Y = z2;
        this.a0 = nx4Var;
        this.V = lu4Var;
        this.W = ma7Var;
        this.b0 = mo6Var;
    }

    public /* synthetic */ rr6(x83 x83Var, x83 x83Var2, hp0 hp0Var, boolean z, z83 z83Var, x83 x83Var3, boolean z2, int i) {
        this.V = x83Var;
        this.W = x83Var2;
        this.Z = hp0Var;
        this.X = z;
        this.a0 = z83Var;
        this.b0 = x83Var3;
        this.Y = z2;
    }

    public /* synthetic */ rr6(boolean z, y31 y31Var, boolean z2, pg1 pg1Var, x83 x83Var, n93 n93Var, x83 x83Var2) {
        this.X = z;
        this.Z = y31Var;
        this.Y = z2;
        this.a0 = pg1Var;
        this.V = x83Var;
        this.b0 = n93Var;
        this.W = x83Var2;
    }
}
