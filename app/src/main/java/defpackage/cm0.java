package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cm0 implements lj2 {
    public final bm0 U;
    public final ic1 V;
    public sf W;
    public sf X;

    public cm0() {
        bm0 bm0Var = new bm0();
        bm0Var.a = b79.a;
        bm0Var.b = d64.U;
        bm0Var.c = er2.a;
        bm0Var.d = 0L;
        this.U = bm0Var;
        this.V = new ic1(this);
    }

    public static sf a(cm0 cm0Var, long j, mj2 mj2Var, float f, o40 o40Var, int i) {
        sf sfVarE = cm0Var.e(mj2Var);
        Paint paint = (Paint) sfVarE.c;
        if (f != 1.0f) {
            j = ef1.b(ef1.e(j) * f, j);
        }
        if (!ef1.d(g08.a.a(paint), j)) {
            sfVarE.h(j);
        }
        if (((Shader) sfVarE.d) != null) {
            sfVarE.k(null);
        }
        if (!oz3.d((o40) sfVarE.e, o40Var)) {
            sfVarE.i(o40Var);
        }
        if (sfVarE.b != i) {
            sfVarE.g(i);
        }
        if (paint.isFilterBitmap()) {
            return sfVarE;
        }
        sfVarE.j(1);
        return sfVarE;
    }

    @Override // defpackage.lj2
    public final void G(go6 go6Var, float f, long j, int i) {
        this.U.c.c(f, j, c(go6Var, vz2.a, 1.0f, null, i, 1));
    }

    @Override // defpackage.lj2
    public final void H(ye yeVar, long j, float f, o40 o40Var, int i) {
        this.U.c.h(yeVar, j, c(null, vz2.a, f, o40Var, i, 1));
    }

    @Override // defpackage.lj2
    public final void I0(long j, float f, float f2, long j2, long j3, mj2 mj2Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.U.c.t(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, a(this, j, mj2Var, 1.0f, null, 3));
    }

    @Override // defpackage.lj2
    public final ic1 J() {
        return this.V;
    }

    @Override // defpackage.lj2
    public final void V(ye yeVar, long j, long j2, long j3, float f, o40 o40Var, int i) {
        this.U.c.e(yeVar, j, j2, j3, c(null, vz2.a, f, o40Var, 3, i));
    }

    @Override // defpackage.lj2
    public final void a0(long j, float f, long j2, mj2 mj2Var, int i) {
        this.U.c.c(f, j2, a(this, j, mj2Var, 1.0f, null, i));
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.U.a.b();
    }

    public final sf c(x80 x80Var, mj2 mj2Var, float f, o40 o40Var, int i, int i2) {
        sf sfVarE = e(mj2Var);
        Paint paint = (Paint) sfVarE.c;
        if (x80Var != null) {
            x80Var.a(f, d(), sfVarE);
        } else {
            if (((Shader) sfVarE.d) != null) {
                sfVarE.k(null);
            }
            long jA = g08.a.a(paint);
            long j = ef1.b;
            if (!ef1.d(jA, j)) {
                sfVarE.h(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                sfVarE.f(f);
            }
        }
        if (!oz3.d((o40) sfVarE.e, o40Var)) {
            sfVarE.i(o40Var);
        }
        if (sfVarE.b != i) {
            sfVarE.g(i);
        }
        if (paint.isFilterBitmap() == i2) {
            return sfVarE;
        }
        sfVarE.j(i2);
        return sfVarE;
    }

    public final sf e(mj2 mj2Var) {
        if (oz3.d(mj2Var, vz2.a)) {
            sf sfVar = this.W;
            if (sfVar != null) {
                return sfVar;
            }
            sf sfVarB = j2a.b();
            sfVarB.o(0);
            this.W = sfVarB;
            return sfVarB;
        }
        if (!(mj2Var instanceof a37)) {
            ev2.m();
            return null;
        }
        sf sfVarB2 = this.X;
        if (sfVarB2 == null) {
            sfVarB2 = j2a.b();
            sfVarB2.o(1);
            this.X = sfVarB2;
        }
        Paint paint = (Paint) sfVarB2.c;
        float strokeWidth = paint.getStrokeWidth();
        a37 a37Var = (a37) mj2Var;
        float f = a37Var.a;
        if (strokeWidth != f) {
            sfVarB2.n(f);
        }
        int iB = sfVarB2.b();
        int i = a37Var.c;
        if (iB != i) {
            sfVarB2.l(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = a37Var.b;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int iC = sfVarB2.c();
        int i2 = a37Var.d;
        if (iC == i2) {
            return sfVarB2;
        }
        sfVarB2.m(i2);
        return sfVarB2;
    }

    @Override // defpackage.lj2
    public final void f(x80 x80Var, long j, long j2, float f, mj2 mj2Var, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.U.c.q(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), c(x80Var, mj2Var, f, null, i, 1));
    }

    @Override // defpackage.lj2
    public final void f0(long j, long j2, long j3, float f, o40 o40Var, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.U.c.q(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), a(this, j, vz2.a, f, o40Var, i));
    }

    @Override // defpackage.lj2
    public final d64 getLayoutDirection() {
        return this.U.b;
    }

    @Override // defpackage.lj2
    public final void h(zf zfVar, x80 x80Var, float f, mj2 mj2Var, int i) {
        this.U.c.i(zfVar, c(x80Var, mj2Var, f, null, i, 1));
    }

    @Override // defpackage.lj2
    public final void n(zf zfVar, long j, float f, mj2 mj2Var, int i) {
        this.U.c.i(zfVar, a(this, j, mj2Var, f, null, i));
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.U.a.o();
    }

    @Override // defpackage.lj2
    public final void q(long j, long j2, long j3, long j4, mj2 mj2Var, float f, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.U.c.k(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), a(this, j, mj2Var, f, null, i));
    }

    @Override // defpackage.lj2
    public final void r0(long j, long j2, long j3, float f, int i, int i2) {
        am0 am0Var = this.U.c;
        sf sfVarB = this.X;
        if (sfVarB == null) {
            sfVarB = j2a.b();
            sfVarB.o(1);
            this.X = sfVarB;
        }
        Paint paint = (Paint) sfVarB.c;
        if (!ef1.d(g08.a.a(paint), j)) {
            sfVarB.h(j);
        }
        if (((Shader) sfVarB.d) != null) {
            sfVarB.k(null);
        }
        if (!oz3.d((o40) sfVarB.e, null)) {
            sfVarB.i(null);
        }
        if (sfVarB.b != i2) {
            sfVarB.g(i2);
        }
        if (paint.getStrokeWidth() != f) {
            sfVarB.n(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (sfVarB.b() != i) {
            sfVarB.l(i);
        }
        if (sfVarB.c() != 0) {
            sfVarB.m(0);
        }
        if (!paint.isFilterBitmap()) {
            sfVarB.j(1);
        }
        am0Var.n(j2, j3, sfVarB);
    }

    @Override // defpackage.lj2
    public final void t0(x80 x80Var, long j, long j2, float f, int i, float f2) {
        am0 am0Var = this.U.c;
        sf sfVarB = this.X;
        if (sfVarB == null) {
            sfVarB = j2a.b();
            sfVarB.o(1);
            this.X = sfVarB;
        }
        Paint paint = (Paint) sfVarB.c;
        x80Var.a(f2, d(), sfVarB);
        if (!oz3.d((o40) sfVarB.e, null)) {
            sfVarB.i(null);
        }
        if (sfVarB.b != 3) {
            sfVarB.g(3);
        }
        if (paint.getStrokeWidth() != f) {
            sfVarB.n(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (sfVarB.b() != i) {
            sfVarB.l(i);
        }
        if (sfVarB.c() != 0) {
            sfVarB.m(0);
        }
        if (!paint.isFilterBitmap()) {
            sfVarB.j(1);
        }
        am0Var.n(j, j2, sfVarB);
    }

    @Override // defpackage.lj2
    public final void y(x80 x80Var, long j, long j2, long j3, float f, mj2 mj2Var) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.U.c.k(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), c(x80Var, mj2Var, f, null, 3, 1));
    }
}
