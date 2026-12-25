package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dv3 implements wi2 {
    public final ni2 U;
    public yu3 V;
    public bv3 W;
    public av3 X;
    public zu3 Y;
    public l5a Z;
    public th7 a0;
    public mj3 b0;
    public final ts8 c0;
    public final ts8 d0;

    public dv3(ni2 ni2Var) {
        this.U = ni2Var;
        ts8 ts8Var = new ts8((char) 0, 4);
        ts8Var.c = new yx4();
        this.c0 = ts8Var;
        ts8 ts8Var2 = new ts8((char) 0, 7);
        ts8Var2.c = new px4();
        this.d0 = ts8Var2;
    }

    public static void c(dv3 dv3Var, wu3 wu3Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        ni2 ni2Var = dv3Var.U;
        av3 av3Var = dv3Var.X;
        if (av3Var == null) {
            av3Var = new av3();
            av3Var.b = null;
            av3Var.c = Long.MAX_VALUE;
            av3Var.d = false;
            dv3Var.X = av3Var;
        }
        av3Var.b = wu3Var;
        av3Var.c = j;
        mj3 mj3Var = dv3Var.b0;
        vd5 vd5Var = ni2Var.k0;
        if (mj3Var == null) {
            dv3Var.b0 = new mj3(vd5Var);
        } else {
            mj3Var.V = vd5Var;
            mj3Var.U = j2;
        }
        av3Var.d = false;
        dv3Var.Z = av3Var;
    }

    public final void a() {
        yu3 yu3Var = this.V;
        xu3 xu3Var = xu3.W;
        if (yu3Var == null) {
            yu3Var = new yu3();
            yu3Var.b = xu3Var;
            yu3Var.c = false;
            yu3Var.d = false;
            this.V = yu3Var;
        }
        yu3Var.b = xu3Var;
        yu3Var.c = false;
        yu3Var.d = false;
        this.Z = yu3Var;
    }

    public final void b(wu3 wu3Var, long j, mj3 mj3Var) {
        zu3 zu3Var = this.Y;
        if (zu3Var == null) {
            zu3Var = new zu3();
            zu3Var.b = null;
            zu3Var.c = Long.MAX_VALUE;
            this.Y = zu3Var;
        }
        zu3Var.b = wu3Var;
        zu3Var.c = j;
        mj3Var.U = 0L;
        this.Z = zu3Var;
    }

    public final th7 d() {
        th7 th7Var = this.a0;
        if (th7Var != null) {
            return th7Var;
        }
        ev2.o("Velocity Tracker not initialized.");
        return null;
    }

    public final void e(wu3 wu3Var, vu3 vu3Var, long j) {
        long j2;
        float fIntBitsToFloat;
        long j3 = wu3Var.c;
        ni2 ni2Var = this.U;
        vd5 vd5Var = ni2Var.k0;
        vd5Var.getClass();
        xi2 xi2Var = dj2.a;
        long j4 = 4294967295L;
        if (Math.abs(Float.intBitsToFloat((int) (vd5Var == vd5.U ? j & 4294967295L : j >> 32))) > 2.0f) {
            th7 th7VarD = d();
            vd5 vd5Var2 = ni2Var.k0;
            ts8 ts8Var = this.c0;
            yx4 yx4Var = (yx4) ts8Var.c;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 >> 32));
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j3 & 4294967295L));
            if (n5a.b(wu3Var)) {
                ts8Var.b = 0;
                yx4Var.d();
            }
            float fIntBitsToFloat4 = 0.0f;
            if (n5a.a(wu3Var) || n5a.b(wu3Var)) {
                j2 = 4294967295L;
            } else {
                if (yx4Var.b == 3) {
                    int i = ts8Var.b;
                    ts8Var.b = i + 1;
                    yx4Var.o(i, wu3Var);
                } else {
                    yx4Var.a(wu3Var);
                }
                if (ts8Var.b == 3) {
                    ts8Var.b = 0;
                }
                Object[] objArr = yx4Var.a;
                int i2 = yx4Var.b;
                int i3 = 0;
                float fIntBitsToFloat5 = 0.0f;
                while (i3 < i2) {
                    fIntBitsToFloat5 += Float.intBitsToFloat((int) (((wu3) objArr[i3]).c >> 32));
                    i3++;
                    j4 = j4;
                }
                j2 = j4;
                int i4 = yx4Var.b;
                fIntBitsToFloat2 = fIntBitsToFloat5 / i4;
                Object[] objArr2 = yx4Var.a;
                float fIntBitsToFloat6 = 0.0f;
                for (int i5 = 0; i5 < i4; i5++) {
                    fIntBitsToFloat6 += Float.intBitsToFloat((int) (((wu3) objArr2[i5]).c & j2));
                }
                fIntBitsToFloat3 = fIntBitsToFloat6 / yx4Var.b;
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
            if (vd5Var2 != null) {
                int i6 = vu3Var.a;
                if (i6 == 1) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                } else if (i6 == 2) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j2));
                }
                jFloatToRawIntBits = vd5Var2 == vd5.V ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & j2) : (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2) | (((long) Float.floatToRawIntBits(0.0f)) << 32);
            }
            ((jj4) th7VarD.V).g(wu3Var.b, jFloatToRawIntBits);
            ts8 ts8Var2 = this.d0;
            px4 px4Var = (px4) ts8Var2.c;
            int i7 = px4Var.b;
            if (i7 == 3) {
                int i8 = ts8Var2.b;
                ts8Var2.b = i8 + 1;
                if (i8 < 0 || i8 >= i7) {
                    ev2.j("Index must be between 0 and size");
                    return;
                } else {
                    long[] jArr = px4Var.a;
                    long j5 = jArr[i8];
                    jArr[i8] = j;
                }
            } else {
                px4Var.a(j);
            }
            if (ts8Var2.b == 3) {
                ts8Var2.b = 0;
            }
            long[] jArr2 = px4Var.a;
            int i9 = px4Var.b;
            float fIntBitsToFloat7 = 0.0f;
            for (int i10 = 0; i10 < i9; i10++) {
                fIntBitsToFloat7 += Float.intBitsToFloat((int) (jArr2[i10] >> 32));
            }
            int i11 = px4Var.b;
            float f = fIntBitsToFloat7 / i11;
            long[] jArr3 = px4Var.a;
            for (int i12 = 0; i12 < i11; i12++) {
                fIntBitsToFloat4 = Float.intBitsToFloat((int) (jArr3[i12] & j2)) + fIntBitsToFloat4;
            }
            ni2Var.i1(new qh2((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4 / px4Var.b)) & j2), true));
        }
    }

    public final void f(wu3 wu3Var, wu3 wu3Var2, vu3 vu3Var, long j) {
        char c;
        long j2;
        float fIntBitsToFloat;
        if (this.a0 == null) {
            this.a0 = new th7(4);
        }
        th7 th7VarD = d();
        ni2 ni2Var = this.U;
        vd5 vd5Var = ni2Var.k0;
        ts8 ts8Var = this.c0;
        yx4 yx4Var = (yx4) ts8Var.c;
        char c2 = ' ';
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (wu3Var.c >> 32));
        long j3 = 4294967295L;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (wu3Var.c & 4294967295L));
        if (n5a.b(wu3Var)) {
            ts8Var.b = 0;
            yx4Var.d();
        }
        if (n5a.a(wu3Var) || n5a.b(wu3Var)) {
            c = ' ';
            j2 = 4294967295L;
        } else {
            if (yx4Var.b == 3) {
                int i = ts8Var.b;
                ts8Var.b = i + 1;
                yx4Var.o(i, wu3Var);
            } else {
                yx4Var.a(wu3Var);
            }
            if (ts8Var.b == 3) {
                ts8Var.b = 0;
            }
            Object[] objArr = yx4Var.a;
            int i2 = yx4Var.b;
            int i3 = 0;
            float fIntBitsToFloat4 = 0.0f;
            while (i3 < i2) {
                char c3 = c2;
                fIntBitsToFloat4 += Float.intBitsToFloat((int) (((wu3) objArr[i3]).c >> c3));
                i3++;
                c2 = c3;
                j3 = j3;
            }
            c = c2;
            j2 = j3;
            int i4 = yx4Var.b;
            fIntBitsToFloat2 = fIntBitsToFloat4 / i4;
            Object[] objArr2 = yx4Var.a;
            float fIntBitsToFloat5 = 0.0f;
            for (int i5 = 0; i5 < i4; i5++) {
                fIntBitsToFloat5 += Float.intBitsToFloat((int) (((wu3) objArr2[i5]).c & j2));
            }
            fIntBitsToFloat3 = fIntBitsToFloat5 / yx4Var.b;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j2);
        if (vd5Var != null) {
            int i6 = vu3Var.a;
            if (i6 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> c));
            } else if (i6 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j2));
            }
            jFloatToRawIntBits = vd5Var == vd5.V ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & j2) : (((long) Float.floatToRawIntBits(0.0f)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
        }
        ((jj4) th7VarD.V).g(wu3Var.b, jFloatToRawIntBits);
        long jG = p95.g(n5a.f(wu3Var2, ni2Var.k0, vu3Var), j);
        if (((Boolean) ni2Var.l0.n(new tq5(1))).booleanValue()) {
            ni2Var.i1(new rh2(jG));
        }
        ts8 ts8Var2 = this.d0;
        ts8Var2.b = 0;
        ((px4) ts8Var2.c).b = 0;
    }

    @Override // defpackage.wi2
    public final vd5 l() {
        return this.U.k0;
    }

    @Override // defpackage.rb3
    public final String z0() {
        l5a l5aVar = this.Z;
        if (l5aVar instanceof yu3) {
            return ((yu3) l5aVar).d ? "waiting" : "idle";
        }
        if ((l5aVar instanceof av3) || (l5aVar instanceof zu3)) {
            return "waiting";
        }
        return l5aVar instanceof bv3 ? "recognized" : "idle";
    }
}
