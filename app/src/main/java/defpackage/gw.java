package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gw extends yr1 {
    public final Context a;
    public final sc1 b;
    public final sc1 c;
    public final String d;

    public gw(Context context, sc1 sc1Var, sc1 sc1Var2, String str) {
        if (context == null) {
            b66.d("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (sc1Var == null) {
            b66.d("Null wallClock");
            throw null;
        }
        this.b = sc1Var;
        if (sc1Var2 == null) {
            b66.d("Null monotonicClock");
            throw null;
        }
        this.c = sc1Var2;
        if (str != null) {
            this.d = str;
        } else {
            b66.d("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yr1) {
            gw gwVar = (gw) ((yr1) obj);
            if (this.a.equals(gwVar.a) && this.b.equals(gwVar.b) && this.c.equals(gwVar.c) && this.d.equals(gwVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return kq5.q(sb, this.d, "}");
    }
}
