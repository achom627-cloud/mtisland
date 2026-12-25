package defpackage;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class rs6 {
    public int[] U;
    public Object[] V;
    public int W;

    public rs6(int i) {
        this.U = i == 0 ? e69.a : new int[i];
        this.V = i == 0 ? e69.c : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.W * 2;
        Object[] objArr = this.V;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i, Object obj) {
        int i2 = this.W;
        if (i2 == 0) {
            return -1;
        }
        int iA = e69.a(i2, i, this.U);
        if (iA < 0 || oz3.d(obj, this.V[iA << 1])) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.U[i3] == i) {
            if (oz3.d(obj, this.V[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.U[i4] == i; i4--) {
            if (oz3.d(obj, this.V[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.W > 0) {
            this.U = e69.a;
            this.V = e69.c;
            this.W = 0;
        }
        if (this.W <= 0) {
            return;
        }
        ev2.b();
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i = this.W;
        if (i == 0) {
            return -1;
        }
        int iA = e69.a(i, 0, this.U);
        if (iA < 0 || this.V[iA << 1] == null) {
            return iA;
        }
        int i2 = iA + 1;
        while (i2 < i && this.U[i2] == 0) {
            if (this.V[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iA - 1; i3 >= 0 && this.U[i3] == 0; i3--) {
            if (this.V[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final Object e(int i) {
        boolean z = false;
        if (i >= 0 && i < this.W) {
            z = true;
        }
        if (z) {
            return this.V[i << 1];
        }
        ev2.o(kq5.n("Expected index to be within 0..size()-1, but was ", i));
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof rs6) {
                int i = this.W;
                if (i != ((rs6) obj).W) {
                    return false;
                }
                rs6 rs6Var = (rs6) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objE = e(i2);
                    Object objH = h(i2);
                    Object obj2 = rs6Var.get(objE);
                    if (objH == null) {
                        if (obj2 != null || !rs6Var.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objH.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.W != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.W;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objE2 = e(i4);
                Object objH2 = h(i4);
                Object obj3 = ((Map) obj).get(objE2);
                if (objH2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objH2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.W)) {
            ev2.o(kq5.n("Expected index to be within 0..size()-1, but was ", i));
            return null;
        }
        Object[] objArr = this.V;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.U;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                bt.j(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.V;
                bt.k(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.V;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.U = Arrays.copyOf(iArr, i7);
            this.V = Arrays.copyOf(this.V, i7 << 1);
            if (i2 != this.W) {
                ev2.b();
                return null;
            }
            if (i > 0) {
                bt.j(0, 0, i, iArr, this.U);
                bt.k(0, 0, i3, objArr, this.V);
            }
            if (i < i4) {
                int i8 = i + 1;
                bt.j(i, i8, i2, iArr, this.U);
                bt.k(i3, i8 << 1, i2 << 1, objArr, this.V);
            }
        }
        if (i2 == this.W) {
            this.W = i4;
            return obj;
        }
        ev2.b();
        return null;
    }

    public final Object g(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.W) {
            z = true;
        }
        if (!z) {
            ev2.o(kq5.n("Expected index to be within 0..size()-1, but was ", i));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.V;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.V[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.V[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i) {
        boolean z = false;
        if (i >= 0 && i < this.W) {
            z = true;
        }
        if (z) {
            return this.V[(i << 1) + 1];
        }
        ev2.o(kq5.n("Expected index to be within 0..size()-1, but was ", i));
        return null;
    }

    public final int hashCode() {
        int[] iArr = this.U;
        Object[] objArr = this.V;
        int i = this.W;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.W <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.W;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iB = obj != null ? b(iHashCode, obj) : d();
        if (iB >= 0) {
            int i2 = (iB << 1) + 1;
            Object[] objArr = this.V;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iB;
        int[] iArr = this.U;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.U = Arrays.copyOf(iArr, i4);
            this.V = Arrays.copyOf(this.V, i4 << 1);
            if (i != this.W) {
                ev2.b();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.U;
            int i5 = i3 + 1;
            bt.j(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.V;
            bt.k(i5 << 1, i3 << 1, this.W << 1, objArr2, objArr2);
        }
        int i6 = this.W;
        if (i == i6) {
            int[] iArr3 = this.U;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.V;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.W = i6 + 1;
                return null;
            }
        }
        ev2.b();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !oz3.d(obj2, h(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !oz3.d(obj2, h(iC))) {
            return false;
        }
        g(iC, obj3);
        return true;
    }

    public final int size() {
        return this.W;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.W * 28);
        sb.append('{');
        int i = this.W;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objE = e(i2);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objH = h(i2);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC, obj2);
        }
        return null;
    }
}
