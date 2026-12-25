package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mg1 implements cc7 {
    public final long a;

    public mg1(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        wv3.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.cc7
    public final long a() {
        return this.a;
    }

    @Override // defpackage.cc7
    public final x80 b() {
        return null;
    }

    @Override // defpackage.cc7
    public final float c() {
        return ef1.e(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mg1) && ef1.d(this.a, ((mg1) obj).a);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return kq5.o("ColorStyle(value=", ef1.j(this.a), ")");
    }
}
