package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w56 implements Closeable {
    public final l46 U;
    public final cx5 V;
    public final String W;
    public final int X;
    public final ji3 Y;
    public final gj3 Z;
    public final z56 a0;
    public final yw6 b0;
    public final w56 c0;
    public final w56 d0;
    public final w56 e0;
    public final long f0;
    public final long g0;
    public final fw2 h0;
    public final jh7 i0;

    public w56(l46 l46Var, cx5 cx5Var, String str, int i, ji3 ji3Var, gj3 gj3Var, z56 z56Var, yw6 yw6Var, w56 w56Var, w56 w56Var2, w56 w56Var3, long j, long j2, fw2 fw2Var, jh7 jh7Var) {
        l46Var.getClass();
        cx5Var.getClass();
        str.getClass();
        z56Var.getClass();
        jh7Var.getClass();
        this.U = l46Var;
        this.V = cx5Var;
        this.W = str;
        this.X = i;
        this.Y = ji3Var;
        this.Z = gj3Var;
        this.a0 = z56Var;
        this.b0 = yw6Var;
        this.c0 = w56Var;
        this.d0 = w56Var2;
        this.e0 = w56Var3;
        this.f0 = j;
        this.g0 = j2;
        this.h0 = fw2Var;
        this.i0 = jh7Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a0.close();
    }

    public final v56 g() {
        v56 v56Var = new v56();
        v56Var.c = -1;
        v56Var.g = z56.U;
        v56Var.o = jh7.B;
        v56Var.a = this.U;
        v56Var.b = this.V;
        v56Var.c = this.X;
        v56Var.d = this.W;
        v56Var.e = this.Y;
        v56Var.f = this.Z.e();
        v56Var.g = this.a0;
        v56Var.h = this.b0;
        v56Var.i = this.c0;
        v56Var.j = this.d0;
        v56Var.k = this.e0;
        v56Var.l = this.f0;
        v56Var.m = this.g0;
        v56Var.n = this.h0;
        v56Var.o = this.i0;
        return v56Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.V + ", code=" + this.X + ", message=" + this.W + ", url=" + this.U.a + '}';
    }
}
