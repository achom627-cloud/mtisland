package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zr7 extends bs7 implements Iterable, h34 {
    public final String U;
    public final float V;
    public final float W;
    public final float X;
    public final float Y;
    public final float Z;
    public final float a0;
    public final float b0;
    public final List c0;
    public final List d0;

    public zr7(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.U = str;
        this.V = f;
        this.W = f2;
        this.X = f3;
        this.Y = f4;
        this.Z = f5;
        this.a0 = f6;
        this.b0 = f7;
        this.c0 = list;
        this.d0 = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zr7)) {
            zr7 zr7Var = (zr7) obj;
            return oz3.d(this.U, zr7Var.U) && this.V == zr7Var.V && this.W == zr7Var.W && this.X == zr7Var.X && this.Y == zr7Var.Y && this.Z == zr7Var.Z && this.a0 == zr7Var.a0 && this.b0 == zr7Var.b0 && oz3.d(this.c0, zr7Var.c0) && oz3.d(this.d0, zr7Var.d0);
        }
        return false;
    }

    public final int hashCode() {
        return this.d0.hashCode() + uq1.d(this.c0, kq5.d(this.b0, kq5.d(this.a0, kq5.d(this.Z, kq5.d(this.Y, kq5.d(this.X, kq5.d(this.W, kq5.d(this.V, this.U.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new wk5(this);
    }
}
