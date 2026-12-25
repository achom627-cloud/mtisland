package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iaa extends i48 {
    public final transient int a0;
    public final transient int b0;
    public final /* synthetic */ i48 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iaa(i48 i48Var, int i, int i2) {
        super(3);
        this.c0 = i48Var;
        this.a0 = i;
        this.b0 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p99.f(i, this.b0);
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

    @Override // defpackage.i48, java.util.List
    /* JADX INFO: renamed from: p */
    public final i48 subList(int i, int i2) {
        p99.h(i, i2, this.b0);
        int i3 = this.a0;
        return this.c0.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b0;
    }
}
