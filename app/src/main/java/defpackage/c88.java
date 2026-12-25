package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c88 extends AbstractMap {
    public volatile ts X;
    public boolean W = false;
    public Object[] U = null;
    public int V = 0;
    public volatile boolean Y = true;

    public final a88 a() {
        c();
        if (this.V <= 0) {
            throw new ArrayIndexOutOfBoundsException(0);
        }
        kq5.z(this.U[0]);
        return null;
    }

    public final void b(int i) {
        int length;
        Object[] objArr = this.U;
        if (objArr == null || (length = objArr.length) == 0) {
            this.U = new Object[Math.max(16, i)];
            return;
        }
        if (i > length) {
            if (!this.Y) {
                c();
                if (i <= this.U.length) {
                    return;
                }
            }
            Object[] objArr2 = this.U;
            int length2 = objArr2.length;
            int i2 = length2 + (length2 >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if ((-2147483639) + i > 0) {
                i = 2147483639;
            }
            this.U = Arrays.copyOf(objArr2, i);
        }
    }

    public final void c() {
        if (this.W || this.Y) {
            return;
        }
        synchronized (this) {
            if (!this.Y) {
                int i = this.V;
                if (i > 1) {
                    Arrays.sort(this.U, 0, i);
                    kq5.z(this.U[0]);
                    throw null;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        e();
        if (this.V != 0) {
            this.U = null;
            this.V = 0;
            this.Y = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj != null) {
            e83.s();
            return false;
        }
        c();
        d();
        return false;
    }

    public final int d() {
        int i = this.V - 1;
        if (i < 0) {
            return -1;
        }
        kq5.z(this.U[i >>> 1]);
        throw null;
    }

    public final void e() {
        if (this.W) {
            b66.b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        c();
        ts tsVar = this.X;
        if (tsVar != null) {
            return tsVar;
        }
        ts tsVar2 = new ts(this, 2);
        this.X = tsVar2;
        return tsVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c88)) {
            return super.equals(obj);
        }
        c88 c88Var = (c88) obj;
        c();
        int i = this.V;
        c88Var.c();
        if (i != c88Var.V) {
            return false;
        }
        Object[] objArr = this.U;
        Object[] objArr2 = c88Var.U;
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj != null) {
            e83.s();
            return null;
        }
        c();
        d();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        c();
        int i = this.V;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.U[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.V == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            throw new ClassCastException();
        }
        e();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        e();
        boolean z = map instanceof c88;
        int i = this.V;
        if (z) {
            c88 c88Var = (c88) map;
            b(i + c88Var.V);
            int i2 = this.V;
            if (i2 < c88Var.V + i2) {
                throw uq1.g(c88Var.U[0]);
            }
            return;
        }
        b(map.size() + i);
        Iterator it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                e83.s();
            } else {
                entry.getValue();
                e();
                throw null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        e();
        c();
        if (obj == null) {
            d();
            return null;
        }
        e83.s();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        c();
        return this.V;
    }
}
