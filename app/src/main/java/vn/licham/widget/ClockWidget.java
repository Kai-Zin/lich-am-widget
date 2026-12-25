package vn.licham.widget;
import android.app.*; import android.appwidget.*; import android.content.*; import android.widget.RemoteViews; import java.time.*; import java.util.Locale;
public class ClockWidget extends AppWidgetProvider {
 public void onUpdate(Context c,AppWidgetManager m,int[] ids){update(c,m,ids);}
 public void onReceive(Context c,Intent i){super.onReceive(c,i); if(!AppWidgetManager.ACTION_APPWIDGET_UPDATE.equals(i.getAction())){AppWidgetManager m=AppWidgetManager.getInstance(c); update(c,m,m.getAppWidgetIds(new ComponentName(c,ClockWidget.class)));}}
 static void update(Context c,AppWidgetManager m,int[] ids){LocalDate d=LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh")); int[] l=Lunar.convert(d.getDayOfMonth(),d.getMonthValue(),d.getYear()); for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.clock); v.setInt(R.id.clockroot,"setBackgroundResource",ThemeColor.BG[ThemeColor.selected(c)]); v.setTextViewText(R.id.clockdate,String.format(Locale.US,"Âm %02d/%02d%s",l[0],l[1],l[3]==1?"N":"")); if(ThemeColor.selected(c)>=5){v.setTextColor(R.id.clocktime,0xFF292724);v.setTextColor(R.id.clockdate,0xFF292724);} v.setOnClickPendingIntent(R.id.clockroot,PendingIntent.getActivity(c,0,new Intent(c,MainActivity.class),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE)); m.updateAppWidget(id,v);}}
}
