package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x21 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ pg1 V;
    public final /* synthetic */ x6 W;
    public final /* synthetic */ qz6 X;

    public /* synthetic */ x21(pg1 pg1Var, x6 x6Var, qz6 qz6Var, int i) {
        this.U = i;
        this.V = pg1Var;
        this.W = x6Var;
        this.X = qz6Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.X;
        x6 x6Var = this.W;
        pg1 pg1Var = this.V;
        switch (i) {
            case 0:
                k21 k21Var = (k21) obj2;
                ra3 ra3Var = (ra3) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                k21Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 32 : 16;
                }
                if (ra3Var.R(iIntValue & 1, (iIntValue & 145) != 144)) {
                    e39.a(lp5.a.a(Boolean.TRUE), i29.c(-1488053942, new vq3(k21Var, pg1Var, x6Var, qz6Var), ra3Var), ra3Var, 56);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            default:
                k21 k21Var2 = (k21) obj2;
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                k21Var2.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= (iIntValue2 & 64) == 0 ? ra3Var2.f(k21Var2) : ra3Var2.h(k21Var2) ? 32 : 16;
                }
                int i2 = iIntValue2;
                if (ra3Var2.R(i2 & 1, (i2 & 145) != 144)) {
                    boolean zE = ra3Var2.e(k21Var2.u) | ra3Var2.f(pg1Var);
                    Object objO = ra3Var2.O();
                    lo8 lo8Var = wk1.a;
                    if (zE || objO == lo8Var) {
                        objO = pg1Var.d(Long.valueOf(k21Var2.u));
                        ra3Var2.k0(objO);
                    }
                    hf1 hf1Var = (hf1) objO;
                    vm0.a();
                    lj7 lj7VarF = u2a.f(350, 0, null, 6);
                    zn5 zn5Var = new zn5(((ef1) at6.b(hf1Var.c(((n31) qz6Var.getValue()).b), lj7VarF, null, ra3Var2, 0, 12).getValue()).a, ((ef1) at6.b(hf1Var.d(((n31) qz6Var.getValue()).b), lj7VarF, null, ra3Var2, 0, 12).getValue()).a, ((ef1) at6.b(hf1Var.b(((n31) qz6Var.getValue()).b), lj7VarF, null, ra3Var2, 0, 12).getValue()).a);
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = new gg1(2);
                        ra3Var2.k0(objO2);
                    }
                    x83 x83Var = (x83) objO2;
                    Object objO3 = ra3Var2.O();
                    if (objO3 == lo8Var) {
                        objO3 = new gg1(2);
                        ra3Var2.k0(objO3);
                    }
                    x83 x83Var2 = (x83) objO3;
                    Object objO4 = ra3Var2.O();
                    if (objO4 == lo8Var) {
                        objO4 = new gg1(2);
                        ra3Var2.k0(objO4);
                    }
                    x83 x83Var3 = (x83) objO4;
                    Object objO5 = ra3Var2.O();
                    if (objO5 == lo8Var) {
                        objO5 = new gg1(2);
                        ra3Var2.k0(objO5);
                    }
                    tm5 tm5Var = new tm5(false, x83Var, x83Var2, x83Var3, (x83) objO5, null, null, true, true);
                    yp5 yp5Var = new yp5(mz4.U, "", "", true, "Spotify", R.drawable.ic_small_spotify, p6a.c(R.string.add_player_song_name, ra3Var2), p6a.c(R.string.add_player_album_name, ra3Var2));
                    ao5 ao5Var = new ao5();
                    int iOrdinal = k21Var2.S0.ordinal();
                    if (iOrdinal == 0) {
                        ra3Var2.a0(1953223924);
                        lu4 lu4VarE = nt6.e(iu4.b, 124.0f);
                        Object objO6 = ra3Var2.O();
                        if (objO6 == lo8Var) {
                            objO6 = new c60(16);
                            ra3Var2.k0(objO6);
                        }
                        z83 z83Var = (z83) objO6;
                        boolean zH = ra3Var2.h(x6Var);
                        Object objO7 = ra3Var2.O();
                        if (zH || objO7 == lo8Var) {
                            objO7 = new w21(x6Var, 10);
                            ra3Var2.k0(objO7);
                        }
                        g77 g77Var = k21.h1;
                        pg9.a(lu4VarE, k21Var2, tm5Var, yp5Var, ao5Var, zn5Var, 32.0f, false, 20.0f, 20.0f, 20.0f, 1000, 1000, z83Var, (x83) objO7, ra3Var2, (i2 & 112) | 14189120, 3504);
                        ra3Var2.p(false);
                    } else {
                        if (iOrdinal != 1) {
                            throw j33.c(1953221993, ra3Var2, false);
                        }
                        ra3Var2.a0(1953244074);
                        Object objO8 = ra3Var2.O();
                        if (objO8 == lo8Var) {
                            objO8 = new ib4(5);
                            ra3Var2.k0(objO8);
                        }
                        cp5 cp5Var = new cp5(26400L, 120000L, (z83) objO8);
                        Object objO9 = ra3Var2.O();
                        if (objO9 == lo8Var) {
                            objO9 = new c60(18);
                            ra3Var2.k0(objO9);
                        }
                        g77 g77Var2 = k21.h1;
                        yd9.b(k21Var2, cp5Var, tm5Var, yp5Var, ao5Var, zn5Var, false, 20.0f, 20.0f, 1000, 1000, (z83) objO9, ra3Var2, ((i2 >> 3) & 14) | 806912584, 54);
                        ra3Var2.p(false);
                    }
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
        }
    }
}
