package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zb0 implements Iterator {
    public final /* synthetic */ int U = 2;
    public int V = 0;
    public final int W;
    public final Serializable X;

    public zb0(kz8 kz8Var) {
        this.X = kz8Var;
        this.W = kz8Var.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.U) {
            case 0:
                return this.V < this.W;
            case 1:
                return this.V < this.W;
            case 2:
                return this.V < this.W;
            default:
                return this.V < this.W;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.U;
        Object obj = this.X;
        int i2 = this.W;
        switch (i) {
            case 0:
                int i3 = this.V;
                if (i3 < i2) {
                    this.V = i3 + 1;
                    return Byte.valueOf(((ec0) obj).k(i3));
                }
                e83.b();
                return null;
            case 1:
                int i4 = this.V;
                if (i4 < i2) {
                    this.V = i4 + 1;
                    return Byte.valueOf(((gc0) obj).j(i4));
                }
                e83.b();
                return null;
            case 2:
                int i5 = this.V;
                if (i5 < i2) {
                    this.V = i5 + 1;
                    return Byte.valueOf(((byte[]) obj)[i5]);
                }
                e83.b();
                return null;
            default:
                int i6 = this.V;
                if (i6 < i2) {
                    this.V = i6 + 1;
                    return Byte.valueOf(((kz8) obj).b(i6));
                }
                e83.b();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zb0(int i, byte[] bArr) {
        this.X = bArr;
        this.W = i;
    }

    public zb0(ec0 ec0Var) {
        this.X = ec0Var;
        this.W = ec0Var.size();
    }

    public zb0(gc0 gc0Var) {
        this.X = gc0Var;
        this.W = gc0Var.size();
    }
}
