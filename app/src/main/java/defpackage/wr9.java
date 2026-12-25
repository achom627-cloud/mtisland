package defpackage;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wr9 {
    public static final x16 a = new x16(0.0f, 0.0f, 10.0f, 10.0f);
    public static final /* synthetic */ int b = 0;

    public static final float a(float f, float f2) {
        float fAbs = Math.abs(f);
        if (fAbs == 0.0f || f2 <= 0.0f) {
            return 0.0f;
        }
        float f3 = (1.0f - (1.0f / (((fAbs * 0.35f) / f2) + 1.0f))) * f2;
        return f > 0.0f ? f3 : -f3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027c  */
    /* JADX WARN: Code duplicated, block: B:105:0x028a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x028c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0160 A[PHI: r2
      0x0160: PHI (r2v16 boolean) = (r2v10 boolean), (r2v17 boolean) binds: [B:43:0x015e, B:39:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x01da  */
    /* JADX WARN: Code duplicated, block: B:76:0x020d  */
    /* JADX WARN: Code duplicated, block: B:77:0x020f  */
    /* JADX WARN: Code duplicated, block: B:80:0x022c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0235  */
    /* JADX WARN: Code duplicated, block: B:86:0x023b A[PHI: r5
      0x023b: PHI (r5v18 boolean) = (r5v16 boolean), (r5v19 boolean) binds: [B:85:0x0239, B:81:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x023d  */
    /* JADX WARN: Code duplicated, block: B:90:0x024a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0250  */
    /* JADX WARN: Code duplicated, block: B:98:0x0273  */
    public static final lu4 b(yp2 yp2Var, x83 x83Var, boolean z, ra3 ra3Var, int i, int i2) {
        boolean z2;
        lj ljVar;
        boolean z3;
        boolean z4;
        boolean zC;
        Object objO;
        lj ljVar2;
        lj ljVar3;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean zC2;
        Object objO2;
        yp2Var.getClass();
        x83Var.getClass();
        float f = (i2 & 32) != 0 ? 2.0f : 0.0f;
        float f2 = (i2 & 64) == 0 ? 0.0f : 2.0f;
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        float fC = dc2Var.C(f);
        float fC2 = dc2Var.C(f2);
        Object objO3 = ra3Var.O();
        oj7 oj7Var = hv9.f;
        Object obj = wk1.a;
        if (objO3 == obj) {
            objO3 = new lj(new p95(0L), oj7Var, null, 12);
            ra3Var.k0(objO3);
        }
        lj ljVar4 = (lj) objO3;
        Object objO4 = ra3Var.O();
        if (objO4 == obj) {
            objO4 = new lj(new p95(0L), oj7Var, null, 12);
            ra3Var.k0(objO4);
        }
        lj ljVar5 = (lj) objO4;
        oy4 oy4VarN = a5a.n(x83Var, ra3Var);
        Object objO5 = ra3Var.O();
        if (objO5 == obj) {
            objO5 = pk4.a(0.0f);
            ra3Var.k0(objO5);
        }
        lj ljVar6 = (lj) objO5;
        Object objO6 = ra3Var.O();
        if (objO6 == obj) {
            objO6 = pk4.a(0.0f);
            ra3Var.k0(objO6);
        }
        lj ljVar7 = (lj) objO6;
        Object[] objArr = {yp2Var, 250, Float.valueOf(0.8f), Float.valueOf(150.0f)};
        int i3 = (i & 112) ^ 48;
        boolean zH = ((i3 > 32 && ra3Var.f(yp2Var)) || (i & 48) == 32) | ra3Var.h(ljVar6) | ra3Var.d(250) | ra3Var.h(ljVar7) | ra3Var.c(0.8f) | ra3Var.c(150.0f);
        Object objO7 = ra3Var.O();
        if (zH || objO7 == obj) {
            z2 = true;
            Object cz1Var = new cz1(yp2Var, ljVar6, ljVar7, (rp1) null, 8);
            ljVar = ljVar6;
            ra3Var.k0(cz1Var);
            objO7 = cz1Var;
        } else {
            ljVar = ljVar6;
            z2 = true;
        }
        f79.f(objArr, (n93) objO7, ra3Var);
        lj ljVar8 = ljVar;
        Object[] objArr2 = {yp2Var, Boolean.valueOf(z2), Float.valueOf(fC), Float.valueOf(fC2), Float.valueOf(0.35f), Float.valueOf(0.3f), Float.valueOf(65.0f), Float.valueOf(0.65f)};
        if (((i & 7168) ^ 3072) > 2048) {
            z3 = z2;
            if (ra3Var.g(z3)) {
                z4 = z3;
            }
            zC = z4 | (((i3 > 32 || !ra3Var.f(yp2Var)) && (i & 48) != 32) ? false : z3) | ra3Var.c(65.0f) | ra3Var.f(oy4VarN) | ra3Var.h(ljVar8) | ra3Var.c(fC) | (((((234881024 & i) ^ 100663296) > 67108864 || !ra3Var.c(0.35f)) && (i & 100663296) != 67108864) ? false : z3) | ra3Var.c(fC2) | ra3Var.c(0.3f) | ra3Var.h(ljVar4) | ra3Var.h(ljVar5) | ra3Var.c(0.65f);
            objO = ra3Var.O();
            if (!zC || objO == obj) {
                Object xp2Var = new xp2(fC, fC2, ljVar4, ljVar5, ljVar8, null, yp2Var, oy4VarN);
                ljVar2 = ljVar4;
                ljVar3 = ljVar5;
                ra3Var.k0(xp2Var);
                objO = xp2Var;
            } else {
                ljVar2 = ljVar4;
                ljVar3 = ljVar5;
            }
            f79.f(objArr2, (n93) objO, ra3Var);
            if (((i & 896) ^ 384) <= 256 && ra3Var.f(x83Var)) {
                z5 = z3;
            } else if ((i & 384) == 256) {
                z5 = z3;
            } else {
                z5 = false;
            }
            boolean zH2 = z5 | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | ra3Var.h(ljVar7);
            if (((57344 & i) ^ 24576) > 16384) {
                z6 = z;
                if (!ra3Var.g(z6)) {
                    z7 = z3;
                }
                zC2 = zH2 | z7 | (((((458752 & i) ^ 196608) > 131072 || !ra3Var.g(z3)) && (i & 196608) != 131072) ? false : z3) | ra3Var.c(0.4f) | ra3Var.c(0.03f) | (((((1879048192 & i) ^ 805306368) <= 536870912 && ra3Var.c(0.15f)) || (i & 805306368) == 536870912) ? z3 : false);
                objO2 = ra3Var.O();
                if (zC2 || objO2 == obj) {
                    Object qp2Var = new qp2(x83Var, ljVar2, ljVar3, ljVar7, z6);
                    ra3Var.k0(qp2Var);
                    objO2 = qp2Var;
                }
                return j89.b(iu4.b, (z83) objO2);
            }
            z6 = z;
            if ((i & 24576) == 16384) {
                z7 = z3;
            } else {
                z7 = false;
            }
            zC2 = zH2 | z7 | (((((458752 & i) ^ 196608) > 131072 || !ra3Var.g(z3)) && (i & 196608) != 131072) ? false : z3) | ra3Var.c(0.4f) | ra3Var.c(0.03f) | (((((1879048192 & i) ^ 805306368) <= 536870912 && ra3Var.c(0.15f)) || (i & 805306368) == 536870912) ? z3 : false);
            objO2 = ra3Var.O();
            if (zC2) {
                Object qp2Var2 = new qp2(x83Var, ljVar2, ljVar3, ljVar7, z6);
                ra3Var.k0(qp2Var2);
                objO2 = qp2Var2;
            } else {
                Object qp2Var3 = new qp2(x83Var, ljVar2, ljVar3, ljVar7, z6);
                ra3Var.k0(qp2Var3);
                objO2 = qp2Var3;
            }
            return j89.b(iu4.b, (z83) objO2);
        }
        z3 = z2;
        if ((i & 3072) == 2048) {
            z4 = z3;
        } else {
            z4 = false;
        }
        zC = z4 | (((i3 > 32 || !ra3Var.f(yp2Var)) && (i & 48) != 32) ? false : z3) | ra3Var.c(65.0f) | ra3Var.f(oy4VarN) | ra3Var.h(ljVar8) | ra3Var.c(fC) | (((((234881024 & i) ^ 100663296) > 67108864 || !ra3Var.c(0.35f)) && (i & 100663296) != 67108864) ? false : z3) | ra3Var.c(fC2) | ra3Var.c(0.3f) | ra3Var.h(ljVar4) | ra3Var.h(ljVar5) | ra3Var.c(0.65f);
        objO = ra3Var.O();
        if (zC) {
            Object xp2Var2 = new xp2(fC, fC2, ljVar4, ljVar5, ljVar8, null, yp2Var, oy4VarN);
            ljVar2 = ljVar4;
            ljVar3 = ljVar5;
            ra3Var.k0(xp2Var2);
            objO = xp2Var2;
        } else {
            Object xp2Var3 = new xp2(fC, fC2, ljVar4, ljVar5, ljVar8, null, yp2Var, oy4VarN);
            ljVar2 = ljVar4;
            ljVar3 = ljVar5;
            ra3Var.k0(xp2Var3);
            objO = xp2Var3;
        }
        f79.f(objArr2, (n93) objO, ra3Var);
        if (((i & 896) ^ 384) <= 256) {
        }
        if ((i & 384) == 256) {
            z5 = z3;
        } else {
            z5 = false;
        }
        boolean zH3 = z5 | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | ra3Var.h(ljVar7);
        if (((57344 & i) ^ 24576) > 16384) {
            z6 = z;
            if (!ra3Var.g(z6)) {
                z7 = z3;
            }
            zC2 = zH3 | z7 | (((((458752 & i) ^ 196608) > 131072 || !ra3Var.g(z3)) && (i & 196608) != 131072) ? false : z3) | ra3Var.c(0.4f) | ra3Var.c(0.03f) | (((((1879048192 & i) ^ 805306368) <= 536870912 && ra3Var.c(0.15f)) || (i & 805306368) == 536870912) ? z3 : false);
            objO2 = ra3Var.O();
            if (zC2) {
                Object qp2Var4 = new qp2(x83Var, ljVar2, ljVar3, ljVar7, z6);
                ra3Var.k0(qp2Var4);
                objO2 = qp2Var4;
            } else {
                Object qp2Var5 = new qp2(x83Var, ljVar2, ljVar3, ljVar7, z6);
                ra3Var.k0(qp2Var5);
                objO2 = qp2Var5;
            }
            return j89.b(iu4.b, (z83) objO2);
        }
        z6 = z;
        if ((i & 24576) == 16384) {
            z7 = z3;
        } else {
            z7 = false;
        }
        zC2 = zH3 | z7 | (((((458752 & i) ^ 196608) > 131072 || !ra3Var.g(z3)) && (i & 196608) != 131072) ? false : z3) | ra3Var.c(0.4f) | ra3Var.c(0.03f) | (((((1879048192 & i) ^ 805306368) <= 536870912 && ra3Var.c(0.15f)) || (i & 805306368) == 536870912) ? z3 : false);
        objO2 = ra3Var.O();
        if (zC2) {
            Object qp2Var6 = new qp2(x83Var, ljVar2, ljVar3, ljVar7, z6);
            ra3Var.k0(qp2Var6);
            objO2 = qp2Var6;
        } else {
            Object qp2Var7 = new qp2(x83Var, ljVar2, ljVar3, ljVar7, z6);
            ra3Var.k0(qp2Var7);
            objO2 = qp2Var7;
        }
        return j89.b(iu4.b, (z83) objO2);
    }

    public static final lx4 c(vk6 vk6Var, z83 z83Var) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            sk6 sk6VarA = vk6Var.a();
            u64 u64Var = sk6VarA.c;
            if (u64Var.J() && u64Var.I()) {
                x16 x16VarG = sk6VarA.g();
                lx4 lx4Var = new lx4(48);
                zm4 zm4Var = new zm4(12);
                zm4Var.I(j6a.d(x16VarG));
                f(z83Var, new zm4(12), zm4Var, lx4Var, sk6VarA, sk6VarA);
                return lx4Var;
            }
            lx4 lx4Var2 = kx3.a;
            lx4Var2.getClass();
            return lx4Var2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void d(z83 z83Var, zm4 zm4Var, zm4 zm4Var2, lx4 lx4Var, sk6 sk6Var, sk6 sk6Var2) {
        zm4 zm4Var3 = zm4Var;
        Region region = (Region) zm4Var3.U;
        zm4 zm4Var4 = zm4Var2;
        Region region2 = (Region) zm4Var4.U;
        u64 u64Var = sk6Var2.c;
        u64 u64Var2 = sk6Var2.c;
        if (!u64Var.J() || !u64Var2.I() || region2.isEmpty()) {
            if (sk6Var2.o()) {
                e(lx4Var, sk6Var, sk6Var2);
                return;
            }
            return;
        }
        x16 x16VarM = sk6Var2.m();
        if (x16VarM.g()) {
            Object objF = sk6Var2.f();
            if (objF == null) {
                bw3 bw3Var = (bw3) u64Var2.z0.d;
                x16VarM = g8a.d(bw3Var).Q(bw3Var, false);
            } else {
                ku4 ku4Var = ((ku4) objF).U;
                Object objG = sk6Var2.d.U.g(mk6.b);
                if (objG == null) {
                    objG = null;
                }
                x16VarM = o1a.a(ku4Var, objG != null, false);
            }
        }
        px3 px3VarD = j6a.d(x16VarM);
        zm4Var3.I(px3VarD);
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i = sk6Var2.f;
            sk6 sk6Var3 = sk6Var;
            if (i == sk6Var3.f) {
                i = -1;
            }
            Rect bounds = region.getBounds();
            uk6 uk6Var = new uk6(sk6Var2, new px3(bounds.left, bounds.top, bounds.right, bounds.bottom));
            lx4 lx4Var2 = lx4Var;
            lx4Var2.i(i, uk6Var);
            List listI = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
            int size = listI.size() - 1;
            while (-1 < size) {
                if (!((Boolean) z83Var.n(listI.get(size))).booleanValue()) {
                    d(z83Var, zm4Var3, zm4Var4, lx4Var2, sk6Var3, (sk6) listI.get(size));
                }
                size--;
                zm4Var3 = zm4Var;
                zm4Var4 = zm4Var2;
                lx4Var2 = lx4Var;
                sk6Var3 = sk6Var;
            }
            if (h(sk6Var2)) {
                region2.op(px3VarD.a, px3VarD.b, px3VarD.c, px3VarD.d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void e(lx4 lx4Var, sk6 sk6Var, sk6 sk6Var2) {
        u64 u64Var;
        sk6 sk6VarL = sk6Var2.l();
        x16 x16VarG = (sk6VarL == null || (u64Var = sk6VarL.c) == null || !u64Var.J()) ? a : sk6VarL.g();
        int i = sk6Var2.f;
        if (i == sk6Var.f) {
            i = -1;
        }
        lx4Var.i(i, new uk6(sk6Var2, j6a.d(x16VarG)));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x015b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0165  */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Code duplicated, block: B:83:0x0178  */
    public static final void f(z83 z83Var, zm4 zm4Var, zm4 zm4Var2, lx4 lx4Var, sk6 sk6Var, sk6 sk6Var2) {
        int size;
        boolean z;
        x16 x16VarA;
        z83 z83Var2 = z83Var;
        sk6 sk6Var3 = sk6Var;
        int i = sk6Var3.f;
        Region region = (Region) zm4Var.U;
        zm4 zm4Var3 = zm4Var2;
        Region region2 = (Region) zm4Var3.U;
        u64 u64Var = sk6Var2.c;
        nk6 nk6Var = sk6Var2.d;
        u64 u64Var2 = sk6Var2.c;
        int i2 = sk6Var2.f;
        boolean z2 = (u64Var.J() && u64Var2.I()) ? false : true;
        if (!region2.isEmpty() || i2 == i) {
            if (!z2 || sk6Var2.o()) {
                px3 px3VarD = j6a.d(sk6Var2.m());
                zm4Var.I(px3VarD);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (sk6Var2.o()) {
                        e(lx4Var, sk6Var, sk6Var2);
                        return;
                    } else {
                        if (i2 == -1) {
                            Rect bounds = region.getBounds();
                            lx4Var.i(i2, new uk6(sk6Var2, new px3(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                lx4Var.i(i2, new uk6(sk6Var2, new px3(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listI = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                if (nk6Var.W) {
                    sk6 sk6VarL = sk6Var2.l();
                    while (true) {
                        if (sk6VarL == null) {
                            sk6VarL = null;
                            break;
                        }
                        hy4 hy4Var = sk6VarL.d.U;
                        if (hy4Var.c(wk6.w) || hy4Var.c(wk6.v)) {
                            break;
                        } else {
                            sk6VarL = sk6VarL.l();
                        }
                    }
                    if (sk6VarL == null) {
                        z = false;
                    } else {
                        z35 z35VarD = sk6Var2.d();
                        if (z35VarD == null) {
                            z35VarD = null;
                        } else {
                            if (!z35VarD.f1().h0) {
                                z35VarD = null;
                            }
                            if (z35VarD == null) {
                                z35VarD = null;
                            }
                        }
                        z35 z35VarD2 = sk6VarL.d();
                        if (z35VarD2 == null) {
                            z35VarD2 = null;
                        } else {
                            if (!z35VarD2.f1().h0) {
                                z35VarD2 = null;
                            }
                            if (z35VarD2 == null) {
                                z35VarD2 = null;
                            }
                        }
                        if (z35VarD == null || z35VarD2 == null) {
                            z = false;
                        } else {
                            x16 x16VarQ = z35VarD2.Q(z35VarD, false);
                            z = !x16VarQ.equals(x16VarQ.f(nv9.c(0L, m6a.f(z35VarD2.W))));
                        }
                    }
                    if (z) {
                        zm4 zm4Var4 = new zm4(12);
                        Object objF = sk6Var2.f();
                        if (objF == null) {
                            bw3 bw3Var = (bw3) u64Var2.z0.d;
                            x16VarA = g8a.d(bw3Var).Q(bw3Var, false);
                        } else {
                            ku4 ku4Var = ((ku4) objF).U;
                            Object objG = nk6Var.U.g(mk6.b);
                            x16VarA = o1a.a(ku4Var, (objG == null ? null : objG) != null, false);
                        }
                        zm4Var4.I(j6a.d(x16VarA));
                        int size2 = listI.size() - 1;
                        while (-1 < size2) {
                            if (!((Boolean) z83Var2.n(listI.get(size2))).booleanValue()) {
                                d(z83Var2, new zm4(12), zm4Var4, lx4Var, sk6Var3, (sk6) listI.get(size2));
                            }
                            size2--;
                            sk6Var3 = sk6Var;
                        }
                    } else {
                        size = listI.size() - 1;
                        while (-1 < size) {
                            if (((Boolean) z83Var2.n(listI.get(size))).booleanValue()) {
                                f(z83Var2, zm4Var, zm4Var3, lx4Var, sk6Var, (sk6) listI.get(size));
                            }
                            size--;
                            z83Var2 = z83Var;
                            zm4Var3 = zm4Var2;
                        }
                    }
                } else {
                    size = listI.size() - 1;
                    while (-1 < size) {
                        if (((Boolean) z83Var2.n(listI.get(size))).booleanValue()) {
                            f(z83Var2, zm4Var, zm4Var3, lx4Var, sk6Var, (sk6) listI.get(size));
                        }
                        size--;
                        z83Var2 = z83Var;
                        zm4Var3 = zm4Var2;
                    }
                }
                if (h(sk6Var2)) {
                    region2.op(px3VarD.a, px3VarD.b, px3VarD.c, px3VarD.d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final boolean g(sk6 sk6Var) {
        z35 z35VarD = sk6Var.d();
        hy4 hy4Var = sk6Var.d.U;
        return (z35VarD != null ? z35VarD.o1() : false) || hy4Var.c(wk6.q) || hy4Var.c(wk6.p);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059 A[LOOP:0: B:11:0x001d->B:24:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x005c A[SYNTHETIC] */
    public static final boolean h(sk6 sk6Var) {
        if (!g(sk6Var)) {
            nk6 nk6Var = sk6Var.d;
            if (nk6Var.W) {
                return true;
            }
            hy4 hy4Var = nk6Var.U;
            Object[] objArr = hy4Var.b;
            Object[] objArr2 = hy4Var.c;
            long[] jArr = hy4Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj = objArr[i4];
                                Object obj2 = objArr2[i4];
                                if (((yk6) obj).c) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
            }
        }
        return false;
    }
}
