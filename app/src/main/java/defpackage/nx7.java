package defpackage;

import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nx7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ WidgetPickerActivity V;

    public /* synthetic */ nx7(WidgetPickerActivity widgetPickerActivity, int i) {
        this.U = i;
        this.V = widgetPickerActivity;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        WidgetPickerActivity widgetPickerActivity = this.V;
        switch (i) {
            case 0:
                return widgetPickerActivity.e();
            case 1:
                return widgetPickerActivity.h();
            default:
                return widgetPickerActivity.f();
        }
    }
}
