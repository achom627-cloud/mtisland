package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kp extends y63 {
    public final /* synthetic */ rp d0;
    public final /* synthetic */ up e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(up upVar, up upVar2, rp rpVar) {
        super(upVar2);
        this.e0 = upVar;
        this.d0 = rpVar;
    }

    @Override // defpackage.y63
    public final yr6 b() {
        return this.d0;
    }

    @Override // defpackage.y63
    public final boolean c() {
        up upVar = this.e0;
        if (upVar.getInternalPopup().a()) {
            return true;
        }
        upVar.c0.m(upVar.getTextDirection(), upVar.getTextAlignment());
        return true;
    }
}
