package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Arrays;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w8a {
    public static final void a(lu4 lu4Var, a01 a01Var, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        a01 a01Var2;
        ra3 ra3Var2;
        ra3Var.c0(234833277);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.f(a01Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            long jC = a01Var.c(null);
            lu4Var2 = lu4Var;
            a01Var2 = a01Var;
            ra3Var2 = ra3Var;
            lu4 lu4VarB = c2a.b(lu4Var2, a01Var2, null, ra3Var2, i2 & 126, 2);
            boolean zE = ra3Var2.e(jC);
            Object objO = ra3Var2.O();
            if (zE || objO == wk1.a) {
                objO = new v5(3, jC);
                ra3Var2.k0(objO);
            }
            o70.a(d79.b(lu4VarB, (z83) objO), ra3Var2, 0);
        } else {
            lu4Var2 = lu4Var;
            a01Var2 = a01Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, lu4Var2, a01Var2, 27);
        }
    }

    public static final void b(int i, a01 a01Var, ra3 ra3Var, hs4 hs4Var, lu4 lu4Var) {
        ra3 ra3Var2;
        hs4 hs4Var2;
        lu4 lu4Var2;
        a01 a01Var2;
        ra3Var.c0(1176222569);
        int i2 = (ra3Var.f(hs4Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            oy4 oy4VarF = kw9.f(a01Var.g, ra3Var, 0);
            ji4 ji4Var = (ji4) oy4VarF.getValue();
            x83 x83VarB = g9a.b((ji4) oy4VarF.getValue(), a01Var.j, hs4Var, ra3Var, (i2 << 6) & 896, 0);
            hs4Var2 = hs4Var;
            ui4 ui4VarF = r48.f(a01Var.c(null), ra3Var);
            lu4 lu4VarB = c2a.b(lu4Var, a01Var, null, ra3Var, (i2 >> 3) & 126, 2);
            lu4Var2 = lu4Var;
            a01Var2 = a01Var;
            ra3Var2 = ra3Var;
            q48.b(ji4Var, x83VarB, lu4VarB, ui4VarF, ra3Var2, 1073741824);
        } else {
            ra3Var2 = ra3Var;
            hs4Var2 = hs4Var;
            lu4Var2 = lu4Var;
            a01Var2 = a01Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new id0(hs4Var2, lu4Var2, a01Var2, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x0104  */
    /* JADX WARN: Code duplicated, block: B:80:0x010e  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void c(final hs4 hs4Var, final a01 a01Var, final a01 a01Var2, final ht0 ht0Var, final long j, final String str, boolean z, ra3 ra3Var, final int i, final int i2) {
        int i3;
        String str2;
        boolean z2;
        int i4;
        boolean z3;
        final boolean z4;
        m16 m16VarT;
        boolean z5;
        ht0Var.getClass();
        str.getClass();
        ra3Var.c0(1154177414);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(hs4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.e(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            str2 = str;
            i3 |= ra3Var.f(str2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            str2 = str;
        }
        int i5 = i2 & 64;
        if (i5 == 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                i3 |= ra3Var.g(z2) ? 1048576 : 524288;
            }
            i4 = i3;
            if ((599187 & i4) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i4 & 1, z3)) {
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(-994950793, new gd0(hs4Var, ht0Var, a01Var), ra3Var), i29.c(-93882858, new yg(a01Var2, ht0Var, str2, z5, j), ra3Var), ra3Var, 27648 | ((i4 >> 9) & 14));
                z4 = z5;
            } else {
                ra3Var.U();
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: hd0
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        w8a.c(hs4Var, a01Var, a01Var2, ht0Var, j, str, z4, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 1572864;
        z2 = z;
        i4 = i3;
        if ((599187 & i4) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i4 & 1, z3)) {
            if (i5 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(-994950793, new gd0(hs4Var, ht0Var, a01Var), ra3Var), i29.c(-93882858, new yg(a01Var2, ht0Var, str2, z5, j), ra3Var), ra3Var, 27648 | ((i4 >> 9) & 14));
            z4 = z5;
        } else {
            ra3Var.U();
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: hd0
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    w8a.c(hs4Var, a01Var, a01Var2, ht0Var, j, str, z4, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(int i, fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, hs4 hs4Var) {
        int i2;
        fr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(1770195981);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(hs4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            boolean zD = j89.d(ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            a01 a01VarB = fr0Var.b(context, zD, pg1Var);
            a01 a01VarC = fr0Var.c(context, zD, pg1Var);
            oy4 oy4VarC = a5a.c(qx0Var.F, ra3Var);
            jd0 jd0Var = (jd0) oy4VarC.getValue();
            long j = jd0Var != null ? jd0Var.b : 0L;
            jd0 jd0Var2 = (jd0) oy4VarC.getValue();
            String str = jd0Var2 != null ? jd0Var2.a : null;
            if (str == null) {
                str = "";
            }
            c(hs4Var, a01VarB, a01VarC, ht0Var, j, str, fr0Var.g, ra3Var, (i2 & 14) | ((i2 << 3) & 7168), 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fd0(hs4Var, fr0Var, ht0Var, i, 0);
        }
    }

    public static final Object e(w5a w5aVar, cy3 cy3Var) throws Exception {
        if (!w5aVar.e()) {
            wl0 wl0Var = new wl0(1, o6a.c(cy3Var));
            wl0Var.x();
            w5aVar.b.w(new v39(ke2.W, new q30(wl0Var)));
            w5aVar.l();
            return wl0Var.v();
        }
        Exception excC = w5aVar.c();
        if (excC != null) {
            throw excC;
        }
        if (!w5aVar.d) {
            return w5aVar.d();
        }
        throw new CancellationException("Task " + w5aVar + " was cancelled normally.");
    }

    public static final kx4 f(k84 k84Var, t84 t84Var, d80 d80Var) {
        int iMin;
        tw6 tw6Var = t84Var.U;
        tw6Var.getClass();
        s0 s0Var = os9.e(tw6Var).c;
        ty4 ty4Var = d80Var.a;
        int i = 1;
        if (!(ty4Var.W != 0) && s0Var.isEmpty()) {
            return ix3.a;
        }
        kx4 kx4Var = new kx4();
        if (d80Var.a.W != 0) {
            int i2 = ty4Var.W;
            if (i2 == 0) {
                b66.l("MutableVector is empty.");
                return null;
            }
            Object[] objArr = ty4Var.U;
            int i3 = ((t74) objArr[0]).a;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = ((t74) objArr[i4]).a;
                if (i5 < i3) {
                    i3 = i5;
                }
            }
            if (i3 < 0) {
                yv3.a("negative minIndex");
            }
            int i6 = ty4Var.W;
            if (i6 == 0) {
                b66.l("MutableVector is empty.");
                return null;
            }
            Object[] objArr2 = ty4Var.U;
            int i7 = ((t74) objArr2[0]).b;
            for (int i8 = 0; i8 < i6; i8++) {
                int i9 = ((t74) objArr2[i8]).b;
                if (i9 > i7) {
                    i7 = i9;
                }
            }
            iMin = Math.min(i7, k84Var.a() - 1);
            i = i3;
        } else {
            iMin = 0;
        }
        int iB = s0Var.b();
        for (int i10 = 0; i10 < iB; i10++) {
            s84 s84Var = (s84) s0Var.get(i10);
            int iA = g9a.a(s84Var.c, k84Var, s84Var.a);
            if ((i > iA || iA > iMin) && iA >= 0 && iA < k84Var.a()) {
                kx4Var.a(iA);
            }
        }
        if (i <= iMin) {
            while (true) {
                kx4Var.a(i);
                if (i == iMin) {
                    break;
                }
                i++;
            }
        }
        int i11 = kx4Var.b;
        if (i11 == 0) {
            return kx4Var;
        }
        int[] iArr = kx4Var.a;
        iArr.getClass();
        Arrays.sort(iArr, 0, i11);
        return kx4Var;
    }
}
