package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s45 {
    public final long a;
    public final float b;
    public final boolean c;

    public s45(float f, long j, boolean z) {
        this.a = j;
        this.b = f;
        this.c = z;
    }

    public static s45 a(s45 s45Var, boolean z) {
        long j = s45Var.a;
        float f = s45Var.b;
        s45Var.getClass();
        return new s45(f, j, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s45)) {
            return false;
        }
        s45 s45Var = (s45) obj;
        return this.a == s45Var.a && Float.compare(this.b, s45Var.b) == 0 && this.c == s45Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + kq5.d(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "NotePlayback(noteId=" + this.a + ", progress=" + this.b + ", isPlaying=" + this.c + ")";
    }
}
