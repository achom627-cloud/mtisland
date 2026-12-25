package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ w V;

    public /* synthetic */ m(w wVar, int i) {
        this.U = i;
        this.V = wVar;
    }

    @Override // defpackage.x83
    public final Object c() {
        ob2 ob2Var;
        int i = this.U;
        w wVar = this.V;
        switch (i) {
            case 0:
                ru3 ru3Var = (ru3) d39.b(wVar, nu3.a);
                if (!(ru3Var instanceof ru3)) {
                    yv3.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + ru3Var);
                }
                ru3 ru3Var2 = wVar.s0;
                ru3 ru3Var3 = ru3Var;
                wVar.s0 = ru3Var3;
                if (ru3Var2 != null && !oz3.d(ru3Var3, ru3Var2) && ((ob2Var = wVar.v0) != null || !wVar.C0)) {
                    if (ob2Var != null) {
                        wVar.Y0(ob2Var);
                    }
                    wVar.v0 = null;
                    wVar.i1();
                }
                return mm7.a;
            default:
                wVar.m1();
                return Boolean.TRUE;
        }
    }
}
