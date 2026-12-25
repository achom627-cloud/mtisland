package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ua3 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final lx4 e;
    public final g77 f;

    public ua3(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            wr5.a("Invalid start index");
        }
        this.d = new ArrayList();
        lx4 lx4Var = new lx4();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            z34 z34Var = (z34) this.a.get(i3);
            int i4 = z34Var.c;
            int i5 = z34Var.d;
            lx4Var.i(i4, new hh3(i3, i2, i5));
            i2 += i5;
        }
        this.e = lx4Var;
        this.f = new g77(new g5(1, this));
    }

    public final boolean a(int i, int i2) {
        hh3 hh3Var;
        int i3;
        int i4;
        lx4 lx4Var = this.e;
        hh3 hh3Var2 = (hh3) lx4Var.b(i);
        if (hh3Var2 == null) {
            return false;
        }
        int i5 = hh3Var2.b;
        int i6 = i2 - hh3Var2.c;
        hh3Var2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = lx4Var.c;
        long[] jArr = lx4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (hh3Var = (hh3) objArr[(i7 << 3) + i9]).b) >= i5 && hh3Var != hh3Var2 && (i4 = i3 + i6) >= 0) {
                        hh3Var.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
