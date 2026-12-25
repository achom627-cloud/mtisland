package defpackage;

import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gm5 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public long Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ long c0;
    public Object d0;
    public Object e0;
    public final /* synthetic */ Object f0;
    public final /* synthetic */ Object g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm5(wf6 wf6Var, i26 i26Var, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.f0 = wf6Var;
        this.g0 = i26Var;
        this.c0 = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((gm5) v((rp1) obj2, (TextClassifier) obj)).x(mm7Var);
            default:
                return ((gm5) v((rp1) obj2, (vf6) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.g0;
        Object obj3 = this.f0;
        switch (i) {
            case 0:
                gm5 gm5Var = new gm5((CharSequence) obj2, this.c0, (hm5) obj3, rp1Var);
                gm5Var.b0 = obj;
                return gm5Var;
            default:
                gm5 gm5Var2 = new gm5((wf6) obj3, (i26) obj2, this.c0, rp1Var);
                gm5Var2.b0 = obj;
                return gm5Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        long jA;
        long j;
        l97 l97VarB;
        ez4 ez4Var;
        i26 i26Var;
        long j2;
        Object objA;
        wf6 wf6Var;
        wf6 wf6Var2;
        int i = this.Y;
        long j3 = this.c0;
        hr1 hr1Var = hr1.U;
        Object obj2 = this.g0;
        Object obj3 = this.f0;
        int i2 = 1;
        switch (i) {
            case 0:
                hm5 hm5Var = (hm5) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                int i3 = this.a0;
                if (i3 == 0) {
                    fy9.e(obj);
                    TextClassifier textClassifier = (TextClassifier) this.b0;
                    TextSelection.Request.Builder defaultLocales = new TextSelection.Request.Builder(charSequence, ad7.f(j3), ad7.e(j3)).setDefaultLocales(hm5Var.c());
                    defaultLocales.setIncludeTextClassification(true);
                    TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
                    jA = faa.a(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
                    hm5 hm5Var2 = (hm5) obj3;
                    if (textSelectionSuggestSelection.getTextClassification() != null) {
                        TextClassification textClassification = textSelectionSuggestSelection.getTextClassification();
                        textClassification.getClass();
                        l97VarB = hm5Var2.b(charSequence, jA, textClassification);
                        ez4Var = hm5Var.e;
                        this.b0 = l97VarB;
                        this.d0 = ez4Var;
                        this.e0 = hm5Var;
                        this.Z = jA;
                        this.a0 = 1;
                        if (ez4Var.h(this) == hr1Var) {
                            return hr1Var;
                        }
                        hm5Var.g.setValue(l97VarB);
                    } else {
                        this.Z = jA;
                        this.a0 = 2;
                        if (hm5.a(hm5Var2, (CharSequence) obj2, jA, textClassifier, this) == hr1Var) {
                            return hr1Var;
                        }
                        j = jA;
                        jA = j;
                    }
                } else if (i3 == 1) {
                    long j4 = this.Z;
                    hm5 hm5Var3 = (hm5) this.e0;
                    ez4Var = (ez4) this.d0;
                    l97VarB = (l97) this.b0;
                    fy9.e(obj);
                    jA = j4;
                    hm5Var = hm5Var3;
                    try {
                        hm5Var.g.setValue(l97VarB);
                    } finally {
                        ez4Var.g(null);
                    }
                } else {
                    if (i3 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = this.Z;
                    fy9.e(obj);
                    jA = j;
                }
                return new ad7(jA);
            default:
                int i4 = this.a0;
                vd5 vd5Var = vd5.V;
                if (i4 == 0) {
                    fy9.e(obj);
                    wf6 wf6Var3 = (wf6) obj3;
                    ra raVar = new ra(i2, wf6Var3, (vf6) this.b0);
                    i26Var = (i26) obj2;
                    v03 v03Var = wf6Var3.c;
                    j2 = i26Var.U;
                    float fE = wf6Var3.e(wf6Var3.d == vd5Var ? ns7.b(j3) : ns7.c(j3));
                    this.b0 = wf6Var3;
                    this.d0 = wf6Var3;
                    this.e0 = i26Var;
                    this.Z = j2;
                    this.a0 = 1;
                    objA = v03Var.a(raVar, fE, this);
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                    wf6Var = wf6Var3;
                    wf6Var2 = wf6Var;
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j5 = this.Z;
                    i26Var = (i26) this.e0;
                    wf6Var = (wf6) this.d0;
                    wf6Var2 = (wf6) this.b0;
                    fy9.e(obj);
                    j2 = j5;
                    objA = obj;
                }
                float fE2 = wf6Var2.e(((Number) objA).floatValue());
                i26Var.U = wf6Var.d == vd5Var ? ns7.a(j2, fE2, 0.0f, 2) : ns7.a(j2, 0.0f, fE2, 1);
                return mm7.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm5(CharSequence charSequence, long j, hm5 hm5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.g0 = charSequence;
        this.c0 = j;
        this.f0 = hm5Var;
    }
}
