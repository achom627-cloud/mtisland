package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ac2 implements Iterator, h34 {
    public final /* synthetic */ int U;
    public int V;
    public int W;
    public int X;
    public Object Y;
    public final Object Z;

    public ac2(bc2 bc2Var) {
        this.U = 0;
        this.Z = bc2Var;
        this.V = -1;
        int iC = xu9.c(0, 0, ((CharSequence) bc2Var.b).length());
        this.W = iC;
        this.X = iC;
    }

    public void a() {
        ch5 ch5Var;
        bc2 bc2Var = (bc2) this.Z;
        CharSequence charSequence = (CharSequence) bc2Var.b;
        int i = this.X;
        if (i < 0) {
            this.V = 0;
            this.Y = null;
            return;
        }
        if (i <= charSequence.length() && (ch5Var = (ch5) ((n93) bc2Var.c).k(charSequence, Integer.valueOf(this.X))) != null) {
            int iIntValue = ((Number) ch5Var.U).intValue();
            int iIntValue2 = ((Number) ch5Var.V).intValue();
            this.Y = xu9.i(this.W, iIntValue);
            int i2 = iIntValue + iIntValue2;
            this.W = i2;
            this.X = i2 + (iIntValue2 == 0 ? 1 : 0);
        } else {
            this.Y = new ox3(this.W, r27.A(charSequence), 1);
            this.X = -1;
        }
        this.V = 1;
    }

    public boolean b() {
        this.V = 3;
        int i = this.W;
        if (i == 0) {
            this.V = 2;
        } else {
            f76 f76Var = (f76) this.Z;
            Object[] objArr = f76Var.U;
            int i2 = this.X;
            this.Y = objArr[i2];
            this.V = 1;
            this.X = (i2 + 1) % f76Var.V;
            this.W = i - 1;
        }
        return this.V == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.U) {
            case 0:
                if (this.V == -1) {
                    a();
                }
                return this.V == 1;
            case 1:
                int i = this.V;
                if (i == 0) {
                    return b();
                }
                if (i == 1) {
                    return true;
                }
                if (i != 2) {
                    ev2.o("hasNext called when the iterator is in the FAILED state.");
                }
                return false;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.U) {
            case 0:
                if (this.V == -1) {
                    a();
                }
                if (this.V == 0) {
                    e83.b();
                    return null;
                }
                ox3 ox3Var = (ox3) this.Y;
                ox3Var.getClass();
                this.Y = null;
                this.V = -1;
                return ox3Var;
            case 1:
                int i = this.V;
                if (i == 1) {
                    this.V = 0;
                    return this.Y;
                }
                if (i == 2 || !b()) {
                    e83.b();
                    return null;
                }
                this.V = 0;
                return this.Y;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ac2(f76 f76Var) {
        this.U = 1;
        this.Z = f76Var;
        this.W = f76Var.X;
        this.X = f76Var.W;
    }

    public ac2(jv6 jv6Var, int i, ta3 ta3Var, e5a e5aVar) {
        this.U = 2;
        this.Y = jv6Var;
        this.V = i;
        this.Z = e5aVar;
        this.W = jv6Var.b0;
    }
}
