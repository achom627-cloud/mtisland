package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c91 {
    public static final b91 b = new b91();
    public final Object a;

    public /* synthetic */ c91(Object obj) {
        this.a = obj;
    }

    public static final Throwable a(Object obj) {
        a91 a91Var = obj instanceof a91 ? (a91) obj : null;
        if (a91Var != null) {
            return a91Var.a;
        }
        return null;
    }

    public static final Object b(Object obj) {
        if (obj instanceof b91) {
            return null;
        }
        return obj;
    }

    public static final void c(Object obj) {
        if (obj instanceof b91) {
            if (!(obj instanceof a91)) {
                ev2.r("Trying to call 'getOrThrow' on a failed result of a non-closed channel");
                return;
            }
            Throwable th = ((a91) obj).a;
            if (th != null) {
                throw th;
            }
            ev2.r("Trying to call 'getOrThrow' on a channel closed without a cause");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c91) {
            return oz3.d(this.a, ((c91) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof a91) {
            return ((a91) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
