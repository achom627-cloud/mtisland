package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vl3 {
    public long c;
    public final k06 d;
    public int g;
    public int h;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public bj3[] e = new bj3[8];
    public int f = 7;

    public vl3(mm3 mm3Var) {
        this.d = new k06(mm3Var);
    }

    public final void a(bj3 bj3Var) {
        this.b.add(bj3Var);
        long jD = this.c + ((long) (bj3Var.b.d() + bj3Var.a.d()));
        this.c = jD;
        if (jD <= 262144) {
            return;
        }
        e83.i("header byte count limit of 262144 exceeded");
    }

    public final int b(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.e.length;
            while (true) {
                length--;
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                bj3 bj3Var = this.e[length];
                bj3Var.getClass();
                int i4 = bj3Var.c;
                i -= i4;
                this.h -= i4;
                this.g--;
                i3++;
            }
            bj3[] bj3VarArr = this.e;
            System.arraycopy(bj3VarArr, i2 + 1, bj3VarArr, i2 + 1 + i3, this.g);
            this.f += i3;
        }
        return i3;
    }

    public final ic0 c(int i) throws IOException {
        if (i >= 0) {
            bj3[] bj3VarArr = xl3.a;
            if (i <= bj3VarArr.length - 1) {
                return bj3VarArr[i].a;
            }
        }
        int length = this.f + 1 + (i - xl3.a.length);
        if (length >= 0) {
            bj3[] bj3VarArr2 = this.e;
            if (length < bj3VarArr2.length) {
                bj3 bj3Var = bj3VarArr2[length];
                bj3Var.getClass();
                return bj3Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void d(bj3 bj3Var) {
        a(bj3Var);
        int i = bj3Var.c;
        int i2 = this.a;
        if (i > i2) {
            bj3[] bj3VarArr = this.e;
            bt.s(0, bj3VarArr.length, null, bj3VarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        b((this.h + i) - i2);
        int i3 = this.g + 1;
        bj3[] bj3VarArr2 = this.e;
        if (i3 > bj3VarArr2.length) {
            bj3[] bj3VarArr3 = new bj3[bj3VarArr2.length * 2];
            System.arraycopy(bj3VarArr2, 0, bj3VarArr3, bj3VarArr2.length, bj3VarArr2.length);
            this.f = this.e.length - 1;
            this.e = bj3VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = bj3Var;
        this.g++;
        this.h += i;
    }

    public final ic0 e() {
        k06 k06Var = this.d;
        byte b = k06Var.readByte();
        byte[] bArr = l18.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jF = f(i, 127);
        if (this.c + jF > 262144) {
            e83.i("header byte count limit of 262144 exceeded");
            return null;
        }
        if (!z) {
            return k06Var.u(jF);
        }
        c90 c90Var = new c90();
        int[] iArr = pp3.a;
        k06Var.getClass();
        y30 y30Var = pp3.c;
        y30 y30Var2 = y30Var;
        int i3 = 0;
        for (long j = 0; j < jF; j++) {
            byte b2 = k06Var.readByte();
            byte[] bArr2 = l18.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                y30[] y30VarArr = (y30[]) y30Var2.W;
                y30VarArr.getClass();
                y30Var2 = y30VarArr[(i2 >>> (i3 - 8)) & 255];
                y30Var2.getClass();
                if (((y30[]) y30Var2.W) == null) {
                    c90Var.b0(y30Var2.U);
                    i3 -= y30Var2.V;
                    y30Var2 = y30Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            y30[] y30VarArr2 = (y30[]) y30Var2.W;
            y30VarArr2.getClass();
            y30 y30Var3 = y30VarArr2[(i2 << (8 - i3)) & 255];
            y30Var3.getClass();
            int i4 = y30Var3.V;
            if (((y30[]) y30Var3.W) != null || i4 > i3) {
                break;
            }
            c90Var.b0(y30Var3.U);
            i3 -= i4;
            y30Var2 = y30Var;
        }
        return c90Var.u(c90Var.V);
    }

    public final int f(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        long j = i2;
        int i4 = 0;
        int i5 = 0;
        while (i4 != 5) {
            byte b = this.d.readByte();
            byte[] bArr = l18.a;
            i4++;
            long j2 = ((long) (b & 127)) << i5;
            if (j2 > 2147483647L - j) {
                e83.i("HPACK integer overflow");
                return 0;
            }
            j += j2;
            if ((b & 128) == 0) {
                return (int) j;
            }
            i5 += 7;
        }
        e83.i("HPACK integer overflow");
        return 0;
    }
}
