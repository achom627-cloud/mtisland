package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l03 implements wo7 {
    public final pz6 a;
    public bp7 b;
    public volatile int c;
    public ei1 d;

    public l03(bj0 bj0Var, pz6 pz6Var, cq7 cq7Var, ch7 ch7Var, eq7 eq7Var) {
        bj0Var.getClass();
        pz6Var.getClass();
        cq7Var.getClass();
        ch7Var.getClass();
        this.a = pz6Var;
        this.c = 2;
        z19.a(mm7.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(sp1 sp1Var) {
        k03 k03Var;
        int i;
        if (sp1Var instanceof k03) {
            k03Var = (k03) sp1Var;
            int i2 = k03Var.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k03Var.a0 = i2 - Integer.MIN_VALUE;
            } else {
                k03Var = new k03(this, sp1Var);
            }
        } else {
            k03Var = new k03(this, sp1Var);
        }
        Object obj = k03Var.Y;
        hr1 hr1Var = hr1.U;
        int i3 = k03Var.a0;
        if (i3 == 0) {
            fy9.e(obj);
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "FlashControl: Waiting for any ongoing update to be completed");
            }
            int i4 = this.c;
            ei1 ei1VarA = this.d;
            if (ei1VarA == null) {
                ei1VarA = z19.a(mm7.a);
            }
            k03Var.X = i4;
            k03Var.a0 = 1;
            if (ei1VarA.s0(k03Var) == hr1Var) {
                return hr1Var;
            }
            i = i4;
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = k03Var.X;
            fy9.e(obj);
        }
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "awaitFlashModeUpdate: initialFlashMode = " + i);
        }
        return new Integer(i);
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        this.b = bp7Var;
        c(this.c, false);
    }

    public final ei1 c(int i, boolean z) {
        if (cba.f("CXCP", 3)) {
            StringBuilder sbO = hi0.o(i, "setFlashAsync: flashMode = ", ", requestControl = ");
            sbO.append(this.b);
            Log.d("CXCP", sbO.toString());
        }
        ei1 ei1Var = new ei1();
        if (this.b == null) {
            uq1.v("Camera is not active.", ei1Var);
            return ei1Var;
        }
        this.c = i;
        ei1 ei1Var2 = this.d;
        if (z) {
            if (ei1Var2 != null) {
                uq1.v("There is a new flash mode being set or camera was closed", ei1Var2);
            }
            this.d = null;
        } else if (ei1Var2 != null) {
            c69.d(ei1Var, ei1Var2);
        }
        this.d = ei1Var;
        pz6 pz6Var = this.a;
        synchronized (pz6Var.d) {
            pz6Var.h = i;
        }
        c69.d(pz6Var.f(), ei1Var);
        return ei1Var;
    }

    @Override // defpackage.wo7
    public final void reset() {
        this.c = 2;
        ei1 ei1Var = this.d;
        if (ei1Var != null) {
            uq1.v("There is a new flash mode being set or camera was closed", ei1Var);
        }
        this.d = null;
        c(2, true);
    }
}
