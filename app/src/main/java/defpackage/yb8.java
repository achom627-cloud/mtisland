package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yb8 {
    public String a;
    public zb8 b;
    public Long c;
    public rj8 d;

    public final ac8 a() {
        c89.n(this.a, "description");
        c89.n(this.b, "severity");
        c89.n(this.c, "timestampNanos");
        return new ac8(this.a, this.b, this.c.longValue(), this.d);
    }
}
