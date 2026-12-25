package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aw {
    public final int a;
    public final bw b;

    public aw(int i, bw bwVar) {
        if (i == 0) {
            b66.d("Null type");
            throw null;
        }
        this.a = i;
        this.b = bwVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aw)) {
            return false;
        }
        aw awVar = (aw) obj;
        if (!uq1.a(this.a, awVar.a)) {
            return false;
        }
        bw bwVar = awVar.b;
        bw bwVar2 = this.b;
        if (bwVar2 == null) {
            return bwVar == null;
        }
        return bwVar2.equals(bwVar);
    }

    public final int hashCode() {
        int iD = (uq1.D(this.a) ^ 1000003) * 1000003;
        bw bwVar = this.b;
        return (bwVar == null ? 0 : bwVar.hashCode()) ^ iD;
    }

    public final String toString() {
        return "CameraState{type=" + hi0.C(this.a) + ", error=" + this.b + "}";
    }
}
