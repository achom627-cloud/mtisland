package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ei3 extends zq1 implements mb2 {
    public final Handler W;
    public final String X;
    public final boolean Y;
    public final ei3 Z;

    public ei3(Handler handler, String str, boolean z) {
        this.W = handler;
        this.X = str;
        this.Y = z;
        this.Z = z ? this : new ei3(handler, str, true);
    }

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        if (this.W.post(runnable)) {
            return;
        }
        v0(xq1Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ei3)) {
            return false;
        }
        ei3 ei3Var = (ei3) obj;
        return ei3Var.W == this.W && ei3Var.Y == this.Y;
    }

    @Override // defpackage.mb2
    public final void g(long j, wl0 wl0Var) {
        kd kdVar = new kd(18, wl0Var, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.W.postDelayed(kdVar, j)) {
            wl0Var.z(new s61(24, this, kdVar));
        } else {
            v0(wl0Var.Y, kdVar);
        }
    }

    public final int hashCode() {
        return (this.Y ? 1231 : 1237) ^ System.identityHashCode(this.W);
    }

    @Override // defpackage.zq1
    public final boolean t0(xq1 xq1Var) {
        return (this.Y && oz3.d(Looper.myLooper(), this.W.getLooper())) ? false : true;
    }

    @Override // defpackage.zq1
    public final String toString() {
        ei3 ei3Var;
        String str;
        da2 da2Var = af2.a;
        ei3 ei3Var2 = yj4.a;
        if (this == ei3Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ei3Var = ei3Var2.Z;
            } catch (UnsupportedOperationException unused) {
                ei3Var = null;
            }
            str = this == ei3Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.X;
        if (string == null) {
            string = this.W.toString();
        }
        return this.Y ? uq1.k(string, ".immediate") : string;
    }

    @Override // defpackage.zq1
    public final zq1 u0(int i) {
        gaa.a(i);
        return this;
    }

    public final void v0(xq1 xq1Var, Runnable runnable) {
        u6a.a(xq1Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        da2 da2Var = af2.a;
        o92.W.T(xq1Var, runnable);
    }

    @Override // defpackage.mb2
    public final mf2 y(long j, final Runnable runnable, xq1 xq1Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.W.postDelayed(runnable, j)) {
            return new mf2() { // from class: di3
                @Override // defpackage.mf2
                public final void a() {
                    this.U.W.removeCallbacks(runnable);
                }
            };
        }
        v0(xq1Var, runnable);
        return g45.U;
    }

    public ei3(Handler handler) {
        this(handler, null, false);
    }
}
