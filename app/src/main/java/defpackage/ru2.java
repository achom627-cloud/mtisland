package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ru2 {
    public final boolean a;
    public final int b;
    public final int c;
    public final Integer d;

    public /* synthetic */ ru2(int i) {
        this(false, 0, (i & 4) != 0 ? 0 : 1, null);
    }

    public static ru2 a(ru2 ru2Var, boolean z, int i, int i2, Integer num, int i3) {
        if ((i3 & 1) != 0) {
            z = ru2Var.a;
        }
        if ((i3 & 2) != 0) {
            i = ru2Var.b;
        }
        if ((i3 & 4) != 0) {
            i2 = ru2Var.c;
        }
        if ((i3 & 8) != 0) {
            num = ru2Var.d;
        }
        ru2Var.getClass();
        return new ru2(z, i, i2, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ru2)) {
            return false;
        }
        ru2 ru2Var = (ru2) obj;
        return this.a == ru2Var.a && this.b == ru2Var.b && this.c == ru2Var.c && oz3.d(this.d, ru2Var.d);
    }

    public final int hashCode() {
        int iX = hi0.x(this.c, hi0.x(this.b, Boolean.hashCode(this.a) * 31, 31), 31);
        Integer num = this.d;
        return iX + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "EventEditUIState(isNightPreview=" + this.a + ", selectedElementId=" + this.b + ", selectedTab=" + this.c + ", capsulePage=" + this.d + ")";
    }

    public ru2(boolean z, int i, int i2, Integer num) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = num;
    }
}
