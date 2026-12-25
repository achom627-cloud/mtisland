package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v2a {
    public static final /* synthetic */ int a = 0;

    public static bm a(float f, float f2, int i) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new bm(hv9.a, Float.valueOf(f), new dm(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final int b(hb4 hb4Var, long j, yt7 yt7Var) {
        long jZ;
        int iG;
        tc7 tc7VarD = hb4Var.d();
        if (tc7VarD != null) {
            vv4 vv4Var = tc7VarD.a.b;
            c64 c64VarC = hb4Var.c();
            if (c64VarC != null && (iG = g(vv4Var, (jZ = c64VarC.z(j)), yt7Var)) != -1) {
                return vv4Var.g(p95.a(jZ, 0.0f, (vv4Var.b(iG) + vv4Var.f(iG)) / 2.0f, 1));
            }
        }
        return -1;
    }

    public static final long c(hb4 hb4Var, x16 x16Var, x16 x16Var2, int i) {
        long jH = h(hb4Var, x16Var, i);
        if (ad7.c(jH)) {
            return ad7.b;
        }
        long jH2 = h(hb4Var, x16Var2, i);
        if (ad7.c(jH2)) {
            return ad7.b;
        }
        int i2 = (int) (jH >> 32);
        int i3 = (int) (jH2 & 4294967295L);
        return faa.a(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static final boolean d(sc7 sc7Var, int i) {
        vv4 vv4Var = sc7Var.b;
        int iD = vv4Var.d(i);
        return i == sc7Var.g(iD) || i == vv4Var.c(iD, false) ? sc7Var.h(i) != sc7Var.a(i) : sc7Var.a(i) != sc7Var.a(i - 1);
    }

    public static final long e(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static bm f(bm bmVar, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = ((Number) bmVar.V.getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f2 = ((dm) bmVar.W).a;
        }
        return new bm(bmVar.U, Float.valueOf(f), new dm(f2), bmVar.X, bmVar.Y, bmVar.Z);
    }

    public static final int g(vv4 vv4Var, long j, yt7 yt7Var) {
        float f = yt7Var != null ? yt7Var.f() : 0.0f;
        int i = (int) (4294967295L & j);
        int iE = vv4Var.e(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) < vv4Var.f(iE) - f || Float.intBitsToFloat(i) > vv4Var.b(iE) + f) {
            return -1;
        }
        int i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) < (-f) || Float.intBitsToFloat(i2) > vv4Var.d + f) {
            return -1;
        }
        return iE;
    }

    public static final long h(hb4 hb4Var, x16 x16Var, int i) {
        b66 b66Var = ro3.v0;
        tc7 tc7VarD = hb4Var.d();
        vv4 vv4Var = tc7VarD != null ? tc7VarD.a.b : null;
        c64 c64VarC = hb4Var.c();
        return (vv4Var == null || c64VarC == null) ? ad7.b : vv4Var.h(x16Var.j(c64VarC.z(0L)), i, b66Var);
    }

    public static final boolean i(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean j(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    public static final boolean k(int i) {
        int type;
        return (!j(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }
}
