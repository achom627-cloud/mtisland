package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hr0 extends er0 {
    public final rt0 a;
    public final us6 b;

    public hr0(rt0 rt0Var, us6 us6Var) {
        rt0Var.getClass();
        us6Var.getClass();
        this.a = rt0Var;
        this.b = us6Var;
    }

    public static hr0 h(hr0 hr0Var, rt0 rt0Var) {
        us6 us6Var = hr0Var.b;
        hr0Var.getClass();
        us6Var.getClass();
        return new hr0(rt0Var, us6Var);
    }

    @Override // defpackage.er0
    public final wr0 a(Context context, boolean z, pg1 pg1Var) {
        long jE;
        context.getClass();
        pg1Var.getClass();
        rt0 rt0Var = this.a;
        boolean z2 = rt0Var.m;
        us6 us6Var = this.b;
        if (!z2) {
            if (!rt0Var.f) {
                return new wr0((xr0) null, 0L, 0L, 15);
            }
            long jC = pg1Var.d(Long.valueOf(rt0Var.h)).c(z);
            Integer num = us6Var.l;
            if (num != null) {
                jC = hw4.b(num.intValue());
            }
            return new wr0(xr0.V, jC, rt0Var.d, 8);
        }
        xr0 xr0Var = rt0Var.D;
        Integer num2 = us6Var.l;
        int iOrdinal = rt0Var.E.ordinal();
        if (iOrdinal == 0) {
            jE = rt0Var.e(true, z, pg1Var, num2);
        } else if (iOrdinal == 1) {
            jE = rt0Var.e(false, z, pg1Var, num2);
        } else if (iOrdinal == 2) {
            jE = rt0Var.d(z, pg1Var);
        } else {
            if (iOrdinal != 3) {
                ev2.m();
                return null;
            }
            jE = num2 != null ? hw4.b(num2.intValue()) : rt0Var.d(z, pg1Var);
        }
        return new wr0(xr0Var, jE, rt0Var.d, 8);
    }

    @Override // defpackage.er0
    public final a01 b(Context context, boolean z, pg1 pg1Var) {
        context.getClass();
        pg1Var.getClass();
        return i(true, z, pg1Var);
    }

    @Override // defpackage.er0
    public final a01 c(Context context, boolean z, pg1 pg1Var) {
        context.getClass();
        pg1Var.getClass();
        return i(false, z, pg1Var);
    }

    @Override // defpackage.er0
    public final boolean e(boolean z) {
        rt0 rt0Var = this.a;
        return w4a.f(rt0Var.g(z), rt0Var.h(z)) != er3.U;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr0)) {
            return false;
        }
        hr0 hr0Var = (hr0) obj;
        return oz3.d(this.a, hr0Var.a) && oz3.d(this.b, hr0Var.b);
    }

    @Override // defpackage.er0
    public final String f(Resources resources) {
        resources.getClass();
        return taa.l(this.a.f(true).c, null, false, this.b.c, null, null, null, null, 122);
    }

    @Override // defpackage.er0
    public final String g(Resources resources) {
        resources.getClass();
        iu0 iu0Var = this.a.f(false).c;
        us6 us6Var = this.b;
        return taa.l(iu0Var, null, false, null, us6Var.h, null, us6Var.b(), null, 86);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final a01 i(boolean z, boolean z2, pg1 pg1Var) {
        pq3 pq3Var;
        rt0 rt0Var = this.a;
        iu0 iu0Var = rt0Var.f(z).c;
        long jE = rt0Var.e(z, z2, pg1Var, this.b.l);
        er3 er3VarF = w4a.f(rt0Var.g(z), rt0Var.h(z));
        gr3 gr3VarG = rt0Var.g(z);
        if (rt0Var.m) {
            pq3Var = z ? rt0Var.z : rt0Var.A;
        } else {
            pq3Var = pq3.U;
        }
        return new a01(iu0Var, jE, er3VarF, gr3VarG, pq3Var, 0, 0, null, 0.0f, 8160);
    }

    public final String toString() {
        return "CapsuleContentNotification(notificationSettings=" + this.a + ", notification=" + this.b + ")";
    }
}
