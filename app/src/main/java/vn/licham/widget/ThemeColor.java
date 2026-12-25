package vn.licham.widget;
import android.content.Context;
final class ThemeColor {
 static final String[] NAMES={"Đen vàng","Xanh dương","Xanh lá","Tím","Đỏ đô","OPPO – trong suốt","OPPO – vừa","OPPO – đậm"};
 static final int[] BG={R.drawable.bg,R.drawable.bg_blue,R.drawable.bg_green,R.drawable.bg_purple,R.drawable.bg_red,R.drawable.bg_glass_light,R.drawable.bg_glass_medium,R.drawable.bg_glass_dark};
 static int selected(Context c){return c.getSharedPreferences("settings",0).getInt("color",6);}
 static void apply(Context c,int i){c.getSharedPreferences("settings",0).edit().putInt("color",i).apply();
 android.appwidget.AppWidgetManager m=android.appwidget.AppWidgetManager.getInstance(c);
 CalendarWidget.refresh(c,m,m.getAppWidgetIds(new android.content.ComponentName(c,CalendarWidget.class)));
 ClockWidget.update(c,m,m.getAppWidgetIds(new android.content.ComponentName(c,ClockWidget.class))); }
}
