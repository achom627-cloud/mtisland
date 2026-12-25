package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ao5 {
    public final boolean a;
    public final Bitmap b;
    public final Bitmap c;
    public final String d;
    public final boolean e;

    public ao5(boolean z, Bitmap bitmap, Bitmap bitmap2, String str, boolean z2) {
        this.a = z;
        this.b = bitmap;
        this.c = bitmap2;
        this.d = str;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ao5)) {
            return false;
        }
        ao5 ao5Var = (ao5) obj;
        return this.a == ao5Var.a && oz3.d(this.b, ao5Var.b) && oz3.d(this.c, ao5Var.c) && oz3.d(this.d, ao5Var.d) && this.e == ao5Var.e;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Bitmap bitmap = this.b;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.c;
        int iHashCode3 = (iHashCode2 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        String str = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PlayerCover(zoomImage=" + this.a + ", bitmap=" + this.b + ", background=" + this.c + ", trackKey=" + this.d + ", skippedBack=" + this.e + ")";
    }

    public /* synthetic */ ao5() {
        this(false, null, null, null, false);
    }
}
