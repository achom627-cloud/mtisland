package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kl4 extends q0 {
    public final /* synthetic */ int U;
    public final jl4 V;

    public /* synthetic */ kl4(jl4 jl4Var, int i) {
        this.U = i;
        this.V = jl4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.U) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.U;
        collection.getClass();
        switch (i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.q0
    public final int b() {
        switch (this.U) {
            case 0:
                break;
        }
        return this.V.c0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.U) {
            case 0:
                this.V.clear();
                break;
            default:
                this.V.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.U;
        jl4 jl4Var = this.V;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                jl4Var.getClass();
                int iG = jl4Var.g(entry.getKey());
                if (iG < 0) {
                    return false;
                }
                Object[] objArr = jl4Var.V;
                objArr.getClass();
                return oz3.d(objArr[iG], entry.getValue());
            default:
                return jl4Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.U) {
            case 0:
                collection.getClass();
                return this.V.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.U) {
            case 0:
                break;
        }
        return this.V.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.U;
        jl4 jl4Var = this.V;
        switch (i) {
            case 0:
                jl4Var.getClass();
                return new gl4(jl4Var, 0);
            default:
                jl4Var.getClass();
                return new gl4(jl4Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.U;
        jl4 jl4Var = this.V;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    jl4Var.getClass();
                    jl4Var.c();
                    int iG = jl4Var.g(entry.getKey());
                    if (iG >= 0) {
                        Object[] objArr = jl4Var.V;
                        objArr.getClass();
                        if (oz3.d(objArr[iG], entry.getValue())) {
                            jl4Var.k(iG);
                            return true;
                        }
                    }
                }
                return false;
            default:
                jl4Var.c();
                int iG2 = jl4Var.g(obj);
                if (iG2 < 0) {
                    return false;
                }
                jl4Var.k(iG2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.U;
        jl4 jl4Var = this.V;
        collection.getClass();
        switch (i) {
            case 0:
                jl4Var.c();
                break;
            default:
                jl4Var.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.U;
        jl4 jl4Var = this.V;
        collection.getClass();
        switch (i) {
            case 0:
                jl4Var.c();
                break;
            default:
                jl4Var.c();
                break;
        }
        return super.retainAll(collection);
    }
}
