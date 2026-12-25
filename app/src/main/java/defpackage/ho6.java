package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ho6 extends CharacterStyle implements UpdateAppearance {
    public final go6 U;
    public final float V;
    public final ji5 W = a5a.k(new ht6(9205357640488583168L));
    public final mc2 X = a5a.e(new fa5(20, this));

    public ho6(go6 go6Var, float f) {
        this.U = go6Var;
        this.V = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        o2a.b(textPaint, this.V);
        textPaint.setShader((Shader) this.X.getValue());
    }
}
