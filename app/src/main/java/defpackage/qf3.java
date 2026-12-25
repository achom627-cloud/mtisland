package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qf3 extends h10 {
    public er7 A;
    public final String q;
    public final boolean r;
    public final wg4 s;
    public final wg4 t;
    public final RectF u;
    public final int v;
    public final int w;
    public final jf3 x;
    public final jf3 y;
    public final jf3 z;

    /* JADX WARN: Illegal instructions before constructor call */
    public qf3(ti4 ti4Var, a10 a10Var, pf3 pf3Var) {
        Paint.Join join;
        Paint.Join join2;
        int iD = uq1.D(pf3Var.h);
        Paint.Cap cap = iD != 0 ? iD != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iD2 = uq1.D(pf3Var.i);
        if (iD2 == 0) {
            join = Paint.Join.MITER;
        } else {
            if (iD2 != 1) {
                if (iD2 != 2) {
                    join2 = null;
                } else {
                    join = Paint.Join.BEVEL;
                }
                super(ti4Var, a10Var, cap, join2, pf3Var.j, pf3Var.d, pf3Var.g, pf3Var.k, pf3Var.l);
                this.s = new wg4((Object) null);
                this.t = new wg4((Object) null);
                this.u = new RectF();
                this.q = pf3Var.a;
                this.v = pf3Var.b;
                this.r = pf3Var.m;
                this.w = (int) (ti4Var.U.b() / 32.0f);
                z00 z00VarE = pf3Var.c.e();
                this.x = (jf3) z00VarE;
                z00VarE.a(this);
                a10Var.d(z00VarE);
                z00 z00VarE2 = pf3Var.e.e();
                this.y = (jf3) z00VarE2;
                z00VarE2.a(this);
                a10Var.d(z00VarE2);
                z00 z00VarE3 = pf3Var.f.e();
                this.z = (jf3) z00VarE3;
                z00VarE3.a(this);
                a10Var.d(z00VarE3);
            }
            join = Paint.Join.ROUND;
        }
        join2 = join;
        super(ti4Var, a10Var, cap, join2, pf3Var.j, pf3Var.d, pf3Var.g, pf3Var.k, pf3Var.l);
        this.s = new wg4((Object) null);
        this.t = new wg4((Object) null);
        this.u = new RectF();
        this.q = pf3Var.a;
        this.v = pf3Var.b;
        this.r = pf3Var.m;
        this.w = (int) (ti4Var.U.b() / 32.0f);
        z00 z00VarE4 = pf3Var.c.e();
        this.x = (jf3) z00VarE4;
        z00VarE4.a(this);
        a10Var.d(z00VarE4);
        z00 z00VarE5 = pf3Var.e.e();
        this.y = (jf3) z00VarE5;
        z00VarE5.a(this);
        a10Var.d(z00VarE5);
        z00 z00VarE6 = pf3Var.f.e();
        this.z = (jf3) z00VarE6;
        z00VarE6.a(this);
        a10Var.d(z00VarE6);
    }

    public final int[] d(int[] iArr) {
        er7 er7Var = this.A;
        if (er7Var != null) {
            Integer[] numArr = (Integer[]) er7Var.e();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // defpackage.h10, defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        super.f(p00Var, obj);
        if (obj == bj4.J) {
            er7 er7Var = this.A;
            a10 a10Var = this.f;
            if (er7Var != null) {
                a10Var.n(er7Var);
            }
            if (p00Var == null) {
                this.A = null;
                return;
            }
            er7 er7Var2 = new er7(p00Var, null);
            this.A = er7Var2;
            er7Var2.a(this);
            a10Var.d(this.A);
        }
    }

    @Override // defpackage.h10, defpackage.xj2
    public final void g(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        Shader shader;
        Shader radialGradient;
        if (this.r) {
            return;
        }
        a(this.u, matrix, false);
        int i2 = this.v;
        jf3 jf3Var = this.x;
        jf3 jf3Var2 = this.z;
        jf3 jf3Var3 = this.y;
        if (i2 == 1) {
            long jI = i();
            wg4 wg4Var = this.s;
            shader = (LinearGradient) wg4Var.c(jI);
            if (shader == null) {
                PointF pointF = (PointF) jf3Var3.e();
                PointF pointF2 = (PointF) jf3Var2.e();
                if3 if3Var = (if3) jf3Var.e();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, d(if3Var.b), if3Var.a, Shader.TileMode.CLAMP);
                wg4Var.e(jI, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            wg4 wg4Var2 = this.t;
            shader = (RadialGradient) wg4Var2.c(jI2);
            if (shader == null) {
                PointF pointF3 = (PointF) jf3Var3.e();
                PointF pointF4 = (PointF) jf3Var2.e();
                if3 if3Var2 = (if3) jf3Var.e();
                int[] iArrD = d(if3Var2.b);
                float[] fArr = if3Var2.a;
                float f = pointF3.x;
                float f2 = pointF3.y;
                radialGradient = new RadialGradient(f, f2, (float) Math.hypot(pointF4.x - f, pointF4.y - f2), iArrD, fArr, Shader.TileMode.CLAMP);
                wg4Var2.e(jI2, radialGradient);
                shader = radialGradient;
            }
        }
        this.i.setShader(shader);
        super.g(canvas, matrix, i, gk2Var);
    }

    @Override // defpackage.wn1
    public final String getName() {
        return this.q;
    }

    public final int i() {
        float f = this.y.d;
        float f2 = this.w;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.z.d * f2);
        int iRound3 = Math.round(this.x.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
