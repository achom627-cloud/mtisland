package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wl3 {
    public final c90 a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public bj3[] e = new bj3[8];
    public int f = 7;

    public wl3(c90 c90Var) {
        this.a = c90Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                bj3 bj3Var = this.e[length];
                bj3Var.getClass();
                i -= bj3Var.c;
                int i4 = this.h;
                bj3 bj3Var2 = this.e[length];
                bj3Var2.getClass();
                this.h = i4 - bj3Var2.c;
                this.g--;
                i3++;
                length--;
            }
            bj3[] bj3VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(bj3VarArr, i5, bj3VarArr, i5 + i3, this.g);
            bj3[] bj3VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(bj3VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(bj3 bj3Var) {
        int i = bj3Var.c;
        int i2 = this.d;
        if (i > i2) {
            bj3[] bj3VarArr = this.e;
            bt.s(0, bj3VarArr.length, null, bj3VarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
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

    public final void c(ic0 ic0Var) throws EOFException {
        ic0Var.getClass();
        int[] iArr = pp3.a;
        int iD = ic0Var.d();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iD; i++) {
            byte bI = ic0Var.i(i);
            byte[] bArr = l18.a;
            j2 += (long) pp3.b[bI & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iD2 = ic0Var.d();
        c90 c90Var = this.a;
        if (i2 >= iD2) {
            e(ic0Var.d(), 127, 0);
            c90Var.V(ic0Var);
            return;
        }
        c90 c90Var2 = new c90();
        int[] iArr2 = pp3.a;
        int iD3 = ic0Var.d();
        int i3 = 0;
        for (int i4 = 0; i4 < iD3; i4++) {
            byte bI2 = ic0Var.i(i4);
            byte[] bArr2 = l18.a;
            int i5 = bI2 & 255;
            int i6 = pp3.a[i5];
            byte b = pp3.b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                c90Var2.b0((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            c90Var2.b0((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        ic0 ic0VarU = c90Var2.u(c90Var2.V);
        e(ic0VarU.d(), 127, 128);
        c90Var.V(ic0VarU);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.c) {
            int i = this.b;
            if (i < this.d) {
                e(i, 31, 32);
            }
            this.c = false;
            this.b = Integer.MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            bj3 bj3Var = (bj3) arrayList.get(i2);
            ic0 ic0VarQ = bj3Var.a.q();
            ic0 ic0Var = bj3Var.b;
            Integer num = (Integer) xl3.b.get(ic0VarQ);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    bj3[] bj3VarArr = xl3.a;
                    if (oz3.d(bj3VarArr[iIntValue].b, ic0Var)) {
                        length = length2;
                    } else if (oz3.d(bj3VarArr[length2].b, ic0Var)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.e.length;
                for (int i3 = this.f + 1; i3 < length3; i3++) {
                    bj3 bj3Var2 = this.e[i3];
                    bj3Var2.getClass();
                    if (oz3.d(bj3Var2.a, ic0VarQ)) {
                        bj3 bj3Var3 = this.e[i3];
                        bj3Var3.getClass();
                        if (oz3.d(bj3Var3.b, ic0Var)) {
                            length2 = xl3.a.length + (i3 - this.f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f) + xl3.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.a.b0(64);
                c(ic0VarQ);
                c(ic0Var);
                b(bj3Var);
            } else {
                ic0 ic0Var2 = bj3.d;
                ic0VarQ.getClass();
                ic0Var2.getClass();
                if (!ic0VarQ.l(0, ic0Var2, ic0Var2.d()) || oz3.d(bj3.i, ic0VarQ)) {
                    e(length, 63, 64);
                    c(ic0Var);
                    b(bj3Var);
                } else {
                    e(length, 15, 0);
                    c(ic0Var);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        c90 c90Var = this.a;
        if (i < i2) {
            c90Var.b0(i | i3);
            return;
        }
        c90Var.b0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            c90Var.b0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        c90Var.b0(i4);
    }
}
