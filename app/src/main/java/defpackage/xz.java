package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xz implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ xz(k21 k21Var, pg1 pg1Var, if1 if1Var, boolean z, int i) {
        this.X = k21Var;
        this.Y = pg1Var;
        this.Z = if1Var;
        this.V = z;
        this.W = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        int i2 = this.W;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                u48.a((k21) obj5, (pg1) obj4, (if1) obj3, this.V, (ra3) obj, hv9.j(1 | i2));
                break;
            case 1:
                ((Integer) obj2).getClass();
                o58.a((ih1) obj5, this.V, (lu4) obj4, (ij1) obj3, (ra3) obj, hv9.j(1 | i2));
                break;
            case 2:
                ((Integer) obj2).getClass();
                o58.g(this.V, (y31) obj5, (x83) obj4, (z83) obj3, (ra3) obj, hv9.j(1 | i2));
                break;
            case 3:
                ij1 ij1Var = (ij1) obj5;
                eh6 eh6Var = (eh6) obj4;
                qc3 qc3Var = (qc3) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var);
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
                    do4.b(ih1.a, !z, x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, i29.c(-187024899, new v4(eh6Var, i2, qc3Var, 3), ra3Var), ra3Var, 1572870, 28);
                    j33.r(6, ij1Var, ra3Var, true);
                }
                break;
            case 4:
                ((Integer) obj2).intValue();
                n39.a((lu4) obj4, this.V, (k21) obj5, (l25) obj3, (ra3) obj, hv9.j(1 | i2));
                break;
            case 5:
                ((Integer) obj2).getClass();
                lu9.d((String) obj5, (z83) obj4, (hd7) obj3, this.V, (ra3) obj, hv9.j(1 | i2));
                break;
            default:
                r93 r93Var = (r93) obj5;
                s70 s70Var = (s70) obj4;
                lu4 lu4Var = (lu4) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    r93Var.g(s70Var, Integer.valueOf(i2), Boolean.valueOf(z), lu4Var, ra3Var2, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xz(ih1 ih1Var, boolean z, lu4 lu4Var, ij1 ij1Var, int i) {
        this.X = ih1Var;
        this.V = z;
        this.Y = lu4Var;
        this.Z = ij1Var;
        this.W = i;
    }

    public /* synthetic */ xz(r93 r93Var, s70 s70Var, int i, boolean z, lu4 lu4Var) {
        this.X = r93Var;
        this.Y = s70Var;
        this.W = i;
        this.V = z;
        this.Z = lu4Var;
    }

    public /* synthetic */ xz(lu4 lu4Var, boolean z, k21 k21Var, l25 l25Var, int i) {
        this.Y = lu4Var;
        this.V = z;
        this.X = k21Var;
        this.Z = l25Var;
        this.W = i;
    }

    public /* synthetic */ xz(String str, z83 z83Var, hd7 hd7Var, boolean z, int i) {
        this.X = str;
        this.Y = z83Var;
        this.Z = hd7Var;
        this.V = z;
        this.W = i;
    }

    public /* synthetic */ xz(boolean z, y31 y31Var, x83 x83Var, z83 z83Var, int i) {
        this.V = z;
        this.X = y31Var;
        this.Y = x83Var;
        this.Z = z83Var;
        this.W = i;
    }

    public /* synthetic */ xz(boolean z, ij1 ij1Var, eh6 eh6Var, int i, qc3 qc3Var) {
        this.V = z;
        this.X = ij1Var;
        this.Y = eh6Var;
        this.W = i;
        this.Z = qc3Var;
    }
}
