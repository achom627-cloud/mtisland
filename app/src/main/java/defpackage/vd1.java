package defpackage;

import android.app.PendingIntent;
import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vd1 {
    public final gr1 a;
    public final tz6 b;
    public final g06 c;
    public dz6 d;
    public ud1 e;
    public sd1 f;

    public vd1(gr1 gr1Var) {
        this.a = gr1Var;
        tz6 tz6VarA = ws9.a(null);
        this.b = tz6VarA;
        this.c = pz9.b(tz6VarA);
    }

    public static long a(ud1 ud1Var) {
        boolean z = ud1Var.e;
        long j = ud1Var.g;
        if (!z) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - ud1Var.f;
        int iOrdinal = ud1Var.a.ordinal();
        if (iOrdinal == 0) {
            return j + jElapsedRealtime;
        }
        if (iOrdinal == 1) {
            return Math.max(0L, j - jElapsedRealtime);
        }
        ev2.m();
        return 0L;
    }

    public final void b(sd1 sd1Var) {
        tz6 tz6Var = this.b;
        rp1 rp1Var = null;
        if (sd1Var == null) {
            tz6Var.k(null);
            dz6 dz6Var = this.d;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            this.d = null;
            this.e = null;
            this.f = null;
            tz6Var.k(null);
            return;
        }
        if (oz3.d(this.f, sd1Var)) {
            this.f = sd1Var;
            return;
        }
        this.f = sd1Var;
        boolean z = sd1Var.h;
        td1 td1Var = td1.V;
        td1 td1Var2 = z ? td1Var : td1.U;
        String str = sd1Var.b;
        PendingIntent pendingIntent = sd1Var.c;
        List list = sd1Var.j;
        boolean z2 = sd1Var.g;
        ud1 ud1Var = new ud1(td1Var2, str, pendingIntent, list, z2, sd1Var.k, sd1Var.f);
        this.e = ud1Var;
        long jA = a(ud1Var);
        td1 td1Var3 = td1Var2;
        tc1 tc1Var = new tc1(td1Var3, jA, str, pendingIntent, list, z2 && (td1Var3 != td1Var || jA > 0));
        tz6Var.getClass();
        tz6Var.l(null, tc1Var);
        dz6 dz6Var2 = this.d;
        if (dz6Var2 != null) {
            dz6Var2.m(null);
        }
        this.d = t7a.e(this.a, af2.a, null, new ou0(this, rp1Var, 12), 2);
    }
}
