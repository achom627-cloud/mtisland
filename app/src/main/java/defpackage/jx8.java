package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jx8 extends nw8 {
    public static final jx8 c0;
    public static final jw8 d0;
    public final transient Object[] a0;
    public final transient int b0;

    static {
        jx8 jx8Var = new jx8(0, new Object[0]);
        c0 = jx8Var;
        d0 = new jw8(jx8Var, 0);
    }

    public jx8(int i, Object[] objArr) {
        super(2);
        this.a0 = objArr;
        this.b0 = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        c89.o(i, this.b0);
        Object obj = this.a0[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.vt3
    public final Object[] i() {
        return this.a0;
    }

    @Override // defpackage.vt3
    public final int j() {
        return 0;
    }

    @Override // defpackage.vt3
    public final int k() {
        return this.b0;
    }

    @Override // defpackage.nw8, defpackage.vt3
    public final int n(Object[] objArr) {
        Object[] objArr2 = this.a0;
        int i = this.b0;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b0;
    }
}
