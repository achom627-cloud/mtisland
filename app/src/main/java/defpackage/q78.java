package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q78 extends a98 {
    public final transient a98 a0;

    public q78(a98 a98Var) {
        super(1);
        this.a0 = a98Var;
    }

    @Override // defpackage.a98, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.a0.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        a98 a98Var = this.a0;
        u99.g(i, a98Var.size());
        return a98Var.get((a98Var.size() - 1) - i);
    }

    @Override // defpackage.a98, java.util.List
    public final int indexOf(Object obj) {
        a98 a98Var = this.a0;
        int iLastIndexOf = a98Var.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (a98Var.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.a98, java.util.List
    public final int lastIndexOf(Object obj) {
        a98 a98Var = this.a0;
        int iIndexOf = a98Var.indexOf(obj);
        if (iIndexOf >= 0) {
            return (a98Var.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // defpackage.a98
    public final a98 p() {
        return this.a0;
    }

    @Override // defpackage.a98, java.util.List
    /* JADX INFO: renamed from: q */
    public final a98 subList(int i, int i2) {
        a98 a98Var = this.a0;
        u99.h(i, i2, a98Var.size());
        return a98Var.subList(a98Var.size() - i2, a98Var.size() - i).p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a0.size();
    }
}
