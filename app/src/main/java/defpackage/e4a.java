package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e4a {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:101:0x017e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0182  */
    /* JADX WARN: Code duplicated, block: B:105:0x0186  */
    /* JADX WARN: Code duplicated, block: B:107:0x0190  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:117:0x0210  */
    /* JADX WARN: Code duplicated, block: B:119:0x0216  */
    /* JADX WARN: Code duplicated, block: B:121:0x021c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0222  */
    /* JADX WARN: Code duplicated, block: B:125:0x0228  */
    /* JADX WARN: Code duplicated, block: B:127:0x022e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0176  */
    /* JADX WARN: Code duplicated, block: B:99:0x017a  */
    public static final void a(cu cuVar, lu4 lu4Var, z83 z83Var, o9 o9Var, zo1 zo1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        ct3 ct3Var;
        Object obj;
        ra3Var.c0(1236588022);
        int i4 = (ra3Var.f(cuVar) ? 4 : 2) | i;
        if ((i & 384) == 0) {
            i4 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= ra3Var.h(z83Var) ? 2048 : 1024;
        }
        bu buVar = null;
        if ((i & 24576) == 0) {
            i4 |= ra3Var.h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= ra3Var.f(o9Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i4 |= ra3Var.f(zo1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= ra3Var.c(1.0f) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= ra3Var.f(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i4 |= ra3Var.d(1) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i3 = i2 | (ra3Var.g(true) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (ra3Var.R(i4 & 1, ((306783379 & i4) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            Object obj2 = cuVar.a;
            int i5 = vq7.b;
            ra3Var.a0(-329318062);
            boolean z = obj2 instanceof ct3;
            Object obj3 = wk1.a;
            if (z) {
                ra3Var.a0(-1008942344);
                ct3Var = (ct3) obj2;
                if (ct3Var.s.g != null) {
                    ra3Var.a0(-1008902292);
                    ra3Var.p(false);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-1008854118);
                    pt6 pt6VarA = vq7.a(zo1Var, ra3Var);
                    boolean zF = ra3Var.f(obj2) | ra3Var.f(pt6VarA);
                    Object objO = ra3Var.O();
                    if (zF || objO == obj3) {
                        zs3 zs3VarA = ct3.a(ct3Var);
                        zs3VarA.l = pt6VarA;
                        objO = zs3VarA.a();
                        ra3Var.k0(objO);
                    }
                    ct3Var = (ct3) objO;
                    uq1.s(ra3Var, false, false, false);
                }
                obj = ct3Var.b;
                if (!(obj instanceof zs3)) {
                    ev2.o("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
                    return;
                }
                if (!(obj instanceof ye)) {
                    vq7.c("ImageBitmap");
                    throw null;
                }
                if (!(obj instanceof kt3)) {
                    vq7.c("ImageVector");
                    throw null;
                }
                if (!(obj instanceof zg5)) {
                    vq7.c("Painter");
                    throw null;
                }
                if (ct3Var.c == null) {
                    ev2.o("request.target must be null.");
                    return;
                }
                if (((ic4) gx9.b(ct3Var, ft3.e)) == null) {
                    ev2.o("request.lifecycle must be null.");
                    return;
                }
                w06 w06Var = cuVar.c;
                st stVar = cuVar.b;
                if (((Boolean) ra3Var.j(ww3.a)).booleanValue()) {
                    ra3Var.a0(2019030948);
                    buVar = (bu) ra3Var.j(cf4.a);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(2019088453);
                    ra3Var.p(false);
                }
                lu4 lu4VarC = lu4Var.c(new vo1(ct3Var, w06Var, stVar, z83Var, o9Var, zo1Var, buVar));
                be beVar = be.k;
                int iHashCode = Long.hashCode(ra3Var.T);
                lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
                qk5 qk5VarL = ra3Var.l();
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, beVar);
                t58.e(m7a.Z, ra3Var, qk5VarL);
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                ra3Var.p(true);
            } else {
                ra3Var.a0(-1008595950);
                Context context = (Context) ra3Var.j(id.b);
                pt6 pt6VarA2 = vq7.a(zo1Var, ra3Var);
                boolean zF2 = ra3Var.f(context) | ra3Var.f(obj2) | ra3Var.f(pt6VarA2);
                Object objO2 = ra3Var.O();
                if (zF2 || objO2 == obj3) {
                    zs3 zs3Var = new zs3(context);
                    zs3Var.c = obj2;
                    zs3Var.l = pt6VarA2;
                    objO2 = zs3Var.a();
                    ra3Var.k0(objO2);
                }
                ct3Var = (ct3) objO2;
                ra3Var.p(false);
            }
            ra3Var.p(false);
            obj = ct3Var.b;
            if (!(obj instanceof zs3)) {
                ev2.o("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
                return;
            }
            if (!(obj instanceof ye)) {
                vq7.c("ImageBitmap");
                throw null;
            }
            if (!(obj instanceof kt3)) {
                vq7.c("ImageVector");
                throw null;
            }
            if (!(obj instanceof zg5)) {
                vq7.c("Painter");
                throw null;
            }
            if (ct3Var.c == null) {
                ev2.o("request.target must be null.");
                return;
            }
            if (((ic4) gx9.b(ct3Var, ft3.e)) == null) {
                ev2.o("request.lifecycle must be null.");
                return;
            }
            w06 w06Var2 = cuVar.c;
            st stVar2 = cuVar.b;
            if (((Boolean) ra3Var.j(ww3.a)).booleanValue()) {
                ra3Var.a0(2019030948);
                buVar = (bu) ra3Var.j(cf4.a);
                ra3Var.p(false);
            } else {
                ra3Var.a0(2019088453);
                ra3Var.p(false);
            }
            lu4 lu4VarC2 = lu4Var.c(new vo1(ct3Var, w06Var2, stVar2, z83Var, o9Var, zo1Var, buVar));
            be beVar2 = be.k;
            int iHashCode2 = Long.hashCode(ra3Var.T);
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC2);
            qk5 qk5VarL2 = ra3Var.l();
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, beVar2);
            t58.e(m7a.Z, ra3Var, qk5VarL2);
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rt(cuVar, lu4Var, z83Var, o9Var, zo1Var, i, i2, 0);
        }
    }

    public static final long b(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final long c(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.HowToVote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarW = j33.w(18.0f, 12.18f, -1.5f, 1.64f);
        bj5VarW.i(2.0f, 2.18f);
        bj5VarW.g(-13.0f);
        bj5VarW.i(2.0f, -2.18f);
        bj5VarW.h(6.0f, 12.18f);
        bj5VarW.i(-3.0f, 3.27f);
        bj5VarW.n(20.0f);
        bj5VarW.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarW.g(14.0f);
        bj5VarW.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarW.o(-4.54f);
        bj5VarW.h(18.0f, 12.18f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarI = j33.i(10.59f, 14.42f);
        bj5VarI.e(0.78f, 0.79f, 2.05f, 0.8f, 2.84f, 0.01f);
        bj5VarI.i(4.98f, -4.98f);
        bj5VarI.e(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        bj5VarI.i(-3.54f, -3.53f);
        bj5VarI.e(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        bj5VarI.h(7.09f, 8.04f);
        bj5VarI.e(-0.78f, 0.78f, -0.78f, 2.03f, -0.01f, 2.82f);
        hi0.z(bj5VarI, 10.59f, 14.42f, 13.46f, 4.5f);
        bj5VarI.i(3.53f, 3.53f);
        bj5VarI.i(-4.94f, 4.94f);
        hi0.A(bj5VarI, 8.52f, 9.44f, 13.46f, 4.5f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
