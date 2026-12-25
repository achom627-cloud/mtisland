package defpackage;

import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jx7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ WidgetPickerActivity W;

    public /* synthetic */ jx7(qz6 qz6Var, WidgetPickerActivity widgetPickerActivity, int i) {
        this.U = i;
        this.V = qz6Var;
        this.W = widgetPickerActivity;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        WidgetPickerActivity widgetPickerActivity = this.W;
        qz6 qz6Var = this.V;
        switch (i) {
            case 0:
                int i2 = WidgetPickerActivity.A0;
                if (!((eb1) qz6Var.getValue()).b) {
                    widgetPickerActivity.setResult(0);
                    widgetPickerActivity.finish();
                } else {
                    rx7 rx7VarX = widgetPickerActivity.x();
                    xq7.I(rx7VarX, new qx7(rx7VarX, "", null, 1));
                    rx7 rx7VarX2 = widgetPickerActivity.x();
                    xq7.I(rx7VarX2, new o5(rx7VarX2, false, null, 17));
                }
                break;
            default:
                int i3 = WidgetPickerActivity.A0;
                if (!((eb1) qz6Var.getValue()).b) {
                    widgetPickerActivity.setResult(0);
                    widgetPickerActivity.finish();
                } else {
                    rx7 rx7VarX3 = widgetPickerActivity.x();
                    xq7.I(rx7VarX3, new qx7(rx7VarX3, "", null, 1));
                    rx7 rx7VarX4 = widgetPickerActivity.x();
                    xq7.I(rx7VarX4, new o5(rx7VarX4, false, null, 17));
                }
                break;
        }
        return mm7Var;
    }
}
