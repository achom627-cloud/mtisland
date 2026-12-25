package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u24 implements Closeable {
    public static final String[] Y = new String[128];
    public int U;
    public int[] V;
    public String[] W;
    public int[] X;

    static {
        for (int i = 0; i <= 31; i++) {
            Y[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = Y;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract double E();

    public abstract int F();

    public abstract String G();

    public abstract int I();

    public final void Q(int i) {
        int i2 = this.U;
        int[] iArr = this.V;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new ii1("Nesting too deep at ".concat(v()));
            }
            this.V = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.W;
            this.W = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.X;
            this.X = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.V;
        int i3 = this.U;
        this.U = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int R(ds1 ds1Var);

    public abstract void T();

    public abstract void U();

    public final void V(String str) throws ae1 {
        StringBuilder sbM = uq1.m(str, " at path ");
        sbM.append(v());
        throw new ae1(sbM.toString());
    }

    public abstract void g();

    public abstract void h();

    public abstract void m();

    public abstract void r();

    public final String v() {
        int i = this.U;
        int[] iArr = this.V;
        String[] strArr = this.W;
        int[] iArr2 = this.X;
        StringBuilder sb = new StringBuilder("$");
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(iArr2[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = strArr[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract boolean y();

    public abstract boolean z();
}
