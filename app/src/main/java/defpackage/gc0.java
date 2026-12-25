package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class gc0 implements Iterable, Serializable {
    public static final gc0 W = new gc0(yy3.b);
    public static final dc0 X;
    public int U = 0;
    public final byte[] V;

    static {
        X = nb.a() ? new hu4(12) : new wd1(12);
    }

    public gc0(byte[] bArr) {
        bArr.getClass();
        this.V = bArr;
    }

    public static int c(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            ev2.j(j33.m(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            ev2.j(hi0.i(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        ev2.j(hi0.i(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static gc0 e(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        return new gc0(X.a(bArr, i, i2));
    }

    public byte b(int i) {
        return this.V[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gc0) || size() != ((gc0) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof gc0)) {
            return obj.equals(this);
        }
        gc0 gc0Var = (gc0) obj;
        int i = this.U;
        int i2 = gc0Var.U;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > gc0Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > gc0Var.size()) {
            StringBuilder sbO = hi0.o(size, "Ran off end of other: 0, ", ", ");
            sbO.append(gc0Var.size());
            throw new IllegalArgumentException(sbO.toString());
        }
        byte[] bArr = gc0Var.V;
        int i3 = i() + size;
        int i4 = i();
        int i5 = gc0Var.i();
        while (i4 < i3) {
            if (this.V[i4] != bArr[i5]) {
                return false;
            }
            i4++;
            i5++;
        }
        return true;
    }

    public void h(int i, byte[] bArr) {
        System.arraycopy(this.V, 0, bArr, 0, i);
    }

    public final int hashCode() {
        int i = this.U;
        if (i != 0) {
            return i;
        }
        int size = size();
        int i2 = i();
        int i3 = size;
        for (int i4 = i2; i4 < i2 + size; i4++) {
            i3 = (i3 * 31) + this.V[i4];
        }
        if (i3 == 0) {
            i3 = 1;
        }
        this.U = i3;
        return i3;
    }

    public int i() {
        return 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zb0(this);
    }

    public byte j(int i) {
        return this.V[i];
    }

    public int size() {
        return this.V.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = z9a.b(this);
        } else {
            int iC = c(0, 47, size());
            strConcat = z9a.b(iC == 0 ? W : new bc0(this.V, i(), iC)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return kq5.q(sb, strConcat, "\">");
    }
}
