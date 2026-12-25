package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ck0 extends zj0 {
    public final String a;
    public final de1 b;
    public final Integer c;
    public final uk2 d;
    public final Throwable e;
    public final uk2 f;
    public final uk2 g;
    public final uk2 h;
    public final ph0 i;

    public ck0(String str, de1 de1Var, Integer num, uk2 uk2Var, Throwable th, uk2 uk2Var2, uk2 uk2Var3, uk2 uk2Var4, ph0 ph0Var) {
        str.getClass();
        de1Var.getClass();
        this.a = str;
        this.b = de1Var;
        this.c = num;
        this.d = uk2Var;
        this.e = th;
        this.f = uk2Var2;
        this.g = uk2Var3;
        this.h = uk2Var4;
        this.i = ph0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck0)) {
            return false;
        }
        ck0 ck0Var = (ck0) obj;
        return oz3.d(this.a, ck0Var.a) && this.b == ck0Var.b && oz3.d(this.c, ck0Var.c) && oz3.d(this.d, ck0Var.d) && oz3.d(this.e, ck0Var.e) && oz3.d(this.f, ck0Var.f) && oz3.d(this.g, ck0Var.g) && oz3.d(this.h, ck0Var.h) && oz3.d(this.i, ck0Var.i);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        uk2 uk2Var = this.d;
        int iHashCode3 = (iHashCode2 + (uk2Var == null ? 0 : Long.hashCode(uk2Var.a))) * 31;
        Throwable th = this.e;
        int iHashCode4 = (iHashCode3 + (th == null ? 0 : th.hashCode())) * 31;
        uk2 uk2Var2 = this.f;
        int iHashCode5 = (iHashCode4 + (uk2Var2 == null ? 0 : Long.hashCode(uk2Var2.a))) * 31;
        uk2 uk2Var3 = this.g;
        int iHashCode6 = (iHashCode5 + (uk2Var3 == null ? 0 : Long.hashCode(uk2Var3.a))) * 31;
        uk2 uk2Var4 = this.h;
        int iHashCode7 = (iHashCode6 + (uk2Var4 == null ? 0 : Long.hashCode(uk2Var4.a))) * 31;
        ph0 ph0Var = this.i;
        return iHashCode7 + (ph0Var != null ? Integer.hashCode(ph0Var.a) : 0);
    }

    public final String toString() {
        return "CameraStateClosed(cameraId=" + ((Object) ii0.b(this.a)) + ", cameraClosedReason=" + this.b + ", cameraRetryCount=" + this.c + ", cameraRetryDurationNs=" + this.d + ", cameraException=" + this.e + ", cameraOpenDurationNs=" + this.f + ", cameraActiveDurationNs=" + this.g + ", cameraClosingDurationNs=" + this.h + ", cameraErrorCode=" + this.i + ')';
    }
}
