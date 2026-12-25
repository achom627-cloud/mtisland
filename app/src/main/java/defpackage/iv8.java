package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iv8 implements Map, Serializable {
    public final /* synthetic */ int U;
    public final transient Object[] V;
    public transient AbstractCollection W;
    public transient AbstractCollection X;
    public transient AbstractCollection Y;

    public /* synthetic */ iv8(int i, Object[] objArr) {
        this.U = i;
        this.V = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.U) {
            case 0:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.U) {
            case 0:
                fv8 fv8Var = (fv8) this.Y;
                if (fv8Var == null) {
                    fv8Var = new fv8(1, this.V);
                    this.Y = fv8Var;
                }
                return fv8Var.contains(obj);
            default:
                a9a a9aVar = (a9a) this.Y;
                if (a9aVar == null) {
                    a9aVar = new a9a(1, this.V);
                    this.Y = a9aVar;
                }
                return a9aVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.U) {
            case 0:
                bv8 bv8Var = (bv8) this.W;
                if (bv8Var != null) {
                    return bv8Var;
                }
                bv8 bv8Var2 = new bv8(this, this.V);
                this.W = bv8Var2;
                return bv8Var2;
            default:
                v5a v5aVar = (v5a) this.W;
                if (v5aVar != null) {
                    return v5aVar;
                }
                v5a v5aVar2 = new v5a(this, this.V);
                this.W = v5aVar2;
                return v5aVar2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.U) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:5:0x000c  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        int i = this.U;
        Object[] objArr = this.V;
        switch (i) {
            case 0:
                if (obj == null) {
                    obj2 = null;
                } else {
                    Object obj4 = objArr[0];
                    Objects.requireNonNull(obj4);
                    if (obj4.equals(obj)) {
                        obj2 = objArr[1];
                        Objects.requireNonNull(obj2);
                    } else {
                        obj2 = null;
                    }
                }
                if (obj2 == null) {
                    return null;
                }
                return obj2;
            default:
                if (obj == null) {
                    obj3 = null;
                } else {
                    Object obj5 = objArr[0];
                    obj5.getClass();
                    if (obj5.equals(obj)) {
                        obj3 = objArr[1];
                        obj3.getClass();
                    } else {
                        obj3 = null;
                    }
                }
                if (obj3 == null) {
                    return null;
                }
                return obj3;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.U) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            default:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.U) {
            case 0:
                bv8 bv8Var = (bv8) this.W;
                if (bv8Var == null) {
                    bv8Var = new bv8(this, this.V);
                    this.W = bv8Var;
                }
                return g89.g(bv8Var);
            default:
                v5a v5aVar = (v5a) this.W;
                if (v5aVar == null) {
                    v5aVar = new v5a(this, this.V);
                    this.W = v5aVar;
                }
                Iterator it = v5aVar.iterator();
                int iHashCode = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    iHashCode += next != null ? next.hashCode() : 0;
                }
                return iHashCode;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.U) {
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.U) {
            case 0:
                ev8 ev8Var = (ev8) this.X;
                if (ev8Var != null) {
                    return ev8Var;
                }
                ev8 ev8Var2 = new ev8(this, new fv8(0, this.V));
                this.X = ev8Var2;
                return ev8Var2;
            default:
                i7a i7aVar = (i7a) this.X;
                if (i7aVar != null) {
                    return i7aVar;
                }
                i7a i7aVar2 = new i7a(this, new a9a(0, this.V));
                this.X = i7aVar2;
                return i7aVar2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.U) {
        }
        return 1;
    }

    public final String toString() {
        boolean z = true;
        switch (this.U) {
            case 0:
                StringBuilder sb = new StringBuilder((int) Math.min(8L, 1073741824L));
                sb.append('{');
                for (Map.Entry entry : (bv8) entrySet()) {
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder((int) Math.min(8L, 1073741824L));
                sb2.append('{');
                for (Map.Entry entry2 : (v5a) entrySet()) {
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.U) {
            case 0:
                fv8 fv8Var = (fv8) this.Y;
                if (fv8Var != null) {
                    return fv8Var;
                }
                fv8 fv8Var2 = new fv8(1, this.V);
                this.Y = fv8Var2;
                return fv8Var2;
            default:
                a9a a9aVar = (a9a) this.Y;
                if (a9aVar != null) {
                    return a9aVar;
                }
                a9a a9aVar2 = new a9a(1, this.V);
                this.Y = a9aVar2;
                return a9aVar2;
        }
    }
}
