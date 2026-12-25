package defpackage;

import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kf0 implements AutoCloseable {
    public final he7 U;
    public final String V;
    public final CameraManager W;
    public final lc0 X;
    public final ju Y;
    public final tz6 Z;
    public final g06 a0;
    public final dq6 b0;
    public final e06 c0;
    public final he0 d0;
    public final dz6 e0;

    public kf0(ix5 ix5Var, he7 he7Var, String str, t04 t04Var) {
        ix5Var.getClass();
        str.getClass();
        this.U = he7Var;
        this.V = str;
        this.W = (CameraManager) ix5Var.get();
        lc0 lc0VarA = l69.a(e69.h(new y37(t04Var), e69.h(he7Var.f, new cr1("CXCP-CameraStatusMonitor"))));
        this.X = lc0VarA;
        this.Y = f4a.a(false);
        tz6 tz6VarA = ws9.a(pk0.a);
        this.Z = tz6VarA;
        this.a0 = pz9.b(tz6VarA);
        rp1 rp1Var = null;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.b0 = dq6VarB;
        this.c0 = pz9.a(dq6VarB);
        this.d0 = pz9.d(new o(this, rp1Var, 23));
        this.e0 = t7a.e(lc0VarA, null, null, new r3(this, rp1Var, 9), 3);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.Y.a()) {
            this.e0.m(null);
            l69.c(this.X, null);
        }
    }
}
