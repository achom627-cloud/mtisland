package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g88 extends a98 {
    public final transient int a0;
    public final transient int b0;
    public final /* synthetic */ a98 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g88(a98 a98Var, int i, int i2) {
        super(1);
        this.c0 = a98Var;
        this.a0 = i;
        this.b0 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        u99.g(i, this.b0);
        return this.c0.get(i + this.a0);
    }

    @Override // defpackage.vt3
    public final Object[] i() {
        return this.c0.i();
    }

    @Override // defpackage.vt3
    public final int j() {
        return this.c0.j() + this.a0;
    }

    @Override // defpackage.vt3
    public final int k() {
        return this.c0.j() + this.a0 + this.b0;
    }

    @Override // defpackage.a98, java.util.List
    /* JADX INFO: renamed from: q */
    public final a98 subList(int i, int i2) {
        u99.h(i, i2, this.b0);
        int i3 = this.a0;
        return this.c0.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b0;
    }
}
