package defpackage;

import android.content.Context;
import android.content.Intent;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uv7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ uv7(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                ((xv7) obj2).a.unregisterReceiver((vv7) obj);
                break;
            case 1:
                ((xv7) obj2).a.unregisterReceiver((vv7) obj);
                break;
            default:
                ((cl4) obj2).d(new Intent((Context) obj, (Class<?>) WidgetPickerActivity.class), null);
                break;
        }
        return mm7Var;
    }
}
