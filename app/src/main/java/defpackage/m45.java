package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6
public final class m45 {
    public static final l45 Companion = new l45();
    public final String a;

    public /* synthetic */ m45(String str, int i) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            mf9.d(i, 1, k45.a.c());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m45) && oz3.d(this.a, ((m45) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return kq5.o("NonceResponse(nonce=", this.a, ")");
    }
}
