package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tp0 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ float V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ tp0(x83 x83Var, x83 x83Var2, float f, x83 x83Var3, y00 y00Var) {
        this.W = x83Var;
        this.X = x83Var2;
        this.V = f;
        this.Y = x83Var3;
        this.Z = y00Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.W;
        switch (i) {
            case 0:
                x83 x83Var = (x83) obj6;
                final x83 x83Var2 = (x83) obj5;
                final y00 y00Var = (y00) obj4;
                vn4 vn4Var = (vn4) obj;
                nn4 nn4Var = (nn4) obj2;
                in1 in1Var = (in1) obj3;
                vn4Var.getClass();
                nn4Var.getClass();
                long j = ((ht6) ((x83) obj7).c()).a;
                int i2 = ln4.i(Float.intBitsToFloat((int) (j >> 32)));
                final int i3 = i2 < 1 ? 1 : i2;
                int i4 = ln4.i(Float.intBitsToFloat((int) (j & 4294967295L)));
                final int i5 = i4 < 1 ? 1 : i4;
                if (!((i3 >= 0) & (i5 >= 0))) {
                    xv3.a("width and height must be >= 0");
                }
                final tl5 tl5VarE = nn4Var.e(jn1.h(i3, i3, i5, i5));
                final rs1 rs1Var = (rs1) x83Var.c();
                long j2 = in1Var.a;
                int iH = in1.d(j2) ? in1.h(j2) : ln4.i(rs1Var.a + rs1Var.c);
                int iG = in1.c(j2) ? in1.g(j2) : ln4.i(rs1Var.b + rs1Var.d);
                final float fC = vn4Var.C(this.V);
                return vn4Var.p0(iH, iG, lr2.U, new z83() { // from class: wp0
                    @Override // defpackage.z83
                    public final Object n(Object obj8) {
                        sl5 sl5Var = (sl5) obj8;
                        sl5Var.getClass();
                        final rs1 rs1Var2 = rs1Var;
                        final int i6 = i3;
                        final int i7 = i5;
                        final x83 x83Var3 = x83Var2;
                        final y00 y00Var2 = y00Var;
                        final float f = fC;
                        sl5.s(sl5Var, tl5VarE, 0, 0, new z83() { // from class: mp0
                            @Override // defpackage.z83
                            public final Object n(Object obj9) {
                                y40 y40Var;
                                v66 v66Var = (v66) obj9;
                                v66Var.getClass();
                                rs1 rs1Var3 = rs1Var2;
                                float f2 = rs1Var3.c;
                                float f3 = i6;
                                float f4 = f2 / f3;
                                float f5 = rs1Var3.d;
                                float f6 = i7;
                                float f7 = f5 / f6;
                                v66Var.r(f4);
                                v66Var.s(f7);
                                v66Var.D(hz4.b(0.0f, 0.0f));
                                v66Var.F(((rs1Var3.c - (f3 * f4)) / 2.0f) + rs1Var3.a);
                                v66Var.I(((f5 - (f6 * f7)) / 2.0f) + rs1Var3.b);
                                float fB = xu9.b(((Number) x83Var3.c()).floatValue(), 0.0f, 1.0f);
                                v66Var.c(fB);
                                float fI = ln4.i((1.0f - fB) * f);
                                if (fI <= 0.5f) {
                                    y40Var = null;
                                } else {
                                    y00 y00Var3 = y00Var2;
                                    if (fI != y00Var3.U) {
                                        y00Var3.U = fI;
                                        y00Var3.V = new y40(fI, fI, 3);
                                    }
                                    y40Var = (y40) y00Var3.V;
                                }
                                v66Var.k(y40Var);
                                return mm7.a;
                            }
                        }, 4);
                        return mm7.a;
                    }
                });
            default:
                sd6 sd6Var = (sd6) obj7;
                qz6 qz6Var = (qz6) obj6;
                qz6 qz6Var2 = (qz6) obj5;
                eo2 eo2Var = (eo2) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean z = ln4.i(((float) (sd6Var.g - ((Number) qz6Var.getValue()).intValue())) / 2.0f) != ((Number) qz6Var2.getValue()).intValue();
                    lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                    float fIntValue = ((Number) qz6Var2.getValue()).intValue();
                    boolean zH = ra3Var.h(eo2Var);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new xn2(eo2Var, 0);
                        ra3Var.k0(objO);
                    }
                    z83 z83Var = (z83) objO;
                    boolean zH2 = ra3Var.h(eo2Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new wn2(eo2Var, 1);
                        ra3Var.k0(objO2);
                    }
                    q4a.b(lu4VarP, R.string.edit_screen_y_position, R.drawable.ic_move_up, R.drawable.ic_move_down, fIntValue, 0.0f, this.V, R.string.edit_screen_center, z, z83Var, (x83) objO2, ra3Var, 196614, 0);
                } else {
                    ra3Var.U();
                }
                return mm7.a;
        }
    }

    public /* synthetic */ tp0(sd6 sd6Var, qz6 qz6Var, qz6 qz6Var2, float f, eo2 eo2Var) {
        this.W = sd6Var;
        this.X = qz6Var;
        this.Y = qz6Var2;
        this.V = f;
        this.Z = eo2Var;
    }
}
