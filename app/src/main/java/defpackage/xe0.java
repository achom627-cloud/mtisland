package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xe0 implements k46 {
    public final Object U = new Object();
    public final Object V = new Object();
    public ag0 W = new ag0(0);
    public ei1 X;
    public ei1 Y;

    @Override // defpackage.k46
    public final void Q(z46 z46Var, long j, se seVar) {
        synchronized (this.V) {
            ei1 ei1Var = this.X;
            if (ei1Var != null) {
                if (oz3.d(((u77) z46Var.a(v77.a, u77.b)).a.get("Camera2CameraControl.tag"), Integer.valueOf(ei1Var.hashCode()))) {
                    ei1Var.e0(null);
                    this.X = null;
                    ei1 ei1Var2 = this.Y;
                    if (ei1Var2 != null) {
                        ei1Var2.e0(null);
                        this.Y = null;
                    }
                }
            }
        }
    }

    public final ei1 a(bp7 bp7Var, boolean z) {
        bg0 bg0VarA;
        ei1 ei1Var = new ei1();
        synchronized (this.U) {
            bg0VarA = this.W.a();
        }
        synchronized (this.V) {
            try {
                if (bp7Var != null) {
                    ei1 ei1Var2 = this.X;
                    if (z) {
                        if (ei1Var2 != null) {
                            ei1Var2.y0(new k30("Camera2CameraControl was updated with new options."));
                        }
                    } else if (ei1Var2 != null) {
                        c69.d(ei1Var, ei1Var2);
                    }
                    this.X = ei1Var;
                    Map mapSingletonMap = Collections.singletonMap("Camera2CameraControl.tag", Integer.valueOf(ei1Var.hashCode()));
                    mapSingletonMap.getClass();
                    bp7Var.h(bg0VarA, mapSingletonMap);
                } else {
                    ei1 ei1Var3 = this.Y;
                    if (ei1Var3 != null) {
                        ei1Var3.y0(new k30("Camera2CameraControl was updated with new options."));
                    }
                    this.Y = ei1Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ei1Var;
    }
}
