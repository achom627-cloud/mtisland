package defpackage;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jq2 implements r92 {
    public final /* synthetic */ ic4 U;

    public jq2(EmojiCompatInitializer emojiCompatInitializer, ic4 ic4Var) {
        this.U = ic4Var;
    }

    @Override // defpackage.r92
    public final void onResume(fc4 fc4Var) {
        tl1.a(Looper.getMainLooper()).postDelayed(new lq2(0), 500L);
        this.U.f(this);
    }
}
