package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ph7 {
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public z00 l;
    public z00 m;
    public z00 n;
    public z00 o;
    public z00 p;
    public g13 q;
    public g13 r;
    public g13 s;
    public g13 t;
    public g13 u;
    public z00 v;
    public z00 w;
    public final boolean x;
    public final Matrix a = new Matrix();
    public float f = Float.NaN;
    public float g = Float.NaN;
    public float h = Float.NaN;
    public float i = 1.0f;
    public float j = 1.0f;
    public boolean k = true;

    public ph7(sj sjVar) {
        oj ojVar = sjVar.a;
        this.l = ojVar == null ? null : ojVar.e();
        uj ujVar = sjVar.b;
        this.m = ujVar == null ? null : ujVar.e();
        mj mjVar = sjVar.c;
        this.n = mjVar == null ? null : mjVar.e();
        nj njVar = sjVar.d;
        this.o = njVar == null ? null : njVar.e();
        nj njVar2 = sjVar.f;
        this.q = njVar2 == null ? null : njVar2.e();
        this.x = sjVar.m;
        nj njVar3 = sjVar.h;
        this.s = njVar3 == null ? null : njVar3.e();
        nj njVar4 = sjVar.i;
        this.t = njVar4 == null ? null : njVar4.e();
        nj njVar5 = sjVar.j;
        this.u = njVar5 == null ? null : njVar5.e();
        if (this.q != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        nj njVar6 = sjVar.g;
        this.r = njVar6 == null ? null : njVar6.e();
        mj mjVar2 = sjVar.e;
        if (mjVar2 != null) {
            this.p = mjVar2.e();
        }
        nj njVar7 = sjVar.k;
        if (njVar7 != null) {
            this.v = njVar7.e();
        } else {
            this.v = null;
        }
        nj njVar8 = sjVar.l;
        if (njVar8 != null) {
            this.w = njVar8.e();
        } else {
            this.w = null;
        }
    }

    public final void a(a10 a10Var) {
        a10Var.d(this.p);
        a10Var.d(this.v);
        a10Var.d(this.w);
        a10Var.d(this.l);
        a10Var.d(this.m);
        a10Var.d(this.n);
        a10Var.d(this.o);
        a10Var.d(this.q);
        a10Var.d(this.r);
        a10Var.d(this.s);
        a10Var.d(this.t);
        a10Var.d(this.u);
    }

    public final void b(w00 w00Var) {
        z00 z00Var = this.p;
        if (z00Var != null) {
            z00Var.a(w00Var);
        }
        z00 z00Var2 = this.v;
        if (z00Var2 != null) {
            z00Var2.a(w00Var);
        }
        z00 z00Var3 = this.w;
        if (z00Var3 != null) {
            z00Var3.a(w00Var);
        }
        z00 z00Var4 = this.l;
        if (z00Var4 != null) {
            z00Var4.a(w00Var);
        }
        z00 z00Var5 = this.m;
        if (z00Var5 != null) {
            z00Var5.a(w00Var);
        }
        z00 z00Var6 = this.n;
        if (z00Var6 != null) {
            z00Var6.a(w00Var);
        }
        z00 z00Var7 = this.o;
        if (z00Var7 != null) {
            z00Var7.a(w00Var);
        }
        g13 g13Var = this.q;
        if (g13Var != null) {
            g13Var.a(w00Var);
        }
        g13 g13Var2 = this.r;
        if (g13Var2 != null) {
            g13Var2.a(w00Var);
        }
        g13 g13Var3 = this.s;
        if (g13Var3 != null) {
            g13Var3.a(w00Var);
            this.s.a(new oh7(0, this));
        }
        g13 g13Var4 = this.t;
        if (g13Var4 != null) {
            g13Var4.a(w00Var);
            this.t.a(new oh7(1, this));
        }
        g13 g13Var5 = this.u;
        if (g13Var5 != null) {
            g13Var5.a(w00Var);
            this.u.a(new oh7(2, this));
        }
    }

    public final boolean c(p00 p00Var, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == bj4.a) {
            z00 z00Var = this.l;
            if (z00Var == null) {
                this.l = new er7(p00Var, new PointF());
                return true;
            }
            z00Var.j(p00Var);
            return true;
        }
        if (obj == bj4.b) {
            z00 z00Var2 = this.m;
            if (z00Var2 == null) {
                this.m = new er7(p00Var, new PointF());
                return true;
            }
            z00Var2.j(p00Var);
            return true;
        }
        if (obj == bj4.c) {
            z00 z00Var3 = this.m;
            if (z00Var3 instanceof ty6) {
                ty6 ty6Var = (ty6) z00Var3;
                p00 p00Var2 = ty6Var.m;
                ty6Var.m = p00Var;
                return true;
            }
        }
        if (obj == bj4.d) {
            z00 z00Var4 = this.m;
            if (z00Var4 instanceof ty6) {
                ty6 ty6Var2 = (ty6) z00Var4;
                p00 p00Var3 = ty6Var2.n;
                ty6Var2.n = p00Var;
                return true;
            }
        }
        if (obj == bj4.j) {
            z00 z00Var5 = this.n;
            if (z00Var5 == null) {
                this.n = new er7(p00Var, new qb6());
                return true;
            }
            z00Var5.j(p00Var);
            return true;
        }
        if (obj == bj4.k) {
            z00 z00Var6 = this.o;
            if (z00Var6 == null) {
                this.o = new er7(p00Var, fValueOf2);
                return true;
            }
            z00Var6.j(p00Var);
            return true;
        }
        if (obj == 3) {
            z00 z00Var7 = this.p;
            if (z00Var7 == null) {
                this.p = new er7(p00Var, 100);
                return true;
            }
            z00Var7.j(p00Var);
            return true;
        }
        if (obj == bj4.A) {
            z00 z00Var8 = this.v;
            if (z00Var8 == null) {
                this.v = new er7(p00Var, fValueOf);
                return true;
            }
            z00Var8.j(p00Var);
            return true;
        }
        if (obj == bj4.B) {
            z00 z00Var9 = this.w;
            if (z00Var9 == null) {
                this.w = new er7(p00Var, fValueOf);
                return true;
            }
            z00Var9.j(p00Var);
            return true;
        }
        if (obj == bj4.o) {
            if (this.q == null) {
                this.q = new g13(Collections.singletonList(new l44(fValueOf2)));
            }
            this.q.j(p00Var);
            return true;
        }
        if (obj == bj4.p) {
            if (this.r == null) {
                this.r = new g13(Collections.singletonList(new l44(fValueOf2)));
            }
            this.r.j(p00Var);
            return true;
        }
        if (obj == bj4.l) {
            if (this.s == null) {
                this.s = new g13(Collections.singletonList(new l44(fValueOf2)));
            }
            this.s.j(p00Var);
            return true;
        }
        if (obj == bj4.m) {
            if (this.t == null) {
                this.t = new g13(Collections.singletonList(new l44(fValueOf2)));
            }
            this.t.j(p00Var);
            return true;
        }
        if (obj != bj4.n) {
            return false;
        }
        if (this.u == null) {
            this.u = new g13(Collections.singletonList(new l44(fValueOf2)));
        }
        this.u.j(p00Var);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public final Matrix e() {
        g13 g13Var;
        g13 g13Var2;
        PointF pointF;
        qb6 qb6Var;
        PointF pointF2;
        Matrix matrix = this.a;
        matrix.reset();
        g13 g13Var3 = this.s;
        if ((g13Var3 == null || g13Var3.l() == 0.0f) && (((g13Var = this.t) == null || g13Var.l() == 0.0f) && ((g13Var2 = this.u) == null || g13Var2.l() == 0.0f))) {
            z00 z00Var = this.m;
            if (z00Var != null && (pointF2 = (PointF) z00Var.e()) != null) {
                float f = pointF2.x;
                if (f != 0.0f || pointF2.y != 0.0f) {
                    matrix.preTranslate(f, pointF2.y);
                }
            }
            if (!this.x) {
                z00 z00Var2 = this.o;
                if (z00Var2 != null) {
                    float fFloatValue = z00Var2 instanceof er7 ? ((Float) z00Var2.e()).floatValue() : ((g13) z00Var2).l();
                    if (fFloatValue != 0.0f) {
                        matrix.preRotate(fFloatValue);
                    }
                }
            } else if (z00Var != null) {
                float f2 = z00Var.d;
                PointF pointF3 = (PointF) z00Var.e();
                float f3 = pointF3.x;
                float f4 = pointF3.y;
                z00Var.i(1.0E-4f + f2);
                PointF pointF4 = (PointF) z00Var.e();
                z00Var.i(f2);
                matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f4, pointF4.x - f3)));
            }
            g13 g13Var4 = this.q;
            if (g13Var4 != null) {
                g13 g13Var5 = this.r;
                float fCos = g13Var5 == null ? 0.0f : (float) Math.cos(Math.toRadians((-g13Var5.l()) + 90.0f));
                g13 g13Var6 = this.r;
                float fSin = g13Var6 == null ? 1.0f : (float) Math.sin(Math.toRadians((-g13Var6.l()) + 90.0f));
                float fTan = (float) Math.tan(Math.toRadians(g13Var4.l()));
                d();
                float[] fArr = this.e;
                fArr[0] = fCos;
                fArr[1] = fSin;
                float f5 = -fSin;
                fArr[3] = f5;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix2 = this.b;
                matrix2.setValues(fArr);
                d();
                fArr[0] = 1.0f;
                fArr[3] = fTan;
                fArr[4] = 1.0f;
                fArr[8] = 1.0f;
                Matrix matrix3 = this.c;
                matrix3.setValues(fArr);
                d();
                fArr[0] = fCos;
                fArr[1] = f5;
                fArr[3] = fSin;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix4 = this.d;
                matrix4.setValues(fArr);
                matrix3.preConcat(matrix2);
                matrix4.preConcat(matrix3);
                matrix.preConcat(matrix4);
            }
            z00 z00Var3 = this.n;
            if (z00Var3 != null && (qb6Var = (qb6) z00Var3.e()) != null) {
                float f6 = qb6Var.a;
                if (f6 != 1.0f || qb6Var.b != 1.0f) {
                    matrix.preScale(f6, qb6Var.b);
                }
            }
            z00 z00Var4 = this.l;
            if (z00Var4 != null && (pointF = (PointF) z00Var4.e()) != null) {
                float f7 = pointF.x;
                if (f7 != 0.0f || pointF.y != 0.0f) {
                    matrix.preTranslate(-f7, -pointF.y);
                }
            }
        } else {
            g13 g13Var7 = this.s;
            float fL = g13Var7 != null ? g13Var7.l() : 0.0f;
            g13 g13Var8 = this.t;
            float fL2 = g13Var8 != null ? g13Var8.l() : 0.0f;
            g13 g13Var9 = this.u;
            float fL3 = g13Var9 != null ? g13Var9.l() : 0.0f;
            if (this.k || fL != this.f || fL2 != this.g || fL3 != this.h) {
                this.f = fL;
                this.g = fL2;
                this.h = fL3;
                if (fL != 0.0f) {
                    this.i = (float) Math.cos(Math.toRadians(fL));
                } else {
                    this.i = 1.0f;
                }
                if (fL2 != 0.0f) {
                    this.j = (float) Math.cos(Math.toRadians(fL2));
                } else {
                    this.j = 1.0f;
                }
                this.k = false;
            }
            z00 z00Var5 = this.l;
            PointF pointF5 = z00Var5 == null ? null : (PointF) z00Var5.e();
            z00 z00Var6 = this.m;
            PointF pointF6 = z00Var6 == null ? null : (PointF) z00Var6.e();
            z00 z00Var7 = this.n;
            qb6 qb6Var2 = z00Var7 != null ? (qb6) z00Var7.e() : null;
            float f8 = qb6Var2 != null ? qb6Var2.a : 1.0f;
            float f9 = qb6Var2 != null ? qb6Var2.b : 1.0f;
            float f10 = this.i;
            float f11 = this.j;
            matrix.reset();
            if (pointF6 != null) {
                float f12 = pointF6.x;
                if (f12 != 0.0f || pointF6.y != 0.0f) {
                    matrix.preTranslate(f12, pointF6.y);
                }
            }
            if (fL3 != 0.0f) {
                matrix.preRotate(fL3);
            }
            if (fL2 != 0.0f) {
                matrix.preScale(f11, 1.0f);
            }
            if (fL != 0.0f) {
                matrix.preScale(1.0f, f10);
            }
            if (f8 != 1.0f || f9 != 1.0f) {
                matrix.preScale(f8, f9);
            }
            if (pointF5 != null) {
                float f13 = pointF5.x;
                if (f13 != 0.0f || pointF5.y != 0.0f) {
                    matrix.preTranslate(-f13, -pointF5.y);
                    return matrix;
                }
            }
        }
        return matrix;
    }

    public final Matrix f(float f) {
        z00 z00Var = this.m;
        PointF pointF = z00Var == null ? null : (PointF) z00Var.e();
        z00 z00Var2 = this.n;
        qb6 qb6Var = z00Var2 == null ? null : (qb6) z00Var2.e();
        z00 z00Var3 = this.l;
        PointF pointF2 = z00Var3 != null ? (PointF) z00Var3.e() : null;
        Matrix matrix = this.a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        g13 g13Var = this.s;
        float fL = g13Var != null ? g13Var.l() * f : 0.0f;
        g13 g13Var2 = this.t;
        float fL2 = g13Var2 != null ? g13Var2.l() * f : 0.0f;
        g13 g13Var3 = this.u;
        float fL3 = g13Var3 != null ? g13Var3.l() * f : 0.0f;
        if (fL == 0.0f && fL2 == 0.0f && fL3 == 0.0f) {
            z00 z00Var4 = this.o;
            if (z00Var4 != null) {
                matrix.preRotate(((Float) z00Var4.e()).floatValue() * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
        } else {
            float fCos = fL != 0.0f ? (float) Math.cos(Math.toRadians(fL)) : 1.0f;
            float fCos2 = fL2 != 0.0f ? (float) Math.cos(Math.toRadians(fL2)) : 1.0f;
            if (fL3 != 0.0f) {
                matrix.preRotate(fL3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
            if (fL2 != 0.0f) {
                matrix.preScale(fCos2, 1.0f);
            }
            if (fL != 0.0f) {
                matrix.preScale(1.0f, fCos);
            }
        }
        if (qb6Var != null) {
            double d = f;
            matrix.preScale((float) Math.pow(qb6Var.a, d), (float) Math.pow(qb6Var.b, d));
        }
        return matrix;
    }
}
