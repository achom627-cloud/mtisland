package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jl4 implements Map, Serializable, l34 {
    public static final jl4 h0;
    public Object[] U;
    public Object[] V;
    public int[] W;
    public int[] X;
    public int Y;
    public int Z;
    public int a0;
    public int b0;
    public int c0;
    public kl4 d0;
    public y51 e0;
    public kl4 f0;
    public boolean g0;

    static {
        jl4 jl4Var = new jl4(0);
        jl4Var.g0 = true;
        h0 = jl4Var;
    }

    public jl4(int i) {
        if (i < 0) {
            ev2.o("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.U = objArr;
        this.V = null;
        this.W = iArr;
        this.X = new int[iHighestOneBit];
        this.Y = 2;
        this.Z = 0;
        this.a0 = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int i = i(obj);
            int i2 = this.Y * 2;
            int length = this.X.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.X;
                int i4 = iArr[i];
                if (i4 == 0) {
                    int i5 = this.Z;
                    Object[] objArr = this.U;
                    if (i5 >= objArr.length) {
                        f(1);
                        break;
                    }
                    int i6 = i5 + 1;
                    this.Z = i6;
                    objArr[i5] = obj;
                    this.W[i5] = i;
                    iArr[i] = i6;
                    this.c0++;
                    this.b0++;
                    if (i3 > this.Y) {
                        this.Y = i3;
                    }
                    return i5;
                }
                if (oz3.d(this.U[i4 - 1], obj)) {
                    return -i4;
                }
                i3++;
                if (i3 > i2) {
                    j(this.X.length * 2);
                    break;
                }
                i = i == 0 ? this.X.length - 1 : i - 1;
            }
        }
    }

    public final jl4 b() {
        c();
        this.g0 = true;
        if (this.c0 > 0) {
            return this;
        }
        jl4 jl4Var = h0;
        jl4Var.getClass();
        return jl4Var;
    }

    public final void c() {
        if (this.g0) {
            b66.b();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.Z - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.W;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.X[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        kaa.d(this.U, 0, this.Z);
        Object[] objArr = this.V;
        if (objArr != null) {
            kaa.d(objArr, 0, this.Z);
        }
        this.c0 = 0;
        this.Z = 0;
        this.b0++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.V;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.Z;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.W;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.U;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.X[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        kaa.d(this.U, i3, i);
        if (objArr != null) {
            kaa.d(objArr, i3, this.Z);
        }
        this.Z = i3;
    }

    public final boolean e(Collection collection) {
        boolean zD;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iG = g(entry.getKey());
                    if (iG < 0) {
                        zD = false;
                    } else {
                        Object[] objArr = this.V;
                        objArr.getClass();
                        zD = oz3.d(objArr[iG], entry.getValue());
                    }
                    if (!zD) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        kl4 kl4Var = this.f0;
        if (kl4Var != null) {
            return kl4Var;
        }
        kl4 kl4Var2 = new kl4(this, 0);
        this.f0 = kl4Var2;
        return kl4Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.c0 == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.U;
        int length = objArr.length;
        int i2 = this.Z;
        int i3 = length - i2;
        int i4 = i2 - this.c0;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.U = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.V;
            this.V = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.W = Arrays.copyOf(this.W, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.X.length) {
                j(iHighestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i = i(obj);
        int i2 = this.Y;
        while (true) {
            int i3 = this.X[i];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (oz3.d(this.U[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            i = i == 0 ? this.X.length - 1 : i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.V;
        objArr.getClass();
        return objArr[iG];
    }

    public final int h(Object obj) {
        int i = this.Z;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.W[i] >= 0) {
                Object[] objArr = this.V;
                objArr.getClass();
                if (oz3.d(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        gl4 gl4Var = new gl4(this, 0);
        int i = 0;
        while (gl4Var.hasNext()) {
            int i2 = gl4Var.U;
            jl4 jl4Var = (jl4) gl4Var.X;
            if (i2 >= jl4Var.Z) {
                e83.b();
                return 0;
            }
            gl4Var.U = i2 + 1;
            gl4Var.V = i2;
            Object obj = jl4Var.U[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = jl4Var.V;
            objArr.getClass();
            Object obj2 = objArr[gl4Var.V];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            gl4Var.c();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.a0;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.c0 == 0;
    }

    public final void j(int i) {
        int[] iArr;
        this.b0++;
        int i2 = 0;
        if (this.Z > this.c0) {
            d(false);
        }
        this.X = new int[i];
        this.a0 = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.Z) {
            int i3 = i2 + 1;
            int i4 = i(this.U[i2]);
            int i5 = this.Y;
            while (true) {
                iArr = this.X;
                if (iArr[i4] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    ev2.r("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                i4 = i4 == 0 ? iArr.length - 1 : i4 - 1;
            }
            iArr[i4] = i3;
            this.W[i2] = i4;
            i2 = i3;
        }
    }

    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        Object[] objArr = this.U;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.V;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.W[i];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.X.length - 1 : length - 1;
                int[] iArr2 = this.X;
                i2 = iArr2[length];
                i6++;
                if (i6 > this.Y) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    i4 = i(this.U[i3]) - length;
                    iArr = this.X;
                }
            } while ((i4 & (iArr.length - 1)) < i6);
            iArr[i5] = i2;
            this.W[i3] = i5;
        }
        this.W[i] = -1;
        this.c0--;
        this.b0++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        kl4 kl4Var = this.d0;
        if (kl4Var != null) {
            return kl4Var;
        }
        kl4 kl4Var2 = new kl4(this, 1);
        this.d0 = kl4Var2;
        return kl4Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.V;
        if (objArr == null) {
            int length = this.U.length;
            if (length < 0) {
                ev2.o("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.V = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.V;
            if (objArr == null) {
                int length = this.U.length;
                if (length < 0) {
                    ev2.o("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.V = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!oz3.d(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.V;
        objArr.getClass();
        Object obj2 = objArr[iG];
        k(iG);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.c0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.c0 * 3) + 2);
        sb.append("{");
        int i = 0;
        gl4 gl4Var = new gl4(this, 0);
        while (gl4Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = gl4Var.U;
            jl4 jl4Var = (jl4) gl4Var.X;
            if (i2 >= jl4Var.Z) {
                e83.b();
                return null;
            }
            gl4Var.U = i2 + 1;
            gl4Var.V = i2;
            Object obj = jl4Var.U[i2];
            if (obj == jl4Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = jl4Var.V;
            objArr.getClass();
            Object obj2 = objArr[gl4Var.V];
            if (obj2 == jl4Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            gl4Var.c();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        y51 y51Var = this.e0;
        if (y51Var != null) {
            return y51Var;
        }
        y51 y51Var2 = new y51(1, this);
        this.e0 = y51Var2;
        return y51Var2;
    }

    public jl4() {
        this(8);
    }
}
