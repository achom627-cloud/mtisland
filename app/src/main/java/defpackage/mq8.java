package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mq8 implements Iterator {
    public int U;
    public int V;
    public int W;
    public final /* synthetic */ or8 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ or8 Z;

    public mq8(or8 or8Var, int i) {
        this.Y = i;
        this.Z = or8Var;
        this.X = or8Var;
        this.U = or8Var.Y;
        this.V = or8Var.isEmpty() ? -1 : 0;
        this.W = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.V >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object hr8Var;
        or8 or8Var = this.X;
        if (or8Var.Y != this.U) {
            ev2.b();
            return null;
        }
        if (!hasNext()) {
            e83.b();
            return null;
        }
        int i = this.V;
        this.W = i;
        int i2 = this.Y;
        or8 or8Var2 = this.Z;
        switch (i2) {
            case 0:
                Object obj = or8.d0;
                hr8Var = or8Var2.b()[i];
                break;
            case 1:
                hr8Var = new hr8(or8Var2, i);
                break;
            default:
                Object obj2 = or8.d0;
                hr8Var = or8Var2.c()[i];
                break;
        }
        int i3 = this.V + 1;
        if (i3 >= or8Var.Z) {
            i3 = -1;
        }
        this.V = i3;
        return hr8Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        or8 or8Var = this.X;
        if (or8Var.Y != this.U) {
            ev2.b();
            return;
        }
        z69.e("no calls to next() since the last call to remove()", this.W >= 0);
        this.U += 32;
        or8Var.remove(or8Var.b()[this.W]);
        this.V--;
        this.W = -1;
    }
}
