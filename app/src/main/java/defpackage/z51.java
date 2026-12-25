package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z51 implements Map, l34 {
    public static final String[] c0 = new String[0];
    public static final Object[] d0 = new Object[0];
    public static final int[] e0 = new int[0];
    public String[] U;
    public Object[] V;
    public int W;
    public int[] X;
    public int Y;
    public w51 Z;
    public w51 a0;
    public y51 b0;

    public final int a(String str) {
        if (this.W == 0) {
            return -1;
        }
        int iN = wd1.n(str);
        int length = this.U.length;
        while (true) {
            int i = iN & (length - 1);
            String str2 = this.U[i];
            if (str2 == null) {
                return -1;
            }
            if (str2.equalsIgnoreCase(str)) {
                return i;
            }
            iN = i + 1;
            length = this.U.length;
        }
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(Object obj, String str) {
        int i;
        int[] iArr;
        String str2;
        str.getClass();
        obj.getClass();
        int i2 = 0;
        if (this.U == c0) {
            this.U = new String[8];
            this.V = new Object[8];
            int[] iArr2 = new int[8];
            for (int i3 = 0; i3 < 8; i3++) {
                iArr2[i3] = -1;
            }
            this.X = iArr2;
        }
        int iN = wd1.n(str);
        int length = (this.U.length - 1) & iN;
        while (true) {
            String str3 = this.U[length];
            if (str3 == null) {
                int i4 = this.W * 4;
                String[] strArr = this.U;
                if (i4 >= strArr.length * 3) {
                    int length2 = strArr.length * 2;
                    Object[] objArr = this.V;
                    int[] iArr3 = this.X;
                    int i5 = this.Y;
                    this.U = new String[length2];
                    this.V = new Object[length2];
                    int[] iArr4 = new int[length2];
                    for (int i6 = 0; i6 < length2; i6++) {
                        iArr4[i6] = -1;
                    }
                    this.X = iArr4;
                    this.W = 0;
                    this.Y = 0;
                    for (int i7 = 0; i7 < i5; i7++) {
                        int i8 = iArr3[i7];
                        if (i8 >= 0 && (str2 = strArr[i8]) != null) {
                            Object obj2 = objArr[i8];
                            obj2.getClass();
                            put(obj2, str2);
                        }
                    }
                }
                int length3 = this.U.length;
                while (true) {
                    i = iN & (length3 - 1);
                    String[] strArr2 = this.U;
                    if (strArr2[i] == null) {
                        break;
                    }
                    iN = i + 1;
                    length3 = strArr2.length;
                }
                int i9 = this.Y;
                if (i9 == this.X.length && i9 != 0) {
                    int i10 = 0;
                    while (true) {
                        iArr = this.X;
                        if (i2 >= i9) {
                            break;
                        }
                        int i11 = iArr[i2];
                        if (i11 >= 0 && this.U[i11] != null) {
                            iArr[i10] = i11;
                            i10++;
                        }
                        i2++;
                    }
                    int length4 = iArr.length;
                    for (int i12 = i10; i12 < length4; i12++) {
                        this.X[i12] = -1;
                    }
                    this.Y = i10;
                }
                this.U[i] = str;
                this.V[i] = obj;
                int[] iArr5 = this.X;
                int i13 = this.Y;
                this.Y = i13 + 1;
                iArr5[i13] = i;
                this.W++;
                return null;
            }
            if (str3.equalsIgnoreCase(str)) {
                Object[] objArr2 = this.V;
                Object obj3 = objArr2[length];
                objArr2[length] = obj;
                return obj3;
            }
            length = (length + 1) & (this.U.length - 1);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        if (this.W > 0) {
            String[] strArr = this.U;
            bt.s(0, strArr.length, null, strArr);
            Object[] objArr = this.V;
            bt.s(0, objArr.length, null, objArr);
            bt.t(-1, 0, 6, this.X);
            this.W = 0;
            this.Y = 0;
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return (obj instanceof String) && a((String) obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj == null || this.W == 0) {
            return false;
        }
        int length = this.V.length;
        for (int i = 0; i < length; i++) {
            if (this.U[i] != null && oz3.d(this.V[i], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        w51 w51Var = this.a0;
        if (w51Var != null) {
            return w51Var;
        }
        w51 w51Var2 = new w51(this, 0);
        this.a0 = w51Var2;
        return w51Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z51)) {
            return false;
        }
        z51 z51Var = (z51) obj;
        if (z51Var.W != this.W) {
            return false;
        }
        int length = this.U.length;
        for (int i = 0; i < length; i++) {
            String str = this.U[i];
            if (str != null) {
                if (!oz3.d(z51Var.get(str), this.V[i])) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iA;
        if ((obj instanceof String) && (iA = a((String) obj)) >= 0) {
            return this.V[iA];
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int length = this.U.length;
        int iHashCode = 0;
        for (int i = 0; i < length; i++) {
            String str = this.U[i];
            if (str != null) {
                int iN = wd1.n(str);
                Object obj = this.V[i];
                iHashCode += iN ^ (obj != null ? obj.hashCode() : 0);
            }
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.W == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        w51 w51Var = this.Z;
        if (w51Var != null) {
            return w51Var;
        }
        w51 w51Var2 = new w51(this, 1);
        this.Z = w51Var2;
        return w51Var2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getValue(), (String) entry.getKey());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        int iA;
        int i;
        if (!(obj instanceof String) || (iA = a((String) obj)) < 0) {
            return null;
        }
        Object obj2 = this.V[iA];
        int i2 = this.Y;
        for (int i3 = 0; i3 < i2; i3++) {
            int[] iArr = this.X;
            if (iArr[i3] == iA) {
                iArr[i3] = -1;
                break;
            }
        }
        String[] strArr = this.U;
        strArr[iA] = null;
        this.V[iA] = null;
        this.W--;
        int i4 = iA + 1;
        int length = strArr.length;
        while (true) {
            int i5 = i4 & (length - 1);
            String[] strArr2 = this.U;
            String str = strArr2[i5];
            if (str == null) {
                return obj2;
            }
            Object[] objArr = this.V;
            Object obj3 = objArr[i5];
            strArr2[i5] = null;
            objArr[i5] = null;
            this.W--;
            obj3.getClass();
            int iN = wd1.n(str);
            int length2 = this.U.length;
            while (true) {
                i = iN & (length2 - 1);
                String[] strArr3 = this.U;
                String str2 = strArr3[i];
                if (str2 == null) {
                    strArr3[i] = str;
                    this.V[i] = obj3;
                    this.W++;
                    break;
                }
                if (str2.equalsIgnoreCase(str)) {
                    this.V[i] = obj3;
                    break;
                }
                iN = i + 1;
                length2 = this.U.length;
            }
            int i6 = this.Y;
            for (int i7 = 0; i7 < i6; i7++) {
                int[] iArr2 = this.X;
                if (iArr2[i7] == i5) {
                    iArr2[i7] = i;
                    break;
                }
            }
            i4 = i5 + 1;
            length = this.U.length;
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.W;
    }

    @Override // java.util.Map
    public final Collection values() {
        y51 y51Var = this.b0;
        if (y51Var != null) {
            return y51Var;
        }
        y51 y51Var2 = new y51(this);
        this.b0 = y51Var2;
        return y51Var2;
    }
}
