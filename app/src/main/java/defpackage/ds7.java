package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ds7 extends bs7 {
    public final String U;
    public final List V;
    public final int W;
    public final x80 X;
    public final float Y;
    public final x80 Z;
    public final float a0;
    public final float b0;
    public final int c0;
    public final int d0;
    public final float e0;
    public final float f0;
    public final float g0;
    public final float h0;

    public ds7(String str, List list, int i, x80 x80Var, float f, x80 x80Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.U = str;
        this.V = list;
        this.W = i;
        this.X = x80Var;
        this.Y = f;
        this.Z = x80Var2;
        this.a0 = f2;
        this.b0 = f3;
        this.c0 = i2;
        this.d0 = i3;
        this.e0 = f4;
        this.f0 = f5;
        this.g0 = f6;
        this.h0 = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ds7.class != obj.getClass()) {
            return false;
        }
        ds7 ds7Var = (ds7) obj;
        return this.U.equals(ds7Var.U) && oz3.d(this.X, ds7Var.X) && this.Y == ds7Var.Y && oz3.d(this.Z, ds7Var.Z) && this.a0 == ds7Var.a0 && this.b0 == ds7Var.b0 && this.c0 == ds7Var.c0 && this.d0 == ds7Var.d0 && this.e0 == ds7Var.e0 && this.f0 == ds7Var.f0 && this.g0 == ds7Var.g0 && this.h0 == ds7Var.h0 && this.W == ds7Var.W && oz3.d(this.V, ds7Var.V);
    }

    public final int hashCode() {
        int iD = uq1.d(this.V, this.U.hashCode() * 31, 31);
        x80 x80Var = this.X;
        int iD2 = kq5.d(this.Y, (iD + (x80Var != null ? x80Var.hashCode() : 0)) * 31, 31);
        x80 x80Var2 = this.Z;
        return Integer.hashCode(this.W) + kq5.d(this.h0, kq5.d(this.g0, kq5.d(this.f0, kq5.d(this.e0, hi0.x(this.d0, hi0.x(this.c0, kq5.d(this.b0, kq5.d(this.a0, (iD2 + (x80Var2 != null ? x80Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
