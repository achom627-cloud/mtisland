package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lw8 extends nw8 {
    public final transient int a0;
    public final transient int b0;
    public final /* synthetic */ nw8 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw8(nw8 nw8Var, int i, int i2) {
        super(2);
        this.c0 = nw8Var;
        this.a0 = i;
        this.b0 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        c89.o(i, this.b0);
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

    @Override // defpackage.nw8, java.util.List
    /* JADX INFO: renamed from: p */
    public final nw8 subList(int i, int i2) {
        c89.q(i, i2, this.b0);
        int i3 = this.a0;
        return this.c0.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b0;
    }
}
