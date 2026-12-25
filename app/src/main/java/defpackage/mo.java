package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mo extends qz8 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mo(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // defpackage.ou7
    public final void a() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case 0:
                vo voVar = ((jo) obj).V;
                voVar.o0.setAlpha(1.0f);
                voVar.r0.d(null);
                voVar.r0 = null;
                break;
            case 1:
                vo voVar2 = (vo) obj;
                voVar2.o0.setAlpha(1.0f);
                voVar2.r0.d(null);
                voVar2.r0 = null;
                break;
            default:
                vo voVar3 = (vo) ((fw3) obj).W;
                voVar3.o0.setVisibility(8);
                PopupWindow popupWindow = voVar3.p0;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (voVar3.o0.getParent() instanceof View) {
                    View view = (View) voVar3.o0.getParent();
                    WeakHashMap weakHashMap = vt7.a;
                    view.requestApplyInsets();
                }
                voVar3.o0.e();
                voVar3.r0.d(null);
                voVar3.r0 = null;
                ViewGroup viewGroup = voVar3.t0;
                WeakHashMap weakHashMap2 = vt7.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }

    @Override // defpackage.qz8, defpackage.ou7
    public void c() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case 0:
                ((jo) obj).V.o0.setVisibility(0);
                break;
            case 1:
                vo voVar = (vo) obj;
                voVar.o0.setVisibility(0);
                if (voVar.o0.getParent() instanceof View) {
                    View view = (View) voVar.o0.getParent();
                    WeakHashMap weakHashMap = vt7.a;
                    view.requestApplyInsets();
                }
                break;
        }
    }
}
