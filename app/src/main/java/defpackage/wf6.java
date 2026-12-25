package defpackage;

import android.view.ViewTreeObserver;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wf6 {
    public lf6 a;
    public ie b;
    public v03 c;
    public vd5 d;
    public boolean e;
    public b25 f;
    public final kf6 g;
    public final jf6 h;
    public boolean i;
    public int j = 1;
    public xe6 k = gf6.a;
    public final vf6 l = new vf6(this);
    public final wv5 m = new wv5(16, this);

    public wf6(lf6 lf6Var, ie ieVar, v03 v03Var, vd5 vd5Var, boolean z, b25 b25Var, kf6 kf6Var, jf6 jf6Var) {
        this.a = lf6Var;
        this.b = ieVar;
        this.c = v03Var;
        this.d = vd5Var;
        this.e = z;
        this.f = b25Var;
        this.g = kf6Var;
        this.h = jf6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, sp1 sp1Var) throws Throwable {
        uf6 uf6Var;
        wf6 wf6Var;
        Throwable th;
        i26 i26Var;
        if (sp1Var instanceof uf6) {
            uf6Var = (uf6) sp1Var;
            int i = uf6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                uf6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                uf6Var = new uf6(this, sp1Var);
            }
        } else {
            uf6Var = new uf6(this, sp1Var);
        }
        Object obj = uf6Var.Y;
        int i2 = uf6Var.a0;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i26Var = uf6Var.X;
            try {
                fy9.e(obj);
                wf6Var = this;
                wf6Var.i = false;
                return new ns7(i26Var.U);
            } catch (Throwable th2) {
                th = th2;
                wf6Var = this;
                wf6Var.i = false;
                throw th;
            }
        }
        fy9.e(obj);
        i26 i26Var2 = new i26();
        i26Var2.U = j;
        this.i = true;
        try {
            vy4 vy4Var = vy4.U;
            wf6Var = this;
            try {
                gm5 gm5Var = new gm5(wf6Var, i26Var2, j, (rp1) null);
                uf6Var.X = i26Var2;
                uf6Var.a0 = 1;
                Object objG = wf6Var.g(vy4Var, gm5Var, uf6Var);
                hr1 hr1Var = hr1.U;
                if (objG == hr1Var) {
                    return hr1Var;
                }
                i26Var = i26Var2;
                wf6Var.i = false;
                return new ns7(i26Var.U);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                wf6Var.i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            wf6Var = this;
        }
    }

    public final boolean b() {
        ie ieVar;
        return this.a.c() || this.a.a() || ((ieVar = this.b) != null && ieVar.e());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:21:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public final Object c(long j, boolean z, e67 e67Var) {
        int i;
        long jA;
        ie ieVar;
        hr1 hr1Var;
        Object objX;
        mm7 mm7Var = mm7.a;
        if (z) {
            v03 v03Var = this.c;
            ef6 ef6Var = gf6.a;
            if (!(v03Var instanceof g92)) {
                if (this.d == vd5.V) {
                    i = 1;
                } else {
                    i = 2;
                }
                jA = ns7.a(j, 0.0f, 0.0f, i);
                zk zkVar = new zk(this, null);
                ieVar = this.b;
                hr1Var = hr1.U;
                if (ieVar == null && b()) {
                    Object objB = ieVar.b(jA, zkVar, e67Var);
                    if (objB == hr1Var) {
                        return objB;
                    }
                } else {
                    zk zkVar2 = new zk(this, e67Var);
                    zkVar2.c0 = jA;
                    objX = zkVar2.x(mm7Var);
                    if (objX == hr1Var) {
                        return objX;
                    }
                }
            }
        } else {
            if (this.d == vd5.V) {
                i = 1;
            } else {
                i = 2;
            }
            jA = ns7.a(j, 0.0f, 0.0f, i);
            zk zkVar3 = new zk(this, null);
            ieVar = this.b;
            hr1Var = hr1.U;
            if (ieVar == null) {
                zk zkVar4 = new zk(this, e67Var);
                zkVar4.c0 = jA;
                objX = zkVar4.x(mm7Var);
                if (objX == hr1Var) {
                    return objX;
                }
            } else {
                zk zkVar5 = new zk(this, e67Var);
                zkVar5.c0 = jA;
                objX = zkVar5.x(mm7Var);
                if (objX == hr1Var) {
                    return objX;
                }
            }
        }
        return mm7Var;
    }

    public final long d(xe6 xe6Var, long j, int i) {
        f25 f25Var = this.f.a;
        f25 f25VarY0 = f25Var != null ? f25Var.Y0() : null;
        long jU0 = f25VarY0 != null ? f25VarY0.u0(i, j) : 0L;
        long jG = p95.g(j, jU0);
        long jF = f(i(xe6Var.a(h(f(this.d == vd5.V ? p95.a(jG, 0.0f, 0.0f, 1) : p95.a(jG, 0.0f, 0.0f, 2))))));
        kf6 kf6Var = this.g;
        if (kf6Var.h0) {
            ViewTreeObserver viewTreeObserver = ((uc) x99.i(kf6Var)).getViewTreeObserver();
            try {
                if (uc.F1 == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    uc.F1 = declaredMethod;
                }
                Method method = uc.F1;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
        long jG2 = p95.g(jG, jF);
        f25 f25Var2 = this.f.a;
        f25 f25VarY1 = f25Var2 != null ? f25Var2.Y0() : null;
        return p95.h(p95.h(jU0, jF), f25VarY1 != null ? f25VarY1.S(i, jF, jG2) : 0L);
    }

    public final float e(float f) {
        return this.e ? f * (-1.0f) : f;
    }

    public final long f(long j) {
        return this.e ? p95.i(-1.0f, j) : j;
    }

    public final Object g(vy4 vy4Var, n93 n93Var, sp1 sp1Var) {
        Object objD = this.a.d(vy4Var, new zx5(this, n93Var, null, 7), sp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    public final float h(long j) {
        return Float.intBitsToFloat((int) (this.d == vd5.V ? j >> 32 : j & 4294967295L));
    }

    public final long i(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        if (this.d == vd5.V) {
            return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final float j(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        double dAtan2 = (float) Math.atan2(Math.abs(Float.intBitsToFloat(i)), Math.abs(Float.intBitsToFloat(i2)));
        vd5 vd5Var = this.d;
        if (dAtan2 >= 0.7853981633974483d) {
            if (vd5Var == vd5.U) {
                return Float.intBitsToFloat(i);
            }
            return 0.0f;
        }
        if (vd5Var == vd5.V) {
            return Float.intBitsToFloat(i2);
        }
        return 0.0f;
    }
}
