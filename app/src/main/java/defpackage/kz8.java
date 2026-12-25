package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kz8 implements Iterable, Serializable {
    public static final mz8 V = new mz8(g39.a);
    public int U = 0;

    static {
        int i = my8.a;
    }

    public static int l(int i, int i2, int i3) {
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

    public static mz8 m(byte[] bArr, int i, int i2) {
        try {
            l(i, i + i2, bArr.length);
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return new mz8(bArr2);
        } catch (d49 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static /* bridge */ /* synthetic */ boolean n(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        l(i, i4, bArr.length);
        l(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte b(int i);

    public abstract int c(int i, int i2);

    public abstract int e();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kz8)) {
            return false;
        }
        kz8 kz8Var = (kz8) obj;
        int iE = e();
        if (iE != kz8Var.e()) {
            return false;
        }
        if (iE == 0) {
            return true;
        }
        int i = this.U;
        int i2 = kz8Var.U;
        if (i == 0 || i2 == 0 || i == i2) {
            return k(kz8Var);
        }
        return false;
    }

    public abstract kz8 h(int i, int i2);

    public final int hashCode() {
        int iC = this.U;
        if (iC == 0) {
            int iE = e();
            iC = c(iE, iE);
            if (iC == 0) {
                iC = 1;
            }
            this.U = iC;
        }
        return iC;
    }

    public abstract void i(int i, byte[] bArr);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zb0(this);
    }

    public abstract void j(vp vpVar);

    public abstract boolean k(kz8 kz8Var);

    public final String toString() {
        byte[] bArr;
        String strConcat;
        byte[] bArr2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iE = e();
        if (e() <= 50) {
            int iE2 = e();
            if (iE2 == 0) {
                bArr2 = g39.a;
            } else {
                byte[] bArr3 = new byte[iE2];
                i(iE2, bArr3);
                bArr2 = bArr3;
            }
            strConcat = h99.k(bArr2);
        } else {
            kz8 kz8VarH = h(0, 47);
            int iE3 = kz8VarH.e();
            if (iE3 == 0) {
                bArr = g39.a;
            } else {
                byte[] bArr4 = new byte[iE3];
                kz8VarH.i(iE3, bArr4);
                bArr = bArr4;
            }
            strConcat = h99.k(bArr).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iE);
        sb.append(" contents=\"");
        return kq5.q(sb, strConcat, "\">");
    }
}
