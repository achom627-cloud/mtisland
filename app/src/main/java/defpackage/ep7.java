package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ep7 extends e67 implements z83 {
    public int Y;
    public int Z;
    public final /* synthetic */ ip7 a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep7(ip7 ip7Var, int i, rp1 rp1Var) {
        super(1, rp1Var);
        this.a0 = ip7Var;
        this.b0 = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        return ((ep7) u((rp1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new ep7(this.a0, this.b0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        ei1 ei1VarA;
        int i2 = this.Z;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "UseCaseCameraRequestControlImpl#setTorchOffAsync");
                }
                ip7 ip7Var = this.a0;
                int i3 = this.b0;
                ci0 ci0VarA = ip7Var.c.a();
                this.Y = i3;
                this.Z = 1;
                obj = ci0VarA.h(this);
                hr1 hr1Var = hr1.U;
                if (obj == hr1Var) {
                    return hr1Var;
                }
                i = i3;
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.Y;
                fy9.e(obj);
            }
            AutoCloseable autoCloseable = (AutoCloseable) obj;
            try {
                fi0 fi0Var = (fi0) autoCloseable;
                p8 p8Var = new p8(i);
                if (fi0Var.U.a()) {
                    ev2.p("Cannot call setTorchOff on ", fi0Var, " after close.");
                    ei1VarA = null;
                } else {
                    tp1 tp1Var = fi0Var.W;
                    tp1Var.getClass();
                    ei1VarA = tp1.a(tp1Var, p8Var, null, null, new o03(0), null, null, null, 118);
                }
                q4a.c(autoCloseable, null);
                return ei1VarA;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    q4a.c(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (CancellationException e) {
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "Cannot acquire the CameraGraph.Session", e);
            }
            return ip7.l;
        }
    }
}
