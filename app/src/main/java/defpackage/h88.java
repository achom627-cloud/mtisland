package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h88 extends i48 {
    public static final h88 c0;
    public static final y8a d0;
    public final transient Object[] a0;
    public final transient int b0;

    static {
        h88 h88Var = new h88(0, new Object[0]);
        c0 = h88Var;
        d0 = new y8a(h88Var, 0);
    }

    public h88(int i, Object[] objArr) {
        super(3);
        this.a0 = objArr;
        this.b0 = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p99.f(i, this.b0);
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

    @Override // defpackage.i48, defpackage.vt3
    public final int l(Object[] objArr) {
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
