package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yi0 {
    public final Context a;
    public final aj0 b;
    public final fw3 c;
    public final i36 d;
    public final xi0 e;
    public final zi0 f;

    public yi0(Context context, aj0 aj0Var, xi0 xi0Var) {
        fw3 fw3Var = new fw3(23);
        i36 i36Var = new i36(11);
        zi0 zi0Var = new zi0();
        this.a = context;
        this.b = aj0Var;
        this.c = fw3Var;
        this.d = i36Var;
        this.e = xi0Var;
        this.f = zi0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi0)) {
            return false;
        }
        yi0 yi0Var = (yi0) obj;
        return oz3.d(this.a, yi0Var.a) && oz3.d(this.b, yi0Var.b) && oz3.d(this.c, yi0Var.c) && oz3.d(this.d, yi0Var.d) && oz3.d(this.e, yi0Var.e) && oz3.d(this.f, yi0Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 961;
        this.f.getClass();
        return (Boolean.hashCode(false) + iHashCode) * 31;
    }

    public final String toString() {
        return "Config(appContext=" + this.a + ", threadConfig=" + this.b + ", cameraMetadataConfig=" + this.c + ", cameraBackendConfig=" + this.d + ", cameraInteropConfig=" + this.e + ", imageSources=null, flags=" + this.f + ", platformApiCompat=null)";
    }
}
