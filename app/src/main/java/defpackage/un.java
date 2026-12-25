package defpackage;

import com.pryshedko.mtisland.AppActivity;
import com.pryshedko.mtisland.CallPermissionActivity;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class un implements ib5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vn b;

    public /* synthetic */ un(vn vnVar, int i) {
        this.a = i;
        this.b = vnVar;
    }

    @Override // defpackage.ib5
    public final void a(ui1 ui1Var) {
        int i = this.a;
        vn vnVar = this.b;
        switch (i) {
            case 0:
                io ioVarP = vnVar.p();
                ioVarP.d();
                ((e26) vnVar.X.W).j("androidx:appcompat");
                ioVarP.g();
                break;
            case 1:
                AppActivity appActivity = (AppActivity) vnVar;
                if (!appActivity.x0) {
                    appActivity.x0 = true;
                    ((rn) appActivity.d()).getClass();
                }
                break;
            case 2:
                CallPermissionActivity callPermissionActivity = (CallPermissionActivity) vnVar;
                if (!callPermissionActivity.x0) {
                    callPermissionActivity.x0 = true;
                    callPermissionActivity.y0 = (v22) ((su1) ((vd0) callPermissionActivity.d())).a.C.get();
                }
                break;
            default:
                WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) vnVar;
                if (!widgetPickerActivity.x0) {
                    widgetPickerActivity.x0 = true;
                    ((ox7) widgetPickerActivity.d()).getClass();
                }
                break;
        }
    }
}
