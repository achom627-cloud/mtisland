package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e58 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final double[][] d = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[][] e = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};

    public static int a(double d2) {
        double d3 = (d2 + 16.0d) / 116.0d;
        double d4 = d2 > 8.0d ? d3 * d3 * d3 : d2 / 903.2962962962963d;
        double d5 = d3 * d3 * d3;
        boolean z = d5 > 0.008856451679035631d;
        double d6 = z ? d5 : d2 / 903.2962962962963d;
        if (!z) {
            d5 = d2 / 903.2962962962963d;
        }
        float[] fArr = c;
        double d7 = d6 * ((double) fArr[0]);
        double d8 = d4 * ((double) fArr[1]);
        double d9 = d5 * ((double) fArr[2]);
        double[][] dArr = e;
        double[] dArr2 = dArr[0];
        double d10 = (dArr2[2] * d9) + (dArr2[1] * d8) + (dArr2[0] * d7);
        double[] dArr3 = dArr[1];
        double d11 = (dArr3[2] * d9) + (dArr3[1] * d8) + (dArr3[0] * d7);
        double[] dArr4 = dArr[2];
        return ((b(d10) & 255) << 16) | (-16777216) | ((b(d11) & 255) << 8) | (b((dArr4[2] * d9) + (dArr4[1] * d8) + (dArr4[0] * d7)) & 255);
    }

    public static int b(double d2) {
        double d3 = d2 / 100.0d;
        int iRound = (int) Math.round((d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d);
        if (iRound < 0) {
            return 0;
        }
        if (iRound > 255) {
            return 255;
        }
        return iRound;
    }

    public static int c(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return ng1.b(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    public static float d(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final j21 e(zc3 zc3Var) {
        switch (zc3Var.ordinal()) {
            case 0:
            case 6:
                return j21.X;
            case 1:
                return j21.U;
            case 2:
                return j21.V;
            case 3:
                return j21.Y;
            case 4:
                return j21.Z;
            case 5:
                return j21.W;
            default:
                ev2.m();
                return null;
        }
    }

    public static final nv2 f(a85 a85Var) {
        a85Var.getClass();
        boolean zS0 = a85Var.s0();
        rv2 rv2VarG = g(a85Var.z0());
        gr3 gr3VarK = k(a85Var.q0());
        gr3 gr3VarK2 = k(a85Var.r0());
        pq3 pq3VarJ = j(a85Var.o0());
        pq3 pq3VarJ2 = j(a85Var.p0());
        long jE0 = a85Var.e0();
        long jG0 = a85Var.g0();
        long jF0 = a85Var.f0();
        long jH0 = a85Var.h0();
        boolean zI0 = a85Var.i0();
        boolean zK0 = a85Var.k0();
        boolean zJ0 = a85Var.j0();
        boolean zL0 = a85Var.l0();
        int iT0 = a85Var.t0();
        int iW0 = a85Var.w0();
        boolean zY0 = a85Var.y0();
        int iV0 = a85Var.v0();
        int iU0 = a85Var.u0();
        ft2 ft2Var = er3.T0;
        er3 er3Var = (er3) ft2Var.get(iU0);
        er3 er3Var2 = (er3) ft2Var.get(a85Var.x0());
        int iOrdinal = a85Var.Y().ordinal();
        xr0 xr0Var = xr0.U;
        switch (iOrdinal) {
            case 0:
            case 11:
                break;
            case 1:
                xr0Var = xr0.V;
                break;
            case 2:
                xr0Var = xr0.W;
                break;
            case 3:
                xr0Var = xr0.X;
                break;
            case 4:
                xr0Var = xr0.Y;
                break;
            case 5:
                xr0Var = xr0.Z;
                break;
            case 6:
                xr0Var = xr0.a0;
                break;
            case 7:
                xr0Var = xr0.b0;
                break;
            case 8:
                xr0Var = xr0.c0;
                break;
            case 9:
                xr0Var = xr0.d0;
                break;
            case 10:
                xr0Var = xr0.e0;
                break;
            default:
                ev2.m();
                return null;
        }
        int iOrdinal2 = a85Var.d0().ordinal();
        ur0 ur0Var = ur0.U;
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                ur0Var = ur0.V;
            } else if (iOrdinal2 == 2) {
                ur0Var = ur0.W;
            } else if (iOrdinal2 != 3) {
                ev2.m();
                return null;
            }
        }
        return new nv2(zS0, rv2VarG, gr3VarK, gr3VarK2, pq3VarJ, pq3VarJ2, jE0, jG0, jF0, jH0, zI0, zK0, zJ0, zL0, iT0, iW0, zY0, iV0, er3Var, er3Var2, xr0Var, ur0Var, a85Var.C0() ? a85Var.Z() : 1L, a85Var.D0() ? a85Var.a0() : 1L, !a85Var.b0(), !a85Var.c0(), a85Var.A0() ? a85Var.W() : 1.0f, a85Var.B0() ? a85Var.X() : 1.0f, i(a85Var.m0()), i(a85Var.n0()));
    }

    public static final rv2 g(b85 b85Var) {
        b85Var.getClass();
        int iOrdinal = b85Var.ordinal();
        rv2 rv2Var = rv2.U;
        switch (iOrdinal) {
            case 0:
                return rv2Var;
            case 1:
                return rv2.V;
            case 2:
                return rv2.W;
            case 3:
                return rv2.X;
            case 4:
                return rv2.Y;
            case 5:
                return rv2.Z;
            case 6:
                return rv2.d0;
            case 7:
                return rv2.b0;
            case 8:
                return rv2.c0;
            case 9:
                return rv2.a0;
            case 10:
                return rv2.e0;
            case 11:
                return rv2.f0;
            case 12:
                return rv2.g0;
            case 13:
                return rv2.h0;
            case 14:
                return rv2.i0;
            case 15:
                return rv2.j0;
            case 16:
                return rv2.k0;
            case 17:
                return rv2.l0;
            case 18:
                return rv2.m0;
            case 19:
                return rv2.n0;
            case 20:
                return rv2.o0;
            case 21:
                return rv2.p0;
            case 22:
                return rv2.q0;
            case 23:
                return rv2.r0;
            case 24:
                return rv2.s0;
            case 25:
                return rv2.t0;
            case 26:
                return rv2.u0;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return rv2.v0;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return rv2.w0;
            case 29:
                return rv2.x0;
            case 30:
                return rv2.y0;
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                return rv2.z0;
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                return rv2.A0;
            case 33:
                return rv2.B0;
            case 34:
                return rv2Var;
            default:
                ev2.m();
                return null;
        }
    }

    public static final xc3 h(vc3 vc3Var) {
        rc3 rc3Var;
        k1 k1Var;
        Object next;
        pv4 pv4Var;
        Object next2;
        j21 j21Var;
        boolean zB0 = vc3Var.b0();
        j21 j21VarE = e(vc3Var.m0());
        int iY = vc3Var.Y();
        String strG0 = vc3Var.g0();
        strG0.getClass();
        String strV = vc3Var.V();
        strV.getClass();
        String strW = vc3Var.W();
        strW.getClass();
        String strX = vc3Var.X();
        strX.getClass();
        switch (vc3Var.c0().ordinal()) {
            case 0:
            case 6:
                rc3Var = rc3.U;
                break;
            case 1:
                rc3Var = rc3.V;
                break;
            case 2:
                rc3Var = rc3.W;
                break;
            case 3:
                rc3Var = rc3.X;
                break;
            case 4:
                rc3Var = rc3.Y;
                break;
            case 5:
                rc3Var = rc3.Z;
                break;
            default:
                ev2.m();
                return null;
        }
        int iO0 = vc3Var.o0();
        int iQ0 = vc3Var.q0();
        int iP0 = vc3Var.p0();
        boolean zN0 = vc3Var.n0();
        boolean zL0 = vc3Var.l0();
        int iR0 = vc3Var.r0();
        String strJ0 = vc3Var.j0();
        strJ0.getClass();
        int iI0 = vc3Var.i0();
        int iOrdinal = vc3Var.S().ordinal();
        if (iOrdinal == 0) {
            k1Var = k1.U;
        } else if (iOrdinal == 1) {
            k1Var = k1.V;
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                ev2.m();
                return null;
            }
            k1Var = k1.U;
        } else {
            k1Var = k1.W;
        }
        int iK0 = vc3Var.k0();
        k1 k1Var2 = k1Var;
        int iZ = vc3Var.Z();
        int iA0 = vc3Var.a0();
        Object obj = null;
        String strH0 = vc3Var.h0();
        strH0.getClass();
        int iD0 = vc3Var.d0();
        j21 j21VarE2 = e(vc3Var.m0());
        pv4.Y.getClass();
        if (iD0 == 1) {
            pv4Var = j21VarE2 == j21.Z ? pv4.b0 : pv4.a0;
        } else {
            Iterator it = pv4.d0.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Iterator it2 = it;
                    if (((pv4) next).U != iD0) {
                        it = it2;
                    }
                } else {
                    next = null;
                }
            }
            pv4Var = (pv4) next;
            if (pv4Var == null) {
                pv4Var = pv4.Z;
            }
        }
        pv4 pv4Var2 = pv4Var;
        int iU = vc3Var.U();
        rr.V.getClass();
        Iterator it3 = rr.Z.iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                Iterator it4 = it3;
                if (((rr) next2).U != iU) {
                    it3 = it4;
                }
            } else {
                next2 = null;
            }
        }
        rr rrVar = (rr) next2;
        if (rrVar == null) {
            rrVar = rr.W;
        }
        j21 j21Var2 = j21VarE;
        long jT = vc3Var.T();
        int iE0 = vc3Var.e0();
        a55.X.getClass();
        Iterator it5 = a55.b0.iterator();
        while (true) {
            if (it5.hasNext()) {
                Object next3 = it5.next();
                j21Var = j21Var2;
                if (((a55) next3).U == iE0) {
                    obj = next3;
                } else {
                    j21Var2 = j21Var;
                }
            } else {
                j21Var = j21Var2;
            }
        }
        a55 a55Var = (a55) obj;
        if (a55Var == null) {
            a55Var = a55.WRITE;
        }
        return new xc3(zB0, j21Var, iY, strG0, strV, strW, strX, rc3Var, iO0, iQ0, iP0, zN0, zL0, iR0, strJ0, iI0, k1Var2, iK0, iZ, iA0, strH0, pv4Var2, rrVar, jT, a55Var, vc3Var.f0());
    }

    public static final jq3 i(kq3 kq3Var) {
        int iOrdinal = kq3Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return jq3.V;
            }
            if (iOrdinal == 2) {
                return jq3.X;
            }
            if (iOrdinal == 3) {
                return jq3.W;
            }
            if (iOrdinal != 4) {
                ev2.m();
                return null;
            }
        }
        return jq3.U;
    }

    public static final pq3 j(rq3 rq3Var) {
        int iOrdinal = rq3Var.ordinal();
        pq3 pq3Var = pq3.U;
        switch (iOrdinal) {
            case 0:
                return pq3Var;
            case 1:
                return pq3.V;
            case 2:
                return pq3.X;
            case 3:
                return pq3.Y;
            case 4:
                return pq3.Z;
            case 5:
                return pq3.W;
            case 6:
                return pq3.a0;
            case 7:
                return pq3.b0;
            case 8:
                return pq3.c0;
            case 9:
                return pq3.d0;
            case 10:
                return pq3Var;
            default:
                ev2.m();
                return null;
        }
    }

    public static final gr3 k(hr3 hr3Var) {
        int iOrdinal = hr3Var.ordinal();
        gr3 gr3Var = gr3.V;
        if (iOrdinal == 0) {
            return gr3Var;
        }
        if (iOrdinal == 1) {
            return gr3.U;
        }
        if (iOrdinal == 2) {
            return gr3.W;
        }
        if (iOrdinal == 3) {
            return gr3Var;
        }
        ev2.m();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    public static final vd6 l(ud6 ud6Var) {
        vr4 vr4Var;
        lt0 lt0Var;
        String str;
        bx2 bx2Var;
        Object next;
        Object next2;
        String strD0 = ud6Var.d0();
        strD0.getClass();
        boolean zE0 = ud6Var.e0();
        int iP0 = ud6Var.p0();
        int iN0 = ud6Var.n0();
        int iOrdinal = ud6Var.o0().ordinal();
        qd6 qd6Var = qd6.U;
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                qd6Var = qd6.V;
            } else if (iOrdinal != 3) {
                ev2.m();
                return null;
            }
        }
        qd6 qd6Var2 = qd6Var;
        int iV = ud6Var.V();
        int iW = ud6Var.W();
        int iU = ud6Var.U();
        int iT = ud6Var.T();
        float fR = ud6Var.R();
        float fS = ud6Var.S();
        boolean zA0 = ud6Var.a0();
        int iZ = ud6Var.Z();
        int iOrdinal2 = ud6Var.h0().ordinal();
        if (iOrdinal2 == 0) {
            vr4Var = vr4.U;
        } else if (iOrdinal2 == 1) {
            vr4Var = vr4.V;
        } else if (iOrdinal2 != 2) {
            if (iOrdinal2 != 3 && iOrdinal2 != 4) {
                ev2.m();
                return null;
            }
            vr4Var = vr4.U;
        } else {
            vr4Var = vr4.W;
        }
        float fJ0 = ud6Var.j0();
        int iOrdinal3 = ud6Var.k0().ordinal();
        if (iOrdinal3 == 0) {
            lt0Var = lt0.U;
        } else if (iOrdinal3 == 1) {
            lt0Var = lt0.V;
        } else if (iOrdinal3 == 2) {
            lt0Var = lt0.U;
        } else if (iOrdinal3 != 3) {
            if (iOrdinal3 != 4) {
                ev2.m();
                return null;
            }
            lt0Var = lt0.U;
        } else {
            lt0Var = lt0.W;
        }
        vr4 vr4Var2 = vr4Var;
        boolean zI0 = ud6Var.i0();
        int iOrdinal4 = ud6Var.Y().ordinal();
        mt0 mt0Var = mt0.U;
        if (iOrdinal4 != 0) {
            str = strD0;
            if (iOrdinal4 != 1) {
                if (iOrdinal4 == 2) {
                    mt0Var = mt0.V;
                } else if (iOrdinal4 == 3) {
                    mt0Var = mt0.W;
                } else if (iOrdinal4 != 4) {
                    ev2.m();
                    return null;
                }
            }
        } else {
            str = strD0;
        }
        int iOrdinal5 = ud6Var.c0().ordinal();
        bx2 bx2Var2 = bx2.U;
        if (iOrdinal5 != 0) {
            if (iOrdinal5 == 1) {
                bx2Var2 = bx2Var2;
            } else if (iOrdinal5 != 2) {
                if (iOrdinal5 != 3) {
                    ev2.m();
                    return null;
                }
                bx2Var2 = bx2Var2;
            } else {
                bx2Var2 = bx2.V;
            }
        }
        boolean zB0 = ud6Var.b0();
        int iX = ud6Var.X();
        te1.V.getClass();
        Iterator it = te1.a0.iterator();
        while (true) {
            if (!it.hasNext()) {
                bx2Var = bx2Var2;
                next = null;
                break;
            }
            next = it.next();
            bx2Var = bx2Var2;
            if (((te1) next).U == iX) {
                break;
            }
            bx2Var2 = bx2Var;
        }
        te1 te1Var = (te1) next;
        if (te1Var == null) {
            te1Var = te1.W;
        }
        int iM0 = ud6Var.m0();
        is4.W.getClass();
        Iterator it2 = is4.b0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            Iterator it3 = it2;
            if (((is4) next2).U == iM0) {
                break;
            }
            it2 = it3;
        }
        is4 is4Var = (is4) next2;
        if (is4Var == null) {
            is4Var = is4.MODERATE;
        }
        return new vd6(str, zE0, iP0, iN0, qd6Var2, iV, iW, iU, iT, fR, fS, zA0, iZ, vr4Var2, fJ0, lt0Var, zI0, mt0Var, bx2Var, zB0, te1Var, is4Var, ud6Var.l0(), ud6Var.f0(), ud6Var.g0(), 100663296);
    }

    public static final vr0 m(ur0 ur0Var) {
        ur0Var.getClass();
        int iOrdinal = ur0Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return vr0.W;
            }
            if (iOrdinal == 2) {
                return vr0.X;
            }
            if (iOrdinal != 3) {
                ev2.m();
                return null;
            }
        }
        return vr0.V;
    }

    public static final yr0 n(xr0 xr0Var) {
        xr0Var.getClass();
        switch (xr0Var.ordinal()) {
            case 0:
                return yr0.V;
            case 1:
                return yr0.W;
            case 2:
                return yr0.X;
            case 3:
                return yr0.Y;
            case 4:
                return yr0.Z;
            case 5:
                return yr0.a0;
            case 6:
                return yr0.b0;
            case 7:
                return yr0.c0;
            case 8:
                return yr0.d0;
            case 9:
                return yr0.e0;
            case 10:
                return yr0.f0;
            default:
                ev2.m();
                return null;
        }
    }

    public static final vc3 o(xc3 xc3Var) {
        sc3 sc3Var;
        m1 m1Var;
        xc3Var.getClass();
        uc3 uc3VarS0 = vc3.s0();
        uc3VarS0.f(xc3Var.a);
        zc3 zc3VarP = p(xc3Var.b);
        uc3VarS0.c();
        vc3.M((vc3) uc3VarS0.V, zc3VarP);
        int i = xc3Var.c;
        uc3VarS0.c();
        vc3.y(i, (vc3) uc3VarS0.V);
        String str = xc3Var.d;
        uc3VarS0.c();
        vc3.G((vc3) uc3VarS0.V, str);
        String str2 = xc3Var.e;
        uc3VarS0.c();
        vc3.v((vc3) uc3VarS0.V, str2);
        String str3 = xc3Var.f;
        uc3VarS0.c();
        vc3.w((vc3) uc3VarS0.V, str3);
        String str4 = xc3Var.g;
        uc3VarS0.c();
        vc3.x((vc3) uc3VarS0.V, str4);
        int i2 = xc3Var.i;
        uc3VarS0.c();
        vc3.O(i2, (vc3) uc3VarS0.V);
        int i3 = xc3Var.j;
        uc3VarS0.c();
        vc3.Q(i3, (vc3) uc3VarS0.V);
        int i4 = xc3Var.k;
        uc3VarS0.c();
        vc3.P(i4, (vc3) uc3VarS0.V);
        rc3 rc3Var = xc3Var.h;
        rc3Var.getClass();
        int iOrdinal = rc3Var.ordinal();
        if (iOrdinal == 0) {
            sc3Var = sc3.V;
        } else if (iOrdinal == 1) {
            sc3Var = sc3.W;
        } else if (iOrdinal == 2) {
            sc3Var = sc3.X;
        } else if (iOrdinal == 3) {
            sc3Var = sc3.Y;
        } else if (iOrdinal == 4) {
            sc3Var = sc3.Z;
        } else {
            if (iOrdinal != 5) {
                ev2.m();
                return null;
            }
            sc3Var = sc3.a0;
        }
        uc3VarS0.c();
        vc3.C((vc3) uc3VarS0.V, sc3Var);
        boolean z = xc3Var.l;
        uc3VarS0.c();
        vc3.N((vc3) uc3VarS0.V, z);
        boolean z2 = xc3Var.m;
        uc3VarS0.c();
        vc3.L((vc3) uc3VarS0.V, z2);
        int i5 = xc3Var.n;
        uc3VarS0.c();
        vc3.R(i5, (vc3) uc3VarS0.V);
        int i6 = xc3Var.p;
        uc3VarS0.c();
        vc3.I(i6, (vc3) uc3VarS0.V);
        String str5 = xc3Var.o;
        uc3VarS0.c();
        vc3.J((vc3) uc3VarS0.V, str5);
        String str6 = xc3Var.u;
        uc3VarS0.c();
        vc3.H((vc3) uc3VarS0.V, str6);
        int i7 = xc3Var.s;
        uc3VarS0.c();
        vc3.z(i7, (vc3) uc3VarS0.V);
        int i8 = xc3Var.r;
        uc3VarS0.c();
        vc3.K(i8, (vc3) uc3VarS0.V);
        k1 k1Var = xc3Var.q;
        k1Var.getClass();
        int iOrdinal2 = k1Var.ordinal();
        if (iOrdinal2 == 0) {
            m1Var = m1.V;
        } else if (iOrdinal2 == 1) {
            m1Var = m1.W;
        } else {
            if (iOrdinal2 != 2) {
                ev2.m();
                return null;
            }
            m1Var = m1.X;
        }
        uc3VarS0.c();
        vc3.s((vc3) uc3VarS0.V, m1Var);
        int i9 = xc3Var.t;
        uc3VarS0.c();
        vc3.A(i9, (vc3) uc3VarS0.V);
        int i10 = xc3Var.v.U;
        uc3VarS0.c();
        vc3.D(i10, (vc3) uc3VarS0.V);
        int i11 = xc3Var.w.U;
        uc3VarS0.c();
        vc3.u(i11, (vc3) uc3VarS0.V);
        long j = xc3Var.x;
        uc3VarS0.c();
        vc3.t((vc3) uc3VarS0.V, j);
        int i12 = xc3Var.y.U;
        uc3VarS0.c();
        vc3.E(i12, (vc3) uc3VarS0.V);
        long j2 = xc3Var.z;
        uc3VarS0.c();
        vc3.F((vc3) uc3VarS0.V, j2);
        return (vc3) uc3VarS0.a();
    }

    public static final zc3 p(j21 j21Var) {
        j21Var.getClass();
        int iOrdinal = j21Var.ordinal();
        if (iOrdinal == 0) {
            return zc3.W;
        }
        if (iOrdinal == 1) {
            return zc3.X;
        }
        if (iOrdinal == 2) {
            return zc3.a0;
        }
        if (iOrdinal == 3) {
            return zc3.V;
        }
        if (iOrdinal == 4) {
            return zc3.Y;
        }
        if (iOrdinal == 5) {
            return zc3.Z;
        }
        ev2.m();
        return null;
    }

    public static final kq3 q(jq3 jq3Var) {
        jq3Var.getClass();
        int iOrdinal = jq3Var.ordinal();
        if (iOrdinal == 0) {
            return kq3.V;
        }
        if (iOrdinal == 1) {
            return kq3.W;
        }
        if (iOrdinal == 2) {
            return kq3.Y;
        }
        if (iOrdinal == 3) {
            return kq3.X;
        }
        ev2.m();
        return null;
    }

    public static final rq3 r(pq3 pq3Var) {
        pq3Var.getClass();
        switch (pq3Var.ordinal()) {
            case 0:
                return rq3.V;
            case 1:
                return rq3.W;
            case 2:
                return rq3.a0;
            case 3:
                return rq3.X;
            case 4:
                return rq3.Y;
            case 5:
                return rq3.Z;
            case 6:
                return rq3.b0;
            case 7:
                return rq3.c0;
            case 8:
                return rq3.d0;
            case 9:
                return rq3.e0;
            default:
                ev2.m();
                return null;
        }
    }

    public static final hr3 s(gr3 gr3Var) {
        gr3Var.getClass();
        int iOrdinal = gr3Var.ordinal();
        if (iOrdinal == 0) {
            return hr3.W;
        }
        if (iOrdinal == 1) {
            return hr3.V;
        }
        if (iOrdinal == 2) {
            return hr3.X;
        }
        ev2.m();
        return null;
    }

    public static final b85 t(rv2 rv2Var) {
        rv2Var.getClass();
        switch (rv2Var.ordinal()) {
            case 0:
                return b85.V;
            case 1:
                return b85.W;
            case 2:
                return b85.X;
            case 3:
                return b85.Y;
            case 4:
                return b85.Z;
            case 5:
                return b85.a0;
            case 6:
                return b85.e0;
            case 7:
                return b85.c0;
            case 8:
                return b85.d0;
            case 9:
                return b85.b0;
            case 10:
                return b85.f0;
            case 11:
                return b85.g0;
            case 12:
                return b85.h0;
            case 13:
                return b85.i0;
            case 14:
                return b85.j0;
            case 15:
                return b85.k0;
            case 16:
                return b85.l0;
            case 17:
                return b85.m0;
            case 18:
                return b85.n0;
            case 19:
                return b85.o0;
            case 20:
                return b85.p0;
            case 21:
                return b85.q0;
            case 22:
                return b85.r0;
            case 23:
                return b85.s0;
            case 24:
                return b85.t0;
            case 25:
                return b85.u0;
            case 26:
                return b85.v0;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return b85.w0;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return b85.x0;
            case 29:
                return b85.y0;
            case 30:
                return b85.z0;
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                return b85.A0;
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                return b85.B0;
            case 33:
                return b85.C0;
            default:
                ev2.m();
                return null;
        }
    }

    public static final ud6 u(vd6 vd6Var) {
        rd6 rd6Var;
        wr4 wr4Var;
        ds4 ds4Var;
        ax2 ax2Var;
        o01 o01Var;
        vd6Var.getClass();
        td6 td6VarQ0 = ud6.q0();
        String str = vd6Var.a;
        td6VarQ0.c();
        ud6.E((ud6) td6VarQ0.V, str);
        boolean z = vd6Var.b;
        td6VarQ0.c();
        ud6.F((ud6) td6VarQ0.V, z);
        int i = vd6Var.c;
        td6VarQ0.c();
        ud6.Q((ud6) td6VarQ0.V, i);
        int i2 = vd6Var.d;
        td6VarQ0.c();
        ud6.O((ud6) td6VarQ0.V, i2);
        int iOrdinal = vd6Var.e.ordinal();
        if (iOrdinal == 0) {
            rd6Var = rd6.W;
        } else {
            if (iOrdinal != 1) {
                ev2.m();
                return null;
            }
            rd6Var = rd6.X;
        }
        td6VarQ0.c();
        ud6.P((ud6) td6VarQ0.V, rd6Var);
        int i3 = vd6Var.f;
        td6VarQ0.c();
        ud6.w((ud6) td6VarQ0.V, i3);
        int i4 = vd6Var.g;
        td6VarQ0.c();
        ud6.x((ud6) td6VarQ0.V, i4);
        int i5 = vd6Var.h;
        td6VarQ0.c();
        ud6.v((ud6) td6VarQ0.V, i5);
        int i6 = vd6Var.i;
        td6VarQ0.c();
        ud6.u((ud6) td6VarQ0.V, i6);
        float f = vd6Var.j;
        td6VarQ0.c();
        ud6.s((ud6) td6VarQ0.V, f);
        float f2 = vd6Var.k;
        td6VarQ0.c();
        ud6.t((ud6) td6VarQ0.V, f2);
        int i7 = vd6Var.m;
        td6VarQ0.c();
        ud6.A((ud6) td6VarQ0.V, i7);
        boolean z2 = vd6Var.l;
        td6VarQ0.c();
        ud6.B((ud6) td6VarQ0.V, z2);
        boolean z3 = vd6Var.q;
        td6VarQ0.c();
        ud6.J((ud6) td6VarQ0.V, z3);
        int iOrdinal2 = vd6Var.n.ordinal();
        if (iOrdinal2 == 0) {
            wr4Var = wr4.Y;
        } else if (iOrdinal2 == 1) {
            wr4Var = wr4.W;
        } else {
            if (iOrdinal2 != 2) {
                ev2.m();
                return null;
            }
            wr4Var = wr4.X;
        }
        td6VarQ0.c();
        ud6.I((ud6) td6VarQ0.V, wr4Var);
        float f3 = vd6Var.o;
        td6VarQ0.c();
        ud6.K((ud6) td6VarQ0.V, f3);
        int iOrdinal3 = vd6Var.p.ordinal();
        if (iOrdinal3 == 0) {
            ds4Var = ds4.X;
        } else if (iOrdinal3 == 1) {
            ds4Var = ds4.W;
        } else {
            if (iOrdinal3 != 2) {
                ev2.m();
                return null;
            }
            ds4Var = ds4.Y;
        }
        td6VarQ0.c();
        ud6.L((ud6) td6VarQ0.V, ds4Var);
        boolean z4 = vd6Var.q;
        td6VarQ0.c();
        ud6.J((ud6) td6VarQ0.V, z4);
        int iOrdinal4 = vd6Var.r.ordinal();
        if (iOrdinal4 == 0) {
            ax2Var = ax2.W;
        } else if (iOrdinal4 == 1) {
            ax2Var = ax2.X;
        } else {
            if (iOrdinal4 != 2) {
                ev2.m();
                return null;
            }
            ax2Var = ax2.Y;
        }
        td6VarQ0.c();
        ud6.z((ud6) td6VarQ0.V, ax2Var);
        int iOrdinal5 = vd6Var.s.ordinal();
        if (iOrdinal5 == 0) {
            o01Var = o01.W;
        } else {
            if (iOrdinal5 != 1) {
                ev2.m();
                return null;
            }
            o01Var = o01.X;
        }
        td6VarQ0.c();
        ud6.D((ud6) td6VarQ0.V, o01Var);
        boolean z5 = vd6Var.t;
        td6VarQ0.c();
        ud6.C((ud6) td6VarQ0.V, z5);
        int i8 = vd6Var.u.U;
        td6VarQ0.c();
        ud6.y((ud6) td6VarQ0.V, i8);
        int i9 = vd6Var.v.U;
        td6VarQ0.c();
        ud6.N((ud6) td6VarQ0.V, i9);
        boolean z6 = vd6Var.w;
        td6VarQ0.c();
        ud6.M((ud6) td6VarQ0.V, z6);
        boolean z7 = vd6Var.x;
        td6VarQ0.c();
        ud6.G((ud6) td6VarQ0.V, z7);
        boolean z8 = vd6Var.y;
        td6VarQ0.c();
        ud6.H((ud6) td6VarQ0.V, z8);
        return (ud6) td6VarQ0.a();
    }

    public static final pk7 v(String str) {
        int i;
        n58.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i3 = i2 * 10;
            int i4 = iDigit + i3;
            if (Integer.compareUnsigned(i4, i3) < 0) {
                return null;
            }
            i++;
            i2 = i4;
        }
        return new pk7(i2);
    }

    public static final uk7 w(String str) {
        str.getClass();
        n58.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, 10L);
                if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j2 = j * 10;
            long j3 = (((long) iDigit) & 4294967295L) + j2;
            if (Long.compareUnsigned(j3, j2) < 0) {
                return null;
            }
            i++;
            j = j3;
        }
        return new uk7(j);
    }

    public static final Object x(il6 il6Var, Object obj) {
        Object objC = il6Var.c(obj);
        if (objC instanceof b91) {
            return ((c91) t7a.f(gr2.U, new q(il6Var, obj, null, 27))).a;
        }
        return mm7.a;
    }
}
