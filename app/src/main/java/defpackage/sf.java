package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Bundle;
import java.util.Arrays;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sf {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public sf(Bundle bundle) {
        this.a = 3;
        bundle.getClass();
        String string = bundle.getString("nav-entry-state:id");
        if (string == null) {
            b0a.b("nav-entry-state:id");
            throw null;
        }
        this.c = string;
        this.b = zz9.d("nav-entry-state:destination-id", bundle);
        Bundle bundle2 = bundle.getBundle("nav-entry-state:args");
        if (bundle2 == null) {
            b0a.b("nav-entry-state:args");
            throw null;
        }
        this.d = bundle2;
        Bundle bundle3 = bundle.getBundle("nav-entry-state:saved-state");
        if (bundle3 != null) {
            this.e = bundle3;
        } else {
            b0a.b("nav-entry-state:saved-state");
            throw null;
        }
    }

    public String a() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.d)[i2];
            if (obj instanceof rl6) {
                rl6 rl6Var = (rl6) obj;
                boolean zD = oz3.d(rl6Var.c(), c37.c);
                int[] iArr = (int[]) this.e;
                if (!zD) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(rl6Var.e(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.e)[i2]);
                    sb.append("]");
                }
            } else if (obj == wd1.a0) {
                sb.append("[<debug info disabled>]");
            } else if (obj != cn2.Z) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public int b() {
        Paint.Cap strokeCap = ((Paint) this.c).getStrokeCap();
        int i = strokeCap == null ? -1 : tf.a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public int c() {
        Paint.Join strokeJoin = ((Paint) this.c).getStrokeJoin();
        int i = strokeJoin == null ? -1 : tf.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public void d() {
        po6 po6Var = new po6();
        po6Var.a = new u86();
        po6Var.b = new u86();
        po6Var.c = new u86();
        po6Var.d = new u86();
        po6Var.e = new i(0.0f);
        po6Var.f = new i(0.0f);
        po6Var.g = new i(0.0f);
        po6Var.h = new i(0.0f);
        int i = 0;
        po6Var.i = new cn2(i);
        po6Var.j = new cn2(i);
        po6Var.k = new cn2(i);
        po6Var.l = new cn2(i);
        this.c = po6Var;
        this.d = new int[10][];
        this.e = new po6[10];
    }

    public void e() {
        int i = this.b * 2;
        this.d = Arrays.copyOf((Object[]) this.d, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        bt.n(0, 0, 14, (int[]) this.e, iArr);
        this.e = iArr;
    }

    public void f(float f) {
        ((Paint) this.c).setAlpha((int) Math.rint(f * 255.0f));
    }

    public void g(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        g08.a.b((Paint) this.c, i);
    }

    public void h(long j) {
        g08.a.c((Paint) this.c, j);
    }

    public void i(o40 o40Var) {
        this.e = o40Var;
        ((Paint) this.c).setColorFilter(o40Var != null ? o40Var.a : null);
    }

    public void j(int i) {
        ((Paint) this.c).setFilterBitmap(!(i == 0));
    }

    public void k(Shader shader) {
        this.d = shader;
        ((Paint) this.c).setShader(shader);
    }

    public void l(int i) {
        Paint.Cap cap;
        Paint paint = (Paint) this.c;
        if (i == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public void m(int i) {
        Paint.Join join;
        Paint paint = (Paint) this.c;
        if (i == 0) {
            join = Paint.Join.MITER;
        } else if (i == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public void n(float f) {
        ((Paint) this.c).setStrokeWidth(f);
    }

    public void o(int i) {
        ((Paint) this.c).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public void p(Throwable th) {
        boolean z = th instanceof TimeoutException;
        cu8 cu8Var = (cu8) this.e;
        if (z) {
            cu8Var.N(102, 28, pu8.s);
            uq8.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            cu8Var.N(95, 28, pu8.s);
            uq8.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.d).run();
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return a();
            default:
                return super.toString();
        }
    }

    public sf(cu8 cu8Var, int i, on1 on1Var, Runnable runnable) {
        this.a = 6;
        this.b = i;
        this.c = on1Var;
        this.d = runnable;
        this.e = cu8Var;
    }

    public sf(mj mjVar, mj mjVar2, mj mjVar3, int i) {
        this.a = 1;
        this.c = mjVar;
        this.d = mjVar2;
        this.e = mjVar3;
        this.b = i;
    }

    public sf(q14 q14Var) {
        this.a = 2;
        q14Var.getClass();
        this.c = q14Var;
        this.d = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.e = iArr;
        this.b = -1;
    }

    public sf(uz4 uz4Var, int i) {
        this.a = 3;
        this.c = uz4Var.Z;
        this.b = i;
        wz4 wz4Var = uz4Var.b0;
        this.d = wz4Var.a();
        Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
        this.e = bundleA;
        wz4Var.h.r(bundleA);
    }

    public /* synthetic */ sf() {
        this.a = 5;
    }

    public sf(Paint paint) {
        this.a = 0;
        this.c = paint;
        this.b = 3;
    }

    public sf(int i, f90 f90Var, xq1 xq1Var, t13 t13Var) {
        this.a = 4;
        this.c = t13Var;
        this.b = i;
        this.d = f90Var;
        this.e = xq1Var;
    }
}
