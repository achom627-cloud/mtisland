package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y51 extends AbstractCollection implements Collection, i34 {
    public final /* synthetic */ int U;
    public final Object V;

    public y51(z51 z51Var) {
        this.U = 0;
        this.V = z51Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.U) {
            case 0:
                obj.getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.values does not support add");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.U) {
            case 1:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        switch (this.U) {
            case 1:
                ((jl4) this.V).clear();
                break;
            case 2:
                ((tk5) this.V).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.U) {
            case 1:
                return ((jl4) this.V).containsValue(obj);
            case 2:
                return ((tk5) this.V).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.U) {
            case 1:
                return ((jl4) this.V).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return new v51((z51) obj, 2);
            case 1:
                jl4 jl4Var = (jl4) obj;
                jl4Var.getClass();
                return new gl4(jl4Var, 2);
            default:
                tk5 tk5Var = (tk5) obj;
                vi7[] vi7VarArr = new vi7[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    vi7VarArr[i2] = new wi7(2);
                }
                return new xk5(tk5Var, vi7VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.U) {
            case 1:
                jl4 jl4Var = (jl4) this.V;
                jl4Var.c();
                int iH = jl4Var.h(obj);
                if (iH < 0) {
                    return false;
                }
                jl4Var.k(iH);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.U) {
            case 1:
                collection.getClass();
                ((jl4) this.V).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.U) {
            case 1:
                collection.getClass();
                ((jl4) this.V).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((z51) obj).W;
            case 1:
                return ((jl4) obj).c0;
            default:
                return ((tk5) obj).Z;
        }
    }

    public /* synthetic */ y51(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }
}
