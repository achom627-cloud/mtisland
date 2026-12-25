package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {
    protected int memoizedHashCode;

    public static void a(List list, List list2) {
        byte[] bArr = xy3.a;
        if (list instanceof iu5) {
            list2.addAll(list);
            return;
        }
        int size = list.size();
        if (list2 instanceof ArrayList) {
            ((ArrayList) list2).ensureCapacity(list2.size() + size);
        } else if (list2 instanceof yw5) {
            yw5 yw5Var = (yw5) list2;
            int i = yw5Var.W + size;
            Object[] objArr = yw5Var.V;
            if (i > objArr.length) {
                if (objArr.length == 0) {
                    yw5Var.V = new Object[Math.max(i, 10)];
                } else {
                    int length = objArr.length;
                    while (length < i) {
                        length = kq5.e(length, 3, 2, 1, 10);
                    }
                    yw5Var.V = Arrays.copyOf(yw5Var.V, length);
                }
            }
        }
        int size2 = list2.size();
        if (!(list instanceof RandomAccess)) {
            for (Object obj : list) {
                if (obj == null) {
                    db3.e(size2, list2);
                    throw null;
                }
                list2.add(obj);
            }
            return;
        }
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj2 = list.get(i2);
            if (obj2 == null) {
                db3.e(size2, list2);
                throw null;
            }
            list2.add(obj2);
        }
    }

    public abstract int b(wb6 wb6Var);

    public final byte[] c() {
        try {
            int iB = ((hb3) this).b(null);
            byte[] bArr = new byte[iB];
            boolean z = se1.b;
            pe1 pe1Var = new pe1(iB, bArr);
            d(pe1Var);
            if (pe1Var.w() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (pe1Var.w() >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void d(se1 se1Var);

    public final void e(OutputStream outputStream) {
        int iB = ((hb3) this).b(null);
        boolean z = se1.b;
        if (iB > 4096) {
            iB = 4096;
        }
        qe1 qe1Var = new qe1(outputStream, iB);
        d(qe1Var);
        if (qe1Var.e > 0) {
            qe1Var.B();
        }
    }
}
