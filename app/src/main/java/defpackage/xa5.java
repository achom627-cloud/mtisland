package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xa5 implements OnBackAnimationCallback {
    public final /* synthetic */ wa5 a;

    public xa5(wa5 wa5Var) {
        this.a = wa5Var;
    }

    public final void onBackCancelled() {
        wa5 wa5Var = this.a;
        gh5 gh5Var = wa5Var.a;
        if (gh5Var == null) {
            ev2.r("This input is not added to any dispatcher.");
            return;
        }
        if (!wa5Var.b) {
            gh5Var.m(wa5Var, null);
        }
        l15 l15Var = (l15) gh5Var.W;
        l15Var.getClass();
        if (wa5Var.equals(l15Var.i) && -1 == l15Var.h) {
            i15 i15VarC = l15Var.g;
            if (i15VarC == null) {
                i15VarC = l15Var.c(-1);
            }
            l15Var.g = null;
            l15Var.h = 0;
            l15Var.i = null;
            if (i15VarC != null) {
                i15VarC.a();
            }
            tz6 tz6Var = l15Var.a;
            tz6Var.getClass();
            tz6Var.l(null, m15.a);
        }
        wa5Var.b = false;
    }

    public final void onBackInvoked() {
        this.a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        g15 g15VarA = d39.a(backEvent);
        wa5 wa5Var = this.a;
        gh5 gh5Var = wa5Var.a;
        if (gh5Var == null) {
            ev2.r("This input is not added to any dispatcher.");
            return;
        }
        if (wa5Var.b) {
            l15 l15Var = (l15) gh5Var.W;
            l15Var.getClass();
            if (wa5Var.equals(l15Var.i) && -1 == l15Var.h) {
                i15 i15VarC = l15Var.g;
                if (i15VarC == null) {
                    i15VarC = l15Var.c(-1);
                }
                if (i15VarC != null) {
                    i15VarC.c(g15VarA);
                }
                tz6 tz6Var = l15Var.a;
                n15 n15Var = new n15(g15VarA);
                tz6Var.getClass();
                tz6Var.l(null, n15Var);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        g15 g15VarA = d39.a(backEvent);
        wa5 wa5Var = this.a;
        gh5 gh5Var = wa5Var.a;
        if (gh5Var == null) {
            ev2.r("This input is not added to any dispatcher.");
        } else {
            if (wa5Var.b) {
                return;
            }
            gh5Var.m(wa5Var, g15VarA);
            wa5Var.b = true;
        }
    }
}
