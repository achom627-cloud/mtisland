package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y48 {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static final void a(ye yeVar, lu4 lu4Var, a01 a01Var, ra3 ra3Var, int i) {
        yeVar.getClass();
        lu4Var.getClass();
        a01Var.getClass();
        ra3Var.c0(-1157872374);
        int i2 = (ra3Var.f(yeVar) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            mo6 mo6VarD = a01Var.d(ra3Var);
            if (mo6VarD == null) {
                mo6VarD = t86.a;
            }
            int i3 = i2 & 14;
            float fM = m(yeVar, a01Var.c, ra3Var, i3);
            e5a.c(yeVar, null, g0a.b(ln8.e(lu4Var, mo6VarD), fM, fM), yo1.a, null, ra3Var, i3 | 24624, 232);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new d40(yeVar, lu4Var, a01Var, i, 1);
        }
    }

    public static final void b(ye yeVar, lu4 lu4Var, a01 a01Var, ra3 ra3Var, int i) {
        yeVar.getClass();
        lu4Var.getClass();
        a01Var.getClass();
        ra3Var.c0(743726068);
        int i2 = (ra3Var.f(yeVar) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            lu4 lu4VarB = c2a.b(lu4Var, a01Var, null, ra3Var, (i2 >> 3) & 126, 2);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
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
            e5a.c(yeVar, null, g0a.b(nt6.c, 1.25f, 1.25f), yo1.b, null, ra3Var, (i2 & 14) | 25008, 232);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new d40(yeVar, lu4Var, a01Var, i, 0);
        }
    }

    public static final void c(ye yeVar, lu4 lu4Var, a01 a01Var, ra3 ra3Var, int i) {
        ck5 ck5Var;
        lu4 lu4VarB;
        long jB;
        yeVar.getClass();
        lu4Var.getClass();
        long jF = a01Var.b;
        gr3 gr3Var = a01Var.d;
        er3 er3Var = a01Var.c;
        ra3Var.c0(2030439798);
        int i2 = i | (ra3Var.f(yeVar) ? 4 : 2) | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            dk5 dk5Var = (dk5) ra3Var.j(xq7.e);
            boolean z = (i2 & 14) == 4;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = o(yeVar);
                ra3Var.k0(objO);
            }
            ye yeVar2 = (ye) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(0);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            boolean zD = ra3Var.d(((Number) oy4Var.getValue()).intValue()) | ra3Var.d(er3Var.ordinal());
            Object objO3 = ra3Var.O();
            er3 er3Var2 = er3.U;
            if (zD || objO3 == lo8Var) {
                if (er3Var != er3Var2) {
                    int iIntValue = ((Number) oy4Var.getValue()).intValue();
                    dk5Var.getClass();
                    ck5Var = new ck5(dk5.a(er3Var, iIntValue));
                } else {
                    ck5Var = null;
                }
                objO3 = ck5Var;
                ra3Var.k0(objO3);
            }
            ck5 ck5Var2 = (ck5) objO3;
            gr3 gr3Var2 = gr3.V;
            if (ck5Var2 != null) {
                if (gr3Var == gr3Var2) {
                    float f = gn1.a;
                    jB = ef1.b(0.44f, jF);
                } else {
                    jB = jF;
                }
                lu4 lu4VarD = r48.d(lu4Var, jB, ck5Var2);
                float f2 = gn1.a;
                lu4VarB = g0a.b(lu4VarD, 0.813f, 0.813f);
            } else {
                lu4VarB = lu4Var;
            }
            if (er3Var != er3Var2 && gr3Var != gr3Var2) {
                float f3 = gn1.a;
                jF = oj9.f(jF);
            }
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = new sh(oy4Var, 3);
                ra3Var.k0(objO4);
            }
            lu4 lu4VarC = ld9.c(lu4VarB, (z83) objO4);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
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
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            e5a.c(yeVar2, null, g0a.b(nt6.c, 0.88f, 0.88f), yo1.b, new o40(5, jF), ra3Var, 25008, 168);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new d40(yeVar, lu4Var, a01Var, i, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r11 - r19.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r19.a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r9 - r19.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0090, code lost:
    
        defpackage.ev2.r("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
    
        defpackage.ev2.r("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean d(defpackage.x16 r18, defpackage.x16 r19, defpackage.x16 r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = e(r3, r2, r0)
            float r5 = r2.b
            float r6 = r2.d
            float r7 = r2.a
            float r2 = r2.c
            float r8 = r0.d
            float r9 = r0.b
            float r10 = r0.c
            float r11 = r0.a
            r12 = 0
            if (r4 != 0) goto L9c
            boolean r0 = e(r3, r1, r0)
            if (r0 != 0) goto L27
            goto L9c
        L27:
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L36
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L36:
            if (r3 != r15) goto L3d
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L98
            goto L4a
        L3d:
            if (r3 != r14) goto L44
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L44:
            if (r3 != r13) goto L99
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L98
        L4a:
            if (r3 != r0) goto L4d
            goto L4f
        L4d:
            if (r3 != r15) goto L50
        L4f:
            return r18
        L50:
            if (r3 != r0) goto L57
            float r1 = r1.c
            float r1 = r11 - r1
            goto L69
        L57:
            if (r3 != r15) goto L5d
            float r1 = r1.a
            float r1 = r1 - r10
            goto L69
        L5d:
            if (r3 != r14) goto L64
            float r1 = r1.d
            float r1 = r9 - r1
            goto L69
        L64:
            if (r3 != r13) goto L94
            float r1 = r1.b
            float r1 = r1 - r8
        L69:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L71
            r1 = r16
        L71:
            if (r3 != r0) goto L75
            float r11 = r11 - r7
            goto L83
        L75:
            if (r3 != r15) goto L7a
            float r11 = r2 - r10
            goto L83
        L7a:
            if (r3 != r14) goto L7f
            float r11 = r9 - r5
            goto L83
        L7f:
            if (r3 != r13) goto L90
            float r11 = r6 - r8
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r11 = r0
        L8a:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r18
        L8f:
            return r12
        L90:
            defpackage.ev2.r(r4)
            return r12
        L94:
            defpackage.ev2.r(r4)
            return r12
        L98:
            return r18
        L99:
            defpackage.ev2.r(r4)
        L9c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y48.d(x16, x16, x16, int):boolean");
    }

    public static final boolean e(int i, x16 x16Var, x16 x16Var2) {
        if (i == 3 || i == 4) {
            return x16Var.d > x16Var2.b && x16Var.b < x16Var2.d;
        }
        if (i == 5 || i == 6) {
            return x16Var.c > x16Var2.a && x16Var.a < x16Var2.c;
        }
        ev2.r("This function should only be used for 2-D focus search");
        return false;
    }

    public static final void f(b53 b53Var, ty4 ty4Var) {
        if (!b53Var.U.h0) {
            vv3.b("visitChildren called on an unattached node");
        }
        ty4 ty4Var2 = new ty4(new ku4[16]);
        ku4 ku4Var = b53Var.U;
        ku4 ku4Var2 = ku4Var.Z;
        if (ku4Var2 == null) {
            x99.a(ty4Var2, ku4Var);
        } else {
            ty4Var2.c(ku4Var2);
        }
        while (true) {
            int i = ty4Var2.W;
            if (i == 0) {
                return;
            }
            ku4 ku4VarB = (ku4) ty4Var2.n(i - 1);
            if ((ku4VarB.X & 1024) == 0) {
                x99.a(ty4Var2, ku4VarB);
            } else {
                while (ku4VarB != null) {
                    if ((ku4VarB.W & 1024) != 0) {
                        ty4 ty4Var3 = null;
                        while (ku4VarB != null) {
                            if (ku4VarB instanceof b53) {
                                b53 b53Var2 = (b53) ku4VarB;
                                if (b53Var2.h0 && !x99.h(b53Var2).K0) {
                                    if (b53Var2.Z0().a) {
                                        ty4Var.c(b53Var2);
                                    } else {
                                        f(b53Var2, ty4Var);
                                    }
                                }
                            } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                int i2 = 0;
                                for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                    if ((ku4Var3.W & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            ku4VarB = ku4Var3;
                                        } else {
                                            if (ty4Var3 == null) {
                                                ty4Var3 = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB != null) {
                                                ty4Var3.c(ku4VarB);
                                                ku4VarB = null;
                                            }
                                            ty4Var3.c(ku4Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            ku4VarB = x99.b(ty4Var3);
                        }
                        break;
                    }
                    ku4VarB = ku4VarB.Z;
                }
            }
        }
    }

    public static final b53 g(ty4 ty4Var, x16 x16Var, int i) {
        x16 x16VarI;
        b53 b53Var = null;
        if (i == 3) {
            x16VarI = x16Var.i((x16Var.c - x16Var.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            x16VarI = x16Var.i(-((x16Var.c - x16Var.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            x16VarI = x16Var.i(0.0f, (x16Var.d - x16Var.b) + 1.0f);
        } else {
            if (i != 6) {
                ev2.r("This function should only be used for 2-D focus search");
                return null;
            }
            x16VarI = x16Var.i(0.0f, -((x16Var.d - x16Var.b) + 1.0f));
        }
        Object[] objArr = ty4Var.U;
        int i2 = ty4Var.W;
        for (int i3 = 0; i3 < i2; i3++) {
            b53 b53Var2 = (b53) objArr[i3];
            if (l0a.d(b53Var2)) {
                x16 x16VarB = l0a.b(b53Var2);
                if (j(x16VarB, x16VarI, x16Var, i)) {
                    b53Var = b53Var2;
                    x16VarI = x16VarB;
                }
            }
        }
        return b53Var;
    }

    public static final boolean h(b53 b53Var, int i, z83 z83Var) {
        x16 x16Var;
        ty4 ty4Var = new ty4(new b53[16]);
        f(b53Var, ty4Var);
        int i2 = ty4Var.W;
        if (i2 <= 1) {
            b53 b53Var2 = (b53) (i2 == 0 ? null : ty4Var.U[0]);
            if (b53Var2 != null) {
                return ((Boolean) z83Var.n(b53Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                x16 x16VarB = l0a.b(b53Var);
                float f = x16VarB.a;
                float f2 = x16VarB.b;
                x16Var = new x16(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    ev2.r("This function should only be used for 2-D focus search");
                    return false;
                }
                x16 x16VarB2 = l0a.b(b53Var);
                float f3 = x16VarB2.c;
                float f4 = x16VarB2.d;
                x16Var = new x16(f3, f4, f3, f4);
            }
            b53 b53VarG = g(ty4Var, x16Var, i);
            if (b53VarG != null) {
                return ((Boolean) z83Var.n(b53VarG)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean i(int i, ni niVar, b53 b53Var, x16 x16Var) {
        if (n(i, niVar, b53Var, x16Var)) {
            return true;
        }
        Boolean bool = (Boolean) x5a.b(b53Var, i, new d5(((n43) ((uc) x99.i(b53Var)).getFocusOwner()).f(), b53Var, x16Var, i, niVar, 5));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean j(x16 x16Var, x16 x16Var2, x16 x16Var3, int i) {
        if (!k(i, x16Var, x16Var3)) {
            return false;
        }
        if (k(i, x16Var2, x16Var3) && !d(x16Var3, x16Var, x16Var2, i)) {
            return !d(x16Var3, x16Var2, x16Var, i) && l(i, x16Var3, x16Var) < l(i, x16Var3, x16Var2);
        }
        return true;
    }

    public static final boolean k(int i, x16 x16Var, x16 x16Var2) {
        if (i == 3) {
            float f = x16Var2.c;
            float f2 = x16Var2.a;
            float f3 = x16Var.c;
            return (f > f3 || f2 >= f3) && f2 > x16Var.a;
        }
        if (i == 4) {
            float f4 = x16Var2.a;
            float f5 = x16Var2.c;
            float f6 = x16Var.a;
            return (f4 < f6 || f5 <= f6) && f5 < x16Var.c;
        }
        if (i == 5) {
            float f7 = x16Var2.d;
            float f8 = x16Var2.b;
            float f9 = x16Var.d;
            return (f7 > f9 || f8 >= f9) && f8 > x16Var.b;
        }
        if (i != 6) {
            ev2.r("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = x16Var2.b;
        float f11 = x16Var2.d;
        float f12 = x16Var.b;
        return (f10 < f12 || f11 <= f12) && f11 < x16Var.d;
    }

    public static final long l(int i, x16 x16Var, x16 x16Var2) {
        float f;
        float f2;
        float fX;
        float f3;
        float f4;
        if (i == 3) {
            f = x16Var.a;
            f2 = x16Var2.c;
        } else if (i == 4) {
            f = x16Var2.a;
            f2 = x16Var.c;
        } else if (i == 5) {
            f = x16Var.b;
            f2 = x16Var2.d;
        } else {
            if (i != 6) {
                ev2.r("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = x16Var2.b;
            f2 = x16Var.d;
        }
        float f5 = f - f2;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        long j = (long) f5;
        if (i == 3 || i == 4) {
            float f6 = x16Var.b;
            fX = uq1.x(x16Var.d, f6, 2.0f, f6);
            f3 = x16Var2.b;
            f4 = x16Var2.d;
        } else {
            if (i != 5 && i != 6) {
                ev2.r("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f7 = x16Var.a;
            fX = uq1.x(x16Var.c, f7, 2.0f, f7);
            f3 = x16Var2.a;
            f4 = x16Var2.c;
        }
        long j2 = (long) (fX - (((f4 - f3) / 2.0f) + f3));
        return (j2 * j2) + (13 * j * j);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    public static final float m(ye yeVar, er3 er3Var, ra3 ra3Var, int i) {
        Object g66Var;
        boolean z;
        boolean z2;
        er3Var.getClass();
        boolean z3 = (((i & 14) ^ 6) > 4 && ra3Var.f(yeVar)) || (i & 6) == 4;
        Object objO = ra3Var.O();
        if (z3 || objO == wk1.a) {
            if (yeVar != null) {
                try {
                    Bitmap bitmapA = g2a.a(yeVar);
                    if (bitmapA.hasAlpha()) {
                        int iMin = (int) (Math.min(bitmapA.getWidth(), bitmapA.getHeight()) * 0.04f);
                        if (iMin < 1) {
                            iMin = 1;
                        }
                        int width = (bitmapA.getWidth() - 1) - iMin;
                        int height = (bitmapA.getHeight() - 1) - iMin;
                        List listL = qz8.l(new ch5(Integer.valueOf(iMin), Integer.valueOf(iMin)), new ch5(Integer.valueOf(width), Integer.valueOf(iMin)), new ch5(Integer.valueOf(iMin), Integer.valueOf(height)), new ch5(Integer.valueOf(width), Integer.valueOf(height)));
                        if (!listL.isEmpty()) {
                            Iterator it = listL.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    ch5 ch5Var = (ch5) it.next();
                                    if (Color.alpha(bitmapA.getPixel(((Number) ch5Var.U).intValue(), ((Number) ch5Var.V).intValue())) >= 32) {
                                        z2 = false;
                                    }
                                }
                            }
                        }
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    g66Var = Boolean.valueOf(z2);
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                Object obj = Boolean.FALSE;
                if (g66Var instanceof g66) {
                    g66Var = obj;
                }
                if (((Boolean) g66Var).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            objO = Boolean.valueOf(z);
            ra3Var.k0(objO);
        }
        return (!((Boolean) objO).booleanValue() || (er3Var == er3.W || er3Var == er3.U)) ? 1.0f : 1.3f;
    }

    public static final boolean n(int i, ni niVar, b53 b53Var, x16 x16Var) {
        b53 b53VarG;
        ty4 ty4Var = new ty4(new b53[16]);
        if (!b53Var.U.h0) {
            vv3.b("visitChildren called on an unattached node");
        }
        ty4 ty4Var2 = new ty4(new ku4[16]);
        ku4 ku4Var = b53Var.U;
        ku4 ku4Var2 = ku4Var.Z;
        if (ku4Var2 == null) {
            x99.a(ty4Var2, ku4Var);
        } else {
            ty4Var2.c(ku4Var2);
        }
        while (true) {
            int i2 = ty4Var2.W;
            if (i2 == 0) {
                break;
            }
            ku4 ku4VarB = (ku4) ty4Var2.n(i2 - 1);
            if ((ku4VarB.X & 1024) == 0) {
                x99.a(ty4Var2, ku4VarB);
            } else {
                while (ku4VarB != null) {
                    if ((ku4VarB.W & 1024) != 0) {
                        ty4 ty4Var3 = null;
                        while (ku4VarB != null) {
                            if (ku4VarB instanceof b53) {
                                b53 b53Var2 = (b53) ku4VarB;
                                if (b53Var2.h0) {
                                    ty4Var.c(b53Var2);
                                }
                            } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                int i3 = 0;
                                for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                    if ((ku4Var3.W & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            ku4VarB = ku4Var3;
                                        } else {
                                            if (ty4Var3 == null) {
                                                ty4Var3 = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB != null) {
                                                ty4Var3.c(ku4VarB);
                                                ku4VarB = null;
                                            }
                                            ty4Var3.c(ku4Var3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            ku4VarB = x99.b(ty4Var3);
                        }
                        break;
                    }
                    ku4VarB = ku4VarB.Z;
                }
            }
        }
        while (ty4Var.W != 0 && (b53VarG = g(ty4Var, x16Var, i)) != null) {
            if (b53VarG.Z0().a) {
                return ((Boolean) niVar.n(b53VarG)).booleanValue();
            }
            if (i(i, niVar, b53VarG, x16Var)) {
                return true;
            }
            ty4Var.m(b53VarG);
        }
        return false;
    }

    public static final ye o(ye yeVar) {
        Object g66Var;
        int iMax;
        yeVar.getClass();
        try {
            Bitmap bitmapA = g2a.a(yeVar);
            if (bitmapA.getConfig() == Bitmap.Config.HARDWARE) {
                bitmapA = bitmapA.copy(Bitmap.Config.ARGB_8888, false);
                bitmapA.getClass();
            }
            Bitmap bitmap = bitmapA;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int i = -1;
            int i2 = -1;
            int i3 = width;
            int i4 = height;
            for (int i5 = 0; i5 < height; i5++) {
                for (int i6 = 0; i6 < width; i6++) {
                    if ((iArr[(i5 * width) + i6] >>> 24) > 24) {
                        if (i6 < i3) {
                            i3 = i6;
                        }
                        if (i6 > i) {
                            i = i6;
                        }
                        if (i5 < i4) {
                            i4 = i5;
                        }
                        if (i5 > i2) {
                            i2 = i5;
                        }
                    }
                }
            }
            if (i >= 0 && (iMax = (int) (Math.max((i - i3) + 1, (i2 - i4) + 1) / 0.8333333f)) < Math.max(width, height)) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                float f = iMax / 2.0f;
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, f - (((i3 + i) + 1) / 2.0f), f - (((i4 + i2) + 1) / 2.0f), (Paint) null);
                g66Var = new ye(bitmapCreateBitmap);
            } else {
                g66Var = yeVar;
            }
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        Object obj = yeVar;
        if (!(g66Var instanceof g66)) {
            obj = g66Var;
        }
        return (ye) obj;
    }

    public static final Boolean p(int i, ni niVar, b53 b53Var, x16 x16Var) {
        int iOrdinal = b53Var.c1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b53 b53VarC = l0a.c(b53Var);
                if (b53VarC == null) {
                    ev2.r("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = b53VarC.c1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolP = p(i, niVar, b53VarC, x16Var);
                        if (!oz3.d(boolP, Boolean.FALSE)) {
                            return boolP;
                        }
                        if (x16Var == null) {
                            if (b53VarC.c1() != x43.V) {
                                ev2.r("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            b53 b53VarA = l0a.a(b53VarC);
                            if (b53VarA == null) {
                                ev2.r("ActiveParent must have a focusedChild");
                                return null;
                            }
                            x16Var = l0a.b(b53VarA);
                        }
                        return Boolean.valueOf(i(i, niVar, b53Var, x16Var));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            ev2.m();
                            return null;
                        }
                        ev2.r("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (x16Var == null) {
                    x16Var = l0a.b(b53VarC);
                }
                return Boolean.valueOf(i(i, niVar, b53Var, x16Var));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ev2.m();
                    return null;
                }
                if (b53Var.Z0().a) {
                    return (Boolean) niVar.n(b53Var);
                }
                return x16Var == null ? Boolean.valueOf(h(b53Var, i, niVar)) : Boolean.valueOf(n(i, niVar, b53Var, x16Var));
            }
        }
        return Boolean.valueOf(h(b53Var, i, niVar));
    }
}
