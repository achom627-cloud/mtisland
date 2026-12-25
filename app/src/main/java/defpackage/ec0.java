package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ec0 implements Iterable, Serializable {
    public static final fc0 V = new fc0(xy3.a);
    public static final cc0 W;
    public int U = 0;

    static {
        W = mb.a() ? new ro3(12) : new m7a(11);
    }

    public static boolean b(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        c(i, i4, bArr.length);
        c(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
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

    public static fc0 e(byte[] bArr, int i, int i2) {
        try {
            return h(bArr, i, i2);
        } catch (yz3 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static fc0 h(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return V;
        }
        c(i, i + i2, bArr.length);
        return new fc0(W.a(bArr, i, i2));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ec0)) {
            return false;
        }
        ec0 ec0Var = (ec0) obj;
        int size = size();
        if (size != ec0Var.size()) {
            return false;
        }
        if (size == 0) {
            return true;
        }
        int i = this.U;
        int i2 = ec0Var.U;
        if (i == 0 || i2 == 0 || i == i2) {
            return j(ec0Var);
        }
        return false;
    }

    public final int hashCode() {
        int iL = this.U;
        if (iL == 0) {
            int size = size();
            iL = l(size, size);
            if (iL == 0) {
                iL = 1;
            }
            this.U = iL;
        }
        return iL;
    }

    public abstract void i(int i, byte[] bArr);

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zb0(this);
    }

    public abstract boolean j(ec0 ec0Var);

    public abstract byte k(int i);

    public abstract int l(int i, int i2);

    public abstract ec0 m(int i, int i2);

    public abstract void n(se1 se1Var);

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        String strA = size() <= 50 ? y9a.a(this) : y9a.a(m(0, 47)).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return kq5.q(sb, strA, "\">");
    }
}
