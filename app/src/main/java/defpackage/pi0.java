package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pi0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qi0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pi0(qi0 qi0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qi0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((pi0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qi0 qi0Var = this.a0;
        switch (i) {
            case 0:
                return new pi0(qi0Var, rp1Var, 0);
            default:
                return new pi0(qi0Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                hr1 hr1Var = hr1.U;
                int i = this.Z;
                if (i == 0) {
                    fy9.e(obj);
                    bk0 bk0Var = this.a0.Y;
                    bw bwVar = new bw(8);
                    synchronized (bk0Var.a) {
                        try {
                            if (!bk0Var.g) {
                                if (cba.f("CXCP", 3)) {
                                    Log.d("CXCP", "Camera is removed, forcing state to CLOSED.");
                                }
                                bk0Var.g = true;
                                ni0 ni0Var = ni0.W;
                                bk0Var.e = ni0Var;
                                bk0Var.f = bwVar;
                                bk0Var.c(ni0Var, bwVar);
                                bk0Var.d = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    xp7 xp7Var = this.a0.U;
                    this.Z = 1;
                    if (xp7Var.e(this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
            default:
                qi0 qi0Var = this.a0;
                hr1 hr1Var2 = hr1.U;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    xp7 xp7Var2 = qi0Var.U;
                    this.Z = 1;
                    if (xp7Var2.e(this) == hr1Var2) {
                        return hr1Var2;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                l69.c(qi0Var.X.a, null);
                return mm7.a;
        }
    }
}
