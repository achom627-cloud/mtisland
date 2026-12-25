package defpackage;

import android.view.inputmethod.ExtractedText;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jv9 {
    public static final ExtractedText a(ac7 ac7Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = ac7Var.a.V;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = ac7Var.b;
        extractedText.selectionStart = ad7.f(j);
        extractedText.selectionEnd = ad7.e(j);
        extractedText.flags = !r27.x(ac7Var.a.V, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final zq1 b(Executor executor) {
        return new mw2(executor);
    }
}
