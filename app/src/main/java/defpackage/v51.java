package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v51 implements Iterator, h34 {
    public final /* synthetic */ int U;
    public int V;
    public String W;
    public final /* synthetic */ z51 X;

    public v51(z51 z51Var, int i) {
        this.U = i;
        switch (i) {
            case 1:
                this.X = z51Var;
                while (true) {
                    int i2 = this.V;
                    z51 z51Var2 = this.X;
                    if (i2 < z51Var2.Y) {
                        int i3 = z51Var2.X[i2];
                        if (i3 < 0 || z51Var2.U[i3] == null) {
                            this.V = i2 + 1;
                        }
                    }
                    break;
                }
                break;
            case 2:
                this.X = z51Var;
                while (true) {
                    int i4 = this.V;
                    z51 z51Var3 = this.X;
                    if (i4 < z51Var3.Y) {
                        int i5 = z51Var3.X[i4];
                        if (i5 < 0 || z51Var3.U[i5] == null) {
                            this.V = i4 + 1;
                        }
                    }
                    break;
                }
                break;
            default:
                this.X = z51Var;
                while (true) {
                    int i6 = this.V;
                    z51 z51Var4 = this.X;
                    if (i6 < z51Var4.Y) {
                        int i7 = z51Var4.X[i6];
                        if (i7 < 0 || z51Var4.U[i7] == null) {
                            this.V = i6 + 1;
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.U;
        z51 z51Var = this.X;
        switch (i) {
            case 0:
                return this.V < z51Var.Y;
            case 1:
                return this.V < z51Var.Y;
            default:
                return this.V < z51Var.Y;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i;
        int i2;
        int i3;
        int i4 = this.U;
        Object obj = null;
        z51 z51Var = this.X;
        switch (i4) {
            case 0:
                if (!hasNext()) {
                    e83.b();
                    return null;
                }
                int i5 = z51Var.X[this.V];
                String str = z51Var.U[i5];
                str.getClass();
                this.W = str;
                Object obj2 = z51Var.V[i5];
                obj2.getClass();
                x51 x51Var = new x51(z51Var, str, obj2);
                this.V++;
                while (true) {
                    int i6 = this.V;
                    if (i6 < z51Var.Y && ((i = z51Var.X[i6]) < 0 || z51Var.U[i] == null)) {
                        this.V = i6 + 1;
                    }
                }
                return x51Var;
            case 1:
                if (!hasNext()) {
                    e83.b();
                    return null;
                }
                String str2 = z51Var.U[z51Var.X[this.V]];
                str2.getClass();
                this.W = str2;
                this.V++;
                while (true) {
                    int i7 = this.V;
                    if (i7 < z51Var.Y && ((i2 = z51Var.X[i7]) < 0 || z51Var.U[i2] == null)) {
                        this.V = i7 + 1;
                    }
                }
                String str3 = this.W;
                str3.getClass();
                return str3;
            default:
                if (hasNext()) {
                    int i8 = z51Var.X[this.V];
                    String str4 = z51Var.U[i8];
                    str4.getClass();
                    this.W = str4;
                    obj = z51Var.V[i8];
                    obj.getClass();
                    this.V++;
                    while (true) {
                        int i9 = this.V;
                        if (i9 < z51Var.Y && ((i3 = z51Var.X[i9]) < 0 || z51Var.U[i3] == null)) {
                            this.V = i9 + 1;
                        }
                    }
                } else {
                    e83.b();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.U;
        z51 z51Var = this.X;
        switch (i) {
            case 0:
                String str = this.W;
                if (str == null) {
                    ev2.r("next() must be called before remove()");
                } else {
                    z51Var.remove(str);
                    this.W = null;
                }
                break;
            case 1:
                String str2 = this.W;
                if (str2 == null) {
                    ev2.r("next() must be called before remove()");
                } else {
                    z51Var.remove(str2);
                    this.W = null;
                }
                break;
            default:
                String str3 = this.W;
                if (str3 == null) {
                    ev2.r("next() must be called before remove()");
                } else {
                    z51Var.remove(str3);
                    this.W = null;
                }
                break;
        }
    }
}
