package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ac8 {
    public final String a;
    public final zb8 b;
    public final long c;
    public final hc8 d;

    public /* synthetic */ ac8(String str, zb8 zb8Var, long j, rj8 rj8Var) {
        this.a = str;
        c89.n(zb8Var, "severity");
        this.b = zb8Var;
        this.c = j;
        this.d = rj8Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ac8) {
            ac8 ac8Var = (ac8) obj;
            if (Objects.equals(this.a, ac8Var.a) && Objects.equals(this.b, ac8Var.b) && this.c == ac8Var.c && Objects.equals(this.d, ac8Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Long.valueOf(this.c), null, this.d);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "description");
        j30VarC.i(this.b, "severity");
        j30VarC.m(this.c, "timestampNanos");
        j30VarC.i(null, "channelRef");
        j30VarC.i(this.d, "subchannelRef");
        return j30VarC.toString();
    }
}
