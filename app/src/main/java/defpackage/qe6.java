package defpackage;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qe6 implements re6 {
    public final ScrollFeedbackProvider U;

    public qe6(NestedScrollView nestedScrollView) {
        this.U = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // defpackage.re6
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.U.onScrollLimit(i, i2, i3, z);
    }

    @Override // defpackage.re6
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.U.onScrollProgress(i, i2, i3, i4);
    }
}
