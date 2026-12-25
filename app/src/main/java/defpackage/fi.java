package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fi implements vq1 {
    public final /* synthetic */ int U;
    public final Object V;
    public final Object W;

    public fi(n16 n16Var) {
        this.U = 1;
        this.V = n16Var;
        this.W = new kf1(3);
    }

    @Override // defpackage.xq1
    public final xq1 F(xq1 xq1Var) {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return e69.h(this, xq1Var);
    }

    @Override // defpackage.xq1
    public final vq1 Q(wq1 wq1Var) {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return e69.f(this, wq1Var);
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return n93Var.k(obj, this);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final Object a(z83 z83Var, rp1 rp1Var) {
        ek5 ek5Var;
        boolean z;
        Object objV;
        int i = 2;
        int i2 = 1;
        switch (this.U) {
            case 0:
                di diVar = (di) this.W;
                wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
                wl0Var.x();
                ei eiVar = new ei(wl0Var, this, z83Var);
                if (oz3.d(diVar.W, (Choreographer) this.V)) {
                    synchronized (diVar.Y) {
                        diVar.a0.add(eiVar);
                        if (!diVar.d0) {
                            diVar.d0 = true;
                            diVar.W.postFrameCallback(diVar.e0);
                        }
                        break;
                    }
                    wl0Var.z(new i5(i, diVar, eiVar));
                } else {
                    ((Choreographer) this.V).postFrameCallback(eiVar);
                    wl0Var.z(new i5(3, this, eiVar));
                }
                return wl0Var.v();
            case 1:
                wl0 wl0Var2 = new wl0(1, o6a.c(rp1Var));
                wl0Var2.x();
                kf1 kf1Var = (kf1) this.W;
                p80 p80Var = new p80();
                p80Var.a = wl0Var2;
                p80Var.b = z83Var;
                wl0Var2.z(new ng(i2, kf1Var.u(p80Var, (n16) this.V)));
                return wl0Var2.v();
            default:
                if (rp1Var instanceof ek5) {
                    ek5Var = (ek5) rp1Var;
                    int i3 = ek5Var.a0;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ek5Var.a0 = i3 - Integer.MIN_VALUE;
                    } else {
                        ek5Var = new ek5(this, rp1Var);
                    }
                } else {
                    ek5Var = new ek5(this, rp1Var);
                }
                Object obj = ek5Var.Y;
                hr1 hr1Var = hr1.U;
                int i4 = ek5Var.a0;
                if (i4 == 0) {
                    fy9.e(obj);
                    j30 j30Var = (j30) this.W;
                    ek5Var.X = z83Var;
                    ek5Var.a0 = 1;
                    synchronized (j30Var.c) {
                        z = j30Var.b;
                    }
                    if (z) {
                        objV = mm7.a;
                    } else {
                        wl0 wl0Var3 = new wl0(1, o6a.c(ek5Var));
                        wl0Var3.x();
                        synchronized (j30Var.c) {
                            ((ArrayList) j30Var.e).add(wl0Var3);
                        }
                        wl0Var3.z(new i5(20, j30Var, wl0Var3));
                        objV = wl0Var3.v();
                        if (objV != hr1Var) {
                            objV = mm7.a;
                        }
                    }
                    if (objV != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z83Var = ek5Var.X;
                fy9.e(obj);
                fi fiVar = (fi) this.V;
                ek5Var.X = null;
                ek5Var.a0 = 2;
                Object objA = fiVar.a(z83Var, ek5Var);
                if (objA != hr1Var) {
                    return objA;
                }
                return hr1Var;
        }
    }

    @Override // defpackage.xq1
    public final xq1 d0(wq1 wq1Var) {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return e69.g(this, wq1Var);
    }

    @Override // defpackage.vq1
    public wq1 getKey() {
        return sv4.Y;
    }

    public fi(fi fiVar) {
        this.U = 2;
        this.V = fiVar;
        this.W = new j30(2);
    }

    public fi(Choreographer choreographer, di diVar) {
        this.U = 0;
        this.V = choreographer;
        this.W = diVar;
    }
}
