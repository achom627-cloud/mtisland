package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vu6 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ vu6(ez ezVar, boolean z, boolean z2, sq1 sq1Var, z83 z83Var, int i) {
        this.U = 1;
        this.X = ezVar;
        this.V = z;
        this.W = z2;
        this.Y = sq1Var;
        this.Z = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        switch (i) {
            case 0:
                pt5 pt5Var = (pt5) obj5;
                final k21 k21Var = (k21) obj4;
                final pg1 pg1Var = (pg1) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    xz2 xz2Var = nt6.c;
                    Object objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = new ri6(13);
                        ra3Var.k0(objO);
                    }
                    b30 b30Var = ro3.Z;
                    final boolean z = this.V;
                    final boolean z2 = this.W;
                    ln4.b(pt5Var, xz2Var, (z83) objO, b30Var, "sliderPreviewMode", null, i29.c(-610120796, new p93() { // from class: wu6
                        @Override // defpackage.p93
                        public final Object s(Object obj6, Object obj7, Object obj8, Object obj9) {
                            pt5 pt5Var2 = (pt5) obj7;
                            ra3 ra3Var2 = (ra3) obj8;
                            int iIntValue2 = ((Integer) obj9).intValue();
                            ((lk) obj6).getClass();
                            pt5Var2.getClass();
                            if ((iIntValue2 & 48) == 0) {
                                iIntValue2 |= ra3Var2.d(pt5Var2.ordinal()) ? 32 : 16;
                            }
                            if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
                                float f = ms9.f(pt5Var2, z);
                                lu4 lu4VarC2 = lu4VarC.c(new mt6(0.0f, f, 0.0f, f, false, 5));
                                b30 b30Var2 = ro3.Z;
                                sn4 sn4VarD = o70.d(b30Var2, false);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, lu4VarC2);
                                qk1.h.getClass();
                                ra3Var2.e0();
                                boolean z3 = ra3Var2.S;
                                e04 e04Var = u64.M0;
                                if (z3) {
                                    ra3Var2.k(e04Var);
                                } else {
                                    ra3Var2.n0();
                                }
                                xj1 xj1Var = m7a.a0;
                                t58.e(xj1Var, ra3Var2, sn4VarD);
                                xj1 xj1Var2 = m7a.Z;
                                t58.e(xj1Var2, ra3Var2, qk5VarL);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                xj1 xj1Var3 = m7a.b0;
                                t58.e(xj1Var3, ra3Var2, numValueOf);
                                t58.d(ra3Var2);
                                xj1 xj1Var4 = m7a.Y;
                                t58.e(xj1Var4, ra3Var2, lu4VarD);
                                int iOrdinal = pt5Var2.ordinal();
                                k21 k21Var2 = k21Var;
                                pg1 pg1Var2 = pg1Var;
                                boolean z4 = z2;
                                if (iOrdinal == 0) {
                                    ra3Var2.a0(166304807);
                                    xz2 xz2Var2 = nt6.c;
                                    sn4 sn4VarD2 = o70.d(b30Var2, false);
                                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                                    qk5 qk5VarL2 = ra3Var2.l();
                                    lu4 lu4VarD2 = x29.d(ra3Var2, xz2Var2);
                                    ra3Var2.e0();
                                    if (ra3Var2.S) {
                                        ra3Var2.k(e04Var);
                                    } else {
                                        ra3Var2.n0();
                                    }
                                    t58.e(xj1Var, ra3Var2, sn4VarD2);
                                    t58.e(xj1Var2, ra3Var2, qk5VarL2);
                                    hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                                    t58.e(xj1Var4, ra3Var2, lu4VarD2);
                                    g77 g77Var = k21.h1;
                                    o4a.a(true, k21Var2, pg1Var2, z4, null, 0.0f, null, ra3Var2, 24646, 224);
                                    ra3Var2.p(true);
                                    ra3Var2.p(false);
                                } else if (iOrdinal == 1) {
                                    ra3Var2.a0(166298919);
                                    g77 g77Var2 = k21.h1;
                                    ms9.a(k21Var2, pg1Var2, z4, ra3Var2, 8);
                                    ra3Var2.p(false);
                                } else {
                                    if (iOrdinal != 2) {
                                        throw j33.c(166297664, ra3Var2, false);
                                    }
                                    ra3Var2.a0(166301681);
                                    g77 g77Var3 = k21.h1;
                                    ms9.d(k21Var2, pg1Var2, z4, ra3Var2, 8);
                                    ra3Var2.p(false);
                                }
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 1600944, 32);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                dy9.b((ez) obj5, this.V, this.W, (sq1) obj4, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
            case 2:
                nx4 nx4Var = (nx4) obj5;
                ma7 ma7Var = (ma7) obj4;
                mo6 mo6Var = (mo6) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    cn2.d0.d(this.V, this.W, nx4Var, iu4.b, ma7Var, mo6Var, ra3Var2, 114822144);
                }
                break;
            default:
                qz6 qz6Var = (qz6) obj5;
                qz6 qz6Var2 = (qz6) obj4;
                qz6 qz6Var3 = (qz6) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    taa.d(this.V, this.W, ((ef1) qz6Var.getValue()).a, ((ef1) qz6Var2.getValue()).a, ((ef1) qz6Var3.getValue()).a, ra3Var3, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ vu6(pt5 pt5Var, boolean z, k21 k21Var, pg1 pg1Var, boolean z2) {
        this.U = 0;
        this.X = pt5Var;
        this.V = z;
        this.Y = k21Var;
        this.Z = pg1Var;
        this.W = z2;
    }

    public /* synthetic */ vu6(boolean z, boolean z2, Object obj, Object obj2, Object obj3, int i) {
        this.U = i;
        this.V = z;
        this.W = z2;
        this.X = obj;
        this.Y = obj2;
        this.Z = obj3;
    }
}
