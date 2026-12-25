package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mc implements n93 {
    public final uc U;

    public mc(uc ucVar) {
        this.U = ucVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = ((v33) obj).a;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Integer numC = h43.c(i);
        if (numC != null) {
            this.U.playSoundEffect(wm.a.a(numC.intValue(), zBooleanValue));
        }
        return mm7.a;
    }
}
